package org.example.hnk24cntt4ngothihoaiphuong005.repository;

import org.example.hnk24cntt4ngothihoaiphuong005.model.Attraction;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class AttractionRepository {

    private final List<Attraction> list = new ArrayList<>();

    private Long currentId = 1L;

    public List<Attraction> findAll() {
        return list;
    }

    public void save(Attraction a) {
        if (a.getId() == null) {
            a.setId(currentId++);
            list.add(a);
        } else {
            delete(a.getId());
            list.add(a);
        }
    }

    public Attraction findById(Long id) {
        return list.stream()
                .filter(a -> a.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void delete(Long id) {
        list.removeIf(a -> a.getId().equals(id));
    }
}
