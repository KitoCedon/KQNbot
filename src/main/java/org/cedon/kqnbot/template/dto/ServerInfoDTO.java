package org.cedon.kqnbot.template.dto;

import java.util.List;

import com.alibaba.fastjson2.annotation.JSONField;
import com.alibaba.fastjson2.reader.ObjectReader;
import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Type;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ServerInfoDTO {

    private ServerData data;

    private Info info;

    @Data
    @NoArgsConstructor
    public static class ServerData {

        private Config config;

        @Data
        @NoArgsConstructor
        public static class Config {
            private String nickname;
        }
    }

    @Data
    @NoArgsConstructor
    public static class Info {

        @JSONField(name = "mcPingOnline", deserializeUsing = StatusReader.class)
        private String status;

        private String currentPlayers;

        private String maxPlayers;

        private String version;

        private List<String> playersChart;
    }

    public static class StatusReader implements ObjectReader<String> {
        @Override
        public String readObject(JSONReader reader, Type fieldType, Object fieldName, long features) {
            return reader.readBool() ? "Online" : "Offline";
        }
    }
}
