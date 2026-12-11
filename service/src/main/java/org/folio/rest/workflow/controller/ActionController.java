package org.folio.rest.workflow.controller;

import java.util.List;
import org.folio.rest.workflow.model.Action;
import org.folio.rest.workflow.service.OkapiDiscoveryService;
import org.folio.spring.tenant.storage.ThreadLocalStorage;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/workflow/actions")
public class ActionController {

  private final OkapiDiscoveryService okapiDiscoveryService;

  /**
   * Initializer.
   *
   * @param okapiDiscoveryService The OKAPI discovery service.
   */
  public ActionController(OkapiDiscoveryService okapiDiscoveryService) {
    this.okapiDiscoveryService = okapiDiscoveryService;
  }

  /**
   * Get the actions.
   *
   * @return The actions.
   */
  @GetMapping(produces = { MediaType.APPLICATION_JSON_VALUE })
  public List<Action> getActions() {

    final String tenant = ThreadLocalStorage.getTenant();

    return okapiDiscoveryService.getActionsByTenant(tenant);
  }

}
