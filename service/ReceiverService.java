package fooddonation.service;

import org.springframework.stereotype.Service;
import java.util.List;
import fooddonation.models.Receiver;
import fooddonation.repository.ReceiverRepository;

@Service
public class ReceiverService {

    private final ReceiverRepository receiverRepository;

    public ReceiverService(ReceiverRepository receiverRepository) {
        this.receiverRepository = receiverRepository;
    }

    public Receiver addReceiver(Receiver receiver) {
        return receiverRepository.save(receiver);
    }

    public List<Receiver> getAllReceivers() {
        return receiverRepository.findAll();
    }

    public Receiver getReceiverById(Long id) {
        return receiverRepository.findById(id).orElse(null);
    }

    public void deleteReceiver(Long id) {
        receiverRepository.deleteById(id);
    }

    // ✅ login साठी phone number वापरून receiver मिळवा
    public Receiver getReceiverByPhone(String phone) {
        return receiverRepository.findByPhone(phone);
    }
}
