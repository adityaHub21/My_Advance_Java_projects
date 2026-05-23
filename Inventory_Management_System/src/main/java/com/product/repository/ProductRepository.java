package com.product.repository;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;

import com.hibernate_util.HibernateUtil;
import com.product.entity.Product;

public class ProductRepository {

	public Product addProduct(Product product) {

		Session s = HibernateUtil.getSessionFactory().openSession();

		Transaction tr = null;

		try {

			tr = s.beginTransaction();
			s.persist(product);

			tr.commit();

		} catch (Exception e) {

			if (tr != null)
				tr.rollback();
			throw e;
		} finally {

			s.close();
		}
		;
		return product;

	}

	public int updateProductById(int id, Product newProduct) {

		Session s = HibernateUtil.getSessionFactory().openSession();

		Product product = s.get(Product.class, id);

		Transaction tr = s.beginTransaction();

		product.setName(newProduct.getName());
		product.setCategory(newProduct.getCategory());
		product.setPrice(newProduct.getPrice());
		product.setMfg(newProduct.getMfg());
		product.setExp(newProduct.getExp());
		product.setQuantity(newProduct.getQuantity());
		product.setWarranty(newProduct.getWarranty());

		s.update(product);

		tr.commit();

		s.close();

		return id;

	}

	public int deleteProductById(int id) {

		Session s = HibernateUtil.getSessionFactory().openSession();

		Product product = s.get(Product.class, id);

		Transaction tr = s.beginTransaction();

		s.delete(product);

		tr.commit();

		s.close();

		return id;
	}

	public Product getProductById(int id) {

		Session s = HibernateUtil.getSessionFactory().openSession();

//			Criteria cr = s.createCriteria(Product.class);
//			cr.add(Restrictions.eq("id", id)); 
//			
		Product product = s.get(Product.class, id);

		s.close();

		return product;
	}

	public List<Product> getAllProducts() {

		Session s = HibernateUtil.getSessionFactory().openSession();

		Criteria cr = s.createCriteria(Product.class);

		List<Product> products = cr.list();

		s.close();

		return products;
	}

	public List<Product> getProductsByCategory(String category) {

		Session s = HibernateUtil.getSessionFactory().openSession();

		Criteria criteria = s.createCriteria(Product.class);
		criteria.add(Restrictions.eq("category", category));

		List<Product> products = criteria.list();

		s.close();
		return products;
	}

	public List<Product> getProductsByName(String name) {

		Session s = HibernateUtil.getSessionFactory().openSession();

		Criteria criteria = s.createCriteria(Product.class);
		criteria.add(Restrictions.eq("name", name));
		// criteria.add(Restrictions.like("name", name));

		List<Product> products = criteria.list();

		s.close();
		return products;
	}

	public List<Product> getProductsPriceGreaterThan(double price) {

		Session s = HibernateUtil.getSessionFactory().openSession();

		Criteria criteria = s.createCriteria(Product.class);
		criteria.add(Restrictions.gt("price", price));
		// criteria.add(Restrictions.like("name", name));

		List<Product> products = criteria.list();

		s.close();
		return products;

	}

	public List<Product> getProductsPriceLessThan(double price) {

		Session s = HibernateUtil.getSessionFactory().openSession();

		Criteria cr = s.createCriteria(Product.class);
		cr.add(Restrictions.lt("price", price));

		List<Product> products = cr.list();

		s.close();

		return products;
	}

	public List<Product> getProductsBetweenPrice(double min, double max) {

		Session s = HibernateUtil.getSessionFactory().openSession();

		Criteria cr = s.createCriteria(Product.class);
		cr.add(Restrictions.between("price", min, max));

		List<Product> products = cr.list();

		s.close();

		return products;
	}

	public List<Product> getProductsOrderByPriceAsc() {

		Session s = HibernateUtil.getSessionFactory().openSession();

		Criteria cr = s.createCriteria(Product.class);
		cr.addOrder(Order.asc("price"));

		List<Product> products = cr.list();

		s.close();

		return products;
	}

	public  List<Product> getProductsOrderByPriceDesc() {

		Session s = HibernateUtil.getSessionFactory().openSession();

		Criteria cr = s.createCriteria(Product.class);
		cr.addOrder(Order.desc("price"));

		List<Product> products = cr.list();

		s.close();

		return products;
	}
	
	public List<Product> getProductsWithWarrantyGreaterThan(int months){
		
		Session s = HibernateUtil.getSessionFactory().openSession();
		
		Criteria cr = s.createCriteria(Product.class);
		cr.add(Restrictions.gt("warranty", months));
		
		List<Product> products = cr.list();
		
		return null;	
	}

}
