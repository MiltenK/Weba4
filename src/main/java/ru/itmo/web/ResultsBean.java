package ru.itmo.web;
import java.time.Instant;
import java.util.*;
import org.springframework.stereotype.Component;
@Component
public class ResultsBean {
    private final List<PointResult> results = new ArrayList<>();
    private long nextId;
    private Instant lastCleared;
    public synchronized void add(double x, double y, double r) {
        results.add(0, new PointResult(++nextId,x,y,r,AreaChecker.isHit(x,y,r)));
    }
    public synchronized List<PointResult> getResults() { return List.copyOf(results); }
    public synchronized void clear() { results.clear(); lastCleared=Instant.now(); }
    public synchronized Map<String,Object> statistics() {
        long hits=results.stream().filter(PointResult::isHit).count();
        return Map.of("total",results.size(),"hits",hits,"misses",results.size()-hits,
            "lastCleared",lastCleared==null ? "Не выполнялась" : lastCleared.toString());
    }
}
