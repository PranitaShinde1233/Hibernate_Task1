package hiberNate_Task1;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

public class Client23 {
	public static void main(String[] args) {
        Configuration cfg = new Configuration();
        Session session = cfg.configure()
                .addAnnotatedClass(Employee.class)
                .buildSessionFactory()
                .openSession();

        //As a user, I want to see the employee name who is having lowest
        //age with max salary.


       
        Criteria c = session.createCriteria(Employee.class);
        
        c.setProjection(Projections.min("age"));
        c.setProjection(Projections.max("salary"));
        double maxsalary = (double) c.uniqueResult();
        
        Criteria c1 = session.createCriteria(Employee.class);
        c1.add(Restrictions.eq("salary",maxsalary));
        
        
        List<Employee> list = c1.list();
        
       for (Employee employee : list) {
		System.out.println(employee.getName());
	}

        
        
    }

}
