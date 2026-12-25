package org.cedon.kqnbot.template.mapping;

import org.w3c.dom.Document;

import jakarta.annotation.PostConstruct;

import org.cedon.kqnbot.template.TemplateMapperRegistry;
import org.cedon.kqnbot.template.TemplateMapper;
import org.cedon.kqnbot.template.vo.ServerInfoVO;
import org.springframework.stereotype.Component;

@Component
public class ServerInfoMapper implements TemplateMapper<ServerInfoVO> {

    private TemplateMapperRegistry templateMapperRegistry;

    public ServerInfoMapper(TemplateMapperRegistry templateMapperRegistry) {
        this.templateMapperRegistry = templateMapperRegistry;
    }

	@PostConstruct
    public void init() {
        templateMapperRegistry.register(getTargetVO(), this);
    }

    /**
     * 将VO的参数传入对应的SVG
     * 
     * @param doc
     * @param serverInfoVO
     * @return
     */
    @Override
    public Document setupData(Document doc, ServerInfoVO serverInfoVO) {
        doc.getElementById("nickName").setTextContent(serverInfoVO.getNickname());
        doc.getElementById("status").setTextContent(serverInfoVO.getStatus());
        doc.getElementById("playerNumber")
                .setTextContent(serverInfoVO.getCurrentPlayers() + "/" + serverInfoVO.getMaxPlayers());
        doc.getElementById("version").setTextContent(serverInfoVO.getVersion());
        doc.getElementById("queryTime").setTextContent(serverInfoVO.getQueryTime());
        return doc;
    }

    @Override
    public Class<ServerInfoVO> getTargetVO() {
        return ServerInfoVO.class;
    }
}
