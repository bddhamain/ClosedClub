package study.service;

import org.springframework.stereotype.Service;
import study.entity.QrCode;
import study.repository.ParticipantRepository;
import study.repository.QrCodeRepository;

import java.util.List;
import java.util.UUID;

@Service
public class QrCodeService {

    private final QrCodeRepository qrCodeRepository;
    private final ParticipantRepository participantRepository;

    public QrCodeService(QrCodeRepository qrCodeRepository,
                         ParticipantRepository participantRepository) {
        this.qrCodeRepository = qrCodeRepository;
        this.participantRepository = participantRepository;
    }

    public List<QrCode> getAllQrCodes() {
        return qrCodeRepository.findAll();
    }

    public QrCode getQrCodeById(UUID id) {
        return qrCodeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("QR Code not found"));
    }

    public void deleteQrCode(UUID id) {
        if (!qrCodeRepository.existsById(id)) {
            throw new RuntimeException("QR Code not found");
        }
        qrCodeRepository.deleteById(id);
    }

    public QrCode generateQrCode(UUID participantId) {
        var participant = participantRepository.findById(participantId)
                .orElseThrow(() -> new RuntimeException("Participant not found"));

        QrCode qrCode = new QrCode();
        qrCode.setParticipant(participant);
        return qrCodeRepository.save(qrCode);
    }

    public study.entity.Participant loginByQrCode(UUID codeId) {
        QrCode qrCode = qrCodeRepository.findById(codeId)
                .orElseThrow(() -> new RuntimeException("QR Code not found"));

        if (qrCode.isUsed()) {
            throw new RuntimeException("QR Code has already been used");
        }

        qrCode.setUsed(true);
        qrCodeRepository.save(qrCode);
        return qrCode.getParticipant();
    }
}