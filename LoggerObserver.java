public class LoggerObserver implements ExpenseObserver {
    @Override
    public void onExpenseAdded(Expense expense) {
        System.out.println("[LOG] Added: " + expense);
    }

    @Override
    public void onExpenseUpdated(Expense expense) {
        System.out.println("[LOG] Updated: " + expense);
    }
}