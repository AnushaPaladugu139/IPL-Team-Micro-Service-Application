package com.anu.service;

import java.util.List;

import com.anu.vo.IPLTeamVO;

public interface IPLTeamServiceInterface 
{
	public String registerIPLTeam(IPLTeamVO teamVo);
	public List<IPLTeamVO> getAllTeams();
	public IPLTeamVO getTeamById(int teamId)throws Exception;

}
