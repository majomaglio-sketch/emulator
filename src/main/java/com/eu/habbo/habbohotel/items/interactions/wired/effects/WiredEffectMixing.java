package com.eu.habbo.habbohotel.items.interactions.wired.effects;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.items.Item;
import com.eu.habbo.habbohotel.items.interactions.InteractionRoller;
import com.eu.habbo.habbohotel.items.interactions.InteractionWiredEffect;
import com.eu.habbo.habbohotel.items.interactions.wired.WiredSettings;
import com.eu.habbo.habbohotel.rooms.*;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.habbohotel.users.HabboItem;
import com.eu.habbo.habbohotel.wired.WiredEffectType;
import com.eu.habbo.habbohotel.wired.WiredHandler;
import com.eu.habbo.messages.ServerMessage;
import com.eu.habbo.messages.incoming.wired.WiredSaveException;
import com.eu.habbo.messages.outgoing.rooms.items.FloorItemOnRollerComposer;
import com.eu.habbo.messages.outgoing.rooms.items.FloorItemUpdateComposer;
import gnu.trove.set.hash.THashSet;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class WiredEffectMixing extends InteractionWiredEffect {
    protected List<HabboItem> items;

    public WiredEffectMixing(ResultSet set, Item baseItem) throws SQLException {
        super(set, baseItem);
        this.items = new ArrayList<>();
    }

    public WiredEffectMixing(int id, int userId, Item item, String extradata, int limitedStack, int limitedSells) {
        super(id, userId, item, extradata, limitedStack, limitedSells);
        this.items = new ArrayList<>();
    }

    @Override
    public boolean execute(RoomUnit roomUnit, Room room, Object[] stuff) {
        this.items.removeIf(item -> item == null || item.getRoomId() != this.getRoomId() || Emulator.getGameEnvironment().getRoomManager().getRoom(this.getRoomId()).getHabboItem(item.getId()) == null);

        if (!this.items.isEmpty()) {
            List<HabboItem> itemsSelects = this.items;
            randomPositionChange(itemsSelects, room);
            return true;
        }

        return false;
    }

    public void randomPositionChange(List<HabboItem> items, Room room) {
        List<HabboItem> habboItemList = new ArrayList<>(items);

        while (habboItemList.size() >= 2) {
            int idx1 = Emulator.getRandom().nextInt(habboItemList.size());
            int idx2 = Emulator.getRandom().nextInt(habboItemList.size());

            while (idx2 == idx1) {
                idx2 = Emulator.getRandom().nextInt(habboItemList.size());
            }

            HabboItem itemOne = habboItemList.get(idx1);
            HabboItem itemTwo = habboItemList.get(idx2);

            if(itemOne != null && itemTwo != null){
                RoomTile oldLocationItemOne = room.getLayout().getTile(itemOne.getX(), itemOne.getY());
                RoomTile oldLocationItemTwo = room.getLayout().getTile(itemTwo.getX(), itemTwo.getY());

                int itemOneX = itemTwo.getX();
                int itemOneY = itemTwo.getY();
                double itemOneZ = itemTwo.getZ();
                double oldOneZ = itemOne.getZ();

                int itemTwoX = itemOne.getX();
                int itemTwoY = itemOne.getY();
                double itemTwoZ = itemOne.getZ();
                double oldTwoZ = itemTwo.getZ();

                itemOne.setX((short) itemOneX);
                itemOne.setY((short) itemOneY);
                itemOne.setZ(itemOneZ);

                itemTwo.setX((short) itemTwoX);
                itemTwo.setY((short) itemTwoY);
                itemTwo.setZ(itemTwoZ);

                RoomTile newLocationItemOne = room.getLayout().getTile((short) itemOne.getX(), (short) itemOne.getY());
                RoomTile newLocationItemTwo = room.getLayout().getTile((short) itemTwo.getX(), (short) itemTwo.getY());

                itemOne.onMove(room, oldLocationItemOne, newLocationItemOne);
                itemOne.needsUpdate(true);
                Emulator.getThreading().run(itemOne);

                itemTwo.onMove(room, oldLocationItemTwo, newLocationItemTwo);
                itemTwo.needsUpdate(true);
                Emulator.getThreading().run(itemTwo);

                /*room.sendComposer(new FloorItemOnRollerComposer(itemOne, null, newLocationItemOne, 0, room).compose());
                room.sendComposer(new FloorItemOnRollerComposer(itemTwo, null, newLocationItemTwo, 0, room).compose());*/

                room.sendComposer(new FloorItemOnRollerComposer(itemOne, null, oldLocationItemOne, oldOneZ, newLocationItemOne, itemOne.getZ(), 0, room).compose());
                room.sendComposer(new FloorItemOnRollerComposer(itemTwo, null, oldLocationItemTwo, oldTwoZ, newLocationItemTwo, itemTwo.getZ(), 0, room).compose());



                //Move item 1
                /*moveItem(room, itemOne, newLocationItemOne, oldLocationItemOne, oldZTwo);
                moveItem(room, itemTwo, newLocationItemTwo, oldLocationItemTwo, oldZOne);*/


                /*if(newLocationItemOne != null && newLocationItemOne.state != RoomTileState.INVALID && newLocationItemOne != oldLocationItemOne && room.furnitureFitsAt(newLocationItemOne, itemOne, itemOne.getRotation(), true) == FurnitureMovementError.NONE) {
                    if(room.moveFurniTo(itemOne, newLocationItemOne, itemOne.getRotation(), null) == FurnitureMovementError.NONE) {
                        //room.sendComposer(new FloorItemOnRollerComposer(itemOne, null, oldLocationItemOne, oldZOne, newLocationItemOne, oldZOne, 0, room).compose());
                        room.sendComposer(new FloorItemOnRollerComposer(itemOne, null, oldLocationItemOne, 0, room).compose());
                    }
                }

                //Move item 2
                if(newLocationItemTwo != null && newLocationItemTwo.state != RoomTileState.INVALID && newLocationItemTwo != oldLocationItemTwo && room.furnitureFitsAt(newLocationItemTwo, itemTwo, itemTwo.getRotation(), true) == FurnitureMovementError.NONE) {
                    if(room.moveFurniTo(itemTwo, newLocationItemTwo, itemTwo.getRotation(), null) == FurnitureMovementError.NONE) {
                       //room.sendComposer(new FloorItemOnRollerComposer(itemTwo, null, oldLocationItemTwo, oldZTwo, newLocationItemTwo, oldZTwo, 0, room).compose());
                        room.sendComposer(new FloorItemOnRollerComposer(itemTwo, null, oldLocationItemTwo, 0, room).compose());
                    }
                }*/

                habboItemList.remove(idx1);
                if (idx2 > idx1) {
                    idx2--;
                }
                habboItemList.remove(idx2);

            }
        }
    }

    public void moveItem(Room room, HabboItem item, RoomTile newPosition, RoomTile oldPosition, double oldZ){
        THashSet<RoomTile> tilesToUpdate = new THashSet<>();

        if (oldPosition != null) {
            if (newPosition.state != RoomTileState.INVALID) {
                if (!room.hasHabbosAt(oldPosition.x, oldPosition.y) || item.isWalkable() || item.getBaseItem().allowSit()) {

                    THashSet<RoomTile> tiles = room.getLayout().getTilesAt(newPosition, item.getBaseItem().getWidth(), item.getBaseItem().getLength(), item.getRotation());

                    double highestZ = oldZ;

                    double stackHeight = room.getStackHeight(oldPosition.x, (short) oldZ, false, item);

                    if (stackHeight > highestZ) {
                        highestZ = stackHeight;
                    }

                    if (highestZ != -1d) {
                        tilesToUpdate.addAll(tiles);

                        double offsetZ = highestZ;

                        if(highestZ == item.getZ()){
                            offsetZ = highestZ -  - item.getZ();
                        }

                        tilesToUpdate.addAll(room.getLayout().getTilesAt(room.getLayout().getTile(item.getX(), item.getY()), item.getBaseItem().getWidth(), item.getBaseItem().getLength(), item.getRotation()));

                        room.sendComposer(new FloorItemOnRollerComposer(item, null, newPosition, offsetZ, room).compose());

                        if (room.hasHabbosAt(newPosition.x, newPosition.y)) {
                            THashSet<Habbo> habbos = room.getHabbosAt(newPosition.x, newPosition.y);
                            for (Habbo habbo : habbos) {
                                try {
                                    item.onWalkOn(habbo.getRoomUnit(), room, null);
                                } catch (Exception e) {

                                }
                            }
                        }

                        item.needsUpdate(true);
                        room.updateTiles(tilesToUpdate);
                    }
                }
            }
        }
    }

    @Override
    public String getWiredData() {
        return WiredHandler.getGsonBuilder().create().toJson(new WiredEffectMixing.JsonData(
                this.getDelay(),
                this.items.stream().map(HabboItem::getId).collect(Collectors.toList())
        ));
    }

    @Override
    public void serializeWiredData(ServerMessage message, Room room) {
        THashSet<HabboItem> items = new THashSet<>();

        for (HabboItem item : this.items) {
            if (item.getRoomId() != this.getRoomId() || Emulator.getGameEnvironment().getRoomManager().getRoom(this.getRoomId()).getHabboItem(item.getId()) == null)
                items.add(item);
        }

        for (HabboItem item : items) {
            this.items.remove(item);
        }
        message.appendBoolean(false);
        message.appendInt(WiredHandler.MAXIMUM_FURNI_SELECTION);
        message.appendInt(this.items.size());
        for (HabboItem item : this.items)
            message.appendInt(item.getId());

        message.appendInt(this.getBaseItem().getSpriteId());
        message.appendInt(this.getId());
        message.appendString("");
        message.appendInt(0);
        message.appendInt(0);
        message.appendInt(this.getType().code);
        message.appendInt(this.getDelay());
        message.appendInt(0);
    }

    @Override
    public void loadWiredData(ResultSet set, Room room) throws SQLException {
        this.items = new ArrayList<>();
        String wiredData = set.getString("wired_data");

        if (wiredData.startsWith("{")) {
            WiredEffectMixing.JsonData data = WiredHandler.getGsonBuilder().create().fromJson(wiredData, WiredEffectMixing.JsonData.class);
            this.setDelay(data.delay);

            for (Integer id: data.itemIds) {
                HabboItem item = room.getHabboItem(id);
                if (item != null) {
                    this.items.add(item);
                }
            }
        } else {
            String[] wiredDataOld = wiredData.split("\t");

            if (wiredDataOld.length >= 1) {
                this.setDelay(Integer.parseInt(wiredDataOld[0]));
            }
            if (wiredDataOld.length == 2) {
                if (wiredDataOld[1].contains(";")) {
                    for (String s : wiredDataOld[1].split(";")) {
                        HabboItem item = room.getHabboItem(Integer.parseInt(s));

                        if (item != null)
                            this.items.add(item);
                    }
                }
            }
        }
    }

    @Override
    public void onPickUp() {
        this.items.clear();
        this.setDelay(0);
    }

    @Override
    public boolean saveData(WiredSettings settings, GameClient gameClient) throws WiredSaveException {
        int itemsCount = settings.getFurniIds().length;

        if(itemsCount > Emulator.getConfig().getInt("hotel.wired.furni.selection.count")) {
            throw new WiredSaveException("Too many furni selected");
        }

        List<HabboItem> newItems = new ArrayList<>();

        for (int i = 0; i < itemsCount; i++) {
            int itemId = settings.getFurniIds()[i];
            HabboItem it = Emulator.getGameEnvironment().getRoomManager().getRoom(this.getRoomId()).getHabboItem(itemId);

            if(it == null)
                throw new WiredSaveException(String.format("Item %s not found", itemId));

            newItems.add(it);
        }

        int delay = settings.getDelay();

        if(delay > Emulator.getConfig().getInt("hotel.wired.max_delay", 20))
            throw new WiredSaveException("Delay too long");

        this.items.clear();
        this.items.addAll(newItems);
        this.setDelay(delay);

        return true;
    }

    @Override
    public WiredEffectType getType() {
        return WiredEffectType.CHASE;
    }

    static class JsonData {
        int delay;
        List<Integer> itemIds;

        public JsonData(int delay, List<Integer> itemIds) {
            this.delay = delay;
            this.itemIds = itemIds;
        }
    }
}
