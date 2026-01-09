package com.company.platform.ICODIP.security;

import org.springframework.stereotype.Component;

@Component
public class PermissionEvaluator {

    public boolean hasRole(AuthenticatedUser user, String role) {
        return user.getRoles().contains(role);
    }

    public void checkRole(AuthenticatedUser user, String role) {
        if (!hasRole(user, role)) {
            throw new AccessDeniedException("Required role: " + role);
        }
    }

    public boolean canApproveWorkflow(
            AuthenticatedUser user,
            String workflowState) {

        if ("REVIEW".equals(workflowState)) {
            return user.hasAnyRole("REVIEWER", "MANAGER");
        }

        if ("APPROVED".equals(workflowState)) {
            return user.hasRole("MANAGER");
        }

        return false;
    }
}
