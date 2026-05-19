package mvc.model;

import mvc.utils.DataConnectionConfigure;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class UserDao {

    // repository or DAO - data access object

        public List<User> findAll(){
            String sql = "SELECT * FROM users";
            List<User> users = new ArrayList<>();
            try(Connection connection = DataConnectionConfigure.getConnection()){
                Statement statement = connection.createStatement();
                boolean isExecuted = statement.execute(sql);
                ResultSet resultSet = statement.getResultSet();
                while (resultSet.next()){;
                    int id = resultSet.getInt("id");
                    String uuid = resultSet.getString("uuid");
                    String userName = resultSet.getString("user_name");
                    String email  =resultSet.getString("email");
                    String password = resultSet.getString("password");
                    String profile  = resultSet.getString("profile");
                    User user = new User(id,uuid,userName,email,password,profile);
                    // add user object to list
                    users.add(user);
                }
            }catch (Exception exception){
                System.out.println("Connection failed");
            }
            return users;
        }
        public int remove(User user){
            String sql = "DELETE FROM users WHERE id=?";

            try (Connection connection = DataConnectionConfigure.getConnection()){

                PreparedStatement preparedStatement = connection.prepareStatement(sql);

                preparedStatement.setInt(1, user.getId());

                int rowAffected = preparedStatement.executeUpdate();

                if(rowAffected<= 0){
                    throw new RuntimeException("User not found nor deleted failed");
                }
                return rowAffected;


            } catch (Exception exception) {

                System.out.println("Error during deletee user: " + exception.getMessage());
            }

            return 0;
        }
        public User update(User uu){
            // update
            String sql  = """
                UPDATE users 
                SET user_name = ?, email = ?, password = ?, profile = ?
                WHERE id = ?
                """;
            try (Connection connection = DataConnectionConfigure.getConnection()) {

                PreparedStatement preparedStatement = connection.prepareStatement(sql);

                // set value for replace ? symbol in SQL Statement
                preparedStatement.setString(1, uu.getName());
                preparedStatement.setString(2, uu.getEmail());
                preparedStatement.setString(3, uu.getPassword());
                preparedStatement.setString(4, uu.getProfile());
                preparedStatement.setInt(5, uu.getId());

                // execute update query
                int rowAffected = preparedStatement.executeUpdate();

                if (rowAffected <= 0) {
                    throw new RuntimeException("User is not found or update failed");
                }

                return uu;

            } catch (Exception exception) {
                System.out.println("Error during update user: " + exception.getMessage());
            }

            return null;
        }
//            User user = UserDatabase.users.stream()
//                    .filter(u->u.getId().equals(uu.getId()))
//                    .findFirst().get();
//            if(user==null){
//                throw new RuntimeException("User is not found");
//            }
//            // remove old version of User
//            UserDatabase.users.remove(user);
//            // update
//            user.setName(uu.getName());
//            user.setEmail(uu.getEmail());
//            user.setPassword(uu.getPassword());
//            user.setProfile(uu.getProfile());
//            UserDatabase.users.add(user);
//            return user;
//        }
        public User save(User user){
            String sql = """
                INSERT  INTO users(uuid, user_name, email, password, profile)
                VALUES (?,?,?,?,?)
                """;
            try(Connection connection = DataConnectionConfigure.getConnection()){
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                // set value for replace ? symbol in SQL Statement
                preparedStatement.setString(1,user.getUuid());
                preparedStatement.setString(2,user.getName());
                preparedStatement.setString(3,user.getEmail());
                preparedStatement.setString(4,user.getPassword());
                preparedStatement.setString(5,user.getProfile());
                //
                int rowAffected = preparedStatement.executeUpdate();
                if(rowAffected<=0){
                    throw new RuntimeException("Failed to insert new data into table users");
                }
                return user;
            }catch (Exception exception){
                System.out.println("Error during insert new user");
            }
            return null;
        }

    public List<User> searchByName(String name) {
        String sql = "SELECT * FROM users WHERE user_name ILIKE ?";
        List<User> users = new ArrayList<>();
        try (Connection connection = DataConnectionConfigure.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, "%" + name + "%");
            ResultSet rSet = preparedStatement.executeQuery();
            while (rSet.next()) {
                users.add(new User(
                        rSet.getInt("id"),
                        rSet.getString("uuid"),
                        rSet.getString("user_name"),
                        rSet.getString("email"),
                        rSet.getString("password"),
                        rSet.getString("profile")
                ));
            }
        } catch (Exception exception) {
            throw new RuntimeException("Error during search user: " + exception.getMessage());
        }
        return users;
    }

    public User findByUuid(String uuid) {
        String sql = "SELECT * FROM users WHERE uuid = ?";
        try (Connection connection = DataConnectionConfigure.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, uuid);
            ResultSet rSet = preparedStatement.executeQuery();
            if (rSet.next()) {
                return new User(
                        rSet.getInt("id"),
                        rSet.getString("uuid"),
                        rSet.getString("username"),
                        rSet.getString("email"),
                        rSet.getString("password"),
                        rSet.getString("profile")
                );
            }
        } catch (Exception exception) {
            throw new RuntimeException("Error during find user by uuid: " + exception.getMessage());
        }
        return null;
    }



//    public List<User> findAll() {
//
//        return UserDatabase.users;
//    }
//
//    public User findByUuid(String uuid) {
//        return UserDatabase.users.stream()
//                .filter(u -> u.getUuid().equals(uuid))
//                .findFirst()
//                .orElseThrow(() -> new UserNotFoundException("User not found with UUID: " + uuid));
//    }
//
//    public User save(User user) {
//        UserDatabase.users.add(user);
//        return user;
//    }
//
//    public User update(User updatedUser) {
//        User existing = findByUuid(updatedUser.getUuid());
//
//        existing.setName(updatedUser.getName());
//        existing.setEmail(updatedUser.getEmail());
//        existing.setPassword(updatedUser.getPassword());
//        existing.setProfile(updatedUser.getProfile());
//
//        return existing;
//    }
//
//    public int delete(String uuid) {
//        User user = findByUuid(uuid);
//        UserDatabase.users.remove(user);
//        return 1;
//    }
//
//    public List<User> searchByName(String name) {
//        return UserDatabase.users.stream()
//                .filter(u -> u.getName().toLowerCase().contains(name.toLowerCase()))
//                .toList();
//    }
}