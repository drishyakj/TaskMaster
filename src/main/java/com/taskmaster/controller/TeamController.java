package com.taskmaster.controller;

import com.taskmaster.dto.ApiResponse;
import com.taskmaster.dto.TeamRequest;
import com.taskmaster.model.Team;
import com.taskmaster.service.TeamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teams")
public class TeamController {

    @Autowired
    private TeamService teamService;

    // POST /api/teams - create a new team
    @PostMapping
    public ResponseEntity<ApiResponse> createTeam(@RequestBody TeamRequest request) {
        try {
            String email = SecurityContextHolder.getContext().getAuthentication().getName();
            Team team = teamService.createTeam(request, email);
            return ResponseEntity.ok(new ApiResponse(true, "Team created!", team));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, e.getMessage()));
        }
    }

    // GET /api/teams - list all teams
    @GetMapping
    public ResponseEntity<ApiResponse> getAllTeams() {
        List<Team> teams = teamService.getAllTeams();
        return ResponseEntity.ok(new ApiResponse(true, "Teams fetched", teams));
    }

    // GET /api/teams/{id} - get team details
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getTeam(@PathVariable Long id) {
        try {
            Team team = teamService.getTeamById(id);
            return ResponseEntity.ok(new ApiResponse(true, "Team found", team));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, e.getMessage()));
        }
    }

    // POST /api/teams/{id}/join - join a team
    @PostMapping("/{id}/join")
    public ResponseEntity<ApiResponse> joinTeam(@PathVariable Long id) {
        try {
            String email = SecurityContextHolder.getContext().getAuthentication().getName();
            Team team = teamService.joinTeam(id, email);
            return ResponseEntity.ok(new ApiResponse(true, "Joined team successfully!", team));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, e.getMessage()));
        }
    }
}
