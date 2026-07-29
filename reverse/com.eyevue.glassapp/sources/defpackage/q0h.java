package defpackage;

import android.text.style.UnderlineSpan;
import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: loaded from: classes6.dex */
public class q0h extends swf {
    @Override // defpackage.swf
    public void handle(@kya qh9 qh9Var, @kya hh9 hh9Var, @kya w97 w97Var) {
        if (w97Var.isBlock()) {
            swf.a(qh9Var, hh9Var, w97Var.getAsBlock());
        }
        jaf.setSpans(qh9Var.builder(), new UnderlineSpan(), w97Var.start(), w97Var.end());
    }

    @Override // defpackage.swf
    @kya
    public Collection<String> supportedTags() {
        return Arrays.asList(tqh.x, "ins");
    }
}
