package com.portero.security.models;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import lombok.Data;

@Data   // Agrega los Getter and Setters
@Document()  // Un documento para MongoDB
@CompoundIndex(name = "idx_user_mobile_phone", def = "{'mobile_phone': 1, 'email': 1}", unique = true)
public class User {
	@Id
	private String _id;
	private String name;
	private String lastName;
	//@Field(name = "correo_electronico") // El nombre en la BD será 'correo_electronico'
	@Indexed(unique = true)
	private String email;
	@Indexed(unique = true)
	private String mobile_phone;
	private String password;
	
	 // Obtener la fecha y hora actuales en una zona horaria específica
		/*
		 * ZoneId zonaParis = ZoneId.of("Europe/Paris"); ZonedDateTime ahoraEnParis =
		 * ZonedDateTime.now(zonaParis); System.out.println("Ahora en París: " +
		 * ahoraEnParis);
		 */
	//private ZonedDateTime dateTimeCreated;
	
	
	public User () {
		//ZoneId zonaCDMX = ZoneId.of("Europe/Paris");
		//this.dateTimeCreated = ZonedDateTime.now();
	}

	public String get_id() {
		return _id;
	}
	public void set_id(String _id) {
		this._id = _id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getMobile_phone() {
		return mobile_phone;
	}
	public void setMobile_phone(String mobile_phone) {
		this.mobile_phone = mobile_phone;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	
	
	
}
