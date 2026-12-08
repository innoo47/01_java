package com.ohgiraffers.section24.mediator.basic.groupchat.start;

import java.util.ArrayList;
import java.util.List;

public class GroupChat {

    private List<Friend> friends = new ArrayList<>();

    public void join(Friend friend) {
        friends.add(friend);
        friend.setChat(this);
    }

    public void send(Friend sender, String text) {
        for (Friend friend : friends) {
            if (friend != sender) {
                friend.receive(sender.getName(), text);
            }
        }
    }

}
