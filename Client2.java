package hiberNate_Task1;

import java.util.Iterator;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Projection;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

public class Client2 {
	public static void main(String[] args) {
		
		Configuration cfg = new Configuration();
		Session session = cfg.configure().addAnnotatedClass(Employee.class).buildSessionFactory().openSession();
		
		// want name and exprience who has age more than 35
		
		Criteria criteria = session.createCriteria(Employee.class);
		criteria.add(Restrictions.gt("age",35));
		criteria.setProjection(Projections.projectionList().add(Projections.property("name")).add(Projections.property("experience")));
		
		List<Object[]> list = criteria.list();
		
		for (Object[] obj : list) {
			System.out.println("Name: " + obj[0] + ", Experience: " + obj[1]);
		}
		
	    session.close();
	}

}
