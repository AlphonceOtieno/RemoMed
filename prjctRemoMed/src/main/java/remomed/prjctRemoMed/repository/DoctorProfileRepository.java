package remomed.prjctRemomed.repository;

import remomed.prjctRemomed.model.DoctorProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DoctorProfileRepository extends JpaRepository<DoctorProfile, Long> {
    // Basic CRUD (Save, FindById, Delete) is automatically handled by JpaRepository!
}