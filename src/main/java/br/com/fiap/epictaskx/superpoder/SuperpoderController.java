package br.com.fiap.epictaskx.superpoder;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/superpoder")
public class SuperpoderController {

    private final SuperpoderService superpoderService;

    public SuperpoderController(SuperpoderService superpoderService) {
        this.superpoderService = superpoderService;
    }

    @GetMapping
    public String index(Model model){

        model.addAttribute("superpoderes", superpoderService.getAllSuperpoderes());
        return "index";
    }

}
