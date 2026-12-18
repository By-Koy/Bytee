package com.github.by_koy;

import com.slack.api.bolt.App;
import com.slack.api.bolt.socket_mode.SocketModeApp;
import com.slack.api.model.event.MemberJoinedChannelEvent;
import com.slack.api.model.event.MemberLeftChannelEvent;

public class Main {
    public static void main(String[] args) throws Exception {
        App app = new App();

        app.command("/ping", (req, ctx) -> {
            return ctx.ack("Pong!");
        });

        app.command("/bite", (req, ctx) -> {
            var message = ctx.client().chatPostMessage(r -> r
                    .channel(req.getContext().getChannelId())
                    .text("<@U0ALZQ9FP9P> Help!!! <@" + ctx.getRequestUserId() +"> bit me!!!"));
            if (!message.isOk()) {
                ctx.logger.error("Bite: chat.postMessage failed: {}", message.getError());
            }

            return ctx.ack();
        });

        app.event(MemberJoinedChannelEvent.class , (payload, ctx) -> {
            var event = payload.getEvent();
            var message = ctx.client().chatPostMessage(r -> r
                    .channel(event.getChannel())
                    .text("Hi <@" + event.getUser() + ">\nWelcome to the aquarium!"));
            if (!message.isOk()) {
                ctx.logger.error("ChannelJoin: chat.postMessage failed: {}", message.getError());
            }
            return ctx.ack();
        });

        app.event(MemberLeftChannelEvent.class , (payload, ctx) -> {
            var event = payload.getEvent();
            var message = ctx.client().chatPostMessage(r -> r
                    .channel(event.getChannel())
                    .text("Bye <@" + event.getUser() + ">\nEnjoy the oxygen!"));
            if (!message.isOk()) {
                ctx.logger.error("ChannelLeave: chat.postMessage failed: {}", message.getError());
            }
            return ctx.ack();
        });

        new SocketModeApp(app).start();
    }
}
