package ec.edu.espoch.mundiaprendizaje.service;

import ec.edu.espoch.mundiaprendizaje.dao.ResultDao;

public final class StatsService {
    private final ResultDao resultDao = new ResultDao();

    public ResultDao.Stats statsForUser(int userId) {
        return resultDao.statsForUser(userId);
    }
}
