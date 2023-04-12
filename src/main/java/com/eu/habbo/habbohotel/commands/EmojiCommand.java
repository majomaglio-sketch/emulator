package com.eu.habbo.habbohotel.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.RoomChatMessageBubbles;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.messages.outgoing.users.MeMenuSettingsComposer;

public class EmojiCommand extends Command{

    public EmojiCommand() {
        super("cmd_emojis", Emulator.getTexts().getValue("commands.keys.cmd_emojis").split(";"));
    }

    @Override
    public boolean handle(GameClient gameClient, String[] params) throws Exception {
        Habbo habbo = gameClient.getHabbo();

        if(habbo != null){
            habbo.getHabboStats().allowEmojis = !habbo.getHabboStats().allowEmojis;
            gameClient.sendResponse(new MeMenuSettingsComposer(gameClient.getHabbo()));
            habbo.whisper(Emulator.getTexts().getValue("commands.message.cmd_emojis." + (habbo.getHabboStats().allowEmojis ? "enable" : "disabled")), RoomChatMessageBubbles.ALERT);
            return true;
        }

        return false;
    }
    
}
