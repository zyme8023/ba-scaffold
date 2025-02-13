package com.wt.scaffold.config;

import com.wt.scaffold.config.prop.IndexProp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.web.servlet.config.annotation.*;
import org.springframework.web.servlet.resource.PathResourceResolver;
import org.springframework.web.servlet.resource.ResourceResolverChain;

import jakarta.servlet.http.HttpServletRequest;
import java.util.List;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Autowired
    IndexProp indexProp;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 配置静态资源映射 对外暴露的访问路径
        registry.addResourceHandler(indexProp.getFiles().getSource())
                // 修改为你的文件上传目录 内部文件放置的目录
                .addResourceLocations("file:///"+indexProp.getFiles().getSavePath());

        addResource(registry.addResourceHandler("/admin/**"));
        addResource(registry.addResourceHandler("/**"));
    }

    private void addResource(ResourceHandlerRegistration resourceHandlerRegistration){
        resourceHandlerRegistration.addResourceLocations("classpath:/static/admin/")
                .setCachePeriod(3600)
                .resourceChain(true)
                .addResolver(new PathResourceResolver() {
                    @Override
                    public Resource resolveResource(HttpServletRequest request, String requestPath, List locations, ResourceResolverChain chain) {
                        Resource resource = super.resolveResource(request, requestPath, locations, chain);
                        if (resource == null) {
                            resource = new ClassPathResource("/static/admin/index.html");
                        }
                        return resource;
                    }
                });
    }

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        // 由前端统一路由，后端改没用（只需要加映射）
//        registry.addViewController("/200/**").setViewName("forward:/index.html");
        registry.addViewController("/{path:[^\\.]*}")
                .setViewName("forward:/index.html");
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOriginPatterns("*")
                .allowedMethods("GET", "POST", "PUT", "DELETE")
                .allowCredentials(true);
    }
}
