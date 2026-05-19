package model;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;

public class UserDatabase {
    public static List<User> users = new ArrayList<>(
            List.of(new User(new Random().nextInt(999999),
                    UUID.randomUUID().toString(),
                    "Sanc","sanc@mail.com",
                    "pass123","https://i.sstatic.net/l60Hf.png"))
    );
}
