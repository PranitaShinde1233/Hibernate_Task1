package hiberNate_Task1;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Projection;
import org.hibernate.criterion.Projections;

public class Client10 {
	public static void main(String[] args) {
		Configuration cfg = new Configuration();
		Session session = cfg.configure()
				.addAnnotatedClass(Employee.class)
				.buildSessionFactory()
				.openSession();
		
		//Total Salary expense 
		
		Criteria c = session.createCriteria(Employee.class);
		c.setProjection(Projections.sum("salary"));
		
		 List result = c.list();
	     Double totalSalary = (Double) result.get(0);
	     System.out.println("TotalSalary : "+totalSalary);
	     session.beginTransaction().commit();

  }
}
