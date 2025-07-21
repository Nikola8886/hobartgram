package com.ey.esp.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "reactions")
public class Reaction {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Enumerated(EnumType.STRING)
	private ReactionType reactionType;

	@ManyToOne
	private User user;

	@ManyToOne
	private Post post;

	@ManyToOne
	private Comment comment;
}
