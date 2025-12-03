<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.sportsleague.model.User" %>
<%@ page import="java.util.List" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login");
        return;
    }
    if (!user.isAdmin()) {
        response.sendRedirect("games?error=Only administrators can schedule games");
        return;
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Schedule Game - Sports League</title>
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
                        <h4><i class="fas fa-calendar-plus"></i> Schedule New Game</h4>
                    </div>
                    <div class="card-body">
                        <% if (request.getParameter("error") != null) { %>
                            <div class="alert alert-danger">
                                <%= request.getParameter("error") %>
                            </div>
                        <% } %>

                        <form action="games" method="POST">
                            <input type="hidden" name="action" value="create">

                            <div class="mb-3">
                                <label for="leagueId" class="form-label">League</label>
                                <select class="form-select" id="leagueId" name="leagueId" required onchange="loadTeams()">
                                    <option value="">Select a league</option>
                                    <% 
                                    List<com.sportsleague.model.League> leagues = 
                                        (List<com.sportsleague.model.League>) request.getAttribute("leagues");
                                    if (leagues == null) {
                                        leagues = new java.util.ArrayList<>();
                                    }
                                    for (com.sportsleague.model.League league : leagues) {
                                    %>
                                        <option value="<%= league.getLeagueId() %>">
                                            <%= league.getFullName() %>
                                        </option>
                                    <% } %>
                                </select>
                            </div>

                            <div class="mb-3">
                                <label for="homeTeamId" class="form-label">Home Team</label>
                                <select class="form-select" id="homeTeamId" name="homeTeamId" required>
                                    <option value="">Select home team</option>
                                </select>
                            </div>

                            <div class="mb-3">
                                <label for="awayTeamId" class="form-label">Away Team</label>
                                <select class="form-select" id="awayTeamId" name="awayTeamId" required>
                                    <option value="">Select away team</option>
                                </select>
                            </div>

                            <div class="mb-3">
                                <label for="gameDate" class="form-label">Game Date & Time</label>
                                <input type="datetime-local" class="form-control" id="gameDate" name="gameDate" required>
                            </div>

                            <div class="mb-3">
                                <label for="location" class="form-label">Location (Optional)</label>
                                <input type="text" class="form-control" id="location" name="location" placeholder="e.g., Main Field, Court 1">
                            </div>

                            <div class="d-grid gap-2">
                                <button type="submit" class="btn btn-primary">Schedule Game</button>
                                <a href="games" class="btn btn-secondary">Cancel</a>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <script>
        function loadTeams() {
            const leagueId = document.getElementById('leagueId').value;
            if (!leagueId) {
                document.getElementById('homeTeamId').innerHTML = '<option value="">Select home team</option>';
                document.getElementById('awayTeamId').innerHTML = '<option value="">Select away team</option>';
                return;
            }
            
            // In a real application, you would fetch teams via AJAX
            // For now, we'll use a simple approach - teams will be loaded server-side
            window.location.href = 'games?action=new&leagueId=' + leagueId;
        }
    </script>
</body>
</html>

