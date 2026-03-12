package com.example.TennisProLive.model.Match;

import com.example.TennisProLive.model.Team.TeamSide;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "match_teams")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MatchTeam {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "match_id", nullable = false)
    private Match match;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 5)
    private TeamSide side;

    @Column(nullable = false)
    private Boolean isWinner = false;

    @OneToMany(mappedBy = "team", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MatchTeamPlayer> players = new ArrayList<>();
}
