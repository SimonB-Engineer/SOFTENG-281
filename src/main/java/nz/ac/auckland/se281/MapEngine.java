package nz.ac.auckland.se281;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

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
    // loop until valid country for starting point
    while (start == null) {
      MessageCli.INSERT_SOURCE.printMessage();
      start = getValidCountry();
    }
    // loop until valid country for destination point
    while (destination == null) {
      MessageCli.INSERT_DESTINATION.printMessage();
      destination = getValidCountry();
    }

    // printing out path depending on the start and destination countries
    if (start.equals(destination)) {
      MessageCli.NO_CROSSBORDER_TRAVEL.printMessage();
    } else {
      // initializing variables for start and destination country names
      String startCountry = start.getCountry();
      String destCountry = destination.getCountry();
      // displaying the shortest path from starting country to destination country
      List<String> shortestPath = getShortestPath(startCountry, destCountry);
      MessageCli.ROUTE_INFO.printMessage(shortestPath.toString());

      // hashmap with continent as the key and fuel used in continent as the value
      Map<String, Integer> continentMap = new HashMap<>();
      for (Country country : countryMap.values()) {
        String continent = country.getContinent();
        continentMap.put(continent, 0);
      }
      // obtaining the total fuel count required for the travel
      int totalFuel = 0;
      List<String> visitedContinents = new ArrayList<>();
      // loop to get continent and total fuel used in the journey
      for (String country : shortestPath) {
        // setting specific country as variable place
        Country place = countryMap.get(country);
        String continent = place.getContinent();
        // adding continents in ordered of visited
        if (!visitedContinents.contains(continent)) {
          visitedContinents.add(continent);
        }
        // if statement to exclude start and destination country in fuel calculation
        if (!(country.equals(startCountry) || country.equals(destCountry))) {
          // initialized values
          int countryFuel = place.getFuelCount();
          int continentFuel = continentMap.get(continent);
          // adding to total fuel required
          totalFuel += countryFuel;
          // adding to fuel used in specific continent
          continentMap.put(continent, continentFuel + countryFuel);
        }
      }
      // displaying the total fuel used on the journey
      String fuelTotal = String.valueOf(totalFuel);
      MessageCli.FUEL_INFO.printMessage(fuelTotal);

      int maxFuel = -1;
      String maxContinent = null;
      // setting up format to display fuel used per continent
      List<String> continentFuels = new ArrayList<>();
      for (String continent : visitedContinents) {
        int fuel = continentMap.get(continent);
        // checking if current fuel is higher than the current max
        if (fuel > maxFuel) {
          maxFuel = fuel;
          maxContinent = continent;
        }
        String fuelFormat = continent + " (" + String.valueOf(fuel) + ")";
        continentFuels.add(fuelFormat);
      }
      MessageCli.CONTINENT_INFO.printMessage(continentFuels.toString());

      String maxfuelFormat = maxContinent + " (" + String.valueOf(maxFuel) + ")";
      MessageCli.FUEL_CONTINENT_INFO.printMessage(maxfuelFormat);
    }
  }

  /** method to find the shortest path from starting country to destination country. */
  public List<String> getShortestPath(String start, String destination) {
    List<String> visited = new ArrayList<>();
    Queue<String> queue = new LinkedList<>();
    Map<String, String> parent = new HashMap<>();
    // adding starting destination as initial place to all lists
    queue.add(start);
    visited.add(start);
    parent.put(start, null);
    // loop continues until queue list is empty
    while (!queue.isEmpty()) {
      String String = queue.poll();
      // checking if the string being checked is the final destination
      if (String.equals(destination)) {
        List<String> countryPath = new ArrayList<>();
        // adding relevant countries to the countryPath list
        for (String i = destination; i != null; i = parent.get(i)) {
          countryPath.add(i);
        }
        // reversing the order of the list to make it the right way around
        Collections.reverse(countryPath);
        return countryPath;
      }
      // adding adjacent countries to the lists
      for (String n : countryMap.get(String).getNeighbours()) {
        if (!visited.contains(n)) {
          visited.add(n);
          queue.add(n);
          parent.put(n, String);
        }
      }
    }
    return new ArrayList<>();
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
