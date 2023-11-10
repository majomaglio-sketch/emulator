package com.eu.habbo.messages.incoming.rooms;

import com.eu.habbo.Emulator;
import com.eu.habbo.messages.incoming.MessageHandler;

public class RoomRemoveRightsEvent extends MessageHandler {
    @Override
    public void handle() throws Exception {
        if(!this.client.getHabbo().getHabboStats().getPinSuccess() && this.client.getHabbo().getHabboStats().getPinStaff() != null) {
            this.client.getHabbo().sendBubbleAlert(Emulator.getTexts().getValue("pin.code.required"), "pincode");
            return;
        }

        int roomId = this.packet.readInt();

        Emulator.getGameEnvironment().getRoomManager().getRoom(roomId).removeRights(this.client.getHabbo().getHabboInfo().getId());
    }
}