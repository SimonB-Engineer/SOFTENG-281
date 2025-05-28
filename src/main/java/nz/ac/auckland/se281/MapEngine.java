package nz.ac.auckland.se281;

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

    for (String country : countries) {
      String[] countryInfo = country.split(",");

      String countryName = countryInfo[0];
      String countryContinent = countryInfo[1];
      String countryNeighbours = countryInfo[2];

      Country place = new Country(countryName, countryContinent, countryNeighbours);
      countryMap.put(countryName, place);
    }
  }

  /** this method is invoked when the user run the command info-country. */
  public void showInfoCountry() {
    String input = Utils.scanner.nextLine();
    if (countryMap.containsKey(input)) {
      Country country = countryMap.get(input);

      MessageCli.COUNTRY_INFO.printMessage(
          country.getCountry(), country.getContinent(), country.getNeighbours());
    }
  }

  /** this method is invoked when the user run the command route. */
  public void showRoute() {}
}
