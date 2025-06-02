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

  @Override
  public int hashCode() {
    final int prime = 31;
    int result = 1;
    result = prime * result + ((country == null) ? 0 : country.hashCode());
    return result;
  }

  @Override
  public boolean equals(Object obj) {
    // returns true if they are the same object
    if (this == obj) {
      return true;
    }
    // returns false if object for comparison is null
    if (obj == null) {
      return false;
    }
    // returns false if not the same class
    if (getClass() != obj.getClass()) {
      return false;
    }
    // polymorphing object for comparison into country class
    Country other = (Country) obj;
    // return false if both countries are null
    if (country == null) {
      if (other.country != null) {
        return false;
      }
    } else if (!country.equals(other.country)) {
      return false;
    }
    // returns true if countries are equal
    return true;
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
