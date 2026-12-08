# Intent: find suitable movies for kids quickly
Author: Wipawee12 and sinceresinni8959-crypto, for the customer proxy (a parent of an 8-year-old). Status: draft.

## Problem
When parents choose movies for their children, they have to check the rating of each film one by one, and the list of movies is very long.

## Proposed outcome
Parents choose the rating themselves and only see movies with that rating, with the newest movies listed first.

## Affected users and systems
Parents first, then every moviegoer. The movie catalog of Rotten Potatoes (Movie, Rating and
MovieCatalog from L2). There is no web page yet: the behaviour is checked through the domain classes.

## Constraints
No movie recommendations, login, or age profiles are required, and personal data must not be collected.
Plain Java this week, no database. The ratings are exactly G, PG, PG-13, R and NC-17.

## Open questions
What should be displayed if there are no movies with that rating?

Can multiple ratings be selected at the same time?
