package persistence.dao;

import model.Event;
import persistence.interfaces.IEventDAO;

public class EventDAO extends GenericHibernateDAO<Event, String> implements IEventDAO {
	
}
