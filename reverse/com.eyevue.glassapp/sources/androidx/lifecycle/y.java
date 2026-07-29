package androidx.lifecycle;

import defpackage.dza;
import defpackage.h3e;
import defpackage.js8;
import defpackage.t08;

/* JADX INFO: loaded from: classes3.dex */
public final class y implements n {

    @dza
    public final h3e a;

    public y(@dza h3e h3eVar) {
        t08.checkNotNullParameter(h3eVar, "provider");
        this.a = h3eVar;
    }

    @Override // androidx.lifecycle.n
    public void onStateChanged(@dza js8 js8Var, @dza j.a aVar) {
        t08.checkNotNullParameter(js8Var, "source");
        t08.checkNotNullParameter(aVar, "event");
        if (aVar == j.a.ON_CREATE) {
            js8Var.getLifecycle().removeObserver(this);
            this.a.performRestore();
        } else {
            throw new IllegalStateException(("Next event must be ON_CREATE, it was " + aVar).toString());
        }
    }
}
