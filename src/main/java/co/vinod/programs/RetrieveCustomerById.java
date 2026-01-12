package co.vinod.programs;

import java.io.IOException;

import co.vinod.dao.CustomerDao;
import co.vinod.dao.DaoFactory;
import co.vinod.entity.Customer;

public class RetrieveCustomerById {

	public static void main(String[] args) throws IOException {
		CustomerDao dao = DaoFactory.getCustomerDao();
		int id = 22;
		Customer c1 = dao.getCustomerById(id);
		
		if(c1 == null) {
			System.out.println("No customer data for id: "+ id);
		} else {
			System.out.println(c1);
		}
	}
}
