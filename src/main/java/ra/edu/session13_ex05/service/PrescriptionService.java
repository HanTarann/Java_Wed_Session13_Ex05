package ra.edu.session13_ex05.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ra.edu.session13_ex05.model.entity.Prescription;
import ra.edu.session13_ex05.model.entity.PrescriptionDetail;
import ra.edu.session13_ex05.repository.PrescriptionRepository;

import java.util.List;

@Service
@Transactional
public class PrescriptionService {

    @Autowired
    private PrescriptionRepository repository;

    public List<Prescription> getAll() {
        return repository.findAll();
    }

    public void save(Prescription p) {

        for (PrescriptionDetail d : p.getDetails()) {
            if (d.getQuantity() < 0) {
                throw new RuntimeException("Số lượng không được âm");
            }
            d.setPrescription(p);
        }

        repository.save(p);
    }

    public List<Prescription> search(String code) {
        return repository.search(code);
    }

    public void delete(Long id) {
        repository.delete(id);
    }
}