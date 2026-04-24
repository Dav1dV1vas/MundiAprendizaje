package ec.edu.espoch.mundiaprendizaje.service;

import ec.edu.espoch.mundiaprendizaje.dao.ResultDao;
import ec.edu.espoch.mundiaprendizaje.model.Result;
import ec.edu.espoch.mundiaprendizaje.model.Topic;

import java.time.Instant;
import java.util.List;

public final class ResultService {
    private final ResultDao resultDao = new ResultDao();

    public void save(int userId, Topic topic, boolean correct, int points, String details) {
        Result r = new Result(0, userId, topic, correct, points, details, Instant.now().toString());
        resultDao.insert(r);
    }

    public List<Result> recent(int userId, int limit) {
        return resultDao.recentForUser(userId, limit);
    }

    public ResultDao.Stats stats(int userId) {
        return resultDao.statsForUser(userId);
    }
}
