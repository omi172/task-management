import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password; // store bcrypt hash only

    @Column(updatable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;

    private HashSet<String> hashKey;
    public User(int id,String name,Stirng email,String password,String hashKey){
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        hashKey = new HashSet<>();
    }
    public String getHashKey() {
        return this.id + this.name + this.email + this.password;
    }
    public String getUserId() {
        return this.id;
    }
    public String getUserName() {
        return this.name;
    }
    public String getUserEmail() {
        return this.email;
    }
    public String getUserPassword() {
        return this.password;
    }
}