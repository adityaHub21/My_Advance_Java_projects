package tka.repo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.stereotype.Repository;

import com.tka.entity.Employee;

@Repository
public class EmployeeRepositoryImpl implements EmployeeRepository {

	private SessionFactory sessionFactory;

	public EmployeeRepositoryImpl(SessionFactory sessionFactory) {
		super();
		this.sessionFactory = sessionFactory;
	}

	@Override
	public Employee save(Employee employee) {

		Session session = sessionFactory.openSession();

		Transaction transaction = session.beginTransaction();

		session.save(employee);

		transaction.commit();

		session.close();

		return employee;
	}

}
