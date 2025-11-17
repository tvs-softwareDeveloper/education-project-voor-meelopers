package actions;


import java.text.ParseException;
import java.text.SimpleDateFormat;

import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.Preparable;

import model.ApplicationFacade;
import model.Event;

public class AddEventAction extends ActionSupport {

	private static final long serialVersionUID = 1L;

	private Event event;
	private String date;
	
	


	public String execute() {
		try {
			if (date != null) {
				SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
				java.util.Date utilDate;
				utilDate = sdf.parse(date);
				event.setDate(new java.sql.Date(utilDate.getTime()));
			}
		} catch (ParseException e) {
			e.printStackTrace();
		}
		/**
		 * Hier ontbreekt code om de event toe te voegen aan de EventManager.
		 * Zorg ervoor dat dit in orde komt.
		 * LET OP: maak gebruik van de ApplicationFacade om de Manager op te halen.
		 */


		return SUCCESS;
	}

	/**
	 * @return the event
	 */
	public Event getEvent() {
		return event;
	}

	/**
	 * @param event the event to set
	 */
	public void setEvent(Event event) {
		this.event = event;
	}

	public void setDate(String date) {
		this.date = date;
	}
}
