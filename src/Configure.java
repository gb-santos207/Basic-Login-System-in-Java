import java.util.HashSet;
import java.util.Set;

public class Configure {
    Set<Account> Accounts = new HashSet<>();

    public void createAccount(String name, String password){
        Accounts.add(new Account(name, password));
    }

    public boolean autenticator(String name, String password) {
        for (Account conta : Accounts){
            if (conta.name().equals(name) && conta.password().equals(password)) {
                return true;
            }
        }
        return false;
    }

    public boolean registerAutenticator(String name){
        for (Account conta : Accounts){
            if (conta.name().equals(name)) {
                return true;
            }
        }
        return false;
    }
}
