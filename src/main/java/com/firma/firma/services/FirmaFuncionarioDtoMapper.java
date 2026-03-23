package com.firma.firma.services;

import java.time.temporal.ChronoUnit;

import org.springframework.stereotype.Component;

import com.firma.firma.dto.FirmaFuncionarioDto;
import com.firma.firma.dto.FirmaFuncionarioDto.EstadoFirma;
import com.firma.firma.entities.FirmasExpiracion;
import com.firma.firma.utils.FechaUtils;

@Component
public class FirmaFuncionarioDtoMapper {

    public FirmaFuncionarioDto getFirmaFuncionarioDto(FirmasExpiracion firmaExpiracion) {
        FirmaFuncionarioDto firmaFuncionarioDto = new FirmaFuncionarioDto();
        firmaFuncionarioDto.setId(firmaExpiracion.getId());
        firmaFuncionarioDto.setRut(firmaExpiracion.getRut());
        firmaFuncionarioDto.setNombre(firmaExpiracion.getNombre());
        firmaFuncionarioDto.setDv(firmaExpiracion.getDv());
        firmaFuncionarioDto.setEstadoFirma(getEstadoFirma(firmaExpiracion));
        firmaFuncionarioDto.setDiasRestantes(getDiasRestantes(firmaExpiracion));
        firmaFuncionarioDto.setFechaExpiracion(firmaExpiracion.getFechaExpiracion());
        return firmaFuncionarioDto;
    }

    private Long getDiasRestantes(FirmasExpiracion firmasExpiracion) {
        return firmasExpiracion.getFechaCreacion().until(firmasExpiracion.getFechaExpiracion(), ChronoUnit.DAYS);
    }

    private EstadoFirma getEstadoFirma(FirmasExpiracion firmasExpiracion) {
        return firmasExpiracion.getFechaExpiracion().isBefore(FechaUtils.getFechaActual()) ? EstadoFirma.VENCIDA
                : EstadoFirma.VIGENTE;
    }

}
