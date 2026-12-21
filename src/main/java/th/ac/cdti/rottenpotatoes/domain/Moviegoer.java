package th.ac.cdti.rottenpotatoes.domain;

import java.util.Objects;

/**
 * A moviegoer who uses the catalog. Immutable.
 *
 * @param name the moviegoer's name, non-null and non-blank
 * @param email the moviegoer's email address, non-null and containing {@code @}
 */
public record Moviegoer(String name, String email) {

  /**
   * Validates and normalises the moviegoer's fields.
   *
   * @throws NullPointerException if {@code name} or {@code email} is null
   * @throws IllegalArgumentException if {@code name} is blank or {@code email} lacks {@code @}
   */
  public Moviegoer {
    Objects.requireNonNull(name, "name");
    Objects.requireNonNull(email, "email");

    name = name.strip();
    email = email.strip();

    if (name.isBlank()) {
      throw new IllegalArgumentException("name must not be blank");
    }

    if (!email.contains("@")) {
      throw new IllegalArgumentException("email must contain @");
    }
  }
}