package hiberNate_Task1;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Restrictions;

public class Client6 {
	public static void main(String[] args) {
		Configuration cfg = new Configuration();
		Session session = cfg.configure()
				.addAnnotatedClass(Employee.class)
				.buildSessionFactory()
				.openSession();
		// want name and email having not salary 51000
		Criteria c = session.createCriteria(Employee.class);
		c.add(Restrictions.ne("salary",51000d));
		
		List<Employee> list = c.list();
		
		for (Employee e : list) {
			System.out.println("  Name:  "+e.getName());
			System.out.println("  Email  "+e.getEmail());
		}
	}

}
