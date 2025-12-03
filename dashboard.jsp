<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.sportsleague.model.User" %>
<%@ page import="java.util.List" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login");
        return;
    }
    String role = user.getRole();
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard - Sports League</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
</head>
<body>
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark">
        <div class="container-fluid">
            <a class="navbar-brand" href="dashboard">
                <i class="fas fa-trophy"></i> Sports League
            </a>
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav me-auto">
                    <li class="nav-item">
                        <a class="nav-link active" href="dashboard">Dashboard</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="teams">Teams</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="games">Games</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="standings">Standings</a>
                    </li>
                </ul>
                <ul class="navbar-nav">
                    <li class="nav-item dropdown">
                        <a class="nav-link dropdown-toggle" href="#" id="navbarDropdown" role="button" data-bs-toggle="dropdown">
                            <i class="fas fa-user"></i> <%= user.getFullName() %> (<%= role %>)
                        </a>
                        <ul class="dropdown-menu">
                            <li><a class="dropdown-item" href="logout">Logout</a></li>
                        </ul>
                    </li>
                </ul>
            </div>
        </div>
    </nav>

    <div class="container mt-4">
        <div class="row mb-4">
            <div class="col">
                <h2>Welcome, <%= user.getFullName() %>!</h2>
                <p class="text-muted">Role: <%= role %></p>
            </div>
        </div>

        <% if (request.getAttribute("error") != null) { %>
            <div class="alert alert-danger alert-dismissible fade show" role="alert">
                <%= request.getAttribute("error") %>
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        <% } %>

        <% if (request.getAttribute("success") != null) { %>
            <div class="alert alert-success alert-dismissible fade show" role="alert">
                <%= request.getAttribute("success") %>
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        <% } %>

        <div class="row g-4">
            <% if ("ADMIN".equals(role)) { %>
                <div class="col-md-4">
                    <div class="card text-white bg-primary">
                        <div class="card-body">
                            <h5 class="card-title"><i class="fas fa-users"></i> Teams</h5>
                            <p class="card-text">Manage all teams in the league</p>
                            <a href="teams" class="btn btn-light">View Teams</a>
                        </div>
                    </div>
                </div>
                <div class="col-md-4">
                    <div class="card text-white bg-success">
                        <div class="card-body">
                            <h5 class="card-title"><i class="fas fa-calendar-alt"></i> Games</h5>
                            <p class="card-text">Schedule and manage games</p>
                            <a href="games" class="btn btn-light">View Games</a>
                        </div>
                    </div>
                </div>
                <div class="col-md-4">
                    <div class="card text-white bg-warning">
                        <div class="card-body">
                            <h5 class="card-title"><i class="fas fa-chart-line"></i> Standings</h5>
                            <p class="card-text">View league standings</p>
                            <a href="standings" class="btn btn-light">View Standings</a>
                        </div>
                    </div>
                </div>
            <% } else if ("TEAM_MANAGER".equals(role)) { %>
                <div class="col-md-6">
                    <div class="card">
                        <div class="card-body">
                            <h5 class="card-title"><i class="fas fa-users"></i> My Teams</h5>
                            <p class="card-text">Manage your teams and rosters</p>
                            <a href="teams" class="btn btn-primary">View Teams</a>
                        </div>
                    </div>
                </div>
                <div class="col-md-6">
                    <div class="card">
                        <div class="card-body">
                            <h5 class="card-title"><i class="fas fa-calendar-alt"></i> Upcoming Games</h5>
                            <p class="card-text">View and manage game schedules</p>
                            <a href="games" class="btn btn-primary">View Games</a>
                        </div>
                    </div>
                </div>
            <% } else { %>
                <div class="col-md-12">
                    <div class="card">
                        <div class="card-body">
                            <h5 class="card-title"><i class="fas fa-calendar-alt"></i> Upcoming Games</h5>
                            <p class="card-text">View upcoming game schedules</p>
                            <a href="games" class="btn btn-primary">View Games</a>
                        </div>
                    </div>
                </div>
            <% } %>
        </div>

        <% if (request.getAttribute("upcomingGames") != null) { %>
            <div class="row mt-4">
                <div class="col">
                    <div class="card">
                        <div class="card-header">
                            <h5><i class="fas fa-calendar"></i> Upcoming Games</h5>
                        </div>
                        <div class="card-body">
                            <div class="table-responsive">
                                <table class="table table-hover">
                                    <thead>
                                        <tr>
                                            <th>Date</th>
                                            <th>Home Team</th>
                                            <th>Away Team</th>
                                            <th>Location</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <% 
                                        List<com.sportsleague.model.Game> upcomingGames = 
                                            (List<com.sportsleague.model.Game>) request.getAttribute("upcomingGames");
                                        if (upcomingGames != null && !upcomingGames.isEmpty()) {
                                            for (com.sportsleague.model.Game game : upcomingGames) {
                                        %>
                                            <tr>
                                                <td><%= game.getGameDate() %></td>
                                                <td><%= game.getHomeTeamName() %></td>
                                                <td><%= game.getAwayTeamName() %></td>
                                                <td><%= game.getLocation() != null ? game.getLocation() : "TBD" %></td>
                                            </tr>
                                        <% 
                                            }
                                        } else {
                                        %>
                                            <tr>
                                                <td colspan="4" class="text-center text-muted">No upcoming games scheduled</td>
                                            </tr>
                                        <% } %>
                                    </tbody>
                                </table>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        <% } %>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

