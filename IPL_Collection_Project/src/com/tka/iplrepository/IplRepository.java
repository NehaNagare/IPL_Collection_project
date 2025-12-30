package com.tka.iplrepository;

import java.util.ArrayList;
import java.util.List;
import com.tka.entity.Players;

public class IplRepository {

    public List<Players> getAllPlayers() {

        System.out.println("Welcome to IPL Repository Module");

        List<Players> allplayers = new ArrayList<>();

        allplayers.add(new Players(1, 7, "MS Dhoni", 1, "CSK"));
        allplayers.add(new Players(2, 18, "Virat Kohli", 0, "RCB"));
        allplayers.add(new Players(3, 45, "Rohit Sharma", 0, "MI"));
        allplayers.add(new Players(4, 12, "Yuvraj Singh", 111, "PBKS"));
        allplayers.add(new Players(5, 33, "Hardik Pandya", 75, "MI"));
        allplayers.add(new Players(6, 17, "AB de Villiers", 0, "RCB"));
        allplayers.add(new Players(7, 10, "Sachin Tendulkar", 0, "MI"));
        allplayers.add(new Players(8, 99, "Jasprit Bumrah", 145, "MI"));
        allplayers.add(new Players(9, 93, "Ben Stokes", 120, "RR"));
        allplayers.add(new Players(10, 63, "Suryakumar Yadav", 0, "MI"));
        allplayers.add(new Players(11, 77, "Shubman Gill", 0, "GT"));
        allplayers.add(new Players(12, 55, "Ravindra Jadeja", 180, "CSK"));
        allplayers.add(new Players(13, 19, "KL Rahul", 0, "LSG"));
        allplayers.add(new Players(14, 90, "Bhuvneshwar Kumar", 170, "SRH"));
        allplayers.add(new Players(15, 8, "Ravichandran Ashwin", 190, "RR"));


        return allplayers;
    }
}
