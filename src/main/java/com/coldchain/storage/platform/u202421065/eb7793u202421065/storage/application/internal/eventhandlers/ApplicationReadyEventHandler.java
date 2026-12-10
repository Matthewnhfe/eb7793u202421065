package com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.application.internal.eventhandlers;

import com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.application.commands.SeedColdRoomsCommand;
import com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.application.commandservices.ColdRoomCommandService;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/**
 * Triggers automatic data seeding of cold rooms when the application is ready.
 *
 * @author Matthewnhfe
 */
@Component
public class ApplicationReadyEventHandler {

    private final ColdRoomCommandService coldRoomCommandService;

    /**
     * Creates a new {@link ApplicationReadyEventHandler}.
     *
     * @param coldRoomCommandService command service responsible for seeding cold rooms
     */
    public ApplicationReadyEventHandler(ColdRoomCommandService coldRoomCommandService) {
        this.coldRoomCommandService = coldRoomCommandService;
    }

    /**
     * Handles {@link ApplicationReadyEvent} by seeding initial cold rooms if the table is empty.
     *
     * @param event application ready event
     */
    @EventListener(ApplicationReadyEvent.class)
    public void on(ApplicationReadyEvent event) {
        coldRoomCommandService.handle(new SeedColdRoomsCommand());
    }
}
