package tightCoupling;

public class UserManager {
    private final UserDatabase userDatabase = new UserDatabase();

    public  String getUserInfo(){
        return userDatabase.getUserDetails();
    }


}
