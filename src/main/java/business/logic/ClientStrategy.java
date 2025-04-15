package business.logic;

import model.Casa;
import model.Client;
import java.util.List;

public interface ClientStrategy {
    void addClient(List<Casa> cozi, Client c);
}