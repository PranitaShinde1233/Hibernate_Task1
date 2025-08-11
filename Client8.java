package hiberNate_Task1;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Restrictions;

public class Client8 {
	public static void main(String[] args) {
		Configuration cfg = new Configuration();
		Session session = cfg.configure()
				.addAnnotatedClass(Employee.class)
				.buildSessionFactory()
				.openSession();
		//Remove employee record whon having 21 years of exprience
		
		Criteria c = session.createCriteria(Employee.class);
		c.add(Restrictions.eq("experience",21));
		
		List<Employee> list = c.list();
		
		for (Employee e : list) {
			session.delete(e);
			session.beginTransaction().commit();
		}

	}
}
