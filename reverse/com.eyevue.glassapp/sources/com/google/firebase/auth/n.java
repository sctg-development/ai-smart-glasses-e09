package com.google.firebase.auth;

import defpackage.gz7;
import defpackage.ne7;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public final class n implements Runnable {
    public final /* synthetic */ FirebaseAuth a;
    public final /* synthetic */ gz7 b;

    public n(FirebaseAuth firebaseAuth, gz7 gz7Var) {
        this.a = firebaseAuth;
        this.b = gz7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator<ne7> it = this.a.d.iterator();
        while (it.hasNext()) {
            it.next().onIdTokenChanged(this.b);
        }
        Iterator<FirebaseAuth.b> it2 = this.a.b.iterator();
        while (it2.hasNext()) {
            it2.next().onIdTokenChanged(this.a);
        }
    }
}
