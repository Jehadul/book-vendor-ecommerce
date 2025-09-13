package com.a2.book_vendor_ecommerce.config;

import jakarta.servlet.*;
import org.sitemesh.builder.SiteMeshFilterBuilder;
import org.sitemesh.config.ConfigurableSiteMeshFilter;
import org.sitemesh.config.properties.PropertiesFilterConfigurator;
import org.sitemesh.webapp.WebAppContext;

import java.io.IOException;

public class CustomSiteMeshFilter implements Filter {

    private ConfigurableSiteMeshFilter siteMeshFilter;

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        siteMeshFilter = new ConfigurableSiteMeshFilter() {
            @Override
            protected void applyCustomConfiguration(SiteMeshFilterBuilder builder) {
                builder
                    // Default decorator for all pages
                    .addDecoratorPath("/*", "/WEB-INF/decorators/default-layout.html")
                    // Admin panel decorator
                    .addDecoratorPath("/admin/*", "/WEB-INF/decorators/admin-layout.html")
                    // User panel decorator
                    .addDecoratorPath("/user/*", "/WEB-INF/decorators/user-layout.html")
                    // Exclude login and static resources
                    .addExcludedPath("/login")
                    .addExcludedPath("/css/*")
                    .addExcludedPath("/js/*")
                    .addExcludedPath("/images/*");
            }
        };
        siteMeshFilter.init(filterConfig);
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        siteMeshFilter.doFilter(request, response, chain);
    }

    @Override
    public void destroy() {
        siteMeshFilter.destroy();
    }
}