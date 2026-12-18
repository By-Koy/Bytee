package com.github.by_koy;

import com.slack.api.bolt.App;
import com.slack.api.bolt.socket_mode.SocketModeApp;

public class Main {
    public static void main(String[] args) throws Exception {
        App app = new App();

        app.command("/ping", (req, ctx) -> {
            return ctx.ack("Pong!");
        });

        new SocketModeApp(app).start();
    }
}
