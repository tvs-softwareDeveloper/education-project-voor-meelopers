package model;

import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import persistence.factories.DAOFactory;
import persistence.factories.HibernateDAOfactory;

@Entity
public class Event implements Comparable<Event> {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column
	private String name;

	@Column
	private Date date;

	@Column(length=1000000)
	private String image;

	@Column
	private String location;

	public Event() {
	}

	public Event(String name, Date date, String image, String location) {
		super();
		this.name = name;
		this.date = date;
		this.image = image;
		this.location = location;
	}

	public void save() {
		/**
		 * Hier komt code om de event op te slaan in de database.
		 * Gebruik hiervoor de DAO's
		 */
         DAOFactory.getTheFactory().getEventDAO().save(this);
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	/**
	 * @return the image
	 */
	public String getImage() {
		return image;
	}

	/**
	 * @param image the image to set
	 */
	public void setImage(String image) {
		this.image = image;
	}

	@Override
	public int compareTo(Event o) {
		return getName().compareTo(o.getName());
	}

	@Override
	public String toString() {
		return "Event [name=" + name + ", date=" + date + ", location=" + location + "]";
	}
	

	
	
}
