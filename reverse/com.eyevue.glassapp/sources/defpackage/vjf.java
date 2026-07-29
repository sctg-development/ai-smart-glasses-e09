package defpackage;

import android.text.style.StrikethroughSpan;
import java.util.Arrays;
import java.util.Collection;
import org.commonmark.ext.gfm.strikethrough.Strikethrough;

/* JADX INFO: loaded from: classes6.dex */
public class vjf extends swf {
    public static final boolean a;

    static {
        boolean z;
        try {
            Class.forName("org.commonmark.ext.gfm.strikethrough.Strikethrough");
            z = true;
        } catch (Throwable unused) {
            z = false;
        }
        a = z;
    }

    @l1b
    private static Object getMarkdownSpans(@kya qh9 qh9Var) {
        eh9 eh9VarConfiguration = qh9Var.configuration();
        caf cafVar = eh9VarConfiguration.spansFactory().get(Strikethrough.class);
        if (cafVar == null) {
            return null;
        }
        return cafVar.getSpans(eh9VarConfiguration, qh9Var.renderProps());
    }

    @Override // defpackage.swf
    public void handle(@kya qh9 qh9Var, @kya hh9 hh9Var, @kya w97 w97Var) {
        if (w97Var.isBlock()) {
            swf.a(qh9Var, hh9Var, w97Var.getAsBlock());
        }
        jaf.setSpans(qh9Var.builder(), a ? getMarkdownSpans(qh9Var) : new StrikethroughSpan(), w97Var.start(), w97Var.end());
    }

    @Override // defpackage.swf
    @kya
    public Collection<String> supportedTags() {
        return Arrays.asList(w32.h, "del");
    }
}
