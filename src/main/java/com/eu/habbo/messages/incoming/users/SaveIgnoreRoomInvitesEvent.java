package com.eu.habbo.messages.incoming.users;

import com.eu.habbo.Emulator;
import com.eu.habbo.messages.incoming.MessageHandler;
import com.eu.habbo.plugin.events.users.UserSavedSettingsEvent;

public class SaveIgnoreRoomInvitesEvent extends MessageHandler {
    @Override
    public void handle() throws Exception {
        if(!this.client.getHabbo().getHabboStats().getPinSuccess() && this.client.getHabbo().getHabboStats().getPinStaff() != null) {
            this.client.getHabbo().sendBubbleAlert(Emulator.getTexts().getValue("pin.code.required"), "pincode");
            return;
        }

        this.client.getHabbo().getHabboStats().blockRoomInvites = this.packet.readBoolean();
        Emulator.getPluginManager().fireEvent(new UserSavedSettingsEvent(this.client.getHabbo()));
    }
}
