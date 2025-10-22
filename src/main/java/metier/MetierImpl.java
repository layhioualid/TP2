package metier;

import dao.IDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("metier") // <- identifiant du bean
public class MetierImpl implements IMetier {
    @Autowired
    private IDao dao; // injection automatique

    @Override
    public double calcul() {
        return dao.getValue() * 2;
    }
}
