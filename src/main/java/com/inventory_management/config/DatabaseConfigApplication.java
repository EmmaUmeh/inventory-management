package com.inventory_management.config;

import io.hypersistence.utils.spring.repository.BaseJpaRepository;
import io.hypersistence.utils.spring.repository.BaseJpaRepositoryImpl;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
        value = "com.inventory_management.repository",
        repositoryBaseClass= BaseJpaRepositoryImpl.class
)
public class DatabaseConfigApplication {





}
