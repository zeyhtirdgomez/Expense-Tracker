package main;

public class IncomeExpenseManager{
    private final IncomeList iList = new IncomeList();
    private final ExpenseList eList = new ExpenseList();
    private double balance;
    
    public IncomeExpenseManager(){
        this.balance = 0;
        iList.loadIncomeList();
        eList.loadExpenseList();
    }
    
    public void save(){
        iList.saveIncomeList();
        eList.saveExpenseList();
    }
    
    public void addIncome(String name, String category, double amount){
        iList.addIncome(name, category, amount);
    }
    
    public void addExpense(String name, String category, double amount){
        eList.addExpense(name, category, amount);
    }
    
    public void calculateBalance(){
        balance = iList.getTotalIncome() - eList.getTotalExpense();
    }
    
    public double getBalance(){
        calculateBalance();
        return balance;
    }

    public IncomeList getIncomeList(){
        return iList;
    }
    
    public ExpenseList getExpenseList(){
        return eList;
    }
}