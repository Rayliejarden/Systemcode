package main;

import config.config;
import java.util.Scanner;

public class main {

    public void deleteUser() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the User ID to Delete: ");
        int id = sc.nextInt();

        String qry = "DELETE FROM tbl_user WHERE u_id = ?";

        config conf = new config();
        conf.deleteRecord(qry, id);
    }

    public void updateUser() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the user ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter your username: ");
        String uname = sc.nextLine();

        System.out.print("Enter new Password: ");
        String upass = sc.nextLine();
        System.out.print("Enter new Role: ");
        String urole = sc.nextLine();

        String qry = "UPDATE tbl_user SET u_name = ?, u_pass = ?, u_role = ? WHERE u_id = ?";

        config conf = new config();
        conf.updateRecord(qry, uname, upass, urole, id);
    }

    public void viewUser() {
        String qry = "SELECT * FROM tbl_user";
        String[] hdrs = {"ID", "Username", "Password", "Role"};
        String[] clms = {"u_id", "u_name", "u_pass", "u_role"};

        config conf = new config();
        conf.viewRecords(qry, hdrs, clms);
    }

    public static void ViewPatients() {
        String Query = "SELECT * FROM tbl_patients";

        String[] headers = {"ID", "First Name", "Last Name", "Gender", "Birthday", "Phone Number", "Email"};
        String[] columns = {"p_id", "p_name", "p_lastname", "p_gender", "p_birthday", "p_num", "p_email"};

        config conf = new config();
        conf.viewRecords(Query, headers, columns);
    }

    public static void viewUsers() {
        String Query = "SELECT * FROM tbl_user";

        String[] headers = {"User_ID", "Name", "Password", "Role"};
        String[] columns = {"u_id", "u_name", "u_pass", "u_role"}; 

        config conf = new config();
        conf.viewRecords(Query, headers, columns);
    }

    public static void ViewServices() {
        String Query = "SELECT * FROM tbl_service";

        String[] headers = {"Service ID", "Service Name", "Description"};
        String[] columns = {"s_id", "s_name", "s_desc"}; 

        config conf = new config();
        conf.viewRecords(Query, headers, columns); 
    }

    public static void addService() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Service Name: ");
        String s_name = sc.nextLine();

        System.out.print("Enter Service Description: ");
        String s_desc = sc.nextLine();

        String sql = "INSERT INTO tbl_service (s_name, s_desc) VALUES (?,?)";
        config conf = new config();
        conf.addRecord(sql, s_name, s_desc);

        System.out.println("SERVICE ADDED SUCCESSFULLY!");
    }

    public static void main(String[] args) {
    config con = new config();
    con.connectDB();
    int choice;
    char cont;
    Scanner sc = new Scanner(System.in);

    do {
        System.out.println("=======MEDICAL HISTORY SYSTEM==========");
        System.out.println("1. Login:");
        System.out.println("2. Register:");
        System.out.println("3. Exit:");
        System.out.print("Enter choice: ");
        choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.print("Enter Username: ");
                String uname = sc.next();
                System.out.print("Enter password: ");
                String pass = sc.next();

                String qry = "SELECT * FROM tbl_user WHERE u_name = ? AND u_pass = ?";
                java.util.List<java.util.Map<String, Object>> result = con.fetchRecords(qry, uname, pass);

                if (result.isEmpty()) {
                    System.out.println("Invalid credentials!");
                } else {
                    java.util.Map<String, Object> user = result.get(0);
                    String role = user.get("u_role").toString();
                    System.out.println("Login Successful as " + role);

    if (role.equalsIgnoreCase("Admin")) {
    main test = new main();
    boolean adminLogout = false;
    while (!adminLogout) {
        System.out.println("=======ADMIN DASHBOARD========");
        System.out.println("1. View Patients:");
        System.out.println("2. Add Patients:");
        System.out.println("3. View Users:");
        System.out.println("4. View Service:");
        System.out.println("5. Add Service:");
        System.out.println("6. Update User:");
        System.out.println("7. Delete User:");
        System.out.println("8. Logout");
        System.out.print("Enter Choice: ");
        int adminChoice = sc.nextInt();

        switch (adminChoice) {
            case 1:
                ViewPatients();
                break;
            case 2:
                System.out.print("Enter Patient First Name: ");
                String p_name = sc.next();
                System.out.print("Enter Patient Last Name: ");
                String p_last = sc.next();
                System.out.print("Enter Gender: ");
                String p_gen = sc.next();
                System.out.print("Enter Birthday (YYYY-MM-DD): ");
                String p_bday = sc.next();
                System.out.print("Enter Contact Number: ");
                String p_num = sc.next();
                System.out.print("Enter Email: ");
                String p_email = sc.next();

                String sqlAdd = "INSERT INTO tbl_patients (p_name, p_lastname, p_gender, p_birthday, p_num, p_email) VALUES (?, ?, ?, ?, ?, ?)";
                con.addRecord(sqlAdd, p_name, p_last, p_gen, p_bday, p_num, p_email);
                System.out.println("Patient Added Successfully");
                break;
            case 3:
                viewUsers();
                break;
            case 4:
                ViewServices();
                break;
            case 5:
                addService();
                break;
            case 6:
                test.updateUser();
                break;
            case 7:
                test.viewUser();
                test.deleteUser();
                break;
            case 8:
                System.out.println("Logging out...");
                adminLogout = true;
                break;
            default:
                System.out.println("Invalid option");
                break;
        }
    }


                    } else if (role.equalsIgnoreCase("Doctor")) {
                        boolean doctorLogout = false;
                        while (!doctorLogout) {
                            System.out.println("=========Doctor Dashboard========");
                            System.out.println("1. View Patients:");
                            System.out.println("2. View Medical Services:");
                            System.out.println("3. Logout");
                            System.out.print("Enter choice: ");
                            int docChoice = sc.nextInt();
                            switch (docChoice) {
                                case 1:
                                    ViewPatients();
                                    break;
                                case 2:
                                    ViewServices();
                                    break;
                                case 3:
                                    System.out.println("Logging out...");
                                    doctorLogout = true;
                                    break;
                                default:
                                    System.out.println("Invalid option");
                            }
                        } // end of doctor dashboard loop
                    }
                }
                break;

            case 2:
                System.out.print("Enter new username: ");
                String newName = sc.next();
                System.out.print("Enter password: ");
                String newPass = sc.next();
                System.out.print("Enter role (Admin/Doctor): ");
                String newRole = sc.next();

                String check = "SELECT * FROM tbl_user WHERE u_name = ?";
                java.util.List<java.util.Map<String, Object>> exists = con.fetchRecords(check, newName);

                if (!exists.isEmpty()) {
                    System.out.println("Username already exists!");
                } else {
                    String addUser = "INSERT INTO tbl_user(u_name, u_pass, u_role) VALUES (?, ?, ?)";
                    con.addRecord(addUser, newName, newPass, newRole);
                    System.out.println("User registered successfully!");
                }
                break;

            case 3:
                System.out.println("Exiting program...");
                System.exit(0);
                break;

            default:
                System.out.println("Invalid choice");
                break;
        }

        System.out.print("Do you want to continue? (Y/N): ");
        cont = sc.next().charAt(0);

    } while (cont == 'Y' || cont == 'y');

    System.out.println("Thank you! Program ended.");
  }
}