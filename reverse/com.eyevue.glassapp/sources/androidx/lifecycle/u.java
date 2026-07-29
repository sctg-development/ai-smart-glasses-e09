package androidx.lifecycle;

import defpackage.js8;
import defpackage.kya;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class u implements n {
    public final Object a;
    public final b.a b;

    public u(Object obj) {
        this.a = obj;
        this.b = b.c.a(obj.getClass());
    }

    @Override // androidx.lifecycle.n
    public void onStateChanged(@kya js8 js8Var, @kya j.a aVar) {
        this.b.a(js8Var, aVar, this.a);
    }
}
