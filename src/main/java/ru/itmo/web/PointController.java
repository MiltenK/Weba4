package ru.itmo.web;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller
public class PointController {
    private final ResultsBean bean;
    public PointController(ResultsBean bean){this.bean=bean;}
    @GetMapping("/points") public String points(@RequestParam(defaultValue="0") double r, Model model){
        model.addAttribute("r",AreaChecker.isAllowedRadius(r)?r:0);
        model.addAttribute("radii",java.util.List.of(1.0,1.5,2.0,2.5,3.0)); model.addAttribute("results",bean.getResults()); return "main";
    }
    @GetMapping("/check") public String check(@RequestParam String x,@RequestParam String y,@RequestParam String r,@RequestParam(defaultValue="form") String source,RedirectAttributes redirect){
        try {
            double a=Double.parseDouble(x.replace(',','.')), b=Double.parseDouble(y.replace(',','.')), c=Double.parseDouble(r);
            if(AreaChecker.isAllowedRadius(c)) redirect.addAttribute("r",c);
            if (!(source.equals("form") || source.equals("graph")) || !AreaChecker.isValid(a,b,c,source.equals("graph"))) throw new IllegalArgumentException();
            bean.add(a,b,c);
        } catch(IllegalArgumentException ex){redirect.addFlashAttribute("error","Некорректные координаты или радиус.");}
        return "redirect:/points";
    }
}
