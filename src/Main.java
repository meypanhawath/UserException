
import exception.*;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        List<User> users = new ArrayList<>();

        do {
            System.out.print("Enter id: ");
            String id = input.nextLine();
            try{
                validateId(id);
            }catch (InvalidIdException e){
                System.out.println(e.getMessage());
            }

            System.out.print("Enter username: ");
            String username = input.nextLine();
            try{
                validateUsername(username);
            }catch (InvalidUsernameException e){
                System.out.println(e.getMessage());
            }

            System.out.print("Enter email: ");
            String email = input.nextLine();
            try{
                validateEmail(email);
            }catch (InvalidEmailPatternException e){
                System.out.println(e.getMessage());
            }

            System.out.print("Enter password: ");
            String password = input.nextLine();
            try{
                validatePassword(password);
            }catch (InvalidPasswordException e){
                System.out.println(e.getMessage());
            }

            System.out.print("Enter roles: ");
            String role = input.nextLine();
            Set<String> roles = Arrays.stream(role.split(","))
                    .collect(Collectors.toSet());
            try{
                validateRole(roles);
            }catch (InvalidRoleException e){
                System.out.println(e.getMessage());
            }

            User user = new User(id, username, email, password, roles);

            users.add(user);
            users.forEach(obj -> System.out.println("User : " + obj));
        }while (true);

    }

    public static void validateId(String id) throws InvalidIdException {
        if (!id.startsWith("ISTAD-")) {
            throw new InvalidIdException("ID must start with ISTAD-");
        }
    }


    public static void validateUsername(String username) throws InvalidUsernameException {
        if (!username.matches("[a-zA-Z_]{5,}")) {
            throw new InvalidUsernameException("Username must be at least 5 characters and contain only letters and _"
            );
        }
    }


    public static void validateEmail(String email) throws InvalidEmailPatternException {
        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.com$")) {
            throw new InvalidEmailPatternException("Invalid email format");
        }
    }


    public static void validatePassword(String password) throws InvalidPasswordException {
        if (!password.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&]).{8,}$")) {

            throw new InvalidPasswordException("Password must be 8+ chars with upper, lower, number, and special character"
            );
        }
    }


    public static void validateRole(Set<String> roles) throws InvalidRoleException {
        String[] validRoles = {"ADMIN", "USER", "SUBSCRIBER"};

        for (String role : roles) {
            boolean valid = false;
            for (String v : validRoles) {
                if (role.equalsIgnoreCase(v)) {
                    valid = true;
                    break;
                }
            }
            if (!valid) {
                throw new InvalidRoleException("Invalid role: " + role);
            }
        }
    }



}
