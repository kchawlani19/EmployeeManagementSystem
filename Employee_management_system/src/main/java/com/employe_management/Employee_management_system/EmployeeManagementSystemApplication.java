package com.employe_management.Employee_management_system;

import lombok.extern.log4j.Log4j2;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@Log4j2
public class EmployeeManagementSystemApplication {
	private static final Logger logger = LogManager.getLogger(EmployeeManagementSystemApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(EmployeeManagementSystemApplication.class, args);

		logger.info("Application started successfully");
		logger.debug("Debug log: application boot complete");
		logger.error("Error log test: no real error");


	}



}


//springApplication-> this class is the entry point utility to bootstrap(start) your spring boot applications
//internally, it sets up: embedded server(like tomcat), application context, auto configurations, spring lifecycle management
//@SpringBootApplication-> this is a composite annotation, whichc combines three annotations:

//@Configuration+@enableAutoConfiguration+@ComponentScan

/*
@configuration-> marks the class as a configuration class just like a spring xml config used to do.
it tells spring this class contains beans.

@EnableAutoConfiguration-> tell spring boot automatically configure beans based on dependencies in pom.xml
if we have mysql dependency. spring configured database automatically.

@ComponentScan-> tells spring to scan the current package and sub-packages for beans/components like @controller,@service, @Repository etc and register them in Spring context.

The main() method calls SpringApplication.run().

Spring Boot:

Scans the package for all components

Registers beans in memory

Configures embedded web server

Sets up database, exceptions, validation, etc., automatically

After boot, it's ready to handle HTTP requests (like /api/employees) via your controllers.
* */