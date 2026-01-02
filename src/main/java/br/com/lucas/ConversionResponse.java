package br.com.lucas;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ConversionResponse(
    Double conversion_rate, 
    String result
) {}
