package ru.netology.shcherbenko;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Хранит записи в памяти и предоставляет CRUD-операции. */
public class CarbonEmissionRepository {
    private final Map<String, CarbonEmission> records = new LinkedHashMap<>();

    /** Добавляет запись; повторный идентификатор считается ошибкой. */
    public void create(CarbonEmission emission) {
        if (records.containsKey(emission.getId())) {
            throw new IllegalArgumentException("Запись уже существует: " + emission.getId());
        }
        records.put(emission.getId(), emission);
    }

    /** Находит запись по идентификатору или возвращает null. */
    public CarbonEmission findById(String id) {
        return records.get(id);
    }

    /** Заменяет существующую запись с таким же идентификатором. */
    public void update(String id, CarbonEmission emission) {
        if (!records.containsKey(id)) {
            throw new IllegalArgumentException("Нельзя обновить отсутствующую запись: " + id);
        }
        records.put(id, emission);
    }

    /** Удаляет запись и возвращает true, если она существовала. */
    public boolean delete(String id) {
        return records.remove(id) != null;
    }

    /** Возвращает копию списка всех сохранённых записей. */
    public List<CarbonEmission> findAll() {
        return new ArrayList<>(records.values());
    }

    /** Возвращает количество записей в хранилище. */
    public int size() {
        return records.size();
    }
}
