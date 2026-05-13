package com.project.demo.service;

import java.util.List;

import com.project.demo.entity.CommandeAchat;

public interface CommandeAchatService {
	CommandeAchat saveCommandeAchat(CommandeAchat c); 
	CommandeAchat updateCommandeAchat(CommandeAchat c); 
	  void deleteCommandeAchat(CommandeAchat c); 
	  void deleteCommandeAchatById(Long id); 
	  CommandeAchat getCommandeAchat(Long id); 
	  List<CommandeAchat> getAllCommandeAchat();
}
