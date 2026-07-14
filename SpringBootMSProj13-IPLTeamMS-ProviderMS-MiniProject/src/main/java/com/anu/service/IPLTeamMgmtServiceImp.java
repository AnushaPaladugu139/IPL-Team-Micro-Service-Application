package com.anu.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.anu.advice.TeamNotFoundException;
import com.anu.entity.IPLTeam;
import com.anu.repository.IPLTeamRepository;
import com.anu.vo.IPLTeamVO;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class IPLTeamMgmtServiceImp implements IPLTeamServiceInterface
{
	@Autowired
	private IPLTeamRepository teamRepo;

	@Override
	public String registerIPLTeam(IPLTeamVO teamVo) 
	{
		log.debug("Converting Vo to Entity");
		IPLTeam teamEntity=new IPLTeam();
		teamEntity.setCreatedBy(System.getProperty("user.name"));
		BeanUtils.copyProperties(teamVo, teamEntity);
		log.info("registerIPLTeam method or service");
		int idVal=teamRepo.save(teamEntity).getTeamid();
		return "IPLTeam is saved with id value ::"+idVal;
	}

	@Override
	public List<IPLTeamVO> getAllTeams() 
	{
		log.info("getAllTeam method or service");
		Iterable<IPLTeam> listEntities=teamRepo.findAll();
		log.debug("Converting List of Entities to List of Vos");
		List<IPLTeamVO> listVo=new ArrayList<IPLTeamVO>();
		listEntities.forEach(entity->{
			IPLTeamVO teamVo=new IPLTeamVO();
			BeanUtils.copyProperties(entity, teamVo);
			listVo.add(teamVo);
		});
		return listVo;
	}

	@Override
	public IPLTeamVO getTeamById(int teamId) throws Exception 
	{
		log.info("getTeamById(-) method or service");
		IPLTeam teamEntity=teamRepo.findById(teamId).orElseThrow(()->new TeamNotFoundException("Invalid Team Id"));
		log.debug("Converting Entity object to VO object");
		IPLTeamVO teamVo=new IPLTeamVO();
		BeanUtils.copyProperties(teamEntity, teamVo);
		return teamVo;
	}

}
