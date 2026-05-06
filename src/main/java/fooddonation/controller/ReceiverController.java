package fooddonation.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import fooddonation.models.Receiver;
import fooddonation.service.ReceiverService;

@RestController
@RequestMapping("/receiver")
@CrossOrigin
public class ReceiverController {

    private final ReceiverService receiverService;

    public ReceiverController(ReceiverService receiverService) {
        this.receiverService = receiverService;
    }

    @PostMapping("/add")
    public Receiver addReceiver(@RequestBody Receiver receiver) {
        return receiverService.addReceiver(receiver);
    }

    @GetMapping("/all")
    public List<Receiver> getAllReceivers() {
        return receiverService.getAllReceivers();
    }

    @GetMapping("/{id}")
    public Receiver getReceiver(@PathVariable Long id) {
        return receiverService.getReceiverById(id);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteReceiver(@PathVariable Long id) {
        receiverService.deleteReceiver(id);
        return "Receiver deleted successfully";
    }

    //  Receiver Login phone number 
    @PostMapping("/login")
    public Receiver login(@RequestParam String phone) {
        return receiverService.getReceiverByPhone(phone);
    }
}
