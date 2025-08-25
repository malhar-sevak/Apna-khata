import java.util.*;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class User_management {
    int user_id;
    String user_name;
    String contact_no;

    // Contructer of user class
    public User_management(int user_id, String user_name, String contact_no) {
        this.user_id = user_id;
        this.user_name = user_name;
        this.contact_no = contact_no;
    }

    // Method to create user
    public void createUser() throws Exception {
        Connection conn = Apnakhata.getConnection();
        String sql = "insert into user values (?,?,?)";
        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setInt(1, user_id);
        pst.setString(2, user_name);
        pst.setString(3, contact_no);
        int r = pst.executeUpdate();
        if (r > 0) {
            System.out.println("----------user created successfully----------");
            System.out.println("USer-ID: " + user_id);
            System.out.println("User-Name: " + user_name);
            System.out.println("User-contact no. : " + contact_no);
            System.out.println("---------------------------------------------");
        } else {
            System.out.println("----------User creation unsuccessfull----------");
            System.out.println("-----------------------------------------------");
        }
    }

    // Method to update User Info
    public void updateUSer() throws Exception {
        Connection conn = Apnakhata.getConnection();
        String sql1 = "update user set user_name=?,user_pn=? where user_id=?";
        PreparedStatement pst1 = conn.prepareStatement(sql1);
        pst1.setString(1, user_name);
        pst1.setString(2, contact_no);
        pst1.setInt(3, user_id);
        int r1 = pst1.executeUpdate();
        if (r1 > 0) {
            System.out.println("----------User updated successfully----------");
            System.out.println("USer-ID: " + user_id);
            System.out.println("New user-Name: " + user_name);
            System.out.println("New contact no: " + contact_no);
            System.out.println("----------------------------------------------");
        } else {
            System.out.println("User updation failed");
        }
    }

    // Method to delete user
    public static void deleteUSer(int user_id) throws Exception {
        Connection conn = Apnakhata.getConnection();
        String sql2 = "delete from User where user_id=?";
        PreparedStatement pst3 = conn.prepareStatement(sql2);
        pst3.setInt(1, user_id);
        int r3 = pst3.executeUpdate();
        if (r3 > 0) {
            System.out.println("User removed successfully");
        } else {
            System.out.println("Error in removing user");
        }
    }

    // Method to view User Records
    public static void ViewUserrecords(int id) throws Exception {
        Connection conn = Apnakhata.getConnection();

        String Query = "select * from User where user_id=?";
        PreparedStatement pst4 = conn.prepareStatement(Query);
        pst4.setInt(1, id);
        ResultSet rs1 = pst4.executeQuery();

        while (rs1.next()) {
            System.out.println("------------------------------------------------");
            System.out.println("User-ID: " + rs1.getInt(1));
            System.out.println("User-Name: " + rs1.getString(2));
            System.out.println("User Contact no: " + rs1.getString(3));
            System.out.println("------------------------------------------------");
        }

    }
}

// Class to operate all Expense related stuffs
class Financialrecords {
    String exp_id;
    int user_ID;
    double amount;
    String category;
    String pay_method;
    String date;

    public Financialrecords(String exp_id, int user_ID, double amount, String category, String pay_method,
            String date) {
        this.exp_id = exp_id;
        this.user_ID = user_ID;
        this.amount = amount;
        this.category = category;
        this.pay_method = pay_method;
        this.date = date;
    }

