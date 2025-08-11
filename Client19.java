package hiberNate_Task1;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Order;

public class Client19 {
	public static void main(String[] args) {
        Configuration cfg = new Configuration();
        Session session = cfg.configure()
                .addAnnotatedClass(Employee.class)
                .buildSessionFactory()
                .openSession();

        //As a user, I want to get the second highest salary of employee.
       
        Criteria c = session.createCriteria(Employee.class);
        c.addOrder(Order.desc("salary"));
        
        
        List<Employee> list = c.list();
        
        if(!list.isEmpty()) {
        	System.out.println("Second Highest Salary : "+list.get(1).getSalary());
        }
        
    }

}
