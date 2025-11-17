package actions;

import java.util.List;

import com.opensymphony.xwork2.ActionSupport;

import model.ApplicationFacade;
import model.Event;
import model.EventManager;

public class EventManagerAction extends ActionSupport {

	private static final long serialVersionUID = 1L;
	
	private EventManager eventManager;

	public String execute() {
		eventManager = ApplicationFacade.getInstance().getEventManager();
		return SUCCESS;
	}

	public EventManager getEventManager() {
		return eventManager;
	}

	public void setEventManager(EventManager eventManager) {
		this.eventManager = eventManager;
	}
	

    public List<Event> getEvents() {
        return eventManager.getEvents();
    }

}
