<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Standings - Sports League</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
    <style>
        .standings-table th {
            background-color: #f8f9fa;
        }
        .rank-badge {
            width: 40px;
            height: 40px;
            display: inline-flex;
            align-items: center;
            justify-content: center;
            border-radius: 50%;
            font-weight: bold;
        }
        .rank-1 { background-color: #FFD700; }
        .rank-2 { background-color: #C0C0C0; }
        .rank-3 { background-color: #CD7F32; }
    </style>
</head>
<body>
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark">
        <div class="container-fluid">
            <a class="navbar-brand" href="index.jsp">
                <i class="fas fa-trophy"></i> Sports League
            </a>
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav me-auto">
                    <li class="nav-item">
                        <a class="nav-link" href="index.jsp">Home</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link active" href="standings">Standings</a>
                    </li>
                </ul>
                <ul class="navbar-nav">
                    <% 
                    Object userObj = session.getAttribute("user");
                    if (userObj != null) {
                    %>
                        <li class="nav-item">
                            <a class="nav-link" href="dashboard">Dashboard</a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="logout">Logout</a>
                        </li>
                    <% } else { %>
                        <li class="nav-item">
                            <a class="nav-link" href="login">Login</a>
                        </li>
                    <% } %>
                </ul>
            </div>
        </div>
    </nav>

    <div class="container mt-4">
        <h2><i class="fas fa-chart-line"></i> League Standings</h2>
        
        <div class="mb-3">
            <label for="leagueSelect" class="form-label">Select League:</label>
            <select class="form-select" id="leagueSelect" onchange="loadStandings()" style="max-width: 300px;">
                <option value="">Select a league</option>
                <% 
                List<com.sportsleague.model.League> leagues = 
                    (List<com.sportsleague.model.League>) request.getAttribute("leagues");
                if (leagues != null) {
                    for (com.sportsleague.model.League league : leagues) {
                %>
                    <option value="<%= league.getLeagueId() %>">
                        <%= league.getFullName() %>
                    </option>
                <% 
                    }
                }
                %>
            </select>
        </div>

        <% if (request.getAttribute("error") != null) { %>
            <div class="alert alert-danger">
                <%= request.getAttribute("error") %>
            </div>
        <% } %>

        <% 
        com.sportsleague.model.League league = 
            (com.sportsleague.model.League) request.getAttribute("league");
        List<com.sportsleague.model.Team> teams = 
            (List<com.sportsleague.model.Team>) request.getAttribute("teams");
        if (league != null && teams != null) {
        %>
            <div class="card">
                <div class="card-header">
                    <h5><%= league.getFullName() %></h5>
                </div>
                <div class="card-body">
                    <div class="table-responsive">
                        <table class="table table-hover standings-table">
                            <thead>
                                <tr>
                                    <th style="width: 60px;">Rank</th>
                                    <th>Team</th>
                                    <th>W</th>
                                    <th>L</th>
                                    <th>T</th>
                                    <th>Win %</th>
                                    <th>PF</th>
                                    <th>PA</th>
                                    <th>Diff</th>
                                </tr>
                            </thead>
                            <tbody>
                                <% 
                                int rank = 1;
                                for (com.sportsleague.model.Team team : teams) {
                                %>
                                    <tr>
                                        <td>
                                            <% if (rank <= 3) { %>
                                                <span class="rank-badge rank-<%= rank %>"><%= rank %></span>
                                            <% } else { %>
                                                <strong><%= rank %></strong>
                                            <% } %>
                                        </td>
                                        <td><strong><%= team.getTeamName() %></strong></td>
                                        <td><%= team.getWins() %></td>
                                        <td><%= team.getLosses() %></td>
                                        <td><%= team.getTies() %></td>
                                        <td><%= String.format("%.3f", team.getWinPercentage()) %></td>
                                        <td><%= team.getPointsFor() %></td>
                                        <td><%= team.getPointsAgainst() %></td>
                                        <td>
                                            <% 
                                            int diff = team.getPointDifferential();
                                            if (diff > 0) {
                                            %>
                                                <span class="text-success">+<%= diff %></span>
                                            <% } else if (diff < 0) { %>
                                                <span class="text-danger"><%= diff %></span>
                                            <% } else { %>
                                                <span class="text-muted">0</span>
                                            <% } %>
                                        </td>
                                    </tr>
                                <% 
                                    rank++;
                                }
                                %>
                            </tbody>
                        </table>
                    </div>
                </div>
            </div>
        <% } else { %>
            <div class="alert alert-info">
                Please select a league to view standings.
            </div>
        <% } %>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <script>
        function loadStandings() {
            const leagueId = document.getElementById('leagueSelect').value;
            if (leagueId) {
                window.location.href = 'standings?leagueId=' + leagueId;
            }
        }
        
        // Set selected league if viewing specific league
        <% if (league != null) { %>
            document.getElementById('leagueSelect').value = '<%= league.getLeagueId() %>';
        <% } %>
    </script>
</body>
</html>

