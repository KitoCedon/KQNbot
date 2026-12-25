package org.cedon.kqnbot.template;

import org.apache.batik.anim.dom.SAXSVGDocumentFactory;
import org.apache.batik.transcoder.TranscoderInput;
import org.apache.batik.transcoder.TranscoderOutput;
import org.apache.batik.transcoder.image.PNGTranscoder;
import org.apache.batik.util.XMLResourceDescriptor;
import org.cedon.kqnbot.config.BasePathRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.w3c.dom.Document;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.file.Path;

@Component
public class TemplateRender {

	private TemplateMapperRegistry templateMapperRegistry;

	private final BasePathRegistry basePath;

	private static final Logger logger = LoggerFactory.getLogger(TemplateRender.class);

	public TemplateRender(
			BasePathRegistry basePath, TemplateMapperRegistry templateMapperRegistry) {
		this.templateMapperRegistry = templateMapperRegistry;
		this.basePath = basePath;
	}

	public <T> byte[] renderSVG2PNG(Path templatePath, T vo) throws Exception {
		Path filePath = basePath.getBasePath().resolve(templatePath);
		Document doc = loadSvgDoc(filePath);
		// 根据VO类型获取对应mapper
		@SuppressWarnings("unchecked")
		TemplateMapper<T> mapper =
				(TemplateMapper<T>) templateMapperRegistry.getMapper(vo.getClass());
		Document appliedDoc = mapper.setupData(doc, vo);
		PNGTranscoder transcoder = new PNGTranscoder();
		try (ByteArrayOutputStream output = new ByteArrayOutputStream()) {
			transcoder.transcode(new TranscoderInput(appliedDoc), new TranscoderOutput(output));
			return output.toByteArray();
		}
	}

	private Document loadSvgDoc(Path filePath) {
		Document doc;
		try {
			String parser = XMLResourceDescriptor.getXMLParserClassName();
			SAXSVGDocumentFactory f = new SAXSVGDocumentFactory(parser);
			doc = f.createDocument(String.valueOf(filePath));
			return doc;
		} catch (IOException e) {
			logger.info("加载SVG时出错: " + e.getMessage());
			return null;
		}
	}
}
