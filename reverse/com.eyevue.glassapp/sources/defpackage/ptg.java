package defpackage;

import android.text.style.TtsSpan;

/* JADX INFO: loaded from: classes.dex */
public final class ptg {
    @dza
    public static final TtsSpan toSpan(@dza otg otgVar) {
        if (otgVar instanceof sch) {
            return toSpan((sch) otgVar);
        }
        throw new ixa();
    }

    @dza
    public static final TtsSpan toSpan(@dza sch schVar) {
        return new TtsSpan.VerbatimBuilder(schVar.getVerbatim()).build();
    }
}
