package defpackage;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public final class ewg {

    @dza
    public final bff<Object> a;

    @k1b
    public final ewg b;

    @dza
    public final Object c;

    public ewg(@dza bff<? extends Object> bffVar, @k1b ewg ewgVar) {
        this.a = bffVar;
        this.b = ewgVar;
        this.c = bffVar.getValue();
    }

    @dza
    public final Object getInitial() {
        return this.c;
    }

    @dza
    public final Typeface getTypeface() {
        Object obj = this.c;
        t08.checkNotNull(obj, "null cannot be cast to non-null type android.graphics.Typeface");
        return (Typeface) obj;
    }

    public final boolean isStaleResolvedFont() {
        ewg ewgVar;
        return this.a.getValue() != this.c || ((ewgVar = this.b) != null && ewgVar.isStaleResolvedFont());
    }

    public /* synthetic */ ewg(bff bffVar, ewg ewgVar, int i, oo3 oo3Var) {
        this(bffVar, (i & 2) != 0 ? null : ewgVar);
    }
}
