package com.eu.habbo.messages.incoming.hotelview;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.items.Item;
import com.eu.habbo.habbohotel.users.HabboItem;
import com.eu.habbo.messages.incoming.MessageHandler;
import com.eu.habbo.messages.outgoing.hotelview.BonusRareComposer;
import com.eu.habbo.messages.outgoing.inventory.AddHabboItemComposer;
import com.eu.habbo.messages.outgoing.inventory.InventoryRefreshComposer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HotelViewClaimBonusRareEvent extends MessageHandler {
    private static final Logger LOGGER = LoggerFactory.getLogger(HotelViewRequestBonusRareEvent.class);
    @Override
    public void handle() throws Exception {
        if(!this.client.getHabbo().getHabboStats().getPinSuccess() && this.client.getHabbo().getHabboStats().getPinStaff() != null) {
            this.client.getHabbo().sendBubbleAlert(Emulator.getTexts().getValue("pin.code.required"), "pincode");
            return;
        }

        int score = Emulator.getConfig().getInt("hotel.bonus_rares.points", 120);

        if (this.client.getHabbo().getHabboInfo().getBonusPoints() >= score) {

            int itemId = Emulator.getConfig().getInt("hotel.bonus_rares.item_id");
            Item item = Emulator.getGameEnvironment().getItemManager().getItem(itemId);

            if (item == null) {
                LOGGER.error("No se pudo encontrar el elemento {} en la base de datos" , itemId);
                return;
            }

            HabboItem bonusItem = Emulator.getGameEnvironment().getItemManager().createItem(this.client.getHabbo().getHabboInfo().getId() , item , 0 , 0 , "");

            if (bonusItem != null) {
                this.client.getHabbo().getInventory().getItemsComponent().addItem(bonusItem);
                this.client.sendResponse(new AddHabboItemComposer(bonusItem));
                this.client.sendResponse(new InventoryRefreshComposer());
                this.client.getHabbo().giveBonusPoints(-score);
                this.client.sendResponse(new BonusRareComposer(this.client.getHabbo()));
            }
        }


    }
}
