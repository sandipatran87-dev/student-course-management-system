package com.cs.demo.modul;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
@Entity
public class SStud {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private int id;

	    @NotBlank(message = "name is required")
	    private String name;

	    @NotBlank(message = "city is required")
	    private String city;

	    @NotBlank(message = "mob is required")
	    private String mob;

	    @NotBlank(message = "cour is required")
	    private String cour;
		public int getId() {
			return id;
		}
		public void setId(int id) {
			this.id = id;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getCity() {
			return city;
		}
		public void setCity(String city) {
			this.city = city;
		}
		public String getMob() {
			return mob;
		}
		public void setMob(String mob) {
			this.mob = mob;
		}
		public String getCour() {
			return cour;
		}
		public void setCour(String cour) {
			this.cour = cour;
		}
	    
	    
}
