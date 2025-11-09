package com.emsi.tp_graphql.dto;

import com.emsi.tp_graphql.Enumeration.Genre;

public record EtudiantDTO(
        String nom,
        String prenom,
        Genre genre,
        Long centreId
) { }
