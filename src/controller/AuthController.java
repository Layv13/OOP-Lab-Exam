package controller;

import model.User;
import model.UserDAO;
import util.Session;

public class AuthController {

    UserDAO dao = new UserDAO();

    public boolean register(User user) {
        return dao.register(user);
    }

    public boolean login(String username, String password) {
        User user = dao.login(username, password);

        if (user != null) {
            Session.currentUser = user;
            return true;
        }
        return false;
    }
}