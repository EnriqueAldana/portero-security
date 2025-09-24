package com.portero.security.models;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data   // Agrega los Getter and Setters
@Document()  // Un documento para MongoDB
@CompoundIndex(name = "idx_permission_url", def = "{'url': 1}", unique = true)
public class Permission {
	
	@Id
	private String _id;
	private String name;
	private String description;
	@Indexed(unique = true)
	private String url;
	private String method;
	private String menu_item;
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
	public String getUrl() {
		return url;
	}
	public void setUrl(String url) {
		this.url = url;
	}
	public String getMethod() {
		return method;
	}
	public void setMethod(String method) {
		this.method = method;
	}
	public String getMenu_item() {
		return menu_item;
	}
	public void setMenu_item(String menu_item) {
		this.menu_item = menu_item;
	}
		

}
