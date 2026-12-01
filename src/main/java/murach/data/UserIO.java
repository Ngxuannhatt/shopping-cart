package murach.data;

import java.io.*;
import java.util.*;
import murach.business.User;

public class UserIO {

    public static synchronized void add(User user, String filepath) throws IOException {
        File file = new File(filepath);
        file.getParentFile().mkdirs();
        try (PrintWriter out = new PrintWriter(new FileWriter(file, true))) {
            out.println(user.getEmail() + "|" + user.getFirstName() + "|" + user.getLastName());
        }
    }

    public static User getUser(String email, String filepath) throws IOException {
        File file = new File(filepath);
        if (!file.exists()) {
            return null;
        }
        try (BufferedReader in = new BufferedReader(new FileReader(file))) {
            String line = in.readLine();
            while (line != null) {
                StringTokenizer t = new StringTokenizer(line, "|");
                if (t.countTokens() >= 3) {
                    String token = t.nextToken();
                    if (token.equalsIgnoreCase(email)) {
                        String firstName = t.nextToken();
                        String lastName = t.nextToken();
                        return new User(firstName, lastName, email);
                    }
                }
                line = in.readLine();
            }
        }
        return null;
    }
}