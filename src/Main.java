import java.util.*;

class Account {
    private int id;
    private String usrname;
    private int PIN;
    private double balance;

    public Account(int id, String usrname, Integer PIN) {
        this.id = id;
        this.usrname = usrname;
        this.PIN = PIN;
        this.balance = 0;
    }

    public int getId() {
        return id;
    }

    public String getUsrname() {
        return usrname;
    }

    public int getPIN() {
        return PIN;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amt){
        balance+=amt;
    }

    public void withdraw(double amt){
        balance-=amt;
    }

    public boolean checkPIN(int pin){
        return this.PIN == pin;
    }
}

class ATM_Mgmt{

    ArrayList<Account> l = new ArrayList<>();
    int id = 1;


    public Account findById(int id){
        Iterator<Account> itr = l.iterator();
        while (itr.hasNext()){
            Account a = itr.next();
            if(id == a.getId()) return a;
        }
        return null;
    }

    public void createAccount(Scanner sc) {
        System.out.println("ENTER NAME:");
        String name = sc.nextLine();
        System.out.println("ENTER PIN:");
        int pin = sc.nextInt();
        sc.nextLine();

        l.add(new Account(id,name,pin));

        System.out.println("ACCOUNT CREATED SUCCESSFULLY.");
        System.out.println("YOUR ACCOUNT ID IS: "+id);
        id++;
    }

    public void deleteAccount(Scanner sc) {
        System.out.println("ENTER ID TO DELETE:");
        int id = sc.nextInt();
        sc.nextLine();

        Account a = findById(id);
        if(a == null){
            System.out.println("ACCOUNT NOT FOUND.");
            return;
        }

        System.out.println("ENTER NAME:");
        String name = sc.nextLine();
        System.out.println("ENTER PIN:");
        int pin = sc.nextInt();
        sc.nextLine();


        if(a.getUsrname().equals(name) && a.getPIN() == pin){
            l.remove(a);
            System.out.println("ACCOUNT DELETED SUCCESSFULLY.");
        }else{
            System.out.println("NAME OR PIN INVALID.");
        }
    }

    public void withdraw(Scanner sc) {
        System.out.println("ENTER ACCOUNT ID:");
        int id = sc.nextInt();

        Account a = findById(id);
        if(a == null) {
            System.out.println("ACCOUNT NOT FOUND.");
            return;
        }

        System.out.println("ENTER PIN");
        int pin = sc.nextInt();

        if(a.checkPIN(pin)){
            System.out.println("ENTER AMOUNT TO WITHDRAW:");
            double amt = sc.nextDouble();
            if(amt <= a.getBalance() && amt>0) {
                a.withdraw(amt);
                System.out.println("AMOUNT WITHDRAW SUCCESSFUL.");
            }
            else {
                System.out.println("INVALID AMOUNT OR INSUFFICIENT BALANCE.");
            }
        }else{
            System.out.println("INVALID PIN TRY AGAIN.");
        }

    }

    public void deposit(Scanner sc) {
        System.out.println("ENTER ACCOUNT ID:");
        int id = sc.nextInt();

        Account a = findById(id);
        if(a == null) {
            System.out.println("ACCOUNT NOT FOUND.");
            return;
        }

        System.out.println("ENTER PIN");
        int pin = sc.nextInt();

        if(a.checkPIN(pin)){
            System.out.println("ENTER AMOUNT TO DEPOSIT:");
            double amt = sc.nextDouble();
            if(amt >0) a.deposit(amt);
            else{
                System.out.println("INVALID AMOUNT.");
                return;
            }
            System.out.println("AMOUNT DEPOSITED SUCCESSFULLY.");
        }else{
            System.out.println("INVALID PIN TRY AGAIN.");
        }
    }

    public void checkBalance(Scanner sc) {
        System.out.println("ENTER ACCOUNT ID:");
        int id = sc.nextInt();

        Account a = findById(id);
        if(a == null) {
            System.out.println("ACCOUNT NOT FOUND.");
            return;
        }

        System.out.println("ENTER PIN");
        int pin = sc.nextInt();

        if(a.checkPIN(pin)){
            System.out.println("CURRENT BALANCE: "+a.getBalance());
        }else{
            System.out.println("INVALID PIN TRY AGAIN.");
        }
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ATM_Mgmt atm = new ATM_Mgmt();
        while (true){
            System.out.println("=========== WELCOME TO ATM MACHINE ===========");
            System.out.println("1. CREATE ACCOUNT");
            System.out.println("2. DELETE ACCOUNT");
            System.out.println("3. WITHDRAW");
            System.out.println("4. DEPOSIT");
            System.out.println("5. CHECK BALANCE");
            System.out.println("6. EXIT");
            System.out.println("ENTER CHOICE:");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice){
                case 1:
                    atm.createAccount(sc);
                    break;
                case 2:
                    atm.deleteAccount(sc);
                    break;
                case 3:
                    atm.withdraw(sc);
                    break;
                case 4:
                    atm.deposit(sc);
                    break;
                case 5:
                    atm.checkBalance(sc);
                    break;
                case 6:
                    System.out.println("THANK YOU FOR USING OUR SERVICE.........");
                    System.out.println("EXIT SUCCESSFUL.");
                    return;
                default:
                    System.out.println("INVALID CHOICE.");
                    break;
            }
        }
    }
}