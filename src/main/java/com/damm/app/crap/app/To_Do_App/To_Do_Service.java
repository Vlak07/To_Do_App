package com.damm.app.crap.app.To_Do_App;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import org.springframework.stereotype.Service;

import jakarta.validation.Valid;

@Service
public class To_Do_Service {
	public static List<To_Do> to_do_list = new ArrayList<>();
	private static int count = 0;
	static {
		to_do_list.add(new To_Do(++count, "Varad", "AWS", LocalDate.now().plusYears(1), false));
		to_do_list.add(new To_Do(++count, "Pravaal", "Fullstack", LocalDate.now().plusYears(2), true));
		to_do_list.add(new To_Do(++count, "Manideep", "Data Science", LocalDate.now().plusYears(1 + 3), false));
	}

	public List<To_Do> findbyusername(String username) {
		Predicate<? super To_Do> predicate = todo -> todo.getUsername().equals(username);
		return to_do_list.stream().filter(predicate).toList();
	}

	public void addtodo(String username, String description, LocalDate targetdate, boolean done) {
		To_Do todo = new To_Do(++count, username, description, targetdate, done);
		to_do_list.add(todo);
	}

	public void deletebyid(int id) {
		// lamda expression used is Predicate Functional Interface
		Predicate<? super To_Do> predicate = todo -> todo.getId() == id;
		to_do_list.removeIf(predicate);
	}

	public To_Do findbyid(int id) {
		Predicate<? super To_Do> predicate = todo -> todo.getId() == id;

		// stream filter is used..
		To_Do todo = to_do_list.stream().filter(predicate).findFirst().get();
		return todo;
	}

	public void updatetodo(@Valid To_Do todo) {
		deletebyid(todo.getId());
		to_do_list.add(todo);
	}
}
