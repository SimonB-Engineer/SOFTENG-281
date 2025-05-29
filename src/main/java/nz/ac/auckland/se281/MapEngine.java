package nz.ac.auckland.se281;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** This class is the main entry point. */
public class MapEngine {
  private Map<String, Country> countryMap;

  public MapEngine() {
    // add other code here if you want
    loadMap(); // keep this method invocation
  }

  /** invoked one time only when constracting the MapEngine class. */
  private void loadMap() {
    // Reading countries and adjacencies information
    List<String> countries = Utils.readCountries();
    List<String> adjacencies = Utils.readAdjacencies();
    // HashMap to store country and their information
    countryMap = new HashMap<>();

    int i = 0;
    // loop to get the information of each country
    for (String country : countries) {
      // individual information of country split into array
      String[] countryInfo = country.split(",");
      // gathering the information as variables
      String countryName = countryInfo[0];
      String countryContinent = countryInfo[1];
      int fuelCount = Integer.valueOf(countryInfo[2]);

      // collecting the countries adjacent to the respective country
      String[] neighbours = adjacencies.get(i).split(",");
      List<String> countryNeighbours = new ArrayList<>();
      // appending all values to the ArrayList excluding the country itself
      for (int n = 1; n < neighbours.length; n++) {
        countryNeighbours.add(neighbours[n]);
      }

      // Creating country instance with its respsective information
      Country place = new Country(countryName, countryContinent, fuelCount, countryNeighbours);
      countryMap.put(countryName, place);
      i++;
    }
  }

  /** this method is invoked when the user run the command info-country. */
  public void showInfoCountry() {
    Country country = null;
    // loop occurs until valid country input
    while (country == null) {
      MessageCli.INSERT_COUNTRY.printMessage();
      country = getValidCountry();
    }
    // displaying the country info
    MessageCli.COUNTRY_INFO.printMessage(
        country.getCountry(),
        country.getContinent(),
        String.valueOf(country.getFuelCount()),
        country.getNeighbours().toString());
  }

  /** this method is invoked when the user run the command route. */
  public void showRoute() {
    Country start = null;
    Country destination = null;

    while (start == null) {
      MessageCli.INSERT_SOURCE.printMessage();
      start = getValidCountry();
    }
    while (destination == null) {
      MessageCli.INSERT_DESTINATION.printMessage();
      destination = getValidCountry();
    }
    if (start.equals(destination)) {
      MessageCli.NO_CROSSBORDER_TRAVEL.printMessage();
    }
  }

  /** method catches exception if one does exist. */
  private Country getValidCountry() {
    try {
      return getCountryFromInput();
    } catch (InvalidCountryNameException e) {
      MessageCli.INVALID_COUNTRY.printMessage(e.getMessage());
      return null;
    }
  }

  /** method to get country input and throw an exception for invalid country. */
  private Country getCountryFromInput() throws InvalidCountryNameException {
    String input = Utils.scanner.nextLine();
    input = Utils.capitalizeFirstLetterOfEachWord(input);
    // throw exception if input is not a country
    if (!countryMap.containsKey(input)) {
      throw new InvalidCountryNameException(input);
    }
    return countryMap.get(input);
  }
}
