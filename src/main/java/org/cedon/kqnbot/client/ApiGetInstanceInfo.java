package org.cedon.kqnbot.client;

import java.text.MessageFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.cedon.kqnbot.template.dto.ServerInfoDTO;
import org.cedon.kqnbot.template.vo.ServerInfoVO;
import org.cedon.kqnbot.util.ConvertUtils;
import org.cedon.kqnbot.util.URLUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.alibaba.fastjson2.JSON;

import cn.hutool.http.HttpUtil;

/**
 * mcsmanager API | 获取实例信息
 */
public class ApiGetInstanceInfo {

    private static final Logger logger = LoggerFactory.getLogger(ApiGetInstanceInfo.class);

    private ServerInfoDTO serverInfoDTO;
    private ServerInfoVO serverInfoVO;

    private String instanceInfoPattern = """
            服务器名称:{0}
            服务器状态:{1}
            在线人数:{2}/{3}
            MineCraft版本:{4}
            获取时间:{5}""";

    /**
     * 获取服务器基本信息, 返回JSON
     * 并生成对应的 DTO 和 VO
     * 包括但不限于在线状态以及玩家人数
     * 
     * @param url      管理地址
     * @param apikey   api密钥
     * @param uuid     服务器实例ID
     * @param daemonId 守护进程ID
     * @return 服务器当前基本信息
     */
    public ApiGetInstanceInfo(String url, String apikey, String uuid, String daemonId) {

        /**
         * 构建URL并发送GET请求, 获取JSON格式res
         */
        String URLofInstance = URLUtils.buildURLofInstance(url, apikey, uuid, daemonId);
        logger.info("{}", URLofInstance);

        /**
         * 反序列化, 生成DTO和VO
         * Convert JSON to Java Object
         */
        serverInfoDTO = JSON.parseObject(HttpUtil.get(URLofInstance), ServerInfoDTO.class);
        serverInfoVO = ConvertUtils.toServerInfoVO(serverInfoDTO);
        // String status;

        // JSONObject data = res.getJSONObject("data");
        // JSONObject config = data.getJSONObject("config");
        // JSONObject info = data.getJSONObject("info");
        // String nickname = config.getString("nickname");
        // Boolean mcPingOnline = info.getBooleanValue("mcPingOnline");
        // if (mcPingOnline == true) {
        // status = "Online";
        // } else {
        // status = "Offline";
        // }

        // String currentPlayers = info.getString("currentPlayers");
        // String maxPlayers = info.getString("maxPlayers");
        // String version = info.getString("version");
    }

    public String getTextMessage() {
        String instanceInfo = MessageFormat.format(
                instanceInfoPattern,
                serverInfoVO.getNickname(),
                serverInfoVO.getStatus(),
                serverInfoVO.getCurrentPlayers(),
                serverInfoVO.getMaxPlayers(),
                serverInfoVO.getVersion(),
                serverInfoVO.getQueryTime());
        return instanceInfo;
    }

    public ServerInfoDTO getDTO() {
        return serverInfoDTO;
    }

    public ServerInfoVO getVO() {
        return serverInfoVO;
    }
}
