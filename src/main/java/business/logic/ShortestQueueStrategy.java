package business.logic;

import model.Casa;
import model.Client;
import java.util.List;

public class ShortestQueueStrategy implements ClientStrategy {
    @Override
    public void addClient(List<Casa> cozi, Client client) {
        Casa best = null;
        int minTime = Integer.MAX_VALUE;
        for (Casa casa : cozi) {
            int time = casa.getTotalServiceTime();
            if (time < minTime) {
                minTime = time;
                best = casa;
            }
        }

        if (best != null) {
            best.addClient(client);
        }
    }
}