package com.emsi.tp_graphql.repo;

import com.emsi.tp_graphql.entity.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EtudiantRepository extends JpaRepository<Etudiant,Long> {

}
