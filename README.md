
# Server Configuration
server.port=8080

# Database Configuration (PostgreSQL)
spring.datasource.url=jdbc:postgresql://localhost:5432/gym_tracker
spring.datasource.username=postgres
spring.datasource.password=root
spring.datasource.driver-class-name=org.postgresql.Driver

# JPA / Hibernate Configurations
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.properties.hibernate.format_sql=true

# JWT Configuration
jwt.secret=Y29tcGxleFNlY3JldEtleUZvckpXVFRva2VuR2VuZXJhdGlvbkFuZFZhbGlkYXRpb24=
jwt.expiry=86400000

# Logging Configuration
logging.level.org.springframework.security=DEBUG
logging.level.root=INFO
logging.level.com.abdulsammad.gym_tracker=DEBUG
#to create a log file for production support
logging.file.name=logs/gym_tracker.log


# Log Rotation Configuration : it is used to create a file when the file is reach the condition or when it comes to clear the thresold

# Archive file naming pattern
logging.logback.rollingpolicy.file-name-pattern=logs/gym_tracker-%d{yyyy-MM-dd}.%i.log

# Maximum size of the active log file
logging.logback.rollingpolicy.max-file-size=10MB

# Number of days to retain archived log file
logging.logback.rollingpolicy.max-history=1

# Maximum total size of archived log file
logging.logback.rollingpolicy.total-size-cap=1GB


logging.pattern.console=%d{yyyy-MM-dd HH:mm:ss} [%thread] [%X{requestId}] %-5level %logger{36} - %msg%n

# Actuator configuration
management.endpoints.web.exposure.include=health,info

# Show health details only to authorized users
management.endpoint.health.show-details=when_authorized
# Application information
management.info.env.enabled=true

