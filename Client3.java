package hiberNate_Task1;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Restrictions;

public class Client3 {
	public static void main(String[] args) {
		
		Configuration cfg = new Configuration();
		Session session = cfg.configure()
				.addAnnotatedClass(Employee.class)
				.buildSessionFactory()
				.openSession();
		
		//Want those employee who blong to dev profile
		
		Criteria c = session.createCriteria(Employee.class);
		c.add(Restrictions.eq("profile","dev"));
		
		List<Employee> list = c.list();
		
		for (Employee e : list) {
			System.out.println(e);
			
		}
		
		
		
	}        

}
