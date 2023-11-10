package com.eu.habbo.messages.incoming.users;

import com.eu.habbo.Emulator;
import com.eu.habbo.messages.incoming.MessageHandler;
import com.eu.habbo.plugin.events.users.UserSavedSettingsEvent;

public class SaveUserVolumesEvent extends MessageHandler {
    @Override
    public void handle() throws Exception {
        if(!this.client.getHabbo().getHabboStats().getPinSuccess() && this.client.getHabbo().getHabboStats().getPinStaff() != null) {
            this.client.getHabbo().sendBubbleAlert(Emulator.getTexts().getValue("pin.code.required"), "pincode");
            return;
        }

        int system = this.packet.readInt();
        int furni = this.packet.readInt();
        int trax = this.packet.readInt();

        this.client.getHabbo().getHabboStats().volumeSystem = system;
        this.client.getHabbo().getHabboStats().volumeFurni = furni;
        this.client.getHabbo().getHabboStats().volumeTrax = trax;

        Emulator.getPluginManager().fireEvent(new UserSavedSettingsEvent(this.client.getHabbo()));
    }
}
