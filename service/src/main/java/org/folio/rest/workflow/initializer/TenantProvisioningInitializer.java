package org.folio.rest.workflow.initializer;

import java.sql.SQLException;
import javax.sql.DataSource;
import org.folio.rest.workflow.provisioner.WorkflowTenantProvisioner;
import org.springframework.beans.factory.SmartInitializingSingleton;
import org.springframework.stereotype.Component;

/**
 * Initializer to avoid circular dependencies during provisioning that works with openapi.
 */
@Component
public class TenantProvisioningInitializer implements SmartInitializingSingleton {

  private final WorkflowTenantProvisioner provisioner;

  private final DataSource dataSource;

  public TenantProvisioningInitializer(WorkflowTenantProvisioner provisioner, DataSource dataSource) {

    this.provisioner = provisioner;
    this.dataSource = dataSource;
  }

  @Override
  public void afterSingletonsInstantiated() {

    try {
      provisioner.provision(dataSource);
    } catch (SQLException e) {
      throw new RuntimeException(e);
    }
  }

}
