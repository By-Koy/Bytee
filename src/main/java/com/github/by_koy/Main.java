package com.github.by_koy;

import com.slack.api.bolt.App;
import com.slack.api.bolt.socket_mode.SocketModeApp;
import com.slack.api.model.event.ChannelJoinedEvent;

public class Main {
    public static void main(String[] args) throws Exception {
        App app = new App();

        app.command("/ping", (req, ctx) -> {
            return ctx.ack("Pong!");
        });

        app.event(ChannelJoinedEvent.class , (payload, ctx) -> {
            return ctx.ack();
        });

        new SocketModeApp(app).start();
    }
}
