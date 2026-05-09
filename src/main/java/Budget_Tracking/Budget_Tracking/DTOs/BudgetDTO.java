package Budget_Tracking.Budget_Tracking.DTOs;

public class BudgetDTO {
    private double totalBudget;

    public BudgetDTO() {
    }

    public BudgetDTO(double totalBudget) {
        this.totalBudget = totalBudget;
    }

    public double getTotalBudget() {
        return totalBudget;
    }

    public void setTotalBudget(double totalBudget) {
        this.totalBudget = totalBudget;
    }
}
