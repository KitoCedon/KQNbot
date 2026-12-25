package org.cedon.kqnbot.template.vo;

import lombok.Data;

@Data
public class ServerInfoVO {
    private String nickname;
    private String status;
    private String currentPlayers;
    private String maxPlayers;
    private String version;
    private String queryTime;
}
