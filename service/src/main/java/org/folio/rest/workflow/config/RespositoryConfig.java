package org.folio.rest.workflow.config;

import com.zaxxer.hikari.HikariDataSource;
import javax.sql.DataSource;
import org.folio.rest.workflow.events.WorkflowEventHandler;
import org.folio.rest.workflow.provisioner.WorkflowTenantProvisioner;
import org.folio.spring.tenant.datasource.LazyInitDataSource;
import org.springframework.boot.jdbc.autoconfigure.DataSourceProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class RespositoryConfig {

  @Bean
  @Primary
  DataSource dataSource(DataSourceProperties props, WorkflowTenantProvisioner provisioner) {

    final HikariDataSource dataSource = props
      .initializeDataSourceBuilder()
      .type(HikariDataSource.class)
      .build();

    return new LazyInitDataSource(dataSource, provisioner);
  }

  @Bean
  WorkflowEventHandler workflowEventHandler() {
    return new WorkflowEventHandler();
  }

}
