package business.logic;

import model.Casa;
import model.Client;
import java.util.List;

public class Scheduler {
    private final List<Casa> cozi;
    private final ClientStrategy strategy;

    public Scheduler(List<Casa> cozi) {
        this.cozi = cozi;
        this.strategy = new ShortestQueueStrategy();
    }

    public void dispatchClient(Client client) {
        strategy.addClient(cozi, client);
    }

    public List<Casa> getCozi() {
        return cozi;
    }
}