package org.folio.rest.workflow.initializer;

import java.sql.SQLException;
import javax.sql.DataSource;
import org.folio.rest.workflow.provisioner.WorkflowTenantProvisioner;
import org.folio.spring.tenant.service.SchemaService;
import org.springframework.beans.factory.SmartInitializingSingleton;
import org.springframework.stereotype.Component;

/**
 * Trigger initialization on start.
 */
@Component
public class SchemaProvisioningInitializer implements SmartInitializingSingleton {

  private final DataSource dataSource;

  private final SchemaService schemaService;

  private final WorkflowTenantProvisioner workflowTenantProvisioner;

  /**
   * Initializer.
   *
   * @param dataSource                The data source.
   * @param schemaService             The schema service.
   * @param workflowTenantProvisioner The tenant provisioner.
   */
  public SchemaProvisioningInitializer(DataSource dataSource, SchemaService schemaService, WorkflowTenantProvisioner workflowTenantProvisioner) {

    this.dataSource = dataSource;
    this.schemaService = schemaService;
    this.workflowTenantProvisioner = workflowTenantProvisioner;
  }

  @Override
  public void afterSingletonsInstantiated() {
    try {
      schemaService.triggerProvisioning(dataSource, workflowTenantProvisioner);
    } catch (SQLException e) {
      throw new RuntimeException(e);
    }
  }

}
