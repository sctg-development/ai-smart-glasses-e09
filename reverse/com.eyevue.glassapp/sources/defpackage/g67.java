package defpackage;

import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: loaded from: classes6.dex */
public class g67 extends jxe {
    @Override // defpackage.jxe
    @l1b
    public Object getSpans(@kya eh9 eh9Var, @kya jjd jjdVar, @kya w97 w97Var) {
        int i;
        caf cafVar = eh9Var.spansFactory().get(f67.class);
        if (cafVar == null) {
            return null;
        }
        try {
            i = Integer.parseInt(w97Var.name().substring(1));
        } catch (NumberFormatException e) {
            e.printStackTrace();
            i = 0;
        }
        if (i < 1 || i > 6) {
            return null;
        }
        i03.d.set(jjdVar, Integer.valueOf(i));
        return cafVar.getSpans(eh9Var, jjdVar);
    }

    @Override // defpackage.jxe, defpackage.swf
    @kya
    public Collection<String> supportedTags() {
        return Arrays.asList("h1", "h2", "h3", "h4", "h5", "h6");
    }
}