    // Method to enter Expense Records
    public void expenses() throws Exception {
        Connection conn = Apnakhata.getConnection();

        // Check if the user exists
        String checkUserSql = "SELECT COUNT(*) FROM user WHERE user_id = ?";
        PreparedStatement checkUserPst = conn.prepareStatement(checkUserSql);
        checkUserPst.setInt(1, user_ID);
        ResultSet rs = checkUserPst.executeQuery();
        rs.next();
        int userCount = rs.getInt(1);

        if (userCount > 0) {
            // User exists, proceed with inserting the expense record
            String sql2 = "INSERT INTO expense_manager (exp_id, u_id, amount, exp_category, payment_type, exp_date) VALUES (? ,?, ?, ?, ?, ?)";
            PreparedStatement pst2 = conn.prepareStatement(sql2);
            pst2.setString(1, exp_id);
            pst2.setInt(2, user_ID); // user_id from user table as foreign key
            pst2.setDouble(3, amount);
            pst2.setString(4, category);
            pst2.setString(5, pay_method);
            pst2.setString(6, date);

            int r2 = pst2.executeUpdate();
            if (r2 > 0) {
                System.out.println("-----Expense record inserted successfully-----");
                System.out.println("----------------------------------------------");
            } else {
                System.out.println("-----Insertion unsuccessful-----");
                System.out.println("--------------------------------");
            }

        } else {
            // User ID not found, handle accordingly
            System.out.println("-----User ID not found. Expense record  not inserted.-----");
            System.out.println("-----Create user-ID first from Create user menu-----");
            System.out.println("----------------------------------------------------------------------");
        }

    }

    // Method to generate a unique expense ID
    public static String generateExpenseID() {
        return UUID.randomUUID().toString();
    }

    // Method to view Expense Records
    public static void viewExpenseRecords(int user_ID) throws Exception {
        Connection conn = Apnakhata.getConnection();

        String sql = "SELECT * FROM expense_manager WHERE u_id = ?";
        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setInt(1, user_ID);
        ResultSet rs = pst.executeQuery();

        boolean hasRecords = false;

        while (rs.next()) {
            hasRecords = true;
            String exp_id = rs.getString("exp_id");
            double amount = rs.getDouble("amount");
            String category = rs.getString("exp_category");
            String pay_method = rs.getString("payment_type");
            String date = rs.getString("exp_date");

            System.out.println("----------------------------------------");
            System.out.println("User-ID: " + user_ID);
            System.out.println("Expense ID: " + exp_id);
            System.out.println("Amount: " + amount);
            System.out.println("Category: " + category);
            System.out.println("Payment Method: " + pay_method);
            System.out.println("Date: " + date);
            System.out.println("----------------------------------------");
        }

        if (!hasRecords) {
            System.out.println("No expense records found for User ID: " + user_ID);
        }
    }
}

// Main Class ApnaKhata to operate whole Expense manager
class Apnakhata {

