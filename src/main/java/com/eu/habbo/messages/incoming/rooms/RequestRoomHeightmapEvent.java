package com.eu.habbo.messages.incoming.rooms;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.bots.Bot;
import com.eu.habbo.habbohotel.rooms.*;
import com.eu.habbo.habbohotel.users.HabboGender;
import com.eu.habbo.messages.incoming.MessageHandler;
import com.eu.habbo.messages.outgoing.inventory.RemoveBotComposer;
import com.eu.habbo.messages.outgoing.rooms.RoomHeightMapComposer;
import com.eu.habbo.messages.outgoing.rooms.RoomRelativeMapComposer;
import com.eu.habbo.messages.outgoing.rooms.users.RoomUserStatusComposer;
import com.eu.habbo.messages.outgoing.rooms.users.RoomUsersComposer;

import java.util.ArrayList;
import java.util.Arrays;

import static com.eu.habbo.habbohotel.bots.BotManager.MINIMUM_CHAT_SPEED;

public class RequestRoomHeightmapEvent extends MessageHandler {
    @Override
    public void handle() throws Exception {
        if (this.client.getHabbo().getHabboInfo().getLoadingRoom() > 0) {
            Room room = Emulator.getGameEnvironment().getRoomManager().loadRoom(this.client.getHabbo().getHabboInfo().getLoadingRoom());

            if (room != null && room.getLayout() != null) {
                this.client.sendResponse(new RoomRelativeMapComposer(room));

                this.client.sendResponse(new RoomHeightMapComposer(room));

                Emulator.getGameEnvironment().getRoomManager().enterRoom(this.client.getHabbo(), room);

                if(room.getOwnerId() == client.getHabbo().getHabboInfo().getId() && room.getBot(-1) == null && !client.getHabbo().getHabboInfo().getBotWelcome()){
                    Bot bot = new Bot(-1, "Frank", "", "ch-808-1207.sh-990001317-110-153638.hd-180-10.hr-4002-1320.lg-990001180-1233.wa-9903-0.ha-3303-153638", HabboGender.M, -1, "");

                    String[] messages = "Ich heiße dich herzlich willkommen in unserem fantastischen Hotel!;Wir bieten dir großartige;Features, also schau dich gerne bei uns um. Der Battlepass hält spannende Aufgaben und Belohnungen für dich bereit!;Solltest du Fragen haben, zögere nicht, oben rechts auf den Hilfe-Button zu klicken. Ein Mitarbeiter wird sich umgehend bei dir melden und dir weiterhelfen.;Als kleinen Starterbonus schenke ich dir 10.000 Taler und 2.000 Diamanten!;Ich wünsche dir jede Menge Spaß im HabboJE. Bis bald!".split(";");
                    bot.addChatLine("Hallo, "+client.getHabbo().getHabboInfo().getUsername()+"! Ich bin Frank, das Maskottchen von HabboJE.");

                    for (String m : messages){
                        bot.addChatLine(m);
                    }

                    bot.setBubbleId(RoomChatMessageBubbles.FRANK);
                    bot.setChatDelay((short)MINIMUM_CHAT_SPEED);
                    bot.setCanWalk(true);
                    bot.setChatRandom(false);
                    bot.setChatAuto(true);

                    bot.welcomeUser = client.getHabbo();

                    RoomUnit roomUnit = getRoomUnit(room);
                    bot.setRoomUnit(roomUnit);
                    bot.setRoom(room);
                    room.addBot(bot);
                    room.sendComposer(new RoomUsersComposer(bot).compose());
                    room.sendComposer(new RoomUserStatusComposer(bot.getRoomUnit()).compose());
                }
            }
        }
    }

    private RoomUnit getRoomUnit(Room room) {
        RoomUnit roomUnit = new RoomUnit();
        roomUnit.setRotation(RoomUserRotation.SOUTH);
        roomUnit.setLocation(room.getLayout().getDoorTile());

        double stackHeight = room.getLayout().getDoorTile().getStackHeight();
        roomUnit.setPreviousLocationZ(stackHeight);
        roomUnit.setZ(stackHeight);

        roomUnit.setPathFinderRoom(room);
        roomUnit.setRoomUnitType(RoomUnitType.BOT);
        roomUnit.setCanWalk(room.isAllowBotsWalk());
        return roomUnit;
    }
}
