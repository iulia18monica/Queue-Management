package business.logic;

import model.Client;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Generator {
    public static List<Client> generateClients(int n, int minArrival, int maxArrival, int minService, int maxService) {
        List<Client> clients = new ArrayList<>();
        Random rand = new Random();
        for (int i = 1; i <= n; i++) {
            int arrival = rand.nextInt(maxArrival - minArrival + 1) + minArrival;
            int service = rand.nextInt(maxService - minService + 1) + minService;
            clients.add(new Client(i, arrival, service));
        }
        clients.sort((c1, c2) -> Integer.compare(c1.getArrivalTime(), c2.getArrivalTime()));
        return clients;
    }
}
