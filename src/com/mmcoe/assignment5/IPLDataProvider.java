package com.mmcoe.assignment5;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class IPLDataProvider {

    public static void loadTeams(IPLService service) {

        try {
            Map<String, List<Player>> dataMap = Files.lines(
                    Paths.get("src/com/mmcoe/assignment5/ipl-data.csv"))
                    .skip(1)
                    .map(line -> line.split(","))
                    .collect(Collectors.groupingBy(
                            row -> row[0],
                            Collectors.mapping(
                                    row -> new Player(
                                            row[1],
                                            Integer.parseInt(row[2]),
                                            row[3],
                                            row[4],
                                            Double.parseDouble(row[5])),
                                    Collectors.toList())));

            dataMap.forEach((teamName, squad) ->
                    service.registerTeam(new Team(teamName), squad));

        } catch (IOException e) {
            System.out.println("Unable to load IPL data.");
        }
    }
}