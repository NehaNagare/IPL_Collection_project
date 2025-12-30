package com.tka.ipluser;

import java.util.List;
import com.tka.entity.Players;
import com.tka.iplcontroller.IplController;

public class IplUser {

    public static void main(String[] args) {

        System.out.println("Welcome to IPL User Module\n");

        IplController controller = new IplController();

        // 🔹 All Players
        System.out.println("ALL PLAYERS:");
        List<Players> allplayers = controller.getAllPlayers();
        for (Players p : allplayers) {
            System.out.println(p.getP_name());
        }

        // 🔹 Search By Name
        System.out.println("\nPLAYER SEARCH (Rohit):");
        List<Players> playersByName = controller.getPlayersByName("Rohit");
        for (Players p : playersByName) {
            System.out.println(p.getP_name());
        }

        // 🔹 All Bowlers
        System.out.println("\nALL BOWLERS:");
        List<Players> bowlers = controller.getAllBowlers();
        for (Players p : bowlers) {
            System.out.println(p.getP_name());
        }
        System.out.println("\nMI TEAM PLAYERS:");
        List<Players> miPlayers = controller.getPlayersByTeam("MI");

        for (Players p : miPlayers) {
            System.out.println(p.getP_name());
        }


    }
}
