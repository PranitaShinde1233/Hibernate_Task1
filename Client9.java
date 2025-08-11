package hiberNate_Task1;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Restrictions;

public class Client9 {
	public static void main(String[] args) {
		Configuration cfg = new Configuration();
		Session session = cfg.configure()
				.addAnnotatedClass(Employee.class)
				.buildSessionFactory()
				.openSession();
		
		// Decrease the salary of jhon by 21 k
		
		Criteria c = session.createCriteria(Employee.class);
		c.add(Restrictions.eq("name", "john"));
		List<Employee> list = c.list();
		
		for (Employee e : list) {
			e.setSalary(e.getSalary()-21000d);
			session.update(e);
			session.beginTransaction().commit();
		}
	}

}
