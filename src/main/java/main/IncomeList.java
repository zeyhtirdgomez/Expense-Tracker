package main;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class IncomeList{
    /*
        This class manages a list of Income objects, allowing for adding, saving, and loading income data.
    */

    private final ArrayList <Income> incomeList = new ArrayList<>();
    private double totalIncome;
    private int nextId;
    private final String filename = "IncomeList.txt";
    
    public IncomeList(){
        if (incomeList.isEmpty()){
            nextId = 1;
        } else{
            int lastIndex = incomeList.size()-1;
            nextId = (incomeList.get(lastIndex).getId()) + 1;
        }
        this.totalIncome = 0;
    }
    
    public void addIncome(String name, String category, double amount){
        Income i = new Income(nextId, name, "Income", category, amount);
        incomeList.add(i);
        totalIncome += amount;
        nextId++;
    }
    
    public double getTotalIncome(){
        return totalIncome;
    }

    
    public void saveIncomeList(){
        try{
            try (FileWriter writer = new FileWriter(filename)) {
                for (Income i: incomeList){
                    writer.write(Integer.toString(i.getId()) + '\n');
                    writer.write(i.getName() + '\n');
                    writer.write(i.getType() + '\n');
                    writer.write(i.getCategory() + '\n');
                    writer.write(Double.toString(i.getAmount()) + '\n');
                    writer.write("---------------\n");
                }
            }
        } catch(IOException e){
        }
    }
    
    public void loadIncomeList(){
    try {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String id, name, type, category, amount;
            while ((id = reader.readLine()) != null){
                name = reader.readLine();
                type = reader.readLine();
                category = reader.readLine();
                amount = reader.readLine();
                reader.readLine(); // Reads the dashed line
                
                Income i = new Income(Integer.parseInt(id), name, type, category, Double.parseDouble(amount));
                incomeList.add(i);
                totalIncome += Double.parseDouble(amount);
            }  
        }

        if (!incomeList.isEmpty()) {
            int lastIndex = incomeList.size() - 1;
            nextId = (incomeList.get(lastIndex).getId()) + 1;
        } else {
            nextId = 1;
        }
        
    } catch(IOException e){
    }
}
}