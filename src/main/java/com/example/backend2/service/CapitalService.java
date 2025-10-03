    package com.example.backend2.service;

    import com.example.backend2.model.Capital;
    import com.example.backend2.repository.ICapitalRepository;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.stereotype.Service;

    import java.util.Optional;

    @Service
    public class CapitalService implements ICapitalService {
        @Autowired
        private ICapitalRepository countryRepository;

        @Override
        public Capital save(Capital capital) {
            return countryRepository.save(capital);
        }

        @Override
        public Iterable<Capital> findAll() {
            return countryRepository.findAll();
        }

        @Override
        public void delete(Long id) {
            countryRepository.deleteById(id);
        }

        @Override
        public Optional<Capital> findById(Long id) {
            return countryRepository.findById(id);
        }
    }
