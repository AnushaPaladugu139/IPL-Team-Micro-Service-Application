package com.anu.service;

import java.util.List;

import com.anu.vo.IPLPlayerVO;

public interface IPLPlayerServiceInterface 
{
    public String registerPlayer(IPLPlayerVO player);
    public IPLPlayerVO findPlayerById(int id);
    public List<IPLPlayerVO> findAllPlayers();
}
