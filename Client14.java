package hiberNate_Task1;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Order;

public class Client14 {
	public static void main(String[] args) {
        Configuration cfg = new Configuration();
        Session session = cfg.configure()
                .addAnnotatedClass(Employee.class)
                .buildSessionFactory()
                .openSession();

        // Get the name of the lowest paid employee
        Criteria c = session.createCriteria(Employee.class);
        c.addOrder(Order.asc("salary")); // sort by salary descending
        c.setFirstResult(1); // take only top result

        List<Employee> list = c.list();

        if (!list.isEmpty()) {
            Employee topEmployee = list.get(0);
            System.out.println("Lowest Paid Employee Name: " + topEmployee.getName());
            System.out.println("Lowest Paid Employee exprience: " + topEmployee.getExperience());
        } else {
            System.out.println("No employee found.");
        }

        session.close();
    }

}
