package iprody.notificationservice.common.exception;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Setter
@Getter
@Schema(description = "Details about the error")
public class ApiErrorResponse {
    @Schema(description = "A message describing the error",
            example = "Resource not found")
    private String message;

    @Schema(description = "Additional details of the error",
            example = "[\"Detail 1\", \"Detail 2\"]")
    private List<String> details;

    @Schema(description =
            "The unique identifier of the resource related to the error",
            example = "8e2c62bf-0b18-42d5-85db-f4ed731e2d5b")
    private UUID resourceId;

}
