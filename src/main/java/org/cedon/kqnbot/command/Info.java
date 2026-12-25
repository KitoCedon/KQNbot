package org.cedon.kqnbot.command;

import com.mikuac.shiro.annotation.AnyMessageHandler;
import com.mikuac.shiro.annotation.MessageHandlerFilter;
import com.mikuac.shiro.annotation.common.Shiro;
import com.mikuac.shiro.common.utils.MsgUtils;
import com.mikuac.shiro.core.Bot;
import com.mikuac.shiro.dto.event.message.AnyMessageEvent;

import org.cedon.kqnbot.client.ApiGetInstanceInfo;
import org.cedon.kqnbot.properties.McsmProperties;
import org.cedon.kqnbot.template.TemplateRender;
import org.cedon.kqnbot.template.vo.ServerInfoVO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.nio.file.Paths;
import java.util.Base64;
import java.util.Map;
import java.util.regex.Matcher;

@Shiro
@Component
public class Info {

	private static final Logger logger = LoggerFactory.getLogger(Info.class);

	private final TemplateRender templateRender;

	private final McsmProperties mcsmProperties;

	public Info(McsmProperties mcsmProperties, TemplateRender templateRender) {
		this.mcsmProperties = mcsmProperties;
		this.templateRender = templateRender;
	}

	@AnyMessageHandler
	@MessageHandlerFilter(cmd = "^\\$info(?:\s(.*))?$")
	public void handler(Bot bot, AnyMessageEvent event, Matcher matcher) {

		Map<String, String> instances = mcsmProperties.getInstances();

		String instanceName = matcher.group(1);
		if (instanceName == null || instanceName.trim().isEmpty()) {
			bot.sendMsg(event, "缺少参数, 请使用格式: $info <实例名>", false);
			return;
		}

		instanceName = instanceName.toLowerCase();
		logger.info("获取到实例参数: {}", instanceName);

		String uuid = instances.get(instanceName);

		if (uuid == null) {
			bot.sendMsg(event, "未找到对应的实例配置: " + instanceName, false);
			return;
		}

		try {
			ApiGetInstanceInfo instanceInfo =
					new ApiGetInstanceInfo(
							mcsmProperties.getUrl(),
							mcsmProperties.getApikey(),
							uuid,
							mcsmProperties.getDaemonId());

			ServerInfoVO serverInfoVO = instanceInfo.getVO();
			byte[] png =
					templateRender.renderSVG2PNG(
							Paths.get("static/svg/ServerInfo.svg"), serverInfoVO);
			String base64 = "base64://" + Base64.getEncoder().encodeToString(png);
			bot.sendMsg(event, MsgUtils.builder().img(base64).build(), false);
		} catch (Exception e) {
			logger.error("获取实例信息失败: {}", e.getMessage(), e);
			bot.sendMsg(event, "获取实例信息失败,可能是实例不存在,请稍后再试。", false);
		}
	}
}
