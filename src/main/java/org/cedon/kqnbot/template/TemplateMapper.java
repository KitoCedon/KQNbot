package org.cedon.kqnbot.template;

import org.w3c.dom.Document;

public interface TemplateMapper<T> {

    Class<T> getTargetVO();

    Document setupData(Document doc, T vo);
}
