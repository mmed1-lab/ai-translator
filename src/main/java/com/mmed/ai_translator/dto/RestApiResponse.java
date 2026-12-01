package com.mmed.ai_translator.dto;

public record RestApiResponse<T> (boolean status, String message, T data) {}
