package com.tka.iplservice;

import java.util.ArrayList;
import java.util.List;
import com.tka.entity.Players;
import com.tka.iplrepository.IplRepository;

public class IplService {

    private IplRepository repo = new IplRepository();

    // 🔹 Get All Players
    public List<Players> getAllPlayers() {

        System.out.println("Welcome to IPL Service Module");
        return repo.getAllPlayers();
    }

    // 🔹 Get Players By Name
    public List<Players> getPlayersByName(String name) {

        List<Players> result = new ArrayList<>();

        for (Players p : repo.getAllPlayers()) {
            if (p.getP_name().toLowerCase().contains(name.toLowerCase())) {
                result.add(p);
            }
        }
        return result;
    }

    // 🔹 Get All Bowlers
    public List<Players> getAllBowlers() {

        List<Players> bowlers = new ArrayList<>();

        for (Players p : repo.getAllPlayers()) {
            if (p.getWickets() > 0) {
                bowlers.add(p);
            }
        }
        return bowlers;
    }
    
    public List<Players> getPlayersByTeam(String teamName) {

        List<Players> result = new ArrayList<>();

        for (Players p : repo.getAllPlayers()) {
            if (p.getTname().equalsIgnoreCase(teamName)) {
                result.add(p);
            }
        }
        return result;
    }

}