    // Method to establish a database connection
    public static Connection getConnection() throws Exception {
        String drivername = "com.mysql.cj.jdbc.Driver";
        Class.forName(drivername);
        String dburl = "jdbc:mysql://localhost:3306/User_Manage";
        String dbuser = "root";
        String dbpass = "";
        return DriverManager.getConnection(dburl, dbuser, dbpass);
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("-----------------------------------------");
            System.out.println("Welcome to Apna Khata Expanse Manager");
            System.out.println("-----------------------------------------");
            System.out.println("Apna Khata Menu List");
            System.out.println("-----------------------------------------");
            System.out.println("Press 1 to create new User");
            System.out.println("Press 2 to update existing User");
            System.out.println("Press 3 to insert Expense records");
            System.out.println("Press 4 to view Expense Records of user based on their user-ID");
            System.out.println("Press 5 to delete user");
            System.out.println("PRess 6 to view User records");
            System.out.println("Press 6 to Exit Apna Khata");
            System.out.println("Enter your choice");
            int ch = sc.nextInt();
            switch (ch) {
                case 1:
                    try {
                        System.out.println("Enter 5-digit user-ID");
                        int user_id = sc.nextInt();
                        while (String.valueOf(user_id).length() != 5) {
                            System.out.println("Enter user-ID with 5 digits only");
                            System.out.println("Re-enter ID");
                            user_id = sc.nextInt();
                        }
                        sc.nextLine();
                        System.out.println("Enter user Name");
                        String user_name = sc.next();
                        System.out.println("Enter User Contact-no");
                        String contact_no = sc.next();
                        while (contact_no.length() != 10) {
                            System.out.println("Enter Contact Number with 10 digits");
                            System.out.println("Re-enter Contact Number");
                            contact_no = sc.next();
                        }
                        User_management userinsert = new User_management(user_id, user_name, contact_no);
                        userinsert.createUser();
                    } catch (Exception e) {
                        System.out.println(e);
                    }
                    break;
                case 2:
                    try {
                        System.out.println("Enter user-ID of user which you want to update");
                        int user_id = sc.nextInt();
                        while (String.valueOf(user_id).length() != 5) {
                            System.out.println("Re-Enter user-ID with 5 digits");
                            user_id = sc.nextInt();
                        }
                        System.out.println("Enter new User Name");
                        String user_name = sc.next();
                        System.out.println("Enter new Contact Number of user");
                        String contact_no = sc.next();
                        while (contact_no.length() != 10) {
                            System.out.println("Re-Enter 10 digit Contact Number");
                        }
                        User_management userupdate = new User_management(user_id, user_name, contact_no);
                        userupdate.updateUSer();
                    } catch (Exception e) {
                        System.out.println(e);
                    }
                    break;
                case 3:
                    try {
                        String exp_id = Financialrecords.generateExpenseID();
                        System.out.println("Enter Expense Amount");
                        double amount = sc.nextDouble();
                        System.out.println("Enter Expense Category");
                        System.out.println("SHOPPING/BUSINESS/FOOD/SPORTS/OTHER");
                        String category = sc.next();
                        System.out.println("Enter Payment Method of Expense");
                        System.out.println("CASH/CARD/UPI");
                        String pay_mehtod = sc.next();
                        System.out.println("Enter Expense Date in (YYYY-MM-DD) format");
                        String date = sc.next();
                        System.out.println("Enter User-Id of user");
                        int id = sc.nextInt();
                        while (String.valueOf(id).length() != 5) {
                            System.out.println("Enter 5 digit user-ID");
                            id = sc.nextInt();
                        }
                        // Object of Financialrecords class
                        Financialrecords fr = new Financialrecords(exp_id, id, amount, category, pay_mehtod, date);
                        fr.expenses();
                    } catch (Exception e) {
                        System.out.println(e);
                    }
                    break;
                case 4:
                    try {
                        System.out.println("Enter 5 digit user-ID you want to view records for");
                        int ID = sc.nextInt();
                        while (String.valueOf(ID).length() != 5) {
                            System.out.println("Re-enter 5 digit user-ID");
                            ID = sc.nextInt();
                        }
                        // View expense records for the given user-ID
                        Financialrecords.viewExpenseRecords(ID);
                    } catch (Exception e) {
                        System.out.println(e);
                    }
                    break;
                case 5:
                    try {
                        System.out.println("Enter 5 digit user-ID you want to remove");
                        int ID = sc.nextInt();
                        while (String.valueOf(ID).length() != 5) {
                            System.out.println("Re-enter 5 digit user-ID");
                            ID = sc.nextInt();
                        }
                        User_management.deleteUSer(ID);
                    } catch (Exception e) {
                        System.out.println(e);
                    }
                    break;
                case 6:
                    try {
                        System.out.println("Enter the 5-digit User-ID of the user you want");
                        int user_ID = sc.nextInt();
                        while (String.valueOf(user_ID).length() != 5) {
                            System.out.println("Re-enter 5 digit user-ID");
                            user_ID = sc.nextInt();
                        }
                        User_management.ViewUserrecords(user_ID);
                    } catch (Exception e) {
                        System.out.println();
                    }
                    break;
                case 7: {
                    System.out.println("Exiting Apna Khata..Thank you for using");
                    return;
                }
                default:
                    System.out.println("Invalid input");
                    break;
            }
        }

    }
}

