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
    if (this == obj) {
      return true;
    }
    if (obj == null) {
      return false;
    }
    if (getClass() != obj.getClass()) {
      return false;
    }
    Country other = (Country) obj;
    if (country == null) {
      if (other.country != null) {
        return false;
      }
    } else if (!country.equals(other.country)) {
      return false;
    }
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
