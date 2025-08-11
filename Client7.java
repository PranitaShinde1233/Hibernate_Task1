package hiberNate_Task1;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Restrictions;

public class Client7 {
	public static void main(String[] args) {
		Configuration cfg = new Configuration();
		Session session = cfg.configure()
				.addAnnotatedClass(Employee.class)
				.buildSessionFactory()
				.openSession();
		
		// update salary by 10k having experience  less than 20
		
		Criteria c = session.createCriteria(Employee.class);
		c.add(Restrictions.lt("experience",20));
		
		List<Employee> list = c.list();
		
		for (Employee e : list) {
			e.setSalary(e.getSalary()-10000d);
			session.update(e);
			session.beginTransaction().commit();
		}
	}

}
