package study.controller;

import org.springframework.web.bind.annotation.*;
import study.entity.Participant;
import study.entity.QrCode;
import study.service.QrCodeService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/qr-codes")
public class QrCodeController {

    private final QrCodeService qrCodeService;

    public QrCodeController(QrCodeService qrCodeService) {
        this.qrCodeService = qrCodeService;
    }

    @GetMapping
    public List<QrCode> getAll() {
        return qrCodeService.getAllQrCodes();
    }

    @GetMapping("/{id}")
    public QrCode getById(@PathVariable UUID id) {
        return qrCodeService.getQrCodeById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        qrCodeService.deleteQrCode(id);
    }

    @PostMapping("/generate/{participantId}")
    public QrCode generate(@PathVariable UUID participantId) {
        return qrCodeService.generateQrCode(participantId);
    }

    @PostMapping("/login/{codeId}")
    public Participant login(@PathVariable UUID codeId) {
        return qrCodeService.loginByQrCode(codeId);
    }
}