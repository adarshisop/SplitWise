public interface ExpenseSubject {

    //add observer 
    void addObserver(ExpenseObserver expenseObserver);
    //remove observer 
    void removeObserver(ExpenseObserver expenseObserver);
    //notify for new expenses 
    void notifyExpenseAdded(Expense expense);
    //notify for updated expenses  
    void notifyExpenseUpdated(Expense expense);
    
    
}
