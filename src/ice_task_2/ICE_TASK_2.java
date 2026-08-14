package ice_task_2;
class Employee 
{
    String name;
    int employeeId;
    double baseSalary;

    public Employee(String name, int employeeId, double baseSalary) 
    {
        this.name = name;
        this.employeeId = employeeId;
        this.baseSalary = baseSalary;
    }

    public double calculateCommission() 
    {
        return 0;
    }
}

class SalesAgent extends Employee 
{
    int vehiclesSold;
    double commissionRate;

    public SalesAgent(String name, int employeeId, double baseSalary, int vehiclesSold, double commissionRate) 
    {
        super(name, employeeId, baseSalary);
        this.vehiclesSold = vehiclesSold;
        this.commissionRate = commissionRate;
    }

    public double calculateCommission() 
    {
        return vehiclesSold * commissionRate;
    }

    public void generateQuote() 
    {
        System.out.println(name + " is generating a vehicle quote for a customer.");
    }

    public void printReport() 
    {
        double commission = calculateCommission();
        double totalEarnings = baseSalary + commission;

        System.out.println("Agent Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Base Salary: R" + baseSalary);
        System.out.println("Vehicles Sold: " + vehiclesSold);
        System.out.println("Commission Earned: R" + commission);
        System.out.println("Total Earnings: R" + totalEarnings);

        if (commission > 10000) 
        {
            System.out.println("Top Seller!");
        }

        System.out.println("------------------------------------------------");
    }
}

public class ICE_TASK_2 
{
    public static void main(String[] args) 
    {
        SalesAgent agent1 = new SalesAgent("John Smith", 101, 15000, 12, 1200);
        SalesAgent agent2 = new SalesAgent("Sarah Johnson", 102, 15000, 5, 800);
        SalesAgent agent3 = new SalesAgent("Mike Brown", 103, 15000, 20, 900);

        SalesAgent[] agents = {agent1, agent2, agent3};

        System.out.println("CAR DEALERSHIP SALES REPORT");
        System.out.println("================================================");

        for (int i = 0; i < agents.length; i++) 
        {
            agents[i].generateQuote();
            agents[i].printReport();
        }
    }
}