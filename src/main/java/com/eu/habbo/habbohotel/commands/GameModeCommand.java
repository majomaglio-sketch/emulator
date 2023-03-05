package com.eu.habbo.habbohotel.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.RoomChatMessageBubbles;

public class GameModeCommand extends Command {

    public GameModeCommand() {
        super("cmd_game_mode", Emulator.getTexts().getValue("commands.keys.cmd_game_mode").split(";"));
    }

    @Override
    public boolean handle(GameClient gameClient, String[] params) throws Exception {
        gameClient.getHabbo().getHabboStats().gameMode = !gameClient.getHabbo().getHabboStats().gameMode;
        gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.succes.cmd_game_mode." + (gameClient.getHabbo().getHabboStats().gameMode ? "enable" : "disable")), RoomChatMessageBubbles.ALERT);
        return true;
    }
    
}
