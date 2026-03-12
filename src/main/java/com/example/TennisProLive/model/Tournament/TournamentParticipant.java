package com.example.TennisProLive.model.Tournament;

import com.example.TennisProLive.model.Player.Player;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tournament_participants")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TournamentParticipant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "tournament_id", nullable = false)
    private Tournament tournament;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "player_id", nullable = false)
    private Player player;

    @Column
    private Integer seed;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TournamentParticipantStatus status;
}
