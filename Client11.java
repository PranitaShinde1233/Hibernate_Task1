package hiberNate_Task1;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

public class Client11 {
    public static void main(String[] args) {
        Configuration cfg = new Configuration();
        Session session = cfg.configure()
                .addAnnotatedClass(Employee.class)
                .buildSessionFactory()
                .openSession();

        // Want Max salary of employee from "test" profile
        Criteria c = session.createCriteria(Employee.class);
        c.add(Restrictions.eq("profile", "test"));
        c.setProjection(Projections.max("salary"));

        Number maxSalary = (Number) c.uniqueResult();

        if (maxSalary != null) {
            System.out.println("Max Salary of 'test' profile: ₹" + maxSalary);
        } else {
            System.out.println("No employee found with 'test' profile.");
        }

        session.close();
    }
}
