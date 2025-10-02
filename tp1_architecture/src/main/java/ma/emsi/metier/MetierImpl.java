package ma.emsi.metier;

import ma.emsi.dao.IDao;

public class MetierImpl implements IMetier{
    public IDao dao;

    public void setDao(IDao dao) {
        this.dao = dao;
    }
    @Override
    public double calcul() {
        return dao.getValue() * 2;
    }
}
