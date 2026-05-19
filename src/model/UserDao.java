package model;
import model.dto.UpdateRequestDto;
import utils.DataConnectionConfigure;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// repository or DAO - data access object
public class UserDao {
    public List<User> findAll(){
        String sql = "SELECT * FROM users";
        List<User> users = new ArrayList<>();

        try(Connection connection = DataConnectionConfigure.getConnection()){

            Statement statement = connection.createStatement();
            boolean isExecuted = statement.execute(sql);
            ResultSet resultSet = statement.getResultSet();

            while (resultSet.next()) { // loop thru each row & print it (iteration :>)
                int id = resultSet.getInt("id");
                String uuid = resultSet.getString("uuid");
                String userName = resultSet.getString("user_name");
                String email = resultSet.getString("email");
                String password = resultSet.getString("password");
                String profile = resultSet.getString("profile");
                User user = new User(id, uuid, userName, email, password, profile);

                // add user object to list
                users.add(user);
            }

        } catch (Exception e) {System.out.println("Connection failed");}
        return users;
    }
    public int remove(User user){
        String sql = "DELETE FROM users WHERE id = ?";
        try(Connection connection = DataConnectionConfigure.getConnection()){

            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setInt(1, user.getId()); // set id to whatever user we want to remove
            int rowsAffected = pstmt.executeUpdate(); // we expect to see how many rows are effected

            if(rowsAffected > 0)
                System.out.println("[-] Deleted! | Affected rows: " + rowsAffected);
            else
                System.out.println("[-] Failed to delete rows! | No rows affected.");
            return rowsAffected;

        } catch (Exception e) {e.printStackTrace();}
        return 0;
    }
    public User update(User uu, UpdateRequestDto updateRequestDto){
        String sql = """
                UPDATE users
                SET user_name = ?, email = ?, password = ?, profile = ?
                WHERE id = ?
                """;
        try (Connection connection = DataConnectionConfigure.getConnection()) {
            PreparedStatement pstmt = connection.prepareStatement(sql);

            pstmt.setInt(5, uu.getId());
            pstmt.setString(1, updateRequestDto.name().isBlank() ? uu.getName() : updateRequestDto.name());
            pstmt.setString(2, updateRequestDto.email().isBlank() ? uu.getEmail() : updateRequestDto.email());
            pstmt.setString(3, updateRequestDto.password().isBlank() ? uu.getPassword() : updateRequestDto.password());
            pstmt.setString(4, updateRequestDto.profile().isBlank() ? uu.getProfile() : updateRequestDto.profile());

            int rowsAffected = pstmt.executeUpdate();
            if(rowsAffected > 0)
                System.out.println("[-] Updated! | Affected rows: " + rowsAffected);
            else
                System.out.println("[-] Failed to update rows! | No rows affected.");
            return uu;
        } catch  (Exception e) {e.printStackTrace();}
        return uu;
    }
    public void save(User user){
        String sql ="""
                insert into users(uuid,user_name,email,password,profile)
                values (?,?,?,?,?)
                """;
        try (Connection connection = DataConnectionConfigure.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            //
            preparedStatement.setString(1,user.getUuid());
            preparedStatement.setString(2,user.getName());
            preparedStatement.setString(3,user.getEmail());
            preparedStatement.setString(4,user.getPassword());
            preparedStatement.setString(5,user.getProfile());
            //
            int rowAffected = preparedStatement.executeUpdate();
            if (rowAffected <= 0) {
                throw new RuntimeException("Failed to insert new data");
            }
        } catch (Exception exception) {
            System.out.println("Error while trying to insert new user");
        }
    }
    public List<User> searchByName(String name) {
        String sql = "SELECT * FROM users WHERE user_name LIKE ?";
        List<User> users = new ArrayList<>();
        try(Connection connection = DataConnectionConfigure.getConnection()){

            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setString(1,"%"+name+"%");
            ResultSet resultSet = pstmt.executeQuery();
            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String uuid = resultSet.getString("uuid");
                String userName = resultSet.getString("user_name");
                String email = resultSet.getString("email");
                String password = resultSet.getString("password");
                String profile = resultSet.getString("profile");
                User user = new User(id, uuid, userName, email, password, profile);

                // add user object to list
                users.add(user);
            }

        } catch (Exception e) {System.out.println("Connection failed");}
        return users;
    }
}
