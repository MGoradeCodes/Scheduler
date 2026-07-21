package com.manthan.scheduler.Service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.manthan.scheduler.Models.User;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class UserService {

    private List<User> users = new ArrayList<>();
    File file = new File("src/main/java/com/manthan/scheduler/data/users.json");
    private User currentUser;
    private static UserService instance;

    private UserService() throws IOException {
        loadUsers();
        for (User user : users) {
            System.out.println(user.getUsername() + " " + user.getPasswordHash());
        }
    }
    public static UserService getInstance() throws IOException {

        if (instance == null) {
            instance = new UserService();
        }

        return instance;
    }

    public void loadUsers() throws IOException {
        ObjectMapper mapper = new ObjectMapper();

        users = mapper.readValue(
                file,
                new TypeReference<List<User>>() {}
        );
    }

    public void saveUsers() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        mapper.writeValue(file, users);
    }

    public boolean usernameExists(String username) {
        if (username == null) return false;
        return users.stream()
                .filter(user -> user != null && user.getUsername() != null)
                .anyMatch(user -> user.getUsername().equalsIgnoreCase(username));
    }

    public boolean signup(String username, String password) throws IOException {

        if (usernameExists(username)) {
            return false;
        }

        User user = new User(username, password);

        users.add(user);
        saveUsers();

        return true;
    }

    public boolean login(String username, String password) {

        for (User user : users) {
            if (user.getUsername().equals(username)
                    && user.getPasswordHash().equals(password)) {
                currentUser = user;
                return true;
            }
        }

        return false;
    }

    public User getUser() {
        return currentUser;
    }
    public void setUser(User user) {
        this.currentUser = user;
    }

    public User getUserByUsername(String username) {

        for (User user : users) {
            if (user.getUsername().equals(username)) {
                return user;
            }
        }

        return null;
    }
}