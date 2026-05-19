package mvc;

import mvc.view.UserView;

public class Main {

        public static void main(String[] args) {

            UserView.getRendered();
        }
    }

//    private static final Scanner scanner = new Scanner(System.in);
//
//    private static final UserService userService =
//            new UserServiceImpl();
//
//    private static void thumbnail() {
//        System.out.println("""
//                **** USER MIS *****
//                1. Create new User
//                2. Search User by UUID
//                3. Get User by Name
//                4. Update User
//                5. Delete User
//                6. List All Users
//                0. Exit
//                """);
//    }


//    private static int insertOption() {
//        System.out.print("[*] Insert option: ");
//        return Integer.parseInt(scanner.nextLine());
//    }
//
//    public  static void main(String[] args) {
//
//        while (true) {
//
//            thumbnail();
//            switch (insertOption()) {
//
//                case 1 -> addUser();
//                case 2 -> searchUser();
//                case 3 -> getUser();
//                case 4 -> updateUser();
//                case 5 -> deleteUser();
//                case 6 -> listAllUsers();
//                case 0 -> {
//                    System.out.println(" See ya later...");
//
//                    System.exit(0);
//                }
//                default ->
//                        System.out.println("Invalid option!");
//            }
//        }
//    }
//
//    private static void addUser() {
//
//        System.out.print("Enter Name: ");
//        String name = scanner.nextLine();
//
//        System.out.print("Enter Email: ");
//        String email = scanner.nextLine();
//        System.out.print("Enter Password: ");
//        String password = scanner.nextLine();
//
//        CreateUserDto dto = new CreateUserDto(name, email, password);
//        userService.createdUser(dto);
//
//        System.out.println("User added successfully!");
//    }
//
//    private static void searchUser() {
//
//        System.out.print("Enter name to search: ");
//        String name = scanner.nextLine();
//
//        List<UserResponseDto> users =
//                userService.searchUserByName(name);
//
//        if (users.isEmpty()) {
//            System.out.println("No users found!");
//            return;
//        }
//        UserView.printTable(users);
//    }
//
//    private static void getUser() {
//
//        System.out.print("Enter UUID: ");
//        String uuid = scanner.nextLine();
//        try {
//            UserResponseDto user = userService.getUserByUuid(uuid);
//            UserView.printTable(List.of(user));
//        } catch (UserNotFoundException e) {
//            System.out.println("User are not found: " + e.getMessage());
//        }
//    }
//
//    private static void updateUser() {
//
//        System.out.print("Enter UUID: ");
//        String uuid = scanner.nextLine();
//
//        System.out.print("New Name: ");
//        String name = scanner.nextLine();
//
//        System.out.print("New Email: ");
//        String email = scanner.nextLine();
//
//        System.out.print("New Password: ");
//        String password = scanner.nextLine();
//
//        System.out.print("New Profile: ");
//        String profile = scanner.nextLine();
//
//        UpdateRequestDto dto =
//                new UpdateRequestDto(
//                        name,
//                        email,
//                        password,
//                        profile
//                );
//        try {
//            UserResponseDto updatedUser =
//                    userService.updateUserByUuid(uuid, dto);
//            System.out.println("Updated Successfully!");
//            UserView.printTable(List.of(updatedUser));
//        } catch (UserNotFoundException e) {
//            System.out.println("User not found: " + e.getMessage());
//        }
//    }
//
//    private static void deleteUser() {
//
//        System.out.print("Enter UUID: ");
//        String uuid = scanner.nextLine();
//
//        try {
//            int result = userService.deleteUserByUuid(uuid);
//            if (result == 1) {
//                System.out.println("Deleted Successfully!");
//            }
//        } catch (UserNotFoundException e) {
//            System.out.println("User are not found: " + e.getMessage());
//        }
//    }
//
//    private static void listAllUsers() {
//
//        List<UserResponseDto> users =
//                userService.getAllUser();
//
//        if (users.isEmpty()) {
//            System.out.println("No users available!");
//            return;
//        }
//
//        UserView.printTable(users);
//    }
