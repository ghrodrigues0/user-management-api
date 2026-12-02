package pt.unl.fct.di.adc.firstwebapp.util;

public final class InputValidator {

  private static final int MIN_PASSWORD_LENGTH = 8;
  private static final String EMAIL_REGEX = "^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$";

  private InputValidator() {
  }

  public static boolean isValidPassword(String password) {
    return password != null && !password.isBlank() && password.length() >= MIN_PASSWORD_LENGTH;
  }

  public static boolean isValidEmail(String email) {
    return email != null && email.matches(EMAIL_REGEX);
  }
}