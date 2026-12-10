package com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.application.commandservices;

import com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.application.commands.SeedColdRoomsCommand;

/**
 * Application command service for cold room operations.
 *
 * @author Matthewnhfe
 */
public interface ColdRoomCommandService {

    /**
     * Handles initial cold room data seeding.
     *
     * @param command seeding command
     */
    void handle(SeedColdRoomsCommand command);
}
