# =========================
# App
# =========================
spring.application.name=Hobartgram
server.port=8080

# =========================
# MySQL (local)
# =========================
spring.datasource.url=jdbc:mysql://127.0.0.1:3306/hobartgram
spring.datasource.username=hg_app
spring.datasource.password=Hobart2025!
spring.jpa.hibernate.ddl-auto=none
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect

# =========================
# JPA / Hibernate
# =========================
spring.jpa.hibernate.ddl-auto=none      # you already have tables from the dump
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
logging.level.org.hibernate.SQL=DEBUG
logging.level.org.hibernate.orm.jdbc.bind=TRACE

# =========================
# Thymeleaf (dev)
# =========================
spring.thymeleaf.cache=false

# =========================
# Multipart uploads
# =========================
spring.servlet.multipart.max-file-size=20MB
spring.servlet.multipart.max-request-size=20MB

# =========================
# S3 off for local dev
# =========================
aws.s3.enabled=false
# aws.s3.access-key=
# aws.s3.secret-key=
# aws.s3.region=us-east-1
# aws.s3.bucket=ey-social-media-dev
# aws.s3.endpoint=http://localhost:4566
# aws.s3.path-style-enabled=true

# Logging
logging.level.root=INFO
logging.level.com.hobartgram=DEBUG

spring.devtools.restart.enabled=true
spring.devtools.livereload.enabled=true
