
public class ReportGenerator {

	    public void generateReport(ExpenseManager manager) {

	        System.out.println("\n------ Expense Report ------");

	        for (Expense e : manager.getExpenses()) {
	            System.out.println(e);
	        }

	        System.out.println("----------------------------");
	        System.out.println("Total Expense : " + manager.getTotalExpense());
	    }
	}

