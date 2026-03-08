package com.taskmaster.service;

import com.taskmaster.dto.TeamRequest;
import com.taskmaster.model.Team;
import com.taskmaster.model.User;
import com.taskmaster.repository.TeamRepository;
import com.taskmaster.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeamService {

    @Autowired
    private TeamRepository teamRepository;

    @Autowired
    private UserRepository userRepository;

    // Create a new team
    public Team createTeam(TeamRequest request, String ownerEmail) {
        User owner = userRepository.findByEmail(ownerEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Team team = new Team();
        team.setName(request.getName());
        team.setDescription(request.getDescription());
        team.setOwner(owner);
        team.getMembers().add(owner); // owner is also a member

        return teamRepository.save(team);
    }

    // Get all teams
    public List<Team> getAllTeams() {
        return teamRepository.findAll();
    }

    // Get team by ID
    public Team getTeamById(Long id) {
        return teamRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Team not found with id: " + id));
    }

    // Join an existing team
    public Team joinTeam(Long teamId, String userEmail) {
        Team team = getTeamById(teamId);
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Don't add if already a member
        boolean alreadyMember = false;
        for (User member : team.getMembers()) {
            if (member.getId().equals(user.getId())) {
                alreadyMember = true;
                break;
            }
        }

        if (!alreadyMember) {
            team.getMembers().add(user);
            teamRepository.save(team);
        }

        return team;
    }
}
