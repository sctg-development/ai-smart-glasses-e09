package defpackage;

import android.text.TextUtils;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes6.dex */
public class gu8 extends jxe {
    @Override // defpackage.jxe
    @l1b
    public Object getSpans(@kya eh9 eh9Var, @kya jjd jjdVar, @kya w97 w97Var) {
        caf cafVar;
        String str = w97Var.attributes().get("href");
        if (TextUtils.isEmpty(str) || (cafVar = eh9Var.spansFactory().get(cu8.class)) == null) {
            return null;
        }
        i03.e.set(jjdVar, str);
        return cafVar.getSpans(eh9Var, jjdVar);
    }

    @Override // defpackage.jxe, defpackage.swf
    @kya
    public Collection<String> supportedTags() {
        return Collections.singleton("a");
    }
}
