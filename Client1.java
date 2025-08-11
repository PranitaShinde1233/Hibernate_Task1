package hiberNate_Task1;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Restrictions;

public class Client1 {
	public static void main(String[] args) {
		Configuration cfg = new Configuration();
		Session session = cfg.configure().addAnnotatedClass(Employee.class).buildSessionFactory().openSession();
		
		//Employee Information who has salary 51k
		
		Criteria criteria = session.createCriteria(Employee.class);
		criteria.add(Restrictions.eq("salary",51000d));
		
		List<Employee> list = criteria.list();
		for (Employee employee : list) {
			System.out.println("Age:"+employee.getAge());
			System.out.println("Email:"+employee.getEmail());
			System.out.println("Exprience:"+employee.getExperience());
			System.out.println("ID:"+employee.getId());
			System.out.println("Name:"+employee.getName());
			System.out.println("Profile:"+employee.getProfile());
			System.out.println("Salary:"+employee.getSalary());
			System.out.println("Date of Creation:"+employee.getDateOfcreation());
			System.out.println("Date of Modification:"+employee.getDateOfmodification());
			
		}
		session.beginTransaction().commit();
		session.close();
		
		
		
	
   }

}
