package com.company.platform.ICODIP.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "platform")
public class AppProperties {

    private Security security = new Security();
    private Workflow workflow = new Workflow();
    private Audit audit = new Audit();

    public Security getSecurity() {
        return security;
    }

    public Workflow getWorkflow() {
        return workflow;
    }

    public Audit getAudit() {
        return audit;
    }

    // ===================== SECURITY =====================
    public static class Security {
        private Jwt jwt = new Jwt();

        public Jwt getJwt() {
            return jwt;
        }

        public static class Jwt {
            private long expiryMinutes;

            public long getExpiryMinutes() {
                return expiryMinutes;
            }

            public void setExpiryMinutes(long expiryMinutes) {
                this.expiryMinutes = expiryMinutes;
            }
        }
    }

    // ===================== WORKFLOW =====================
    public static class Workflow {
        private boolean historyEnabled;

        public boolean isHistoryEnabled() {
            return historyEnabled;
        }

        public void setHistoryEnabled(boolean historyEnabled) {
            this.historyEnabled = historyEnabled;
        }
    }

    // ===================== AUDIT =====================
    public static class Audit {
        private boolean enabled;

        public boolean isEnabled() {
            return enabled;
        }

        public void setEnabled(boolean enabled) {
            this.enabled = enabled;
        }
    }
}
