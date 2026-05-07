package com.example.demo.repository.shipping;

import com.example.demo.model.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {

    Optional<Address> findByStreetAndCityAndStateAndZipCode(String street, String city, String state, String zipCode);

    List<Address> findByCity(String city);

    List<Address> findByState(String state);

    List<Address> findByZipCode(String zipCode);

    boolean existsByStreetAndCityAndStateAndZipCode(String street, String city, String state, String zipCode);
}