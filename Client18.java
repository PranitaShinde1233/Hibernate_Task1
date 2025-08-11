package hiberNate_Task1;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

public class Client18 {
	public static void main(String[] args) {
        Configuration cfg = new Configuration();
        Session session = cfg.configure()
                .addAnnotatedClass(Employee.class)
                .buildSessionFactory()
                .openSession();

        //As a user, I want to shift Radha on support profile.
       
        Employee employee = session.get(Employee.class,4);
        employee.setProfile("support");
        session.update(employee);
        session.beginTransaction().commit();        
        
        session.close();
      
    }

}



