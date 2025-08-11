package hiberNate_Task1;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

public class Client16 {
	public static void main(String[] args) {
        Configuration cfg = new Configuration();
        Session session = cfg.configure()
                .addAnnotatedClass(Employee.class)
                .buildSessionFactory()
                .openSession();

        // As a user I want check how many employees are working in
        //company.
        
        Criteria c = session.createCriteria(Employee.class);
        c.setProjection(Projections.count("id"));
        
        List<Employee> list = c.list();
        
        if (!list.isEmpty()) {
            System.out.println("Number of employees: " + list.get(0));
        }
       
        session.close();
      
    }

}



