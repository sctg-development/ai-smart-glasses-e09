package com.google.firebase.auth;

import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class m implements Runnable {
    public final /* synthetic */ FirebaseAuth.a a;
    public final /* synthetic */ FirebaseAuth b;

    public m(FirebaseAuth firebaseAuth, FirebaseAuth.a aVar) {
        this.a = aVar;
        Objects.requireNonNull(firebaseAuth);
        this.b = firebaseAuth;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.onAuthStateChanged(this.b);
    }
}
