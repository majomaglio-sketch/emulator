package com.eu.habbo.habbohotel.items.interactions.wired.effects;

import com.eu.habbo.habbohotel.items.Item;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.rooms.RoomUnit;
import com.eu.habbo.habbohotel.users.DanceType;
import com.eu.habbo.habbohotel.users.Habbo;

import java.sql.ResultSet;
import java.sql.SQLException;

public class WiredEffectDance extends WiredEffectWhisper {
    public WiredEffectDance(ResultSet set, Item baseItem) throws SQLException {
        super(set, baseItem);
    }

    public WiredEffectDance(int id, int userId, Item item, String extradata, int limitedStack, int limitedSells) {
        super(id, userId, item, extradata, limitedStack, limitedSells);
    }

    @Override
    public boolean execute(RoomUnit roomUnit, Room room, Object[] stuff) {
        try {
            int danceId = Integer.valueOf(this.message);

            Habbo habbo = room.getHabbo(roomUnit);

            if (habbo != null) {
                switch(danceId){
                    case 0:
                    room.dance(habbo, DanceType.NONE);
                    return true;
                    case 1:
                    room.dance(habbo, DanceType.HAB_HOP);
                    return true;
                    case 2:
                    room.dance(habbo, DanceType.POGO_MOGO);
                    return true;
                    case 3:
                    room.dance(habbo, DanceType.DUCK_FUNK);
                    return true;
                    case 4:
                    room.dance(habbo, DanceType.THE_ROLLIE);
                    return true;
                    default:
                    room.dance(habbo, DanceType.NONE);
                    return true;

                }
            }
        } catch (Exception e) {
        }
        return false;
    }
}
