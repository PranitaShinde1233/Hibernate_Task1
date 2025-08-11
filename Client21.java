package hiberNate_Task1;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

public class Client21 {
	public static void main(String[] args) {
        Configuration cfg = new Configuration();
        Session session = cfg.configure()
                .addAnnotatedClass(Employee.class)
                .buildSessionFactory()
                .openSession();

        //As a user, I want to calculate the average salary of employees
        //those are belongs to dev profile.

       
        Criteria c = session.createCriteria(Employee.class);
        c.setProjection(Projections.avg("salary"));
        c.add(Restrictions.eq("profile", "dev"));
        
        
        List<Double> list = c.list();
        
      

        if (!list.isEmpty()) {
            System.out.println("Average salary of dev profile: " + list.get(0));
        }

        
        
    }

}
