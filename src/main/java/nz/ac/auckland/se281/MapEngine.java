package nz.ac.auckland.se281;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** This class is the main entry point. */
public class MapEngine {
  Map<String, Country> countryMap;

  public MapEngine() {
    // add other code here if you want
    loadMap(); // keep this method invocation
  }

  /** invoked one time only when constracting the MapEngine class. */
  private void loadMap() {
    List<String> countries = Utils.readCountries();
    List<String> adjacencies = Utils.readAdjacencies();
    countryMap = new HashMap<>();

    int i = 0;
    for (String country : countries) {
      String[] countryInfo = country.split(",");

      String countryName = countryInfo[0];
      String countryContinent = countryInfo[1];
      String fuelCount = countryInfo[2];

      String[] neighbours = adjacencies.get(i).split(",");
      List<String> countryNeighbours = new ArrayList<>();
      for (int n = 1; n < neighbours.length; n++) {
        countryNeighbours.add(neighbours[n]);
      }

      Country place = new Country(countryName, countryContinent, fuelCount, countryNeighbours);
      countryMap.put(countryName, place);
      i++;
    }
  }

  /** this method is invoked when the user run the command info-country. */
  public void showInfoCountry() {
    while (true) {
      MessageCli.INSERT_COUNTRY.printMessage();

      String input = Utils.scanner.nextLine();
      input = Utils.capitalizeFirstLetterOfEachWord(input);

      if (countryMap.containsKey(input)) {
        Country country = countryMap.get(input);

        MessageCli.COUNTRY_INFO.printMessage(
            country.getCountry(),
            country.getContinent(),
            country.getFuelCount(),
            country.getNeighbours().toString());
        break;
      } else {
        MessageCli.INVALID_COUNTRY.printMessage(input);
      }
    }
  }

  /** this method is invoked when the user run the command route. */
  public void showRoute() {}
}
