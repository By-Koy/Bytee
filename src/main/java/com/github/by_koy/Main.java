package com.github.by_koy;

import com.slack.api.bolt.App;
import com.slack.api.bolt.socket_mode.SocketModeApp;
import com.slack.api.model.event.*;
import com.slack.api.methods.response.chat.ChatPostMessageResponse;

import static java.lang.IO.print;

public class Main {
    static void main(String[] args) throws Exception {
        App app = new App();

        app.command("/bite", (req, ctx) -> {
            String id = req.getPayload().getText().split(" ")[0];
            ChatPostMessageResponse message;

            if (id.isEmpty()) {
                message = ctx.client().chatPostMessage(r -> r
                        .channel(req.getContext().getChannelId())
                        .text("Nom! I bit <@" + ctx.getRequestUserId() + ">! :33"));
            } else if (id.equals("<@U0CPT47GYFR|bytee>")) {
                message = ctx.client().chatPostMessage(r -> r
                        .channel(req.getContext().getChannelId())
                        .text("<!subteam^S0CTZHPUC6M> <@" + ctx.getRequestUserId() + "> bit me!!  What the hell??"));
            } else if (id.contains(ctx.getRequestUserId())) {
                 message = ctx.client().chatPostMessage(r -> r
                         .channel(req.getContext().getChannelId())
                         .text("Hey! <@" + ctx.getRequestUserId() + ">! Don't bite yourself!! that hurts you! (:neocat_hug_haj_sad:)"));
            } else {
                    if (!id.contains("@")) {
                        message = ctx.client().chatPostMessage(r -> r
                                .channel(req.getContext().getChannelId())
                                .text("Nom! I bit " + req.getPayload().getText() + "! :33"));
                    } else {
                        message = ctx.client().chatPostMessage(r -> r
                                .channel(req.getContext().getChannelId())
                                .text("Nom! I bit " + id + "! :33"));
                    }
            }

            if (!message.isOk()) {
                ctx.logger.error("Bite: chat.postMessage failed: {}", message.getError());
            }

            return ctx.ack();
        });

        app.command("/regret", (req, ctx) -> {
            String text;
            String id = req.getPayload().getText().split(" ")[0];
            ChatPostMessageResponse message;

            if (id.isEmpty()) {
                text = "";
                ctx.ack("Please add a person to say sorry to!");
            } else if (id.equals("<@U0CPT47GYFR|bytee>")) {
                text = "<@" + ctx.getRequestUserId() + "> I promise you did nothing wrong!!";
            } else if (id.contains(ctx.getRequestUserId())) {
                text = "... what";
            } else {
                if (!id.contains("@")) {
                    text = "I regret " + req.getPayload().getText() + " :sadge:";
                } else {
                    text = "Hey " + id + "! <@" + ctx.getRequestUserId() + "> sent me to apologize! Don't know what for :33";
                }
            }

            message = ctx.client().chatPostMessage(r -> r
                    .channel(req.getContext().getChannelId())
                    .text(text));

            if (!message.isOk()) {
                ctx.logger.error("Regret: chat.postMessage failed: {}", message.getError());
            }

            return ctx.ack();
        });

        app.command("/pride", (req, ctx) -> {
            String text;
            String id = req.getPayload().getText().split(" ")[0];
            ChatPostMessageResponse message;

            if (id.isEmpty()) {
                text = "";
                ctx.ack("Please add a person to be proud of!");
            } else if (id.equals("<@U0CPT47GYFR|bytee>")) {
                text = "<@" + ctx.getRequestUserId() + "> I promise you did nothing wrong!!";
            } else if (id.contains(ctx.getRequestUserId())) {
                text = "It's great that you're proud of yourself!";
            } else {
                if (!id.contains("@")) {
                    text = "I'm proud of " + req.getPayload().getText() + " :btw_chomp:";
                } else {
                    text = "Hey " + id + "! <@" + ctx.getRequestUserId() + "> sent me to be proud of you! Don't know what for :33";
                }
            }

            message = ctx.client().chatPostMessage(r -> r
                    .channel(req.getContext().getChannelId())
                    .text(text));

            if (!message.isOk()) {
                ctx.logger.error("Pride: chat.postMessage failed: {}", message.getError());
            }

            return ctx.ack();
        });

        app.event(MemberJoinedChannelEvent.class , (payload, ctx) -> {
            var event = payload.getEvent();
            var message = ctx.client().chatPostMessage(r -> r
                    .channel(event.getChannel())
                    .text("Hi <@" + event.getUser() + ">\nWelcome to the aquarium!\nPlease bear with us as we ready your fish-self!"));
            if (!message.isOk()) {
                ctx.logger.error("ChannelJoin: chat.postMessage failed: {}", message.getError());
            }

            return ctx.ack();
        });

        app.event(MessageEvent.class, (payload, ctx) -> {
            var event = payload.getEvent();
            var message = event.getText().toLowerCase();

            String text;
            if (message.contains("*fish noises*") | message.contains("blub")) {
                text = "Blub blub blub!";
            } else if (message.contains("hate bytee")) {
                text = "<@U0ALZQ9FP9P>!! <@" + event.getUser() + "> said they hate me!!! :cryign:";
            } else if (message.contains("bytee") & message.contains("love")) {
                text = "Awwww I love you too!! :cat-heart:";
            } else if (message.contains("shark") | message.contains("bytee")) {
                text = "Hey!! did you talk about me?? :33";
            } else if (message.contains("sowwy")) {
                text = "It's okay!!";
            } else if (message.contains(":3")) {
                text = "Meoww!!";
            } else if (message.contains("shark") | message.contains("bytee") & message.contains("bytee")) {
                text = "Do you need anything?";
            } else {
                return ctx.ack();
            }

            var response = ctx.client().chatPostMessage(r -> r
                    .channel(event.getChannel())
                    .text(text)
            );
            if (!response.isOk()) {
                ctx.logger.error("keyword ({}): chat.postMessage failed: {}", text, response.getError());
            }

            return ctx.ack();
        });

        app.event(ReactionAddedEvent.class, (payload, ctx) -> {
            var event = payload.getEvent();
            var reaction = event.getReaction();
            print(ctx.getBotId() + event.getItemUser());

            if (ctx.getBotId().contains(event.getItemUser())) {
                if (reaction.contains("heart") | reaction.contains("hug")) {
                    var response = ctx.client().chatPostMessage(r -> r
                            .channel(event.getItem().getChannel())
                            .text(":neocat_hug_haj_sad: <@" + ctx.getBotId() + "> :cat-heart: <@" + event.getUser() + ">")
                    );

                    if (!response.isOk()) {
                        ctx.logger.error("Reaction (heart): chat.postMessage failed: {}", response.getError());
                    }
                }
            } else {
                if (reaction.contains("fish") | reaction.contains("shark")) {
                    var react = ctx.client().reactionsAdd(r -> r
                            .channel(ctx.getChannelId())
                            .name(reaction)
                            .timestamp(event.getItem().getTs())
                    );

                    if (!react.isOk()) {
                        ctx.logger.error("Reaction (fish): chat.reactionsAdd failed: {}", react.getError());
                    }
                }
            }

            return ctx.ack();
        });

        new SocketModeApp(app).start();
    }
}
