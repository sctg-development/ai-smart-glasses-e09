package defpackage;

import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes6.dex */
public class s61 extends swf {
    @Override // defpackage.swf
    public void handle(@kya qh9 qh9Var, @kya hh9 hh9Var, @kya w97 w97Var) {
        if (w97Var.isBlock()) {
            swf.a(qh9Var, hh9Var, w97Var.getAsBlock());
        }
        eh9 eh9VarConfiguration = qh9Var.configuration();
        caf cafVar = eh9VarConfiguration.spansFactory().get(s41.class);
        if (cafVar != null) {
            jaf.setSpans(qh9Var.builder(), cafVar.getSpans(eh9VarConfiguration, qh9Var.renderProps()), w97Var.start(), w97Var.end());
        }
    }

    @Override // defpackage.swf
    @kya
    public Collection<String> supportedTags() {
        return Collections.singleton("blockquote");
    }
}
