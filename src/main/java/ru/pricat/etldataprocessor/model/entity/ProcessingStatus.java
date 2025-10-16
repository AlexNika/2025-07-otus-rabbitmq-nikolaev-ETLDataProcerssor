package ru.pricat.etldataprocessor.model.entity;

public enum ProcessingStatus {
    RECEIVED,
    QUEUED,
    PROCESSING,
    COMPLETED,
    FAILED
}