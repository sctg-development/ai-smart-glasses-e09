package com.google.firebase.auth;

import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public final class o implements Runnable {
    public final /* synthetic */ FirebaseAuth a;

    public o(FirebaseAuth firebaseAuth) {
        this.a = firebaseAuth;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator<FirebaseAuth.a> it = this.a.c.iterator();
        while (it.hasNext()) {
            it.next().onAuthStateChanged(this.a);
        }
    }
}
