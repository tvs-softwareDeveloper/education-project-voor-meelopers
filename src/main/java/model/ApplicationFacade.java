package model;

public class ApplicationFacade {

    private static ApplicationFacade instance;
    private EventManager eventManager;

    private ApplicationFacade() {
        eventManager = new EventManager();
    }

    public static ApplicationFacade getInstance() {
        if(instance == null) {
            instance = new ApplicationFacade();
        }
        return instance;
    }

    public EventManager getEventManager() {
        return eventManager;
    }
}
