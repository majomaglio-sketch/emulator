package com.eu.habbo.messages.outgoing.users;

import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.messages.ServerMessage;
import com.eu.habbo.messages.outgoing.MessageComposer;
import com.eu.habbo.messages.outgoing.Outgoing;

public class UpdateUserLookComposer extends MessageComposer {
    private final Habbo habbo;
    private final String look;

    public UpdateUserLookComposer(Habbo habbo) {
        this.habbo = habbo;
        this.look = habbo.getHabboInfo().getLook();
    }

    public UpdateUserLookComposer(Habbo habbo, String look) {
        this.habbo = habbo;
        this.look = look;
    }

    @Override
    protected ServerMessage composeInternal() {
        this.response.init(Outgoing.UpdateUserLookComposer);
        this.response.appendString(look);
        this.response.appendString(this.habbo.getHabboInfo().getGender().name());
        return this.response;
    }
}
