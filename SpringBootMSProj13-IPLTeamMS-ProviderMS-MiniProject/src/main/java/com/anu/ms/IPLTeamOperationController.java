package com.anu.ms;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.anu.service.IPLTeamServiceInterface;
import com.anu.vo.IPLTeamVO;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/team-api")
@Slf4j
public class IPLTeamOperationController 
{
	@Autowired
	private IPLTeamServiceInterface teamService;
	
	@PostMapping("/register")
	public ResponseEntity<String> registerTeam(@RequestBody IPLTeamVO teamVo)throws Exception
	{
		//use service
		String resultMsg=teamService.registerIPLTeam(teamVo);
		log.info("register team method  RestControoler");
		return new ResponseEntity<String>(resultMsg,HttpStatus.CREATED);
	}
	
	@GetMapping("/all")
	public ResponseEntity<List<IPLTeamVO>> showAllTeams()throws Exception
	{
		//use service
		List<IPLTeamVO> list=teamService.getAllTeams();
		log.info("showAllTeam() methods  RestController");
		return new ResponseEntity<List<IPLTeamVO>>(list,HttpStatus.OK);
	}
	
	@GetMapping("/find/{id}")
	public ResponseEntity<IPLTeamVO> showTeamById(@PathVariable int id)throws Exception
	{
		//use service
		IPLTeamVO teamVo=teamService.getTeamById(id);
		log.info("ShowBY TeamId(-) method  Controller");
		return new ResponseEntity<IPLTeamVO>(teamVo,HttpStatus.OK);
	}
}
