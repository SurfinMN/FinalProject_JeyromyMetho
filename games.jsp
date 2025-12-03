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
    <title>Games - Sports League</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
</head>
<body>
    <jsp:include page="navbar.jsp" />

    <div class="container mt-4">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h2><i class="fas fa-calendar-alt"></i> Games</h2>
            <% if (user.isAdmin()) { %>
                <a href="games?action=new" class="btn btn-primary">
                    <i class="fas fa-plus"></i> Schedule New Game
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
                    <div class="card-header">
                        <h5>All Games</h5>
                    </div>
                    <div class="card-body">
                        <div class="table-responsive">
                            <table class="table table-hover">
                                <thead>
                                    <tr>
                                        <th>Date</th>
                                        <th>Home Team</th>
                                        <th>Score</th>
                                        <th>Away Team</th>
                                        <th>Location</th>
                                        <th>Status</th>
                                        <th>Actions</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <% 
                                    List<com.sportsleague.model.Game> games = 
                                        (List<com.sportsleague.model.Game>) request.getAttribute("games");
                                    if (games != null && !games.isEmpty()) {
                                        for (com.sportsleague.model.Game game : games) {
                                    %>
                                        <tr>
                                            <td><%= game.getGameDate() %></td>
                                            <td><strong><%= game.getHomeTeamName() %></strong></td>
                                            <td>
                                                <% if (game.isCompleted()) { %>
                                                    <strong><%= game.getHomeScore() %> - <%= game.getAwayScore() %></strong>
                                                <% } else { %>
                                                    <span class="text-muted">TBD</span>
                                                <% } %>
                                            </td>
                                            <td><strong><%= game.getAwayTeamName() %></strong></td>
                                            <td><%= game.getLocation() != null ? game.getLocation() : "TBD" %></td>
                                            <td>
                                                <% if ("COMPLETED".equals(game.getStatus())) { %>
                                                    <span class="badge bg-success">Completed</span>
                                                <% } else if ("SCHEDULED".equals(game.getStatus())) { %>
                                                    <span class="badge bg-primary">Scheduled</span>
                                                <% } else { %>
                                                    <span class="badge bg-secondary"><%= game.getStatus() %></span>
                                                <% } %>
                                            </td>
                                            <td>
                                                <% if (!game.isCompleted() && (user.isAdmin() || user.isTeamManager())) { %>
                                                    <button type="button" class="btn btn-sm btn-success" 
                                                            data-bs-toggle="modal" 
                                                            data-bs-target="#scoreModal<%= game.getGameId() %>">
                                                        <i class="fas fa-edit"></i> Enter Score
                                                    </button>
                                                    
                                                    <!-- Score Entry Modal -->
                                                    <div class="modal fade" id="scoreModal<%= game.getGameId() %>" tabindex="-1">
                                                        <div class="modal-dialog">
                                                            <div class="modal-content">
                                                                <div class="modal-header">
                                                                    <h5 class="modal-title">Enter Game Scores</h5>
                                                                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                                                                </div>
                                                                <form action="games" method="POST">
                                                                    <input type="hidden" name="action" value="updateScore">
                                                                    <input type="hidden" name="gameId" value="<%= game.getGameId() %>">
                                                                    <div class="modal-body">
                                                                        <div class="mb-3">
                                                                            <label class="form-label"><%= game.getHomeTeamName() %> Score</label>
                                                                            <input type="number" class="form-control" name="homeScore" min="0" required>
                                                                        </div>
                                                                        <div class="mb-3">
                                                                            <label class="form-label"><%= game.getAwayTeamName() %> Score</label>
                                                                            <input type="number" class="form-control" name="awayScore" min="0" required>
                                                                        </div>
                                                                    </div>
                                                                    <div class="modal-footer">
                                                                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
                                                                        <button type="submit" class="btn btn-primary">Save Scores</button>
                                                                    </div>
                                                                </form>
                                                            </div>
                                                        </div>
                                                    </div>
                                                <% } %>
                                            </td>
                                        </tr>
                                    <% 
                                        }
                                    } else {
                                    %>
                                        <tr>
                                            <td colspan="7" class="text-center text-muted">No games found</td>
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

