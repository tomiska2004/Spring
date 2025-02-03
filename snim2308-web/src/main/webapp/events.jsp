<%@ page import="edu.bbte.idde.snim2308.dataacc.model.CalendarModel" %>
<%@ page import="java.util.List" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Events</title>
</head>
<body>
<h1>Event List</h1>
<table>
    <thead>
    <tr>
        <th>ID</th>
        <th>Title</th>
        <th>Location</th>
        <th>Date</th>
        <th>Online</th>
        <th>MaxParticipants</th>
        <th>lastUpdatedAt</th>
    </tr>
    </thead>
    <tbody>
    <%
        List<CalendarModel> events = (List<CalendarModel>) request.getAttribute("events");
        for (CalendarModel event : events) {
    %>
    <tr>
        <td><%= event.getId() %></td>
        <td><%= event.getTitle() %></td>
        <td><%= event.getLocation() %></td>
        <td><%= event.getTime() %></td>
        <td><%= event.isOnline() %></td>
        <td><%= event.getMaxParticipants() %></td>
        <td><%= event.getLastUpdatedAt() %></td>

    </tr>
    <%
        }
    %>
    <!-- Kijelentkezés gomb -->
    <form action="logout" method="POST">
        <button type="submit">Logout</button>
    </form>
    </tbody>
</table>
</body>
</html>