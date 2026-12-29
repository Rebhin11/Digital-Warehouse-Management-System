package warehouse.service;

import java.util.ArrayList;

import warehouse.model.User;
import warehouse.util.FileHandler;
import warehouse.util.IDGenerator;
import warehouse.util.Validator;

public class AuthService {

    private ArrayList<User> users;

    public AuthService() {
        users = new ArrayList<>();
        loadUsers();
        createDefaultAdmin();
    }

    private void loadUsers() {

        ArrayList<String> records = FileHandler.readData("users.txt");

        for (String record : records) {

            try {
                String[] data = record.split("\\|", -1);

                if (data.length == 4) {

                    int id = Integer.parseInt(data[0]);

                    User user = new User(
                        id,
                        data[1],
                        data[2],
                        data[3]
                    );

                    users.add(user);
                }

            } catch (Exception e) {
                System.out.println("Invalid user record found.");
            }
        }
    }

    private void createDefaultAdmin() {

        if (users.isEmpty()) {

            User admin = new User(
                IDGenerator.generateUserID(),
                "admin",
                "admin123",
                "ADMIN"
            );

            users.add(admin);

            FileHandler.writeData(
                "users.txt",
                admin.getUserId() + "|" +
                admin.getUsername() + "|" +
                admin.getPassword() + "|" +
                admin.getRole()
            );
        }
    }

    public User login(String username, String password) {

        for (User user : users) {

            if (user.getUsername().equalsIgnoreCase(username)
                    && user.getPassword().equals(password)) {

                return user;
            }
        }

        return null;
    }

    public boolean registerUser(String username,
                                String password,
                                String role) {

        if (!Validator.isNotEmpty(username)
                || !Validator.isNotEmpty(password)
                || !Validator.isValidRole(role)) {

            return false;
        }

        for (User user : users) {

            if (user.getUsername().equalsIgnoreCase(username)) {
                return false;
            }
        }

        int userId = IDGenerator.generateUserID();

        User newUser = new User(
            userId,
            username,
            password,
            role.toUpperCase()
        );

        users.add(newUser);

        FileHandler.writeData(
            "users.txt",
            userId + "|" +
            username + "|" +
            password + "|" +
            role.toUpperCase()
        );

        return true;
    }

    public void displayAllUsers() {

        for (User user : users) {
            user.displayUser();
        }
    }
}