package com.flashsale.shopping.entity;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity(name = "users")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String email;
    private String fullname;
    private String address;
    private String status;
    private LocalDateTime created_date;
    private LocalDateTime updated_date;

    @OneToMany(mappedBy = "user")
    private List<OrderEntity> listOrders;
}
