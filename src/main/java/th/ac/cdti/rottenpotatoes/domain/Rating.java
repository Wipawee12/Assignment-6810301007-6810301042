package th.ac.cdti.rottenpotatoes.domain;

/**
 * MPAA film ratings supported by Rotten Potatoes.
 */
public enum Rating {
  G("G"),
  PG("PG"),
  PG13("PG-13"),
  R("R"),
  NC17("NC-17");

  private final String label;

  Rating(String label) {
    this.label = label;
  }

  /**
   * Parses a rating label into its corresponding {@link Rating} constant.
   *
   * @param label the rating label (for example {@code "PG-13"})
   * @return the matching {@link Rating}
   * @throws IllegalArgumentException if no rating matches {@code label}
   */
  public static Rating fromLabel(String label) {
    for (Rating r : values()) {
      if (r.label.equals(label)) {
        return r;
      }
    }
    throw new IllegalArgumentException("unknown rating: " + label);
  }

  /**
   * Returns the display label of this rating.
   *
   * @return the rating label
   */
  public String label() {
    return label;
  }
}