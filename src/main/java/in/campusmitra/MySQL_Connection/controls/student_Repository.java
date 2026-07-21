package in.campusmitra.MySQL_Connection.controls;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface student_Repository extends JpaRepository<student_Entity,Long> {

}
