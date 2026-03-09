package io.bas.config;

import static org.springframework.util.StringUtils.hasText;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * Main configuration class for the BAS platform.
 *
 * <p>This component holds the core application configuration including:
 *
 * <ul>
 *   <li>Application identity (name, version, instance ID)
 *   <li>URLs (base URL, frontend URL, agent URL)
 *   <li>Authentication settings (local, OpenID, SAML2, Kerberos)
 *   <li>Security settings (cookies, certificates)
 *   <li>Map tile server configuration
 *   <li>Queue configuration for background processing
 * </ul>
 *
 * <p>Configuration can be provided via properties with either {@code bas.*} or {@code
 * bas.*} prefixes for backward compatibility.
 */
@Component
@Data
@ConfigurationProperties(prefix = "bas")
public class BASConfig {

  @JsonProperty("parameters_id")
  @Value("${bas.id:${bas.id:global}}")
  private String id;

  @JsonProperty("application_name")
  @Value("${bas.name:${bas.name:BAS}}")
  private String name;

  @JsonProperty("application_license")
  @Value("${bas.application-license:${bas.application-license:}}")
  private String applicationLicense;

  @JsonProperty("application_base_url")
  @Value("${bas.base-url:${bas.base-url:#{null}}}")
  private String baseUrl;

  @JsonProperty("application_version")
  @Value("${bas.version:${bas.version:#{null}}}")
  private String version;

  @JsonProperty("map_tile_server_light")
  @Value("${bas.map-tile-server-light:${bas.map-tile-server-light:#{null}}}")
  private String mapTileServerLight;

  @JsonProperty("map_tile_server_dark")
  @Value("${bas.map-tile-server-dark:${bas.map-tile-server-dark:#{null}}}")
  private String mapTileServerDark;

  @JsonProperty("auth_local_enable")
  @Value("${bas.auth-local-enable:${bas.auth-local-enable:false}}")
  private boolean authLocalEnable;

  @JsonProperty("auth_openid_enable")
  @Value("${bas.auth-openid-enable:${bas.auth-openid-enable:false}}")
  private boolean authOpenidEnable;

  @JsonProperty("auth_saml2_enable")
  @Value("${bas.auth-saml2-enable:${bas.auth-saml2-enable:false}}")
  private boolean authSaml2Enable;

  @JsonProperty("auth_kerberos_enable")
  @Value("${bas.auth-kerberos-enable:${bas.auth-kerberos-enable:false}}")
  private boolean authKerberosEnable;

  @JsonProperty("default_mailer")
  @Value("${bas.default-mailer:${bas.default-mailer:#{null}}}")
  private String defaultMailer;

  @JsonProperty("default_reply_to")
  @Value("${bas.default-reply-to:${bas.default-reply-to:#{null}}}")
  private String defaultReplyTo;

  @JsonProperty("admin_token")
  @Value("${bas.admin.token:${bas.admin.token:#{null}}}")
  private String adminToken;

  @JsonProperty("enabled_dev_features")
  @Value("${bas.enabled-dev-features:${bas.enabled-dev-features:}}")
  private String enabledDevFeatures;

  @JsonProperty("instance_id")
  @Value("${bas.instance-id:${bas.instance-id:#{null}}}")
  private String instanceId;

  @JsonIgnore
  @Value("${bas.cookie-name:${bas.cookie-name:bas_token}}")
  private String cookieName;

  @JsonIgnore
  @Value("${bas.cookie-duration:${bas.cookie-duration:P1D}}")
  private String cookieDuration;

  @JsonIgnore
  @Value("${bas.cookie-secure:${bas.cookie-secure:false}}")
  private boolean cookieSecure;

  @JsonProperty("application_agent_url")
  @Value("${bas.agent-url:${bas.agent-url:#{null}}}")
  private String agentUrl;

  @JsonProperty("unsecured_certificate")
  @Value("${bas.unsecured-certificate:${bas.unsecured-certificate:false}}")
  private boolean unsecuredCertificate;

  @JsonProperty("with_proxy")
  @Value("${bas.with-proxy:${bas.with-proxy:false}}")
  private boolean withProxy;

  @JsonProperty("max_size")
  @Value("${bas.implant-logs-max-size:1000000}")
  private int logsMaxSize;

  @JsonProperty("extra_trusted_certs_dir")
  @Value("${bas.extra-trusted-certs-dir:${bas.extra-trusted-certs-dir:#{null}}}")
  private String extraTrustedCertsDir;

  @JsonProperty("queue-config")
  @Value("${bas.queue-config:${bas.queue-config:#{null}}}")
  private Map<String, QueueConfig> queueConfig;

  @JsonProperty("logout_success_url")
  @Value("${bas.logout-success-url:${bas.logout-success-url:/}}")
  private String logoutSuccessUrl;

  @JsonProperty("frontend_url")
  @Value("${bas.frontend-url:${bas.frontend-url:}}")
  private String frontendUrl;

  /**
   * Returns the normalized base URL for the platform.
   *
   * <p>The URL is normalized by removing any trailing slash.
   *
   * @return the base URL without trailing slash, or null if not configured
   */
  public String getBaseUrl() {
    return normalizeUrl(baseUrl);
  }

  /**
   * Returns the URL that agents should use to connect to the platform.
   *
   * <p>If an explicit agent URL is configured, it will be used. Otherwise, falls back to the base
   * URL. This allows configuring a different endpoint for agent communication (e.g., for network
   * segregation or load balancing).
   *
   * @return the agent URL without trailing slash, or the base URL if agent URL is not configured
   */
  public String getBaseUrlForAgent() {
    return hasText(agentUrl) ? normalizeUrl(agentUrl) : normalizeUrl(baseUrl);
  }

  // -- PRIVATE --

  /**
   * Normalizes a URL by removing trailing slashes.
   *
   * @param url the URL to normalize
   * @return the normalized URL without trailing slash, or null if input is null/empty
   */
  private String normalizeUrl(final String url) {
    if (!hasText(url)) {
      return null;
    }
    return url.endsWith("/") ? url.substring(0, url.length() - 1) : url;
  }
}
