package org.folio.rest.workflow.provisioner;

import static org.folio.spring.tenant.utility.SchemaUtility.normalizeSchema;
import static org.folio.spring.tenant.utility.SchemaUtility.validateSchema;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.sql.DataSource;
import org.folio.spring.tenant.config.JpaPropertiesHibernateConfig;
import org.folio.spring.tenant.config.TenantConfig;
import org.folio.spring.tenant.enums.SchemaState;
import org.folio.spring.tenant.interfaces.TenantProvisioner;
import org.folio.spring.tenant.service.SchemaService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * Provide workflow-specific tenant provisioning.
 */
@Service
public class WorkflowTenantProvisioner implements TenantProvisioner {

  private static final Logger LOG = LoggerFactory.getLogger(WorkflowTenantProvisioner.class);

  private static final String QUERY_SELECT_SCHEMAS = "SELECT schema_name FROM information_schema.schemata WHERE schema_name ILIKE '%%%s'";

  private final JpaPropertiesHibernateConfig jpaPropertiesHibernateConfig;

  private final SchemaService schemaService;

  private final TenantConfig tenantConfig;

  /**
   * Initializer.
   *
   * @param jpaPropertiesHibernateConfig The JPA Hibernate config.
   * @param schemaService                The schema service.
   * @param tenantConfig                 The tenant config.
   */
  public WorkflowTenantProvisioner(JpaPropertiesHibernateConfig jpaPropertiesHibernateConfig, SchemaService schemaService, TenantConfig tenantConfig) {

    this.jpaPropertiesHibernateConfig = jpaPropertiesHibernateConfig;
    this.schemaService = schemaService;
    this.tenantConfig = tenantConfig;
  }

  @SuppressWarnings("java:S2077") // Suppress "Make sure using dynamically formatted SQL query is safe here" false positive because schema is validated using the SchemaUtility.
  @Override
  public void provision(DataSource dataSource) throws SQLException {

    try (final Connection connection = dataSource.getConnection()) {
      final String baseSchema = jpaPropertiesHibernateConfig.getDefaultSchema();

      if (baseSchema == null || baseSchema.trim().isEmpty()) {
        throw new IllegalArgumentException("The base schema is not and must be defined, such as via DB_SCHEMA.");
      }

      final String schema = "_" + normalizeSchema(baseSchema);

      validateSchema(schema);

      final String query = String.format(QUERY_SELECT_SCHEMAS, schema);

      LOG.debug("Searching database for existing schemas, using name '{}'.", schema);

      try (final Statement statement = connection.createStatement()) {
        if (statement.execute(query)) {
          final ResultSet resultSet = statement.getResultSet();

          while (resultSet.next()) {
            final String foundSchema = resultSet.getString(1);

            final String tenant = foundSchema.replaceFirst(String.format("%s$", schema), "");

            if (tenantConfig.getInitializeTenants()) {
              schemaService.initializeTenantSchema(dataSource, tenant, foundSchema);
            } else {
              schemaService.setTenantSchemaState(
                tenant,
                schemaService.schemaExists(connection, schema)
                  ? SchemaState.EXISTS
                  : SchemaState.NONE
                );
            }
          }
        }
      }
    }
  }

  @Override
  public void createTenant(DataSource dataSource, String tenant, String schema) throws SQLException {

    schemaService.initializeTenantSchema(dataSource, tenant, schema);
  }

  @Override
  public void deleteTenant(DataSource dataSource, String tenant, String schema) throws SQLException {

    schemaService.dropSchema(dataSource.getConnection(), schema);
    schemaService.deleteTenentSchemaState(tenant);
  }

}
