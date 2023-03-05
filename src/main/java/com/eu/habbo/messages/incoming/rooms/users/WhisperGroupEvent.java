package com.eu.habbo.messages.incoming.rooms.users;

import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.rooms.RoomChatMessageBubbles;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.messages.incoming.MessageHandler;

public class WhisperGroupEvent extends MessageHandler {
    public static String GROUPWHISPER_KEY = "groupwhisper";

    @Override
    public void handle() throws Exception {

        String name = this.packet.readString();

        Room room = this.client.getHabbo().getHabboInfo().getCurrentRoom();
        if (room == null)
            return;

        Habbo roomOtherUserByHabbo = room.getHabbo(name);
        if (roomOtherUserByHabbo == null) {
            return;
        }

        int userId = this.client.getHabbo().getHabboInfo().getId();
        Habbo roomUserByHabbo = room.getHabbo(userId);
        if (roomUserByHabbo == null) {
            return;
        }

        if(!roomUserByHabbo.whisperGroupUser.contains(name)){

            if (roomUserByHabbo.whisperGroupUser.size() >= 5){
                return;
            }

            roomUserByHabbo.getHabboStats().cache.put(GROUPWHISPER_KEY, roomUserByHabbo.whisperGroupUser.add(name));
            String GroupUsername = String.join(", ", roomUserByHabbo.whisperGroupUser);
            this.client.getHabbo().whisper("Du hast gerade " + name + " zur Liste der Gurpal-Flüsterer in diesem Raum hinzugefügt. Ihr aktueller Kader besteht aus: " + GroupUsername , RoomChatMessageBubbles.ALERT);
        }
        else {
            roomUserByHabbo.getHabboStats().cache.put(GROUPWHISPER_KEY, roomUserByHabbo.whisperGroupUser.remove(name));
            String GroupUsername = String.join(", ", roomUserByHabbo.whisperGroupUser);
            this.client.getHabbo().whisper("Du hast gerade " + name + " von der Gurpal Whisper-Liste in diesem Raum entfernt. Ihr aktueller Kader besteht aus: " + GroupUsername , RoomChatMessageBubbles.ALERT);
        }
    }
}