//interface the observer that needs to be notified expenses updates 
//when a expense is added people that ows in the group should be notified 
public interface ExpenseObserver {

    void onExpenseAdded(Expense expense) ;
    void onExpenseUpdated(Expense expense);

}

