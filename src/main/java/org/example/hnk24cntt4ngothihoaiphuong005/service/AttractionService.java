package org.example.hnk24cntt4ngothihoaiphuong005.service;

import org.example.hnk24cntt4ngothihoaiphuong005.model.Attraction;
import org.example.hnk24cntt4ngothihoaiphuong005.repository.AttractionRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AttractionService {

    private final AttractionRepository repo;

    public AttractionService(AttractionRepository repo) {
        this.repo = repo;
    }

    public List<Attraction> getAll() {
        return repo.findAll() != null ? repo.findAll() : new ArrayList<>();
    }

    public void save(Attraction a) {
        repo.save(a);
    }

    public Attraction getById(Long id) {
        return repo.findById(id);
    }

    public void delete(Long id) {
        repo.delete(id);
    }

    public List<Attraction> search(String keyword) {
        return repo.findAll().stream()
                .filter(a -> a.getName().toLowerCase().contains(keyword.toLowerCase())
                        || a.getLocation().toLowerCase().contains(keyword.toLowerCase()))
                .toList();
    }
}