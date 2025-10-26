package com.deputado.site.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/qrcode")
    public String qrCodePage() {
        return "qrcode"; // renderiza templates/qrcode.html
    }
}
