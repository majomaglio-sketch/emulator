package com.eu.habbo.habbohotel.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.Room;

public class HidePyramidCommand extends Command {
    public HidePyramidCommand() {
        super("cmd_hide_pyramid", Emulator.getTexts().getValue("commands.keys.cmd_hide_pyramid").split(";"));
    }

    @Override
    public boolean handle(GameClient gameClient, String[] params) throws Exception {
        Room room = gameClient.getHabbo().getHabboInfo().getCurrentRoom();

        if (room != null) {
            if (room.isOwner(gameClient.getHabbo())) {
                room.setHidePyramid(!room.isHidePyramid());
                gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.succes.cmd_hide_pyramid." + (room.isHidePyramid() ? "hidden" : "shown")));
            } else {
                gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.errors.cmd_hide_pyramid.permission"));
            }
        }

        return true;
    }
}
