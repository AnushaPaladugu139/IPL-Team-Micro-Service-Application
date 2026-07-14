package com.anu.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.anu.advice.PlayerNotFoundException;
import com.anu.entity.IPLPlayer;
import com.anu.entity.IPLTeam;
import com.anu.repository.IPLPlayerRepository;
import com.anu.repository.IPLTeamRepository;
import com.anu.vo.IPLPlayerVO;
import com.anu.vo.IPLTeamVO;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class IPLPlayerServiceImplements implements IPLPlayerServiceInterface 
{
	@Autowired
	private IPLPlayerRepository playerRepo;
	@Autowired
	private IPLTeamRepository teamRepo;

	@Override
	@Transactional(propagation = Propagation.REQUIRED)
	public String registerPlayer(IPLPlayerVO player) 
	{
		log.info("registerPlayer(-) method");
		log.debug("Converting VO obj to Entity object");
		IPLPlayer playerEntity=new IPLPlayer();
		BeanUtils.copyProperties(player, playerEntity);
		IPLTeamVO teamVo=player.getTeam();
		IPLTeam teamEntity=teamRepo.findById(teamVo.getTeamid()).orElseThrow(()->new IllegalArgumentException("Invalid Team id"));
		BeanUtils.copyProperties(teamVo, teamEntity);
		playerEntity.setTeam(teamEntity);
		int idVal=playerRepo.save(playerEntity).getPid();
		return "Player is registered with the id ::"+idVal;
	}

	@Override
	public IPLPlayerVO findPlayerById(int id)
	{
		log.info("findPlayerById(-) method");
		Optional<IPLPlayer> opt=playerRepo.findById(id);
		if(opt.isPresent())
		{
			log.info("findPlayerById(-)--player found and returned");
			IPLPlayer playerEntity=opt.get();
			IPLTeam teamEntity=playerEntity.getTeam();
			log.debug("copy Entity object to Vo Class Object");
			IPLPlayerVO playerVo=new IPLPlayerVO();
			IPLTeamVO teamVo=new IPLTeamVO();
			BeanUtils.copyProperties(teamEntity, teamVo);
			BeanUtils.copyProperties(playerEntity, playerVo);
			playerVo.setTeam(teamVo);
			return playerVo;
		}
		log.error("Problem in finding the player");
		throw new PlayerNotFoundException("Player not found");
		
	}

	@Override
	public List<IPLPlayerVO> findAllPlayers() 
	{
		log.info("findAllPlayer() method");
		List<IPLPlayer> listPlayerEntities=playerRepo.findAll();
		log.debug("copying list of Entities to list of Vos");
		List<IPLPlayerVO> listPlayerVo=new ArrayList<IPLPlayerVO>();
		listPlayerEntities.forEach(playerEntity->{
			IPLTeam teamEntity=playerEntity.getTeam();
			IPLTeamVO teamVO=new IPLTeamVO();
			IPLPlayerVO playerVo=new IPLPlayerVO();
			BeanUtils.copyProperties(teamEntity, teamVO);
			BeanUtils.copyProperties(playerEntity, playerVo);
			playerVo.setTeam(teamVO);
			listPlayerVo.add(playerVo);
		});
		return listPlayerVo;
	}

}
