package org.jsp.springannotationcredentials;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan(basePackages = {"org.jsp.springannotationcredentials"})
@PropertySource(value = {"jdbc.properties"})
public class MyConfig {

}
