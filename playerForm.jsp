<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.sportsleague.model.User" %>
<%@ page import="java.util.List" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login");
        return;
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Add Player - Sports League</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
</head>
<body>
    <jsp:include page="navbar.jsp" />

    <div class="container mt-4">
        <div class="row justify-content-center">
            <div class="col-md-6">
                <div class="card">
                    <div class="card-header">
                        <h4><i class="fas fa-user-plus"></i> Add Player to Team</h4>
                    </div>
                    <div class="card-body">
                        <% 
                        com.sportsleague.model.Team team = 
                            (com.sportsleague.model.Team) request.getAttribute("team");
                        if (team != null) {
                        %>
                            <p class="text-muted">Team: <strong><%= team.getTeamName() %></strong></p>

                            <form action="players" method="POST">
                                <input type="hidden" name="teamId" value="<%= team.getTeamId() %>">

                                <div class="mb-3">
                                    <label for="userId" class="form-label">Player</label>
                                    <select class="form-select" id="userId" name="userId" required>
                                        <option value="">Select a player</option>
                                        <% 
                                        List<com.sportsleague.model.User> users = 
                                            (List<com.sportsleague.model.User>) request.getAttribute("users");
                                        if (users != null) {
                                            for (com.sportsleague.model.User playerUser : users) {
                                        %>
                                            <option value="<%= playerUser.getUserId() %>">
                                                <%= playerUser.getFullName() %> (<%= playerUser.getUsername() %>)
                                            </option>
                                        <% 
                                            }
                                        }
                                        %>
                                    </select>
                                </div>

                                <div class="mb-3">
                                    <label for="jerseyNumber" class="form-label">Jersey Number</label>
                                    <input type="number" class="form-control" id="jerseyNumber" name="jerseyNumber" min="1" required>
                                </div>

                                <div class="mb-3">
                                    <label for="position" class="form-label">Position (Optional)</label>
                                    <input type="text" class="form-control" id="position" name="position" placeholder="e.g., Forward, Guard, etc.">
                                </div>

                                <div class="d-grid gap-2">
                                    <button type="submit" class="btn btn-primary">Add Player</button>
                                    <a href="players?teamId=<%= team.getTeamId() %>" class="btn btn-secondary">Cancel</a>
                                </div>
                            </form>
                        <% } else { %>
                            <div class="alert alert-warning">
                                Team not found. <a href="teams">Back to Teams</a>
                            </div>
                        <% } %>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

