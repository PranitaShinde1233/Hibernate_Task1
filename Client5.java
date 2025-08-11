package hiberNate_Task1;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Restrictions;

public class Client5 {
	public static void main(String[] args) {
		
		Configuration cfg = new Configuration();
		Session session = cfg.configure()
				.addAnnotatedClass(Employee.class)
				.buildSessionFactory()
				.openSession();
		
		// Employee with Salary equal to 25 or more than 25
		
		
		Criteria c = session.createCriteria(Employee.class);
		c.add(Restrictions.ge("salary", 25000d));
		 
		List<Employee> list = c.list();
		for (Employee e : list) {
			System.out.println(e);
			
		}
		 
	}

}
