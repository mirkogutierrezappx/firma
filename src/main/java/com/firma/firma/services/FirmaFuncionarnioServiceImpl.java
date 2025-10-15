package com.firma.firma.services;


import org.springframework.stereotype.Service;

import com.firma.firma.dto.FirmaFuncionarioDto;
import com.firma.firma.entities.FirmasExpiracion;
import com.firma.firma.repositories.FirmaExpiracionRepository;

@Service
public class FirmaFuncionarnioServiceImpl implements FirmaFuncionarioService {

    private final FirmaExpiracionRepository firmaExpiracionRepository;
    private final FirmaFuncionarioDtoMapper firmaFuncionarioDtoMapper;

    public FirmaFuncionarnioServiceImpl(FirmaExpiracionRepository firmaExpiracionRepository,FirmaFuncionarioDtoMapper firmaFuncionarioDtoMapper) {
        this.firmaExpiracionRepository = firmaExpiracionRepository;
        this.firmaFuncionarioDtoMapper = firmaFuncionarioDtoMapper;
    }

    @Override
    public FirmaFuncionarioDto getFirmaFuncionario(Integer rut) {

        FirmasExpiracion firmaExpiracion = firmaExpiracionRepository.findByRut(rut).orElse(null);

        if (firmaExpiracion == null) {
            return null;
        }

        return firmaFuncionarioDtoMapper.getFirmaFuncionarioDto(firmaExpiracion);

    }

  

}
