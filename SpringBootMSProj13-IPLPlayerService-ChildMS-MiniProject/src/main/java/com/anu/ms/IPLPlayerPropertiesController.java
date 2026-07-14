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

import com.anu.client.IPLTeamServiceMSClient;
import com.anu.service.IPLPlayerServiceInterface;
import com.anu.vo.IPLPlayerVO;
import com.anu.vo.IPLTeamVO;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.extern.slf4j.Slf4j;


@RestController
@RequestMapping("/player-api")
@Slf4j
public class IPLPlayerPropertiesController 
{
	@Autowired
    private IPLPlayerServiceInterface playerService;
	@Autowired
    private IPLTeamServiceMSClient client;
	
	@PostMapping("/save")
	@CircuitBreaker(name="IPLPLAYER-SERVICE",fallbackMethod = "doFallbackForIPLTeam")
	public ResponseEntity<String> registerPlayer(@RequestBody IPLPlayerVO playerVo)
	{
		log.debug("registerPlayer begining");
		
		//get player team id
		int tid=playerVo.getTeam().getTeamid();
		log.debug("Team Id is gathered");
		
		//get IPLTeam object from target MS
		IPLTeamVO teamVo=client.getTeamById(tid); //microService intra communication
		log.debug("MS Intra Communication is taking place");
		
		//set team object to player object
		playerVo.setTeam(teamVo);
		log.debug("Team object is assigneg to player object");
		
		//use Service to save player and his team info
		String msg=playerService.registerPlayer(playerVo);
		log.debug("Service method is invoked");
		return new ResponseEntity<String>(msg,HttpStatus.CREATED);
	}
	
	@GetMapping("/find/{id}")
	public ResponseEntity<IPLPlayerVO> showPlayerById(@PathVariable int id)
	{
		//use service
		IPLPlayerVO playerVo=playerService.findPlayerById(id);
		return new ResponseEntity<IPLPlayerVO>(playerVo,HttpStatus.OK);
	}
	
	@GetMapping("/all")
	public ResponseEntity<List<IPLPlayerVO>> showAllPlayer()
	{
		//use service
		List<IPLPlayerVO> listVo=playerService.findAllPlayers();
		return new ResponseEntity<List<IPLPlayerVO>>(listVo,HttpStatus.OK);
	}
	
	//circuit breaker fallback method
	public ResponseEntity<String> doFallbackForIPLTeam(Exception e)
	{
		return new ResponseEntity<String>("Problem in IPLTeam Communication"+e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
