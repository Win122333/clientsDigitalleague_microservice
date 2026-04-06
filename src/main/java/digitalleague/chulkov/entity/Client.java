package digitalleague.chulkov.entity;

import digitalleague.chulkov.entity.enums.Gender;
import digitalleague.chulkov.entity.enums.Status;
import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;

@Entity
@Table(name = "client_account")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString
public class Client {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "full_name", nullable = false)
    private String fullName;
    @Column(name = "gender")
    @Enumerated(EnumType.STRING)
    private Gender gender;
    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private Status status;
    @Column(name = "create_dttm", nullable = false)
    private OffsetDateTime createDttm;
    @Column(name = "modify_dttm", nullable = false)
    private OffsetDateTime modifyDttm;
}
