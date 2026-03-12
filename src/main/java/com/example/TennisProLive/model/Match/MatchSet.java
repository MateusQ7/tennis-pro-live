package com.example.TennisProLive.model.Match;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "match_sets")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MatchSet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "match_id", nullable = false)
    private Match match;

    @Column(nullable = false)
    private Integer setNumber;

    @Column(nullable = false)
    private Integer teamAGames;

    @Column(nullable = false)
    private Integer teamBGames;

    @Column
    private Integer tiebreakA;

    @Column
    private Integer tiebreakB;
}
