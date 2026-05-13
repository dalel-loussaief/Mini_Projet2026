package com.project.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.demo.entity.CommandeAchat;
import com.project.demo.repo.CommandeAchatRepository;
@Service
public class CommandeAchatServiceImpl  implements CommandeAchatService {
	@Autowired 
	 CommandeAchatRepository commandeAchatRepository;
	@Override
	public CommandeAchat saveCommandeAchat(CommandeAchat c) {
		return commandeAchatRepository.save(c);
	}

	@Override
	public CommandeAchat updateCommandeAchat(CommandeAchat c) {
		return commandeAchatRepository.save(c);

	}

	@Override
	public void deleteCommandeAchat(CommandeAchat c) {
		commandeAchatRepository.delete(c);
		
	}

	@Override
	public void deleteCommandeAchatById(Long id) {
		commandeAchatRepository.deleteById(id);
		
	}

	@Override
	public CommandeAchat getCommandeAchat(Long id) {
		return  commandeAchatRepository.findById(id).get();
	}

	@Override
	public List<CommandeAchat> getAllCommandeAchat() {
		return commandeAchatRepository.findAll();
	}

}
