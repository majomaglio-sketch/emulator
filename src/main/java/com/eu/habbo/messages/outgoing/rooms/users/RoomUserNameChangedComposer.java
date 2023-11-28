package com.eu.habbo.messages.outgoing.rooms.users;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.customize.CustomizeManager;
import com.eu.habbo.habbohotel.customize.Username.Background;
import com.eu.habbo.habbohotel.customize.Username.BorderName;
import com.eu.habbo.habbohotel.customize.Username.ColorName;
import com.eu.habbo.habbohotel.customize.Username.IconName;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.messages.ServerMessage;
import com.eu.habbo.messages.outgoing.MessageComposer;
import com.eu.habbo.messages.outgoing.Outgoing;

public class RoomUserNameChangedComposer extends MessageComposer {

    private final int userId;
    private final int roomId;
    private final String name;
    private final String formatIcon = "<img src='https://images.habbo.je/c_images/customize/icons/%icon%.png' width='20' height='20' style='position: relative; margin-right: 3px; top: -3px' />";
    private final String formatBackground = "%content%";

    public RoomUserNameChangedComposer(Habbo habbo) {
        this(habbo, false);
    }

    public RoomUserNameChangedComposer(Habbo habbo, boolean includePrefix) {
        this.userId = habbo.getHabboInfo().getId();
        this.roomId = habbo.getRoomUnit().getId();
        String prefix = (includePrefix && habbo.getHabboInfo().getRank().hasPrefix()) ? Room.PREFIX_FORMAT.replace("%color%", habbo.getHabboInfo().getRank().getPrefixColor()).replace("%prefix%", habbo.getHabboInfo().getRank().getPrefix()) : "";

        CustomizeManager customizeManager = Emulator.getGameEnvironment().getCustomizeManager();

        BorderName borderName = customizeManager.getBorderName(habbo.getHabboInfo().getBorderId());

        ColorName colorName = customizeManager.getColorName(habbo.getHabboInfo().getColorId());
        String colorUsername = colorName != null ? CustomizeManager.mixedColours(habbo.getHabboInfo().getUsername(), colorName) : habbo.getHabboInfo().getUsername();

        String finalUsername = "";

        if(borderName != null){
            finalUsername = CustomizeManager.colouredUsernameWithBorder(borderName, habbo.getHabboInfo().getUsername(), colorUsername);
        }else {
            finalUsername = colorUsername;
        }



        IconName iconName = customizeManager.getIconName(habbo.getHabboInfo().getIconId());
        String icon = iconName != null ? formatIcon.replace("%icon%", iconName.getData()) : "";

        Background backgroundName = customizeManager.getBackground(habbo.getHabboInfo().getBackgroundId());

        this.name = prefix + icon + (backgroundName != null ? "<div class=\"customise-chat\" style=\"background-image: url(https://images.habbo.je/c_images/customize/backgrounds/" + backgroundName.getData() + ".gif)\">"+finalUsername+"</div>" : finalUsername);
    }

    public RoomUserNameChangedComposer(int userId, int roomId, String name) {
        this.userId = userId;
        this.roomId = roomId;
        this.name = name;
    }

    @Override
    protected ServerMessage composeInternal() {
        this.response.init(Outgoing.RoomUserNameChangedComposer);
        this.response.appendInt(this.userId);
        this.response.appendInt(this.roomId);
        this.response.appendString(this.name);
        return this.response;
    }

}