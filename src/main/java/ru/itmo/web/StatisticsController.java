package ru.itmo.web;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller
public class StatisticsController {
    private final ResultsBean bean;
    public StatisticsController(ResultsBean bean){this.bean=bean;}
    @GetMapping("/") public String index(Model model){model.addAllAttributes(bean.statistics());return "index";}
    @PostMapping("/clear") public String clear(){bean.clear();return "redirect:/";}
}
