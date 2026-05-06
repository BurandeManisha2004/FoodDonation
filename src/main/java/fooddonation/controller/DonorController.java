package fooddonation.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import fooddonation.models.Donor;
import fooddonation.service.DonorService;

@RestController
@RequestMapping("/donor")
@CrossOrigin
public class DonorController {

    private final DonorService donorService;

    public DonorController(DonorService donorService) {
        this.donorService = donorService;
    }

    @PostMapping("/add")
    public Donor addDonor(@RequestBody Donor donor) {
        return donorService.addDonor(donor);
    }

    @GetMapping("/all")
    public List<Donor> getAllDonors() {
        return donorService.getAllDonors();
    }

    @GetMapping("/{id}")
    public Donor getDonor(@PathVariable Long id) {
        return donorService.getDonorById(id);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteDonor(@PathVariable Long id) {
        donorService.deleteDonor(id);
        return "Donor deleted successfully";
    }

    // ✅ Donor login
    @PostMapping("/login")
    public Donor login(@RequestParam String phone) {
        return donorService.getDonorByPhone(phone);
    }
}
