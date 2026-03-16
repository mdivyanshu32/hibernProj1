import org.hibernate.SessionFactory;
import org.hibernate.Session;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {

        Student s1 = new Student();
        s1.setRollNo(92);
        s1.setsName("Divyansh");
        s1.setAge(25);

        Configuration cfg = new Configuration();
        cfg.addAnnotatedClass(Student.class);
        cfg.configure();

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();
        session.beginTransaction();
        session.persist(s1);
        session.getTransaction().commit();
        System.out.println(s1);
        session.close();
        sf.close();

    }

}
