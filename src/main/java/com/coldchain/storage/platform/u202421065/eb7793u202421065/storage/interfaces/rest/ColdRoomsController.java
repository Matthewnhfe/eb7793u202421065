package com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.interfaces.rest;

import com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.application.queries.GetAllColdRoomsQuery;
import com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.application.queryservices.ColdRoomQueryService;
import com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.interfaces.rest.resources.ColdRoomResource;
import com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.interfaces.rest.transform.ColdRoomResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST controller exposing the {@code GET /api/v1/cold-rooms} endpoint.
 *
 * @author Matthewnhfe
 */
@RestController
@RequestMapping(value = "/api/v1/cold-rooms", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Cold Rooms", description = "Cold room query endpoints")
public class ColdRoomsController {

    private final ColdRoomQueryService coldRoomQueryService;

    /**
     * Creates a new {@link ColdRoomsController}.
     *
     * @param coldRoomQueryService query service for retrieving cold rooms
     */
    public ColdRoomsController(ColdRoomQueryService coldRoomQueryService) {
        this.coldRoomQueryService = coldRoomQueryService;
    }

    /**
     * Retrieves all cold rooms with their calculated availability status.
     *
     * @return HTTP 200 with list of {@link ColdRoomResource}
     */
    @GetMapping
    @Operation(
            summary = "Get all cold rooms",
            description = "Returns all registered cold rooms including activeBookingId (even when null) and dynamically calculated roomStatus."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Cold rooms retrieved successfully",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = ColdRoomResource.class)))
            )
    })
    public ResponseEntity<List<ColdRoomResource>> getAllColdRooms() {
        var coldRooms = coldRoomQueryService.handle(new GetAllColdRoomsQuery());
        var resources = coldRooms.stream()
                .map(ColdRoomResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return ResponseEntity.ok(resources);
    }
}
