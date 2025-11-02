package com.example.tp11.entity;

import org.springframework.data.rest.core.config.Projection;

@Projection(name = "clientDetails", types = Client.class)
public interface ClientProjection {
    public String  getName();
    public String getEmail();
}