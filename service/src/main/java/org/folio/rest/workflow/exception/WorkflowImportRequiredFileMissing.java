package org.folio.rest.workflow.exception;

public class WorkflowImportRequiredFileMissing extends WorkflowImportException {

  private static final long serialVersionUID = -8957979238753187195L;

  private static final String MESSAGE = "The workflow cannot be imported because the required file '%s' is missing for tenant '%s'.";

  public WorkflowImportRequiredFileMissing(String name, String tenant) {
    super(String.format(MESSAGE, name, tenant));
  }

  public WorkflowImportRequiredFileMissing(String name, String tenant, Exception e) {
    super(String.format(MESSAGE, name, tenant), e);
  }

}
