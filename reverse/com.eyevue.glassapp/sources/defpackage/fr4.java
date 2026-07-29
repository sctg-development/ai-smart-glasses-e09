package defpackage;

import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: loaded from: classes6.dex */
public class fr4 extends jxe {
    @Override // defpackage.jxe
    @l1b
    public Object getSpans(@kya eh9 eh9Var, @kya jjd jjdVar, @kya w97 w97Var) {
        caf cafVar = eh9Var.spansFactory().get(dr4.class);
        if (cafVar == null) {
            return null;
        }
        return cafVar.getSpans(eh9Var, jjdVar);
    }

    @Override // defpackage.jxe, defpackage.swf
    @kya
    public Collection<String> supportedTags() {
        return Arrays.asList("i", bj7.b, "cite", "dfn");
    }
}
