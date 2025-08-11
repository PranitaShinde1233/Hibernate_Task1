package hiberNate_Task1;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

public class Client22 {
	public static void main(String[] args) {
        Configuration cfg = new Configuration();
        Session session = cfg.configure()
                .addAnnotatedClass(Employee.class)
                .buildSessionFactory()
                .openSession();

        //As a user, I want to see the employee’s name and salary who is
        //having lowest experience
       
        
        Criteria c1 = session.createCriteria(Employee.class);
        c1.setProjection(Projections.min("experience"));
        Integer minExp = (Integer) c1.uniqueResult(); // or Double if experience is Double

        
        Criteria c2 = session.createCriteria(Employee.class);
        c2.add(Restrictions.eq("experience", minExp));
        List<Employee> list = c2.list();

    
        for (Employee e : list) {
            System.out.println(e.getName() + "  " + e.getSalary());
        }

        session.close();

        
        
    }

}

