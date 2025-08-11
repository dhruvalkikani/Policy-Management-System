import com.hdfc.policy.models.Customer;
import com.hdfc.policy.models.PolicyFeatures;
import com.hdfc.policy.services.PolicyService;

public class App {
    public static void main(String[] args) {
        PolicyFeatures.companyInfo();

        PolicyService service = PolicyService.getInstance();

        Customer c1 = new Customer("C001", "Alice", 30);
        Customer c2 = new Customer("C002", "Bob", 45);
        service.addCustomer(c1);
        service.addCustomer(c2);

        service.addPolicyToCustomer("C001", "LIFE", "P001", 5000, 10);
        service.addPolicyToCustomer("C001", "HEALTH", "P002", 3000, 5);
        service.addPolicyToCustomer("C002", "TERM", "P003", 4000, 8);

        service.listCustomersSortedByName();
        service.listAllPoliciesSortedByPremium();

        System.out.println("Total Maturity for Alice: " + service.calculateTotalMaturity("C001"));

        service.iteratePolicies("C001");

        System.out.println("Export Map: " + service.exportCustomerPolicyMap());
    }
}
