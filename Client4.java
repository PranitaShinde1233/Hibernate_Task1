package hiberNate_Task1;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Restrictions;

public class Client4 {
	public static void main(String[] args) {
		
		Configuration cfg = new Configuration();
		Session session = cfg.configure()
				.addAnnotatedClass(Employee.class)
				.buildSessionFactory()
				.openSession();
		// Employee who have test profile
		
		Criteria c = session.createCriteria(Employee.class);
		c.add(Restrictions.eq("profile","test"));
		
		List<Employee> list = c.list();
		
		for (Employee e : list) {
			System.out.println(e);
			
		}
	}

}
