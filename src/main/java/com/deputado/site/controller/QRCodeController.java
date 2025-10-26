package com.deputado.site.controller;

import com.deputado.site.util.QRCodeUtil;
import com.google.zxing.WriterException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
public class QRCodeController {

    @Value("${site.url}")
    private String siteUrl; // <-- URL real do site, ex: https://profjairon.com.br

    @Value("${security.secret.key}")
    private String secretKey;

    @GetMapping(value = "/qr", produces = MediaType.IMAGE_PNG_VALUE)
    public byte[] gerarQRCode() throws WriterException, IOException {
        // Gera assinatura HMAC segura
        String assinatura = QRCodeUtil.generateHmacSHA256(siteUrl, secretKey);

        // Monta o link assinado (a ser impresso no QR)
        String secureLink = siteUrl + "?sig=" + assinatura;

        // Gera o QR Code da URL segura
        return QRCodeUtil.generateQRCodeImage(secureLink, 400, 400);
    }
}
