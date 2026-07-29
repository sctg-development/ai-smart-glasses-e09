package androidx.lifecycle;

import defpackage.dza;
import defpackage.js8;
import defpackage.t08;

/* JADX INFO: loaded from: classes3.dex */
public final class d0 implements n {

    @dza
    public final g a;

    public d0(@dza g gVar) {
        t08.checkNotNullParameter(gVar, "generatedAdapter");
        this.a = gVar;
    }

    @Override // androidx.lifecycle.n
    public void onStateChanged(@dza js8 js8Var, @dza j.a aVar) {
        t08.checkNotNullParameter(js8Var, "source");
        t08.checkNotNullParameter(aVar, "event");
        this.a.callMethods(js8Var, aVar, false, null);
        this.a.callMethods(js8Var, aVar, true, null);
    }
}
