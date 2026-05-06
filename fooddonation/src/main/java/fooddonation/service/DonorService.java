package fooddonation.service;

import org.springframework.stereotype.Service;
import java.util.List;
import fooddonation.models.Donor;
import fooddonation.repository.DonorRepository;

@Service
public class DonorService {

    private final DonorRepository donorRepository;

    public DonorService(DonorRepository donorRepository) {
        this.donorRepository = donorRepository;
    }

    public Donor addDonor(Donor donor) {
        return donorRepository.save(donor);
    }

    public List<Donor> getAllDonors() {
        return donorRepository.findAll();
    }

    public Donor getDonorById(Long id) {
        return donorRepository.findById(id).orElse(null);
    }

    public void deleteDonor(Long id) {
        donorRepository.deleteById(id);
    }

    // Add login by phone
    public Donor getDonorByPhone(String phone) {
        return donorRepository.findByPhone(phone);
    }
}
