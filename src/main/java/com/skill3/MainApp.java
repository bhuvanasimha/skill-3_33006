package com.skill3;

import org.hibernate.*;
import org.hibernate.query.Query;
import java.util.*;

public class MainApp {

public static void main(String[] args) {

Session session = HibernateUtil.getSessionFactory().openSession();
Transaction tx = session.beginTransaction();

session.save(new Product("Laptop","Electronics",60000,5));
session.save(new Product("Phone","Electronics",30000,10));
session.save(new Product("Mouse","Accessories",500,50));
session.save(new Product("Keyboard","Accessories",1500,20));
session.save(new Product("Tablet","Electronics",20000,7));
session.save(new Product("Monitor","Electronics",12000,4));

tx.commit();

System.out.println("Data Inserted");


// SORT ASC
Query<Product> q1=session.createQuery(
"FROM Product ORDER BY price ASC",Product.class);

System.out.println("\nPrice Ascending");
q1.list().forEach(p->System.out.println(p.getName()+" "+p.getPrice()));


// SORT DESC
Query<Product> q2=session.createQuery(
"FROM Product ORDER BY price DESC",Product.class);

System.out.println("\nPrice Descending");
q2.list().forEach(p->System.out.println(p.getName()+" "+p.getPrice()));


// SORT BY QUANTITY
Query<Product> q3=session.createQuery(
"FROM Product ORDER BY quantity DESC",Product.class);

System.out.println("\nQuantity Highest First");
q3.list().forEach(p->System.out.println(p.getName()+" "+p.getQuantity()));


// PAGINATION
Query<Product> q4=session.createQuery("FROM Product",Product.class);
q4.setFirstResult(0);
q4.setMaxResults(3);

System.out.println("\nFirst 3 Products");
q4.list().forEach(p->System.out.println(p.getName()));


// AGGREGATE COUNT
Long count=(Long)session.createQuery(
"SELECT COUNT(*) FROM Product").uniqueResult();

System.out.println("\nTotal Products: "+count);


// MIN MAX PRICE
Object[] result=(Object[])session.createQuery(
"SELECT MIN(price),MAX(price) FROM Product").uniqueResult();

System.out.println("Min Price: "+result[0]);
System.out.println("Max Price: "+result[1]);


// LIKE QUERY
Query<Product> q5=session.createQuery(
"FROM Product WHERE name LIKE 'M%'",Product.class);

System.out.println("\nNames starting with M");
q5.list().forEach(p->System.out.println(p.getName()));

session.close();

}

}