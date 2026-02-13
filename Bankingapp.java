import java.util.*;

interface LoanService{
    void appllyLoan(double amount);
}

abstract class BankAccount{
    private int accountNumber;
    private String holderName;
    protected double balance;
    private String email;

    public BankAccount(int accountNumber, String holderName, double balance, String email){
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
        this.email = email;
    }

    public int getAccountNumber(){
        return accountNumber;
    }

    public void deposit(double amount){
        if (amount>0){
            balance += amount;
              System.out.println("Amount Deposited:"+amount);
        }
    }

    public void withdraw(double amount){
        if (amount <= balance){
            balance -= amount;
            System.out.println("Amount withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance");
        }
    }

    public void showDetails(){
        System.out.println("Account Holder Name: " + holderName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Email: " + email);
        System.out.println("Balance: " + balance);
    }

    public abstract void calculateInterest();
}

class SavingsAccount extends BankAccount{
    private double interestRate = 5.0;

    public SavingsAccount(int accNo, String name, double balance, String email){
        super(accNo, name, balance, email);
    }

    @Override
    public void calculateInterest(){
        double interest = balance * interestRate / 100.0;
        System.out.println("Interest: " + interest);
    }
}

class CurrentAccount extends BankAccount{
    private double overdraftLimit = 10000.0;

    public CurrentAccount(int accNo, String name, double balance, String email){
        super(accNo, name, balance, email);
    }

    @Override
    public void withdraw(double amount){
        if (amount <= balance + overdraftLimit){
            balance -= amount;
            System.out.println("Amount Withdrawn: " + amount);
        } else {
            System.out.println("Overdraft limit exceeded.");
        }
    }

    @Override
    public void calculateInterest(){
        System.out.println("No interest for Current Account");
    }
}

public class Bankingapp{
    static ArrayList<BankAccount> accounts = new ArrayList<BankAccount>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args){
        while(true){
            System.out.println("=== BANK MENU ===");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Show Details");
            System.out.println("5. Apply Interest");
            System.out.println("6. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice){
                case 1:
                    createAccount();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    withdraw();
                    break;
                case 4:
                    showDetails();
                    break;
                case 5:
                    applyInterest();
                    break;
                case 6:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    static void createAccount(){
        System.out.println("1. Savings Account");
        System.out.println("2. Current Account");
        int type = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Account Number:");
        int accNo = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Name:");
        String name = sc.nextLine();

        System.out.println("Email:");
        String email = sc.nextLine();
        if(!email.matches("^[a-zA-Z0-9+_.-]+@[a-zA-Z0-9.-]+$")){
            System.out.println("Invalid Email Format");
            return;
        }

        System.out.println("Enter Balance:");
        double balance = sc.nextDouble();
        sc.nextLine();

        if(type == 1){
            accounts.add(new SavingsAccount(accNo, name, balance, email));
        } else {
            accounts.add(new CurrentAccount(accNo, name, balance, email));
        }
        System.out.println("Account Created Successfully");
    }

    static BankAccount findAccount(int accNo){
        for(BankAccount account : accounts){
            if(account.getAccountNumber() == accNo){
                return account;
            }
        }
        return null;
    }

    static void deposit(){
        System.out.println("Enter Account Number:");
        int accNo = sc.nextInt();
        sc.nextLine();
        BankAccount account = findAccount(accNo);
        if(account == null){
            System.out.println("Account not Found");
            return;
        }
        System.out.println("Enter Amount:");
        double amount = sc.nextDouble();
        sc.nextLine();
        account.deposit(amount);
        System.out.println("Amount Deposited Successfully");
    }

    static void withdraw(){
        System.out.println("Enter Account Number:");
        int accNo = sc.nextInt();
        sc.nextLine();
        BankAccount account = findAccount(accNo);
        if(account != null){
            System.out.println("Enter Amount:");
            double amount = sc.nextDouble();
            sc.nextLine();
            account.withdraw(amount);
            System.out.println("Amount Withdrawn Successfully");
        } else {
            System.out.println("Account Not Found");
        }
    }

    static void showDetails(){
        System.out.println("Enter Account Number:");
        int accNo = sc.nextInt();
        sc.nextLine();
        BankAccount account = findAccount(accNo);
        if(account != null){
            account.showDetails();
        } else {
            System.out.println("Account not Found");
        }
    }

    static void applyInterest(){
        System.out.println("Enter Account Number:");
        int accNo = sc.nextInt();
        sc.nextLine();
        BankAccount account = findAccount(accNo);
        if(account != null){
            account.calculateInterest();
        } else {
            System.out.println("Account Not Found");
        }
    }
}




