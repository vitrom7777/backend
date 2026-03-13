package de.upteams.carrental.mail.confirmation.code;

import de.upteams.carrental.user.entity.AppUser;
import de.upteams.carrental.utils.BaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

import static de.upteams.carrental.utils.EntityUtil.getIdForToString;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "confirm_code")
public class ConfirmationCode extends BaseEntity {

    @Setter
    @NotNull
    @Column(name = "expired", nullable = false)
    private LocalDateTime expired;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false, updatable = false)
    private AppUser user;


    public ConfirmationCode(LocalDateTime expired, AppUser user) {
        this.expired = expired;
        this.user = user;
    }

    @Override
    public String toString() {
        return "ConfirmationCode{" +
                "code=" + id +
                ", expired=" + expired +
                ", appUserId=" + getIdForToString(user) +
                '}';
    }
}
