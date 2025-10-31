<%@ include file="common/header.jspf"%>
<%@ include file="common/navigation.jspf"%>
<div class="container">
	<h1>Your Todos</h1>
	<table class="table">
		<thead>
			<tr>
				<th>Name</th>
				<th>Description</th>
				<th>Target Date</th>
				<th>Is Done?</th>
				<th></th>
				<th></th>
			</tr>
		</thead>
		<tbody>
			<c:forEach items="${to_do_list}" var="todo">
				<tr>
					<td>${todo.username}</td>
					<td>${todo.description}</td>
					<td>${todo.targetdate}</td>
					<td>${todo.done}</td>
					<td><a href="deletetodo?id=${todo.id}" class="btn btn-warning">Delete
							${todo.id}</a></td>
					<td><a href="updatetodo?id=${todo.id}" class="btn btn-success">Update
							${todo.id}</a></td>
				</tr>
			</c:forEach>
		</tbody>
	</table>
	<a href="addtodo" class="btn btn-success">Add ToDo</a>
</div>
<%@ include file="common/footer.jspf"%>
