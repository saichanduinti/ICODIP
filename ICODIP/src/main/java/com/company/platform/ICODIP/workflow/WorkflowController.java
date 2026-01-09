package com.company.platform.ICODIP.workflow;

import com.company.platform.ICODIP.workflow.enums.WorkflowStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/workflow")
public class WorkflowController {

    private final WorkflowService service;

    public WorkflowController(WorkflowService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public WorkflowInstanceEntity create(
            @RequestParam String ref,
            Authentication auth
    ) {
        return service.create(ref, auth.getName());
    }

    @PostMapping("/{id}/move")
    public WorkflowInstanceEntity move(
            @PathVariable Long id,
            @RequestParam WorkflowStatus status,
            Authentication auth
    ) {
        boolean isAdmin = auth.getAuthorities()
                .contains(new SimpleGrantedAuthority("ROLE_ADMIN"));

        return service.move(id, status, auth.getName(), isAdmin);
    }
}
