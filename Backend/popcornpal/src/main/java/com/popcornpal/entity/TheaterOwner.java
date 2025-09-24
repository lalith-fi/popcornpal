package com.popcornpal.entity;

import com.popcornpal.api.TheaterOwnerAPI;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Entity
@Table(name = "THEATER_OWNER")
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class TheaterOwner extends User implements TheaterOwnerAPI {

    @OneToMany(mappedBy = "owner", cascade = CascadeType.ALL)
    private List<Theater> theaters;
}
