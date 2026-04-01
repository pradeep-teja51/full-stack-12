// Experiment 12 - Full-Stack CRUD - Service Layer
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;

    public List<Student> getAll()        { return repo.findAll(); }

    public Student save(Student s)       { return repo.save(s); }

    public Student update(int id, Student updated) {
        Student s = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found: " + id));
        s.setName(updated.getName());
        s.setEmail(updated.getEmail());
        s.setCity(updated.getCity());
        s.setMarks(updated.getMarks());
        return repo.save(s);
    }

    public void delete(int id)           { repo.deleteById(id); }
}
