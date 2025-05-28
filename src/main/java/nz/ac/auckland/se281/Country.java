package nz.ac.auckland.se281;

public class Country {
  private String country;
  private String continent;
  private String neighbours;

  Country(String country, String continent, String neighbours) {
    this.country = country;
    this.continent = continent;
    this.neighbours = neighbours;
  }

  public String getCountry() {
    return country;
  }

  public String getContinent() {
    return continent;
  }

  public String getNeighbours() {
    return neighbours;
  }
}
