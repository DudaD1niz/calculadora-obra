package com.example.calculadora.service;

import com.example.calculadora.dto.ArestaRequest;
import com.example.calculadora.dto.ConcretoRequest;
import com.example.calculadora.dto.ConcretoResponse;
import com.example.calculadora.dto.TijoloRequest;
import com.example.calculadora.dto.TijoloResponse;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class MaterialService {

    public ConcretoResponse calcularVolumeConcreto(ConcretoRequest request) {
        BigDecimal volumeFinal = BigDecimal.ZERO;

        for (ArestaRequest parede : request.getArestas()) {
            BigDecimal comprimento = BigDecimal.valueOf(parede.getComprimento());
            BigDecimal largura = BigDecimal.valueOf(parede.getEspessura());
            BigDecimal altura = BigDecimal.valueOf(request.getAlturaViga());

            BigDecimal volumeParede = comprimento.multiply(largura).multiply(altura);
            volumeFinal = volumeFinal.add(volumeParede);
        }

        return new ConcretoResponse(
                volumeFinal.setScale(2, RoundingMode.HALF_UP),
                request.getArestas().size(),
                "Cálculo do volume de concreto realizado com sucesso."
        );
    }

    public TijoloResponse calcularQuantidadeTijolos(TijoloRequest request) {
        BigDecimal areaBruta = BigDecimal.ZERO;
        BigDecimal areaDescontos = BigDecimal.ZERO;

        for (ArestaRequest parede : request.getArestas()) {
            BigDecimal areaParede = BigDecimal.valueOf(parede.getComprimento())
                    .multiply(BigDecimal.valueOf(parede.getAlturaParede()));

            areaBruta = areaBruta.add(areaParede);

            if (parede.isPossuiPorta()) {
                BigDecimal areaPorta = BigDecimal.valueOf(parede.getAlturaPorta())
                        .multiply(BigDecimal.valueOf(parede.getLarguraPorta()));
                areaDescontos = areaDescontos.add(areaPorta);
            }

            if (parede.isPossuiJanela()) {
                BigDecimal areaJanela = BigDecimal.valueOf(parede.getAlturaJanela())
                        .multiply(BigDecimal.valueOf(parede.getLarguraJanela()));
                areaDescontos = areaDescontos.add(areaJanela);
            }
        }

        BigDecimal areaLiquida = areaBruta.subtract(areaDescontos);

        BigDecimal areaTijolo = BigDecimal.valueOf(request.getAlturaTijolo())
                .multiply(BigDecimal.valueOf(request.getLarguraTijolo()));

        int quantidadeSemPerda = areaLiquida
                .divide(areaTijolo, 0, RoundingMode.CEILING)
                .intValue();

        BigDecimal percentual = BigDecimal.valueOf(request.getPercentualPerda())
                .divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP);

        int quantidadeComPerda = BigDecimal.valueOf(quantidadeSemPerda)
                .multiply(BigDecimal.ONE.add(percentual))
                .setScale(0, RoundingMode.CEILING)
                .intValue();

        return new TijoloResponse(
                areaBruta.setScale(2, RoundingMode.HALF_UP),
                areaLiquida.setScale(2, RoundingMode.HALF_UP),
                areaDescontos.setScale(2, RoundingMode.HALF_UP),
                quantidadeSemPerda,
                quantidadeComPerda,
                "Cálculo da quantidade de tijolos realizado com sucesso."
        );
    }
}