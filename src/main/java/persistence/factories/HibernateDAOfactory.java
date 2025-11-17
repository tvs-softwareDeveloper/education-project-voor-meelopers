package persistence.factories;

import org.hibernate.Session;

import model.Event;
import persistence.dao.EventDAO;
import persistence.dao.GenericHibernateDAO;
import persistence.interfaces.IEventDAO;
import persistence.utils.HibernateSessionManager;

/**
 * @author huelbr (Bram van Huele)
 * @since 12 nov. 2018
 */
public class HibernateDAOfactory extends DAOFactory {

	protected Session getCurrentSession() {
		return HibernateSessionManager.getSessionFactory().getCurrentSession();
	}

	@Override
	public IEventDAO getEventDAO() {
		GenericHibernateDAO<Event, String> dao = null;
		try {
			dao = EventDAO.class.newInstance();
			dao.setSession(getCurrentSession());
		} catch (InstantiationException | IllegalAccessException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return (IEventDAO) dao;
	}



	
	
}
