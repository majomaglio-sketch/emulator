package com.eu.habbo.habbohotel.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.RoomChatMessageBubbles;
import com.eu.habbo.habbohotel.users.Habbo;

public class WhisperGroupCommand extends Command{
    public WhisperGroupCommand() {
        super("cmd_whisper_group" , Emulator.getTexts().getValue("commands.keys.cmd_whisper_group").split(";"));
    }

    public static String GROUPWHISPER_KEY = "groupwhisper";

    @Override
    public boolean handle(GameClient gameClient , String[] params) throws Exception {

        String action = params[1].toUpperCase();
        Habbo username = gameClient.getHabbo().getHabboInfo().getCurrentRoom().getHabbo(params[2]);

        if(action.contains("ADD")) {
            if (username != null) {
                if(username != gameClient.getHabbo())
                {
                    if (!gameClient.getHabbo().whisperGroupUser.contains(params[2])){
                        gameClient.getHabbo().getHabboStats().cache.put(GROUPWHISPER_KEY, gameClient.getHabbo().whisperGroupUser.add(params[2]));
                        String GroupUsername = String.join(", ", gameClient.getHabbo().whisperGroupUser);
                        gameClient.getHabbo().whisper("Du hast gerade " + params[2] + " zur Liste der Gurpal-Flüsterer in diesem Raum hinzugefügt. Ihr aktueller Kader besteht aus: " + GroupUsername , RoomChatMessageBubbles.ALERT);
                    }else{
                        gameClient.getHabbo().whisper("Der Benutzer: " + params[2] + " ist bereits in Ihrer Gruppe.");
                    }
                }else {
                    gameClient.getHabbo().whisper("Sie können sich selbst nicht zu Ihrer Gruppe hinzufügen/entfernen!");
                }
            }else {
                gameClient.getHabbo().whisper("Der Benutzer, den Sie hinzufügen/entfernen möchten, befindet sich derzeit nicht im Raum, existiert nicht oder gehört nicht zu Ihrer Gruppe.");
            }
        }else if(action.contains("RM")) {
            if (username != null) {
                if(username != gameClient.getHabbo())
                {
                    if (gameClient.getHabbo().whisperGroupUser.contains(params[2])){
                        gameClient.getHabbo().getHabboStats().cache.put(GROUPWHISPER_KEY, gameClient.getHabbo().whisperGroupUser.remove(params[2]));
                        String GroupUsername = String.join(", ", gameClient.getHabbo().whisperGroupUser);
                        gameClient.getHabbo().whisper("Du hast gerade " + params[1] + " von der Gurpal Whisper-Liste in diesem Raum entfernt. Ihr aktueller Kader besteht aus: " + GroupUsername , RoomChatMessageBubbles.ALERT);
                    }else{
                        gameClient.getHabbo().whisper("Der Benutzer: " + params[2] + " ist bereits in Ihrer Gruppe.");
                    }
                }else {
                    gameClient.getHabbo().whisper("Sie können sich selbst nicht zu Ihrer Gruppe hinzufügen/entfernen!");
                }
            }else {
                gameClient.getHabbo().whisper("Der Benutzer, den Sie hinzufügen/entfernen möchten, befindet sich derzeit nicht im Raum, existiert nicht oder gehört nicht zu Ihrer Gruppe.");
            }
        }
        return true;
    }
}