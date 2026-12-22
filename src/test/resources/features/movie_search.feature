Feature: Search movies by title (S3)
  As a viewer
  I want to search movies by title ignoring letter case
  So that I can find the movie I want

  Scenario: Find a movie with case-insensitive title match (happy path)
    Given a movie "Alien" rated "R" released in 1979 is in the catalog
    When I search movies by title "alien"
    Then I should see "Alien"

  Scenario: Search for a movie that does not exist (sad path)
    Given a movie "Alien" rated "R" released in 1979 is in the catalog
    When I search movies by title "NonExistentMovie"
    Then I should see no movies