package com.nt;

import java.util.Locale;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.i18n.LocaleChangeInterceptor;
import org.springframework.web.servlet.i18n.SessionLocaleResolver;

@SpringBootApplication
public class BootMvcProj10I18nApplication {

	public static void main(String[] args) {
		SpringApplication.run(BootMvcProj10I18nApplication.class, args);
	}
	
	@Bean(name="localeResolver")
	 SessionLocaleResolver localResolver() {
		
		SessionLocaleResolver resolver = new SessionLocaleResolver();
		
		resolver.setDefaultLocale(new Locale("en","US"));
		
		return resolver;
		
	}
	
	@Bean
	 LocaleChangeInterceptor createLocaleInterceptor() {
		LocaleChangeInterceptor interceptor = new LocaleChangeInterceptor();
		
		interceptor.setParamName("lang");
		return interceptor;
	}
	

}
