package model;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class BookManager {
   //Create (or) Insert
	public String insertBook(Book B)throws Exception{
		SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
		Session session = factory.openSession();
		session.getTransaction().begin();
		
		session.persist(B); //Insert
		
		session.getTransaction().commit();
		session.close();
		factory.close();
		return "New book has been added";
		
	}
	
//Update Operation
public String updateBook(Book B) throws Exception
{
  SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
  Session session = factory.openSession();
  session.getTransaction().begin();
  
  Book temp = session.find(Book.class, B.getBookid());
  temp.setTitle(B.getTitle());
  temp.setPrice(B.getPrice());
  session.merge(temp); // Update
  
  session.getTransaction().commit();
  session.close();
  factory.close();
  return "Data has been updated";
}

public Object getBooks() {
	// TODO Auto-generated method stub
	return null;
}
}