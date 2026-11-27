package Hibernate.first;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class hb {
public static void main (String args[]) {
	App a=new App();
	a.setUid(1004);
	a.setName("jay");
	a.setProjects("Mern project ");
	
	Configuration con=new Configuration();
	con.configure();
	con.setProperty("hibernate.connection.url", java.util.Objects.requireNonNull(System.getenv("DB_URL"), "Set DB_URL"));
	con.setProperty("hibernate.connection.username", java.util.Objects.requireNonNull(System.getenv("DB_USERNAME"), "Set DB_USERNAME"));
	con.setProperty("hibernate.connection.password", java.util.Objects.requireNonNull(System.getenv("DB_PASSWORD"), "Set DB_PASSWORD"));
	con.addAnnotatedClass(Hibernate.first.App.class);
	
	SessionFactory sf=con.buildSessionFactory();
	
	Session s=sf.openSession();
	Transaction tr=s.beginTransaction();
	s.persist(a);
	tr.commit();
}
}
