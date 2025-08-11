import com.hdfc.policy.exceptions.CustomerNotFoundException;
import com.hdfc.policy.factory.PolicyFactory;
import com.hdfc.policy.models.Customer;
import com.hdfc.policy.models.Policy;
import com.hdfc.policy.service.PolicyService;

import java.sql.SQLOutput;

public class Main {
    public static void main(String[] args) {

        PolicyService service = PolicyService.getInstance();

        try {

            Customer c1 = new Customer("A1B", "Dipesh", 22);
            Customer c2 = new Customer("B2C", "Boopesh", 33);
            Customer c3 = new Customer("C3D", "Roopesh", 44);

            service.addCustomer(c1);
            service.addCustomer(c2);
            service.addCustomer(c3);


            Policy p1 = PolicyFactory.createPolicy("life", "P1", 1000, 10);
            Policy p2 = PolicyFactory.createPolicy("health", "P2", 800, 8);
            Policy p3 = PolicyFactory.createPolicy("term", "P3", 600, 5);
            Policy p4 = PolicyFactory.createPolicy("life", "P4", 1500, 12);

            service.addPolicyToCustomer("A1B", p1);
            service.addPolicyToCustomer("A1B", p2);
            service.addPolicyToCustomer("B2C", p3);
            service.addPolicyToCustomer("C3D", p4);


            System.out.println("Customers: ");
            service.listAllCustomersSorted();


            System.out.println("Policies: ");
            service.listAllPoliciesSortedByPremium();


            System.out.println("Maturity for 1st customer");
            double totalMaturity = service.calculateTotalMaturity("A1B");
            System.out.println("Total Maturity Amount: " + totalMaturity);



            System.out.println("Iterating through policies: ");
            service.iteratePolicies();

            System.out.println("Removing a policy: ");
            service.removePolicyFromCustomer("A1B", "P1");

            System.out.println("Removing a customer");
            service.removeCustomer("B2C");

            System.out.println("Final customer list: ");
            service.listAllCustomersSorted();

        } catch ( CustomerNotFoundException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}
