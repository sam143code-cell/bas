package io.bas.api.xtmhub;

import static io.bas.config.AppConfig.MANDATORY_MESSAGE;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class XtmHubContactUsInput {

  @NotBlank(message = MANDATORY_MESSAGE)
  @Schema(description = "The message sent")
  private String message;
}
