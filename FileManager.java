import java.io.*;
public class FileManager {

	    private static final String FILE_NAME = "expenses.txt";

	    public void saveExpenses(ExpenseManager manager) {

	        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {

	            for (Expense e : manager.getExpenses()) {
	                bw.write(e.toString());
	                bw.newLine();
	            }

	            System.out.println("Expenses saved successfully.");

	        } catch (IOException e) {
	            System.out.println("Error while saving file.");
	        }
	    }
	}


