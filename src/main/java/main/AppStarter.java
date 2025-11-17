/**
 * 
 */
package main;

import java.util.List;

import model.ApplicationFacade;
import model.Event;
import model.EventManager;
import persistence.factories.DAOFactories;
import persistence.factories.DAOFactory;
import persistence.utils.HibernateSessionManager;

/**
 * @author Bram van Huele, de Jonge Oppergod van Java OOP
 * @since 26 feb 2025
 */
public class AppStarter {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		DAOFactory.setTheFactory(DAOFactories.HIBERNATE.getTheFactory());
		HibernateSessionManager.getSessionFactory().getCurrentSession().beginTransaction();
		
		List<Event> events =  ApplicationFacade.getInstance().getEventManager().getEvents();
		
		/**
		 * De lengte van de lijst hangt af van wat er in de database zit.
		 * Dit kan 0 of meer zijn.
		 * Hieronder wordt de size geprint in de console.
		 */
		System.out.println("Size of list: " + events.size());

		
		/**
		 * Maak hier een event object aan en voeg dit toe aan de EventManager.
		 * Opgelet. Gebruik de ApplicationFacade.
		 * Denk eraan je moet ook nog code schrijven om de event ook echt te kunnen toevoegen.
		 */
		Event a = new Event();
		a.setDate(null);
		a.setImage(null);
		a.setLocation("hietr");
		a.setName("dd");
		
		a.save();
		ApplicationFacade.getInstance().getEventManager().addEvent(a);

		
		/**
		 * Als je het goed geprogrammeerd hebt is de size nu eentje meer.
		 * Je kan ook meerdere event toevoegen, en je kan zelf rekenen.
		 */
		System.out.println("Size of list plus one or more added to previous number: " + events.size());
		HibernateSessionManager.getSessionFactory().getCurrentSession().getTransaction().commit();
	}

}

