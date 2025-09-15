package test;

import dao.HibernateUtil;
import org.hibernate.SessionFactory;
import org.hibernate.Session;

public class HibernateTest {
    public static void main(String[] args) {
        try {
            System.out.println("🔍 Testing Hibernate initialization...");
            
            SessionFactory sf = HibernateUtil.getSessionFactory();
            System.out.println("✅ SessionFactory created successfully!");
            
            Session session = sf.openSession();
            System.out.println("✅ Session opened successfully!");
            session.close();
            System.out.println("✅ Session closed successfully!");
            
            System.out.println("🎉 Hibernate is working perfectly!");
            
        } catch (Throwable e) {
            System.err.println("❌ Hibernate test failed:");
            e.printStackTrace();
            
            // Print the root cause
            Throwable rootCause = e;
            while (rootCause.getCause() != null) {
                rootCause = rootCause.getCause();
            }
            System.err.println("📍 Root cause: " + rootCause.getMessage());
        }
    }
}