package com.github.by_koy;

import com.slack.api.bolt.App;
import com.slack.api.bolt.response.Response;
import com.slack.api.bolt.socket_mode.SocketModeApp;
import com.slack.api.model.event.*;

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

        app.event(MessageEvent.class, (payload, ctx) -> {
            var event = payload.getEvent();
            var message = event.getText().toLowerCase();

            if (event.getUser().equals(event.getBotId())) {
                return ctx.ack();
            }

            String text;
            if (message.contains("*fish noises*")) {
                text = "Blub blub blub!";
            } else if (message.contains("blub")) {
                text = "Blub blub blub!";
            } else if (message.contains("shark")) {
                text = "Hey!! did you talk about me?? :33";
            } else if (message.contains("love bytee")) {
                text = "Awwww I love you too!! :cat-heart:";
            } else if (message.contains("hate bytee")) {
                text = "<@U0ALZQ9FP9P>!! <@" + event.getUser() + "> said they hate me!!! :cryign:";
            } else {
                return ctx.ack();
            }

            var response = ctx.client().chatPostMessage(r -> r
                    .channel(event.getChannel())
                    .text(text)
            );

            return ctx.ack();
        });

        new SocketModeApp(app).start();
    }
}
