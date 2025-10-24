package iprody.notificationservice.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import iprody.notificationservice.common.exception.ApiErrorResponse;
import iprody.notificationservice.domain.subscriber.dto.SubscriberRequestDto;
import iprody.notificationservice.domain.subscriber.dto.SubscriberResponseDto;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.UUID;

@Tag(name = "Subscribers API",
        description = "API for managing and retrieving subscribers")
@ApiResponse(
        responseCode = "401",
        description = "Unauthorized. The request requires user authentication.",
        content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = ApiErrorResponse.class)
        )
)
@ApiResponse(
        responseCode = "500",
        description = "Internal server error",
        content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = ApiErrorResponse.class))

)
@SecurityRequirement(name = "bearerAuth")
@RequestMapping("/subscribers")
public interface SubscriberApi {

    @Operation(
            summary = "Add a new subscriber",
            description = "Adding a subscriber"
                          + " and returns the created subscriber information.",
            parameters = {
                    @Parameter(name = "X-Trace-Id", description = "Trace ID",
                            in = ParameterIn.HEADER)
            }
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Subscriber successfully added",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation =
                                    SubscriberResponseDto.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid input, validation failure",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(
                                    implementation = ApiErrorResponse.class))

            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Subscriber not found with",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(
                                    implementation = ApiErrorResponse.class))
            )

    })
    @PostMapping
    ResponseEntity<SubscriberResponseDto> addSubscriber(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Subscriber creation request",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation =
                                    SubscriberRequestDto.class)
                    )
            )
            @Validated @RequestBody SubscriberRequestDto subscriber);

    @Operation(
            summary = "Update a subscriber settings",
            description = "Updates an existing subscriber settings "
                          + "based on the provided `id`",
            parameters = {
                    @Parameter(name = "X-Trace-Id", description = "Trace ID",
                            in = ParameterIn.HEADER)
            }
    )
    @ApiResponses(value = {
            @ApiResponse(
              responseCode = "200",
              description = "The subscriber settings was successfully updated.",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(
                                    implementation = SubscriberResponseDto.class
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request, check the input data "
                                  + "for errors.",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(
                                    implementation = ApiErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description =
                    "Subscriber settings not found with the specified `id`.",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(
                                    implementation = ApiErrorResponse.class))
            ),


            @ApiResponse(
                    responseCode = "422",
                    description =
                      "Failed to process the update due to validation error.",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(
                                    implementation = ApiErrorResponse.class))
            )
    })
    @PutMapping("/{id}/settings")
    ResponseEntity<SubscriberResponseDto> updateSubscriberSettings(
            @Parameter(description = "The unique identifier of the subscriber",
                    required = true)
            @PathVariable UUID id, @Validated
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    description =
                            "The details of the subscriber settings to update.",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(
                            implementation = SubscriberRequestDto.class)
                    )
            )
            @RequestBody SubscriberRequestDto subscriber);
}
