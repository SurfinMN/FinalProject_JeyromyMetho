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
    <title>Teams - Sports League</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
</head>
<body>
    <jsp:include page="navbar.jsp" />

    <div class="container mt-4">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h2><i class="fas fa-users"></i> Teams</h2>
            <% if (user.isAdmin() || user.isTeamManager()) { %>
                <a href="teams?action=new" class="btn btn-primary">
                    <i class="fas fa-plus"></i> Register New Team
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

        <div class="row">
            <div class="col-md-12">
                <div class="card">
                    <div class="card-body">
                        <div class="table-responsive">
                            <table class="table table-hover">
                                <thead>
                                    <tr>
                                        <th>Team Name</th>
                                        <th>Wins</th>
                                        <th>Losses</th>
                                        <th>Ties</th>
                                        <th>Win %</th>
                                        <th>Points For</th>
                                        <th>Points Against</th>
                                        <th>Actions</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <% 
                                    List<com.sportsleague.model.Team> teams = 
                                        (List<com.sportsleague.model.Team>) request.getAttribute("teams");
                                    if (teams != null && !teams.isEmpty()) {
                                        for (com.sportsleague.model.Team team : teams) {
                                    %>
                                        <tr>
                                            <td><strong><%= team.getTeamName() %></strong></td>
                                            <td><%= team.getWins() %></td>
                                            <td><%= team.getLosses() %></td>
                                            <td><%= team.getTies() %></td>
                                            <td><%= String.format("%.3f", team.getWinPercentage()) %></td>
                                            <td><%= team.getPointsFor() %></td>
                                            <td><%= team.getPointsAgainst() %></td>
                                            <td>
                                                <a href="players?teamId=<%= team.getTeamId() %>" class="btn btn-sm btn-info">
                                                    <i class="fas fa-users"></i> Roster
                                                </a>
                                            </td>
                                        </tr>
                                    <% 
                                        }
                                    } else {
                                    %>
                                        <tr>
                                            <td colspan="8" class="text-center text-muted">No teams found</td>
                                        </tr>
                                    <% } %>
                                </tbody>
                            </table>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

