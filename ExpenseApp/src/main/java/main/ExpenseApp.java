package main; import java.util.Scanner; import dao.*; import model.Expense;
public class ExpenseApp {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);ExpenseDAO dao=new ExpenseDAO();UserDAO u=new UserDAO();
        System.out.println("===== Admin Login =====");System.out.print("Username: ");String user=sc.nextLine();System.out.print("Password: ");String pass=sc.nextLine();
        if(!u.login(user,pass)){System.out.println("Invalid credentials");return;}System.out.println("Login Successful");
        while(true){
            System.out.println("\n===== Expense Tracker =====");
            System.out.println("1.Add Entry\n2.View All\n3.Search by Category\n4.Delete Entry\n5.Total Income\n6.Total Expense\n7.Net Balance\n8.Sort by Amount\n9.Monthly Report\n10.Exit");
            System.out.print("Choice: ");int ch=sc.nextInt();sc.nextLine();
            switch(ch){
                case 1:System.out.print("Title: ");String t=sc.nextLine();System.out.print("Category: ");String cat=sc.nextLine();System.out.print("Type (Income/Expense): ");String typ=sc.nextLine();System.out.print("Amount: ");double a=sc.nextDouble();sc.nextLine();System.out.print("Date: ");String d=sc.nextLine();System.out.println(dao.add(new Expense(t,cat,typ,a,d))?"Entry Added":"Failed");break;
                case 2:dao.viewAll();break;case 3:System.out.print("Category: ");dao.searchByCategory(sc.nextLine());break;
                case 4:System.out.print("ID: ");System.out.println(dao.delete(sc.nextInt())?"Deleted":"Failed");break;
                case 5:dao.totalIncome();break;case 6:dao.totalExpense();break;case 7:dao.balance();break;case 8:dao.sortByAmount();break;case 9:dao.monthlyReport();break;
                case 10:System.out.println("Thank you!");return;default:System.out.println("Invalid");
            }
        }
    }
}
