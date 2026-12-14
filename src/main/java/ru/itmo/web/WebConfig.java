package ru.itmo.web;
import org.springframework.context.annotation.*;
import org.springframework.web.servlet.config.annotation.*;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.spring6.templateresolver.SpringResourceTemplateResolver;
import org.thymeleaf.spring6.view.ThymeleafViewResolver;
@Configuration
@EnableWebMvc
@ComponentScan("ru.itmo.web")
public class WebConfig implements WebMvcConfigurer {
    @Bean public SpringResourceTemplateResolver templateResolver() {
        var r=new SpringResourceTemplateResolver(); r.setPrefix("/WEB-INF/templates/"); r.setSuffix(".html"); r.setCharacterEncoding("UTF-8"); r.setTemplateMode("HTML"); return r;
    }
    @Bean public SpringTemplateEngine templateEngine(SpringResourceTemplateResolver r) {
        var e=new SpringTemplateEngine(); e.setTemplateResolver(r); return e;
    }
    @Bean public ThymeleafViewResolver viewResolver(SpringTemplateEngine e) {
        var v=new ThymeleafViewResolver(); v.setTemplateEngine(e); v.setCharacterEncoding("UTF-8"); return v;
    }
    @Override public void addResourceHandlers(ResourceHandlerRegistry r) {
        r.addResourceHandler("/css/**").addResourceLocations("/css/"); r.addResourceHandler("/js/**").addResourceLocations("/js/");
    }
}
