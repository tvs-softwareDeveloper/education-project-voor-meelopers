package persistence.utils;

import org.hibernate.HibernateException;
import org.hibernate.SessionFactory;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

/**
 * @author huelbr
 * @pasimo
 * @since 1.0 @10 apr. 2018
 */
public class HibernateSessionManager {


	private static SessionFactory sessionFactory;
	private static StandardServiceRegistry registry;

	/**
	 * Creates a new SessionFactory with Hibernate.cfg.xml configuration and
	 * hibernate.properties.
	 */
	static {
		
        if (sessionFactory == null) {
            try {
                // Create registry
                registry = new StandardServiceRegistryBuilder().configure().build();

                // Create MetadataSources
                MetadataSources sources = new MetadataSources(registry);

                // Create Metadata
                Metadata metadata = sources.getMetadataBuilder().build();

                // Create SessionFactory
                sessionFactory = metadata.getSessionFactoryBuilder().build();

            } catch (Exception e) {
                e.printStackTrace();
                if (registry != null) {
                    StandardServiceRegistryBuilder.destroy(registry);
                }
            }
        }
		
	}

	/**
	 * Static method to get to open a session using the factory.
	 * 
	 * @return a Session object for database transactions.
	 * @throws HibernateException
	 */
	public static SessionFactory getSessionFactory() {
		return sessionFactory;
	}

	/**
	 * Shuts down the sessionfactory object and releases all resources.
	 */
	public static void shutdown() {
		sessionFactory.close();
	}

}
