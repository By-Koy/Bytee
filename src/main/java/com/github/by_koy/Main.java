package com.github.by_koy;

import com.slack.api.bolt.App;
import com.slack.api.bolt.socket_mode.SocketModeApp;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws Exception {
        App app = new App();

        app.command("/ping", (req, ctx) -> {
            return ctx.ack(":wave: Hello!");
        });

        new SocketModeApp(app).start();
    }
}
