package com.mycompany.lostfoundproject.repository;

import com.mycompany.lostfoundproject.model.ModelLostFound;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LostFoundRepository extends JpaRepository<ModelLostFound, Integer> {

}