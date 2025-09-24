package com.portero.security.models;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data   // Agrega los Getter and Setters
@Document()
@CompoundIndex(name = "idx_role_name", def = "{'name': 1}", unique = true)
public class Role {
	
	@Id
	private String _id;
	@Indexed(unique = true)
	private String name;
	private String description;
	
	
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
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	
	

}
