package warehouse.util;

public class Validator {

    public static boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }

    public static boolean isPositiveInteger(String value) {

        try {
            int number = Integer.parseInt(value);
            return number > 0;

        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean isValidPrice(String value) {

        try {
            double price = Double.parseDouble(value);
            return price >= 0;

        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean isValidPhone(String phone) {
        return phone != null && phone.matches("[0-9]{10}");
    }

    public static boolean isValidEmail(String email) {

        return email != null &&
               email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }

    public static boolean isValidRole(String role) {

        return role != null &&
               (role.equalsIgnoreCase("ADMIN") ||
                role.equalsIgnoreCase("MANAGER") ||
                role.equalsIgnoreCase("STAFF"));
    }
}