package com.eu.habbo.messages.incoming.inventory;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.users.HabboItem;
import com.eu.habbo.messages.incoming.MessageHandler;
import com.eu.habbo.messages.outgoing.inventory.InventoryItemsComposer;
import com.eu.habbo.messages.outgoing.inventory.InventoryRefreshComposer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeleteFurniEvent extends MessageHandler {
    @Override
    public void handle() throws Exception {
        if(!this.client.getHabbo().getHabboStats().getPinSuccess() && this.client.getHabbo().getHabboStats().getPinStaff() != null) {
            this.client.getHabbo().sendBubbleAlert(Emulator.getTexts().getValue("pin.code.required"), "pincode");
            return;
        }

       int itemId = this.packet.readInt();

       if(itemId == 0) return;

       HabboItem item = this.client.getHabbo().getInventory().getItemsComponent().getHabboItem(itemId);

       if (item == null) return;

       if (itemId == item.getId() && client.getHabbo().getHabboInfo().getId() == item.getUserId() && item.getRoomId() == 0){
           try (Connection connection = Emulator.getDatabase().getDataSource().getConnection(); PreparedStatement statement = connection.prepareStatement("DELETE FROM items WHERE id = ?")) {
               statement.setInt(1, item.getId());
               statement.execute();

               this.client.getHabbo().getInventory().getItemsComponent().removeHabboItem(item);

               this.client.getHabbo().getClient().sendResponse(new InventoryRefreshComposer());
               this.client.getHabbo().getClient().sendResponse(new InventoryItemsComposer(0, 1, this.client.getHabbo().getClient().getHabbo().getInventory().getItemsComponent().getItems()));
           } catch (SQLException e) {
               System.out.println(e.getMessage());
           }
       }
    }
}
