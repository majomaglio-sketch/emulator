package com.eu.habbo.messages.outgoing.hotelview;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.messages.ServerMessage;
import com.eu.habbo.messages.outgoing.MessageComposer;
import com.eu.habbo.messages.outgoing.Outgoing;

public class BonusRareComposer extends MessageComposer {
    private final Habbo habbo;

    public BonusRareComposer(Habbo habbo) {
        this.habbo = habbo;
    }

    @Override
    protected ServerMessage composeInternal() {
        this.response.init(Outgoing.BonusRareComposer);
        this.response.appendString(Emulator.getConfig().getValue("hotel.bonus_rares.item_image_url"));
        this.response.appendInt(Emulator.getConfig().getInt("hotel.bonus_rares.item_id", 0)); //Furniture ID

        int score = Emulator.getConfig().getInt("hotel.bonus_rares.points", 120);

        this.response.appendInt(score); //Total Required
        this.response.appendInt(this.habbo.getHabboInfo().getBonusPoints());

        return this.response;
    }
}
