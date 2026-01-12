package co.vinod.entity;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class Customer {
	
	private Integer id;
	private String name;
	private String city;
	private String email;
	private String phone;
}
