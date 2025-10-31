package com.damm.app.crap.app.To_Do_App;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Size;

@Entity
@Table(name="To-Do-Lists")
public class To_Do {
	@Id
	@GeneratedValue
	private int id;

	@Size(min = 3, message = "Enter a min of 3 characters")
	private String description;

	@Size(min = 1, message = "Enter a min of 1 characters")
	private String username;
	private LocalDate targetdate;
	private boolean done;

	public To_Do(int id, String username, String description, LocalDate targetdate, boolean done) {
		super();
		this.id = id;
		this.username = username;
		this.description = description;
		this.targetdate = targetdate;
		this.done = done;
	}

	public void setTargetdate(LocalDate targetdate) {
		this.targetdate = targetdate;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public LocalDate getTargetdate() {
		return targetdate;
	}

	public Boolean getDone() {
		return done;
	}

	public void setDone(Boolean done) {
		this.done = done;
	}

	@Override
	public String toString() {
		return "To_Do [id=" + id + ", description=" + description + ", username=" + username + ", targetdate="
				+ targetdate + ", done=" + done + "]";
	}

}
