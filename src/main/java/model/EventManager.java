package model;

import java.util.ArrayList;
import java.util.List;

import persistence.factories.DAOFactory;

public class EventManager {
	
	private List<Event> events;
	
	public EventManager() {
		events = new ArrayList<>();	
		events.addAll(DAOFactory.getTheFactory().getEventDAO().findAll());
	}

	public EventManager(List<Event> events) {
		super();
		this.setEvents(events);
	}
	
	public boolean addEvent(Event event) {
		/**
		 * Hier ontbreekt code om een event toe te voegen aan de lijst met events.
		 * Zorg ervoor dat dit kan.
		 * LET OP: misschien moet eerst de lijst geïnitialiseerd worden.
		 */

		/**
		 * Als het gelukt is om de code aan de lijst toe te voegen en je heg=nbt getest,
		 * dan kan je nadien code schrijven om de event op te slaan in de database.
		 */
		
		return false;
	}

	public List<Event> getEvents() {
		return events;
	}

	public void setEvents(List<Event> events) {
		this.events = events;
	}
	
	

}
