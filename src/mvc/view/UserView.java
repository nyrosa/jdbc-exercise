package mvc.view;

import mvc.controller.UserController;
import mvc.model.dto.CreateUserDto;
import mvc.model.dto.UpdateRequestDto;
import mvc.model.dto.UserResponseDto;
import mvc.utils.APIResponseTemplate;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.util.List;
import java.util.Scanner;

public class UserView {

    private final static UserController userController = new UserController();

    private static void thumbnail() {
        System.out.println("""
                **** USER MIS *****
                1. Create new User
                2. Search User by UUID
                3. Get User by Name
                4. Update User
                5. Delete User
                6. List All Users
                0. Exit
                """);
    }

    private static int insertOption() {
        System.out.print("[*] Insert your option: ");
        Scanner sc = new Scanner(System.in);
        int option = sc.nextInt();
        sc.nextLine(); // consume leftover newline
        return option;
    }

    public static void getRendered() {

        Scanner scanner = new Scanner(System.in);

        while (true) {

            thumbnail();
            System.out.println("---");

            switch (insertOption()) {

                case 1 -> {

                    System.out.println("***** Create User *****");

                    System.out.print("[*] Insert name: ");
                    String name = scanner.nextLine();

                    System.out.print("[*] Insert email: ");
                    String email = scanner.nextLine();

                    System.out.print("[*] Insert password: ");
                    String password = scanner.nextLine();

                    System.out.println("[*] Insert profile: ");
                    String profile = scanner.nextLine();

                    CreateUserDto dto =
                            new CreateUserDto(name, email, password,profile );

                    APIResponseTemplate<UserResponseDto> createUser =
                            userController.createUser(new CreateUserDto(name,email,password,profile));
                    System.out.println(createUser);
                    printTable(List.of(createUser.data()));

                }

                case 2 -> {

                    System.out.println("***** Search User By UUID *****");

                    System.out.print("[*] Insert UUID: ");
                    String uuid = scanner.nextLine();

                    APIResponseTemplate<UserResponseDto> getUser = userController.getUserByUuid(uuid);
                    System.out.println(getUser.message());
                    printTable(List.of(getUser.data()));
                }

                case 3 -> {

                    System.out.println("***** Search User By Name *****");

                    System.out.print("[*] Insert name: ");
                    String name = scanner.nextLine();

                    APIResponseTemplate<List<UserResponseDto>> searchUserByName =
                            userController.searchUserByName(name);

                    System.out.println(searchUserByName.message());
                    printTable(searchUserByName.data());
                }

                case 4 -> {

                    System.out.println("***** Update User *****");

                    System.out.print("[*] Insert UUID: ");
                    String uuid = scanner.nextLine();

                    System.out.print("[*] New name: ");
                    String name = scanner.nextLine();

                    System.out.print("[*] New email: ");
                    String email = scanner.nextLine();

                    System.out.print("[*] New password: ");
                    String password = scanner.nextLine();

                    System.out.print("[*] New profile: ");
                    String profile = scanner.nextLine();

                    APIResponseTemplate<UserResponseDto> updatedUser = userController.updateUserByUuid(uuid, new UpdateRequestDto(name, email, password, profile));
                    System.out.println(updatedUser.message());
                    printTable(List.of(updatedUser.data()));
                }

                case 5 -> {

                    System.out.println("***** Delete User ****");

                    System.out.print("[*] Insert UUID: ");
                    String uuid = scanner.nextLine().trim();

                    APIResponseTemplate<Integer> deleteUserByUuid =
                            userController.deleteUserByUuid(uuid);

                    System.out.println(deleteUserByUuid.message());
                }

                case 6 -> {
                    System.out.println("***** List All Users *****");

                    APIResponseTemplate<List<UserResponseDto>> getAllUsers =
                            userController.getAllUsers();

                    System.out.println(getAllUsers.message());
                    printTable(getAllUsers.data());
                }

                case 0 -> {

                    System.out.println("System closed...");

                    try {
                        Thread.sleep(1000);
                    } catch (Exception ignore) {
                    }

                    System.exit(0);
                }

                default -> System.out.println("Invalid option!");
            }
        }
    }

    public static void printTable(List<UserResponseDto> users) {

        Table table =
                new Table(4,
                        BorderStyle.UNICODE_BOX_DOUBLE_BORDER);

        String[] header = {

                "UUID",
                "Name",
                "Email",
                "Profile"
        };

        for (String h : header) {
            table.addCell(h);
        }

        for (UserResponseDto u : users) {


            table.addCell(u.uuid());
            table.addCell(u.name());
            table.addCell(u.email());
            table.addCell(u.profile());
        }

        System.out.println(table.render());
    }
}