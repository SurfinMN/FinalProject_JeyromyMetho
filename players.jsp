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
    <title>Team Roster - Sports League</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
</head>
<body>
    <jsp:include page="navbar.jsp" />

    <div class="container mt-4">
        <% 
        com.sportsleague.model.Team team = 
            (com.sportsleague.model.Team) request.getAttribute("team");
        if (team != null) {
        %>
            <div class="d-flex justify-content-between align-items-center mb-4">
                <div>
                    <h2><i class="fas fa-users"></i> <%= team.getTeamName() %> - Roster</h2>
                    <p class="text-muted">Team ID: <%= team.getTeamId() %></p>
                </div>
                <% if (user.isAdmin() || user.isTeamManager()) { %>
                    <a href="players?action=new&teamId=<%= team.getTeamId() %>" class="btn btn-primary">
                        <i class="fas fa-plus"></i> Add Player
                    </a>
                <% } %>
            </div>

            <% if (request.getParameter("success") != null) { %>
                <div class="alert alert-success alert-dismissible fade show">
                    <%= request.getParameter("success") %>
                    <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                </div>
            <% } %>

            <% if (request.getParameter("error") != null) { %>
                <div class="alert alert-danger alert-dismissible fade show">
                    <%= request.getParameter("error") %>
                    <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                </div>
            <% } %>

            <div class="card">
                <div class="card-body">
                    <div class="table-responsive">
                        <table class="table table-hover">
                            <thead>
                                <tr>
                                    <th>Jersey #</th>
                                    <th>Name</th>
                                    <th>Position</th>
                                    <th>Date Joined</th>
                                    <th>Status</th>
                                </tr>
                            </thead>
                            <tbody>
                                <% 
                                List<com.sportsleague.model.Player> players = 
                                    (List<com.sportsleague.model.Player>) request.getAttribute("players");
                                if (players != null && !players.isEmpty()) {
                                    for (com.sportsleague.model.Player player : players) {
                                %>
                                    <tr>
                                        <td><strong>#<%= player.getJerseyNumber() %></strong></td>
                                        <td><%= player.getFullName() %></td>
                                        <td><%= player.getPosition() != null ? player.getPosition() : "N/A" %></td>
                                        <td><%= player.getDateJoined() %></td>
                                        <td>
                                            <% if (player.isActive()) { %>
                                                <span class="badge bg-success">Active</span>
                                            <% } else { %>
                                                <span class="badge bg-secondary">Inactive</span>
                                            <% } %>
                                        </td>
                                    </tr>
                                <% 
                                    }
                                } else {
                                %>
                                    <tr>
                                        <td colspan="5" class="text-center text-muted">No players on this team</td>
                                    </tr>
                                <% } %>
                            </tbody>
                        </table>
                    </div>
                </div>
            </div>
        <% } else { %>
            <div class="alert alert-warning">
                Team not found. <a href="teams">Back to Teams</a>
            </div>
        <% } %>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

