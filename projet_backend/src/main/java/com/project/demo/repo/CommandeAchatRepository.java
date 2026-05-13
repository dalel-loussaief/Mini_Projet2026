package com.project.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.demo.entity.CommandeAchat;


public interface CommandeAchatRepository extends JpaRepository<CommandeAchat, Long>{

}
