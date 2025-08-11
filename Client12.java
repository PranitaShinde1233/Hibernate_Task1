package hiberNate_Task1;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

public class Client12 {
	public static void main(String[] args) {
        Configuration cfg = new Configuration();
        Session session = cfg.configure()
                .addAnnotatedClass(Employee.class)
                .buildSessionFactory()
                .openSession();

        // Avgrage exprience level of employee
        Criteria c = session.createCriteria(Employee.class);
        c.setProjection(Projections.avg("experience"));

        Number avgExprience = (Number) c.uniqueResult();

        if (avgExprience != null) {
            System.out.println("Average Exprience level of Employee : " + avgExprience);
        } else {
            System.out.println("No employee found with 'test' profile.");
        }

        session.close();
    }

}
