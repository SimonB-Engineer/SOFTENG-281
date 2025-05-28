package nz.ac.auckland.se281;

import java.util.List;

public class Country {
  private String country;
  private String continent;
  private int fuelCount;
  private List<String> neighbours;

  Country(String country, String continent, int fuelCount, List<String> neighbours) {
    this.country = country;
    this.continent = continent;
    this.fuelCount = fuelCount;
    this.neighbours = neighbours;
  }

  public String getCountry() {
    return country;
  }

  public String getContinent() {
    return continent;
  }

  public int getFuelCount() {
    return fuelCount;
  }

  public List<String> getNeighbours() {
    return neighbours;
  }
}
