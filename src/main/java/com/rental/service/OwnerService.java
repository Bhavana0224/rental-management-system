package com.rental.service;

import com.rental.model.Owner;
import com.rental.repository.OwnerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OwnerService {

    @Autowired
    private OwnerRepository ownerRepository;

    public List<Owner> getAllOwners() { return ownerRepository.findAll(); }
    public Owner getOwnerById(String id) { return ownerRepository.findById(id).orElse(null); }
    public Owner saveOwner(Owner owner) { return ownerRepository.save(owner); }
    public void deleteOwner(String id) { ownerRepository.deleteById(id); }
}
