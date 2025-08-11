package hiberNate_Task1;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Projection;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;


public class Client {
	public static void main(String[] args) {
		
		Configuration cfg = new Configuration();
		Session session = cfg.configure().addAnnotatedClass(Employee.class).buildSessionFactory().openSession();
		
		//(1)Employee names who has salary more than 20k
		
	    Criteria criteria = session.createCriteria(Employee.class);
		criteria.add(Restrictions.gt("salary", 20000d));
		criteria.setProjection(Projections.property("name")); 

		List<String> names = criteria.list(); 
		for (String name : names) {
		    System.out.println(name);
		}
		
	 }
		
	}


