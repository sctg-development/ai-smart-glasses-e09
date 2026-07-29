package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public interface s97 {
    String encodeUrl(String str);

    Map<String, String> extendAttributes(jxa jxaVar, String str, Map<String, String> map);

    String getSoftbreak();

    z97 getWriter();

    void render(jxa jxaVar);

    boolean shouldEscapeHtml();
}
