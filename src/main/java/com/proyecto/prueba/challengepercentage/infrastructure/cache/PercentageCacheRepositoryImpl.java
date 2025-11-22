package com.proyecto.prueba.challengepercentage.infrastructure.cache;

import com.proyecto.prueba.challengepercentage.domain.repository.PercentageCacheRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Component
public class PercentageCacheRepositoryImpl implements PercentageCacheRepository {

    private static final long TTL_MILLISECONDS = 30 * 60 * 1000;

    private final ConcurrentHashMap<String, CacheEntry> cache = new ConcurrentHashMap<>();


    @Override
    public void savePercentage(Double percentage) {

        log.info("[CACHE] Guardando porcentaje en cache: {}", percentage);
        cache.put("percentage", new CacheEntry(percentage, Instant.now()));

    }

    @Override
    public Optional<Double> getPercentage() {
        CacheEntry entry = cache.get("percentage");

        if (entry == null) {
            log.warn("[CACHE] No existe porcentaje en cache");
            return Optional.empty();
        }

        if (isExpired(entry.timestamp())) {
            log.warn("[CACHE] Porcentaje expirado en cache");
            cache.remove("percentage");
            return Optional.empty();
        }

        log.info("[CACHE] Recuperando porcentaje de cache: {}", entry.value());
        return Optional.of(entry.value());
    }

    private boolean isExpired(Instant timestamp) {
        long age = Instant.now().toEpochMilli() - timestamp.toEpochMilli();
        return age > TTL_MILLISECONDS;
    }

    private record CacheEntry(Double value, Instant timestamp) {}
}
