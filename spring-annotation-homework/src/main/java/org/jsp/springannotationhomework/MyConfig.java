package org.jsp.springannotationhomework;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan(basePackages = {"org.jsp.springannotationhomework"})
//@PropertySource(value = )
public class MyConfig {

}
