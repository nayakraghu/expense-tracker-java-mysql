package model;
public class Expense {
    private int id; private String title,category,type,expenseDate; private double amount;
    public Expense(){}
    public Expense(String title,String category,String type,double amount,String expenseDate){this.title=title;this.category=category;this.type=type;this.amount=amount;this.expenseDate=expenseDate;}
    public int getId(){return id;} public void setId(int i){this.id=i;}
    public String getTitle(){return title;} public void setTitle(String t){this.title=t;}
    public String getCategory(){return category;} public void setCategory(String c){this.category=c;}
    public String getType(){return type;} public void setType(String t){this.type=t;}
    public double getAmount(){return amount;} public void setAmount(double a){this.amount=a;}
    public String getExpenseDate(){return expenseDate;} public void setExpenseDate(String d){this.expenseDate=d;}
}
