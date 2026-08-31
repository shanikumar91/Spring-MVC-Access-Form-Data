package com.spring.mvc.configuration;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.ServletRegistration;
import org.springframework.web.WebApplicationInitializer;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;




public class WebServlet implements WebApplicationInitializer {
	@Override
	public void onStartup(ServletContext servletContext) throws ServletException {
		AnnotationConfigWebApplicationContext  appWebConfig = new AnnotationConfigWebApplicationContext();
		appWebConfig.register(SpringConfig.class);
		appWebConfig.setServletContext(servletContext);
		ServletRegistration.Dynamic servlet = servletContext.addServlet("dispatcher", new DispatcherServlet(appWebConfig));
		servlet.setLoadOnStartup(1);
		servlet.addMapping("/");
	}

	
	

}
