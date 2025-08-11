package hiberNate_Task1;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

public class Client17 {
	public static void main(String[] args) {
        Configuration cfg = new Configuration();
        Session session = cfg.configure()
                .addAnnotatedClass(Employee.class)
                .buildSessionFactory()
                .openSession();

        // As a user I want to see those employee names who are from test
        //profile and having salary more than 25K.
       
        
        Criteria c = session.createCriteria(Employee.class);
        c.add(Restrictions.eq("profile","test"));
        c.add(Restrictions.gt("salary",25000d));
        c.setProjection(Projections.property("name"));
        
        List<String> list = c.list();
        
        for (String name : list) {
			System.out.println(name);
		}
        session.close();
      
    }

}



