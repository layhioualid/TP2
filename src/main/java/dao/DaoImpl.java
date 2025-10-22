package dao;

import org.springframework.stereotype.Component;

@Component("dao") // <- identifiant du bean DAO
public class DaoImpl implements IDao {
    @Override
    public double getValue() {
        return 100.0;
    }
}
