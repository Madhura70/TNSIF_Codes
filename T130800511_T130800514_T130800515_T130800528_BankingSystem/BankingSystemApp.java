import java.util.Scanner;

public class BankingSystemApp {
    private static BankingService bankingService = new BankingServiceImpl();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            displayMenu();
            System.out.print("Enter your choice :\n");
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    addCustomer();
                    break;
                case 2:
                    addAccount();
                    break;
                case 3:
                    addBeneficiary();
                    break;
                case 4:
                    addTransaction();
                    break;
                case 5:
                    findCustomerById();
                    break;
                case 6:
                    listAccountsByCustomer();
                    break;
                case 7:
                    listTransactionsByAccount();
                    break;
                case 8:
                    listBeneficiariesByCustomer();
                    break;
                case 9:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 9);
        
        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("Banking System");
        System.out.println("1. Add Customers");
        System.out.println("2. Add Accounts");
        System.out.println("3. Add Beneficiary");
        System.out.println("4. Add Transaction");
        System.out.println("5. Find Customer by Id");
        System.out.println("6. List all Accounts of specific Customer");
        System.out.println("7. List all transactions of specific Account");
        System.out.println("8. List all beneficiaries of specific customer");
        System.out.println("9. Exit");
    }

    private static void addCustomer() {
        System.out.println("Enter Customer Details");
        System.out.print("Customer Id : ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Name : ");
        String name = scanner.nextLine();
        System.out.print("Address : ");
        String address = scanner.nextLine();
        System.out.print("Contact No. : ");
        String contact = scanner.nextLine();

        Customer customer = new Customer(id, name, address, contact);
        bankingService.addCustomer(customer);
    }

    private static void addAccount() {
        System.out.println("Enter Account Details");
        System.out.print("Account Id : ");
        int accountId = scanner.nextInt();
        System.out.print("Customer Id : ");
        int customerId = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Account Type Saving/ Current : ");
        String type = scanner.nextLine();
        System.out.print("Balance : ");
        double balance = scanner.nextDouble();

        Account account = new Account(accountId, customerId, type, balance);
        bankingService.addAccount(account);
    }

    private static void addBeneficiary() {
        System.out.println("Enter Beneficiary Details");
        System.out.print("Customer Id : ");
        int customerId = scanner.nextInt();
        System.out.print("Benefiary Id : ");
        int beneficiaryId = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Beneficiary Name : ");
        String name = scanner.nextLine();
        System.out.print("Beneficiary Account No. : ");
        String accountNumber = scanner.nextLine();
        System.out.print("Beneficiary Bank details : ");
        String bankDetails = scanner.nextLine();

        Beneficiary beneficiary = new Beneficiary(beneficiaryId, customerId, name, 
                                                  accountNumber, bankDetails);
        bankingService.addBeneficiary(beneficiary);
    }

    private static void addTransaction() {
        System.out.println("Enter Transaction Details");
        System.out.print("Account Id : ");
        int accountId = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Tyep (Deposit/Withdrawal : ");
        String type = scanner.nextLine();
        System.out.print("Account Amount : ");
        double amount = scanner.nextDouble();

        Transaction transaction = new Transaction(accountId, type, amount);
        bankingService.addTransaction(transaction);
    }

    private static void findCustomerById() {
        for (Customer c : bankingService.getAllCustomers()) {
            System.out.println("Cutomer ID: " + c.getCustomerID() + ", Name: " + c.getName());
        }
        System.out.print("Customer Id : ");
        int id = scanner.nextInt();

        Customer customer = bankingService.findCustomerById(id);
        if (customer != null) {
            System.out.println("Customer: " + customer.getName());
        } else {
            System.out.println("Customer not found.");
        }
    }

    private static void listAccountsByCustomer() {
        for (Account acc : bankingService.getAllAccounts()) {
            System.out.println("Account ID: " + acc.getAccountID() + 
                             ", Customer ID : " + acc.getCustomerID() + 
                             ", Balance: " + acc.getBalance());
        }
        System.out.print("Customer Id : ");
        int customerId = scanner.nextInt();

        System.out.println("Accounts for Customer ID :" + customerId);
        for (Account account : bankingService.getAccountsByCustomerId(customerId)) {
            System.out.println("Account ID: " + account.getAccountID() + 
                             ", Balance: " + account.getBalance());
        }
    }

    private static void listTransactionsByAccount() {
        System.out.print("Account Id : ");
        int accountId = scanner.nextInt();

        System.out.println("Transactions for Account ID :" + accountId);
        for (Transaction transaction : bankingService.getTransactionsByAccountId(accountId)) {
            System.out.println(transaction);
        }
    }

    private static void listBeneficiariesByCustomer() {
        for (Beneficiary b : bankingService.getAllBeneficiaries()) {
            System.out.println("Beneficiary ID: " + b.getBeneficiaryID() + 
                             ", Name: " + b.getName());
        }
        System.out.println("-------------------------------------");
        System.out.print("Customer Id : ");
        int customerId = scanner.nextInt();

        System.out.println("Beneficiaries for Customer ID :" + customerId);
        for (Beneficiary beneficiary : bankingService.getBeneficiariesByCustomerId(customerId)) {
            System.out.println("Beneficiary ID: " + beneficiary.getBeneficiaryID() + 
                             ", Name: " + beneficiary.getName());
        }
    }
}