package defpackage;

import java.util.Collection;

/* JADX INFO: loaded from: classes6.dex */
public abstract class jxe extends swf {
    @l1b
    public abstract Object getSpans(@kya eh9 eh9Var, @kya jjd jjdVar, @kya w97 w97Var);

    @Override // defpackage.swf
    public void handle(@kya qh9 qh9Var, @kya hh9 hh9Var, @kya w97 w97Var) {
        if (w97Var.isBlock()) {
            swf.a(qh9Var, hh9Var, w97Var.getAsBlock());
        }
        Object spans = getSpans(qh9Var.configuration(), qh9Var.renderProps(), w97Var);
        if (spans != null) {
            jaf.setSpans(qh9Var.builder(), spans, w97Var.start(), w97Var.end());
        }
    }

    @Override // defpackage.swf
    @kya
    public abstract Collection<String> supportedTags();
}
