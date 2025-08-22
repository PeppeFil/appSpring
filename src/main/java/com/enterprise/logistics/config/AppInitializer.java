// package com.enterprise.logistics.config;
// 
// import javax.servlet.ServletContext;
// import javax.servlet.ServletException;
// import javax.servlet.ServletRegistration;
// 
// import org.springframework.web.WebApplicationInitializer;
// import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
// import org.springframework.web.servlet.DispatcherServlet;
// 
// public class AppInitializer implements WebApplicationInitializer {
// 
//     @Override
//     public void onStartup(ServletContext servletContext) throws ServletException {
//         // Crea il contesto Spring
//         AnnotationConfigWebApplicationContext ctx = new AnnotationConfigWebApplicationContext();
//         ctx.scan("com.enterprise.logistics.config"); // controlla il tuo package di configurazione
//         ctx.refresh();
// 
//         // DispatcherServlet
//         ServletRegistration.Dynamic dispatcher = servletContext.addServlet(
//                 "dispatcher", new DispatcherServlet(ctx));
//         dispatcher.setLoadOnStartup(1);
//         dispatcher.addMapping("/");
//     }
// }
