package hiberNate_Task1;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

public class Client15 {
	public static void main(String[] args) {
        Configuration cfg = new Configuration();
        Session session = cfg.configure()
                .addAnnotatedClass(Employee.class)
                .buildSessionFactory()
                .openSession();

        // As a user, I want to see the name and experience of lowest paid
        //employee
        
        Criteria c1 = session.createCriteria(Employee.class);
        c1.setProjection(Projections.min("salary"));
        Double minSalary = (Double) c1.uniqueResult();

        Criteria c = session.createCriteria(Employee.class);
        c.add(Restrictions.eq("salary", minSalary));
        List<Employee> list = c.list();

        for (Employee employee : list) {
            System.out.println(employee.getName() + " " + employee.getExperience());
        }


        

        session.close();
    }

}
