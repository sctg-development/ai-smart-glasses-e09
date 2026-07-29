package androidx.lifecycle;

import defpackage.dza;
import defpackage.gea;
import defpackage.js8;
import defpackage.t08;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements n {

    @dza
    public final g[] a;

    public c(@dza g[] gVarArr) {
        t08.checkNotNullParameter(gVarArr, "generatedAdapters");
        this.a = gVarArr;
    }

    @Override // androidx.lifecycle.n
    public void onStateChanged(@dza js8 js8Var, @dza j.a aVar) {
        t08.checkNotNullParameter(js8Var, "source");
        t08.checkNotNullParameter(aVar, "event");
        gea geaVar = new gea();
        for (g gVar : this.a) {
            gVar.callMethods(js8Var, aVar, false, geaVar);
        }
        for (g gVar2 : this.a) {
            gVar2.callMethods(js8Var, aVar, true, geaVar);
        }
    }
}
