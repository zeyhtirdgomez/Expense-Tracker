package main;

public class Expense{
    private int id;
    private String name;
    private String category;
    private String type;
    private double amount;
    
    public Expense(int id){
        this.id = id;
        this.name = "";
        this.type = "Expense";
        this.category = "";
        this.amount = 0;
    }
    
    public Expense(int id, String name, String type, String category, double amount){
        this.id = id;
        this.name = name;
        this.type = type;
        this.category = category;
        this.amount = amount;
    }

    public int getId(){
        return id;
    }
    
    public String getName(){
        return name;
    }
    
    public String getType(){
        return type;
    }
    
    public String getCategory(){
        return category;
    }
    
    public double getAmount(){
        return amount;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
    
}