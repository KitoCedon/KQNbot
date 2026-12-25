package org.cedon.kqnbot.util;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.cedon.kqnbot.template.dto.ServerInfoDTO;
import org.cedon.kqnbot.template.vo.ServerInfoVO;

public class ConvertUtils {
    /**
     * 转换为需要的ServerInfoVO
     * 额外添加了QueryTime
     * 
     * @param serverInfoDTO
     * @return
     */
    public static ServerInfoVO toServerInfoVO(ServerInfoDTO serverInfoDTO) {
        ServerInfoVO serverInfoVO = new ServerInfoVO();
        serverInfoVO.setNickname(serverInfoDTO.getData().getConfig().getNickname());
        serverInfoVO.setStatus(serverInfoDTO.getInfo().getStatus());
        serverInfoVO.setCurrentPlayers(serverInfoDTO.getInfo().getCurrentPlayers());
        serverInfoVO.setMaxPlayers(serverInfoDTO.getInfo().getMaxPlayers());
        serverInfoVO.setVersion(serverInfoDTO.getInfo().getVersion());

        serverInfoVO.setQueryTime(new SimpleDateFormat("yyyy/MM/dd HH:mm:ss").format(new Date()));
        return serverInfoVO;
    }
}
