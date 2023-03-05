package com.eu.habbo.habbohotel.items.interactions.wired.effects;

import java.sql.ResultSet;
import java.sql.SQLException;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.items.Item;
import com.eu.habbo.habbohotel.items.interactions.InteractionWiredEffect;
import com.eu.habbo.habbohotel.items.interactions.wired.WiredSettings;
import com.eu.habbo.habbohotel.permissions.Permission;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.rooms.RoomChatMessageBubbles;
import com.eu.habbo.habbohotel.rooms.RoomUnit;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.habbohotel.wired.WiredEffectType;
import com.eu.habbo.messages.ServerMessage;
import com.eu.habbo.messages.incoming.wired.WiredSaveException;

public class WiredEffectFixRoom extends InteractionWiredEffect {

    public WiredEffectFixRoom(ResultSet set, Item baseItem) throws SQLException {
        super(set, baseItem);
    }

    public WiredEffectFixRoom(int id, int userId, Item item, String extradata, int limitedStack, int limitedSells) {
        super(id, userId, item, extradata, limitedStack, limitedSells);
    }

    @Override
    public boolean execute(RoomUnit roomUnit, Room room, Object[] stuff) {

        Habbo habbo = room.getHabbo(roomUnit);

        if(habbo == null) return false;

        int time = 0;
        if (room.hasAttribute("habbo_fixroom"))
            time = (int) room.getAttribute("habbo_fixroom");

        int total = Integer.parseInt(Emulator.getConfig().getValue("habbo.cmd_fixroom.time"));

        if ((Emulator.getIntUnixTimestamp() >= (time+total)) || (time == 0)) {
            
            if (habbo.getHabboInfo().getUsername().equals(room.getOwnerName()) || habbo.hasPermission(Permission.ACC_ANYROOMOWNER)) {
                String tiles_fixed = String.valueOf(room.getLayout().fixTiles());

                habbo.whisper(Emulator.getTexts().getValue("commands.cmd_habbo_fixroom.0").replace("%fix-count%", tiles_fixed));
                room.setAttribute("habbo_fixroom", Emulator.getIntUnixTimestamp());
                return true;

            } else habbo.whisper(Emulator.getTexts().getValue("commands.error.habbo.generic"));
        } else habbo.whisper(Emulator.getTexts().getValue("commands.error.cmd_ch_command.time"), RoomChatMessageBubbles.ALERT);

        return false;
    }

    @Override
    public String getWiredData() {
        return "";
    }

    @Override
    public void serializeWiredData(ServerMessage message, Room room) {

    }

    @Override
    public void loadWiredData(ResultSet set, Room room) throws SQLException {

    }

    @Override
    public void onPickUp() {

    }

    @Override
    public void onWalk(RoomUnit roomUnit, Room room, Object[] objects) throws Exception {

    }

    @Override
    public boolean saveData(WiredSettings settings, GameClient gameClient) throws WiredSaveException {
        return true;
    }

    @Override
    public WiredEffectType getType() {
        return WiredEffectType.RESET_TIMERS;
    }

    
}
