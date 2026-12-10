package org.folio.rest.workflow.exception;

import static org.folio.spring.test.mock.MockMvcConstant.URL;
import static org.folio.spring.test.mock.MockMvcConstant.UUID;
import static org.folio.spring.test.mock.MockMvcConstant.VALUE;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class WorkflowImportInvalidOrMissingPropertyTest {

  @Test
  void workflowImportInvalidOrMissingPropertyWorksTest() {
    WorkflowImportInvalidOrMissingProperty exception = Assertions.assertThrows(WorkflowImportInvalidOrMissingProperty.class, () -> {
      throw new WorkflowImportInvalidOrMissingProperty(UUID, URL, VALUE);
    });

    assertNotNull(exception);
    assertTrue(exception.getMessage().contains(UUID));
    assertTrue(exception.getMessage().contains(URL));
  }

  @Test
  void workflowImportInvalidOrMissingPropertyWorksWithChildExceptionTest() {
    WorkflowImportInvalidOrMissingProperty exception = Assertions.assertThrows(WorkflowImportInvalidOrMissingProperty.class, () -> {
      throw new WorkflowImportInvalidOrMissingProperty(UUID, URL, VALUE, new RuntimeException("Additional Exception"));
    });

    assertNotNull(exception);
    assertTrue(exception.getMessage().contains(UUID));
    assertTrue(exception.getMessage().contains(URL));
  }

}
