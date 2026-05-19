package view;
import controller.UserController;
import model.dto.CreateUserDto;
import model.dto.UpdateRequestDto;
import model.dto.UserResponseDto;
import utils.APIResponseTemplate;
import utils.InputUtil;
import java.util.List;

public class UI {
    private static final UserController userController = new UserController();

    private static void displayRow(APIResponseTemplate<UserResponseDto> response) {
        TableUI.display(new APIResponseTemplate<>(
                response.status(),
                response.message(),
                response.timeStamp(),
                List.of(response.data())
        ));
    }

    public static void getRendered() {
        while (true) {
            TableUI.menu();
            System.out.println("--");

            int option = InputUtil.getInt("Pick an option: ");

            switch (option) {
                case 1 -> {
                    String name = InputUtil.getString("[+] Insert Name: ");
                    String mail = InputUtil.getString("[+] Insert E-Mail: ");
                    String pass = InputUtil.getString("[+] Insert Password: ");
                    var res = userController.createUser(new CreateUserDto(name, mail, pass));
                    displayRow(res);
                }
                case 2 -> {
                    String uuid = InputUtil.getString("[+] Search (UUID): ");

                    try {
                        var res = userController.getUserByUuid(uuid);
                        if (res.data() != null) {
                            displayRow(res);
                        } else {
                            System.out.println("User is not found");
                        }
                    } catch (RuntimeException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case 3 -> {
                    String name = InputUtil.getString("[+] Search (Name): ");

                    var res = userController.searchByName(name);

                    if(res.data().isEmpty()){
                        System.out.println("No users found");
                    }
                    else {
                        TableUI.display(res);
                    }
                }
                case 4 -> {
                    String uuid = InputUtil.getString("Enter UUID to delete: ");
                    try{
                        var res = userController.deleteUserByUuid(uuid);
                        displayRow(res);
                    }catch (RuntimeException e){
                        System.out.println("Error: "+ e.getMessage());
                    }
                }
                case 5 -> {
                    String uuid = InputUtil.getString("[+] Enter UUID of User you wish to update: ");
                    String name = InputUtil.getString("[+] New Name: ");
                    String mail = InputUtil.getString("[+] New Mail: ");
                    String pass = InputUtil.getString("[+] New Pass: ");
                    String profile = InputUtil.getString("[+] New Profile Picture Link: ");

                    try {
                        var response = userController.updateUserByUuid(
                                uuid,new UpdateRequestDto(name, mail, pass, profile));
                        displayRow(response);
                    } catch (RuntimeException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case 6 -> {
                    var res = userController.getAllUsers();
                    TableUI.display(res);
                }
                case 0 -> {
                    System.out.println("System exiting");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
