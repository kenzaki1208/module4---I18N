package org.example.demo_i18n.exercise.repository;

import org.example.demo_i18n.exercise.model.Customers;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ICustomersRepository extends JpaRepository<Customers, Long> {
    boolean findByEmail(String email);

    boolean existsByEmail(String email);
}
