package com.ecommerse.db_connectivity.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Tab extends BaseEntity{
    @Column(length = 50)
    private String tabName;
    @Column(length = 50)
    private String apiBaseUrl;
}
