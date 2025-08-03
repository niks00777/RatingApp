package com.ms.User.Service.entities;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.springframework.boot.autoconfigure.domain.EntityScan;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "micro_users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

@ApiModel(description = "User model information")
public class User {
    @Id
    @Column(name = "ID")
    @ApiModelProperty
    private String userId;

    @NotBlank
    @NotNull
    @NotEmpty
    @Size(min = 3,max = 12)
    @Column(length = 15,nullable = false)

    @ApiModelProperty
    private String name;
    @Column

    @Email
    @ApiModelProperty
    private String email;

    private String password;
    @ApiModelProperty
    private String about;

    @Transient
    private List<Rating> ratings = new ArrayList<>();

}
