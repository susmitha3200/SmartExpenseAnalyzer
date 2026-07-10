
public class BudgetManager {

	    private double budget;

	    public BudgetManager(double budget) {
	        this.budget = budget;
	    }

	    public void checkBudget(double totalExpense) {

	        System.out.println("\nBudget : " + budget);
	        System.out.println("Spent  : " + totalExpense);

	        if (totalExpense > budget) {
	            System.out.println("Budget Exceeded!");
	        } else {
	            System.out.println("Budget Remaining : " + (budget - totalExpense));
	        }
	    }
	}

