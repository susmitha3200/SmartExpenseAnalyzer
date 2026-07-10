import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		ExpenseManager manager=new ExpenseManager();
		System.out.println("Enter number of expenses: ");
		int n=sc.nextInt();
		sc.nextLine();
		for(int i=1;i<=n;i++) {
			System.out.println("\n Expense "+i);
			
			System.out.println("Date: ");
			String date=sc.nextLine();
			
			System.out.println("Category : ");
			String category=sc.nextLine();
			
			System.out.println("Amount: ");
			double amount=sc.nextDouble();
			sc.nextLine();
			
			System.out.println("Description: ");
			String description=sc.nextLine();
			
			Expense expense=new Expense(date,category,amount,description);
			manager.addExpense(expense);
		}
		FileManager filemanager=new FileManager();
		filemanager.saveExpenses(manager);
		
		ReportGenerator report =new ReportGenerator();
		report.generateReport(manager);
		
		System.out.print("\nEnter Monthly Budget: ");
		double budget=sc.nextDouble();
		
		BudgetManager budgetManager=new BudgetManager(budget);
		budgetManager.checkBudget(manager.getTotalExpense());
//		System.out.println("\nTotal Expense : "+manager.getTotalExpense());
		sc.close();

	}

}
