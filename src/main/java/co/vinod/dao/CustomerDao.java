package co.vinod.dao;

import co.vinod.entity.Customer;
import org.apache.ibatis.annotations.*;

import java.util.List;

public interface CustomerDao {

	/* ----- CRUD OPERATIONS ----- */
	
	@Insert("insert into customers (name, city, email, phone) values (#{name}, #{city}, #{email}, #{phone})")
	@Options(useGeneratedKeys = true, keyProperty = "id")
	void addCustomer(Customer customer);
	
	@Select("select * from customers where id=#{id}")
	Customer getCustomerById(Integer id);
	
	@Update("update customers set name=#{name}, city=#{city}, email=#{email}, phone=#{phone} where id=#{id}")
	void updateCustomer(Customer customer);
	
	@Delete("delete from customers where id=#{id}")
	void deleteCustomer(Integer id);
	
	/* ----- QUERIES ----- */
	
	@Select("select * from customers")
	List<Customer> getAllCustomers();
	
	@Select("select * from customers where city=#{city}")
	List<Customer> getCustomersByCity(String city);
}
