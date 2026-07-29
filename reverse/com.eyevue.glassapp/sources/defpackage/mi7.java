package defpackage;

import android.text.TextUtils;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class mi7 extends jxe {
    public final a a;

    public interface a {
        @l1b
        yi7 parse(@kya Map<String, String> map);
    }

    public mi7(@kya a aVar) {
        this.a = aVar;
    }

    @kya
    public static mi7 create() {
        return new mi7(new zi7(y83.create()));
    }

    @Override // defpackage.jxe
    @l1b
    public Object getSpans(@kya eh9 eh9Var, @kya jjd jjdVar, @kya w97 w97Var) {
        caf cafVar;
        String str = w97Var.attributes().get("src");
        if (TextUtils.isEmpty(str) || (cafVar = eh9Var.spansFactory().get(rf7.class)) == null) {
            return null;
        }
        String strProcess = eh9Var.imageDestinationProcessor().process(str);
        yi7 yi7Var = this.a.parse(w97Var.attributes());
        ui7.a.set(jjdVar, strProcess);
        ui7.c.set(jjdVar, yi7Var);
        ui7.b.set(jjdVar, Boolean.FALSE);
        return cafVar.getSpans(eh9Var, jjdVar);
    }

    @Override // defpackage.jxe, defpackage.swf
    @kya
    public Collection<String> supportedTags() {
        return Collections.singleton("img");
    }
}
