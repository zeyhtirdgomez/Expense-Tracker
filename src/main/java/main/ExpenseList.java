package main;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class ExpenseList{
    private final ArrayList <Expense> expenseList = new ArrayList<>();
    private double totalExpense;
    private int nextId;
    private final String filename = "ExpenseList.txt";
    
    public ExpenseList(){
        if (expenseList.isEmpty()){
            nextId = 1;
        } else{
            int lastIndex = expenseList.size()-1;
            nextId = (expenseList.get(lastIndex).getId()) + 1;
        }
        this.totalExpense = 0;
    }
    
    public void addExpense(String name, String category, double amount){
        Expense e = new Expense(nextId, name, "Expense", category, amount);
        expenseList.add(e);
        totalExpense += amount;
        nextId++;
    }
    
    public double getTotalExpense(){
        return totalExpense;
    }
    
    public void saveExpenseList(){
        try{
            try (FileWriter writer = new FileWriter(filename)) {
                for (Expense e: expenseList){
                    writer.write(Integer.toString(e.getId()) + '\n');
                    writer.write(e.getName() + '\n');
                    writer.write(e.getType() + '\n');
                    writer.write(e.getCategory() + '\n');
                    writer.write(Double.toString(e.getAmount()) + '\n');
                    writer.write("---------------\n");
                }
            }
        } catch(IOException e){
        }
    }
    
    public void loadExpenseList(){
        try{
            try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
                String id, name, type, category, amount;
                while ((id = reader.readLine()) != null){
                    name = reader.readLine();
                    type = reader.readLine();
                    category = reader.readLine();
                    amount = reader.readLine();
                    reader.readLine();
                    Expense e = new Expense(Integer.parseInt(id), name, type, category, Double.parseDouble(amount));
                    expenseList.add(e);
                    totalExpense += Double.parseDouble(amount);
                }   int lastIndex = expenseList.size()-1;
                nextId = (expenseList.get(lastIndex).getId()) + 1;
            }

            if (!expenseList.isEmpty()) {
                int lastIndex = expenseList.size() - 1;
                nextId = (expenseList.get(lastIndex).getId()) + 1;
            } else {
                nextId = 1;
            }

        }catch(IOException e){
        }
    }
}