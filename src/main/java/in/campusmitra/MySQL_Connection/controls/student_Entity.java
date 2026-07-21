package in.campusmitra.MySQL_Connection.controls;

import jakarta.persistence.*;

@Entity
@Table(name="user")
public class student_Entity {

    // ✅ Required by JPA
    public student_Entity() {}

    public student_Entity(String name) {
        this.name = name;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    public void setId(long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Column(name="name")
    private String name;
}
