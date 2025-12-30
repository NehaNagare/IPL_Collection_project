package com.tka.iplcontroller;

import java.util.List;
import com.tka.entity.Players;
import com.tka.iplservice.IplService;

public class IplController {

    private IplService service = new IplService();

    public List<Players> getAllPlayers() {
        System.out.println("Welcome to IPL Controller Module");
        return service.getAllPlayers();
    }

    public List<Players> getPlayersByName(String name) {
        return service.getPlayersByName(name);
    }

    public List<Players> getAllBowlers() {
        return service.getAllBowlers();
    }
    public List<Players> getPlayersByTeam(String teamName) {
        return service.getPlayersByTeam(teamName);
    }

}