// Budget Buddy Mode
/*
 *
 * public class BudgetBuddyManager {
 * private double netAmount;
 * private double monthlyBudget;
 * private double dailyAllowance;
 * private List<Expense> budgetBuddyExpenses;
 * 
 * public BudgetBuddyManager() {
 * budgetBuddyExpenses = new ArrayList<>();
 * }
 * 
 * // Method to set the monthly budget
 * public void setMonthlyBudget(double monthlyBudget) {
 * if (monthlyBudget < 0) {
 * System.out.println("Budget cannot be negative.");
 * } else {
 * this.monthlyBudget = monthlyBudget;
 * calculateDailyAllowance();
 * System.out.println("Monthly budget set to: " + this.monthlyBudget);
 * }
 * }
 * 
 * // Method to set the initial net amount
 * public void setInitialNetAmount(double netAmount) {
 * if (netAmount < 0) {
 * System.out.println("Net amount cannot be negative.");
 * } else {
 * this.netAmount = netAmount;
 * System.out.println("Initial net amount set to: " + this.netAmount);
 * }
 * }
 * 
 * // Calculate the daily allowance
 * private void calculateDailyAllowance() {
 * int daysInMonth = java.time.YearMonth.now().lengthOfMonth();
 * this.dailyAllowance = this.monthlyBudget / daysInMonth;
 * System.out.println("Daily allowance calculated: " + this.dailyAllowance);
 * }
 * 
 * // Method to add an expense in Budget Buddy Mode
 * public void addBudgetBuddyExpense(double amount, String category, String
 * paymentType, LocalDate date) {
 * if (amount < 0) {
 * System.out.println("Expense amount cannot be negative.");
 * return;
 * }
 * 
 * if (amount > dailyAllowance) {
 * System.out.println("Warning: This expense exceeds your daily allowance!");
 * }
 * 
 * netAmount -= amount;
 * 
 * if (netAmount < 0) {
 * System.out.println("Warning: You have exceeded your net amount!");
 * }
 * 
 * Expense expense = new Expense(amount, category, paymentType, date);
 * budgetBuddyExpenses.add(expense);
 * System.out.println("Expense added to Budget Buddy Mode.");
 * }
 * 
 * // Method to show Budget Buddy progress
 * public void showBudgetBuddyProgress() {
 * double spent = monthlyBudget - netAmount;
 * double progress = (spent / monthlyBudget) * 100;
 * System.out.println("You have spent " + spent + " out of " + monthlyBudget +
 * " in Budget Buddy Mode.");
 * System.out.println("Progress: " + progress + "% of your monthly budget.");
 * }
 * 
 * // Method to show Budget Buddy expenses by category
 * public void showBudgetBuddyExpensesByCategory(String category) {
 * for (Expense expense : budgetBuddyExpenses) {
 * if (expense.getCategory().equals(category)) {
 * System.out.println(expense);
 * }
 * }
 * }
 * 
 * // Simple summary of Budget Buddy spending by category
 * public void showBudgetBuddySpendingSummary() {
 * Map<String, Double> categoryTotals = new HashMap<>();
 * 
 * for (Expense expense : budgetBuddyExpenses) {
 * categoryTotals.put(expense.getCategory(),
 * categoryTotals.getOrDefault(expense.getCategory(), 0.0) +
 * expense.getAmount());
 * }
 * 
 * for (String category : categoryTotals.keySet()) {
 * System.out.println("Category: " + category + ", Total Spent: " +
 * categoryTotals.get(category));
 * }
 * }
 * }
 * 
 */
/*
 * public class Main {
 * public static void main(String[] args) {
 * BudgetBuddyManager budgetManager = new BudgetBuddyManager();
 * 
 * // Setup Budget Buddy Mode
 * budgetManager.setMonthlyBudget(1000);
 * budgetManager.setInitialNetAmount(1200);
 * 
 * // Adding expenses in Budget Buddy Mode
 * budgetManager.addBudgetBuddyExpense(50, "Groceries", "Card",
 * LocalDate.now());
 * budgetManager.showBudgetBuddyProgress();
 * 
 * // Viewing Budget Buddy expenses
 * budgetManager.showBudgetBuddyExpensesByCategory("Groceries");
 * budgetManager.showBudgetBuddySpendingSummary();
 * }
 * }
 * 
 */