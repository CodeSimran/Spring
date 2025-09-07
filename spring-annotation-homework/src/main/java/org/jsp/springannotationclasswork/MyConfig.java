package org.jsp.springannotationclasswork;

import java.util.Arrays;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan(basePackages = {"org.jsp.springannotationclasswork"})
@PropertySource(value = {"jdbc.properties"})
public class MyConfig {
  @Bean
  @Primary
  public List<String> getMappingResources() {
		return Arrays.asList("ABCD123","QWER123","POIUY123");
	}
  @Bean
  public List<String> getResources(){
	return  Arrays.asList("https:qwe","POIUYT","SIMRAN");
	  
  }
}
