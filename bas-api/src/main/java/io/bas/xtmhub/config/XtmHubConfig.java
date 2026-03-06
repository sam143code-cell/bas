package io.bas.xtmhub.config;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@Data
public class XtmHubConfig {

  @NotNull
  @Value("${bas.xtm.hub.enable:${bas.xtm.hub.enable:#{null}}}")
  private Boolean enable;

  @JsonProperty("url")
  @Value("${bas.xtm.hub.url:${bas.xtm.hub.url:#{null}}}")
  private String url;

  @JsonProperty("override_api_url")
  @Value("${bas.xtm.hub.override-api-url:${bas.xtm.hub.override-api-url:#{null}}}")
  private String override_api_url;

  @JsonProperty("connectivity-email-enable")
  @Value("${bas.xtm.hub.connectivity-email-enable:true}")
  private Boolean connectivityEmailEnable;

  public String getApiUrl() {
    if (StringUtils.isNotBlank(this.override_api_url)) {
      return this.override_api_url;
    }
    return this.url;
  }
}
