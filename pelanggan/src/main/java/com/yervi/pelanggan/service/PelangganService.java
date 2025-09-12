package com.yervi.pelanggan.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.yervi.pelanggan.model.Pelanggan;
import com.yervi.pelanggan.repository.PelangganRepository;
import org.springframework.web.client.RestTemplate;


@Service
public class PelangganService {
    @Autowired
    private PelangganRepository pelangganRepository;

    @Autowired
    private RestTemplate restTemplate;

    public List<Pelanggan> getAllPelanggans() {
        return pelangganRepository.findAll();
    }
    public Pelanggan getPelangganById(Long id) {
        return pelangganRepository.findById(id).orElse(null);
    }
    public Pelanggan createPelanggan(Pelanggan pelanggan) {
        return pelangganRepository.save(pelanggan);
    }
    public void deletePelanggan(Long id) {
        pelangganRepository.deleteById(id);
    }
}




