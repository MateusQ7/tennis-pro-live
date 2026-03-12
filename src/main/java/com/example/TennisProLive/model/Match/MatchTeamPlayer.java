package com.example.TennisProLive.model.Match;

import com.example.TennisProLive.model.Player.Player;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "match_team_players")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MatchTeamPlayer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "team_id", nullable = false)
    private MatchTeam team;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "player_id", nullable = false)
    private Player player;

}
