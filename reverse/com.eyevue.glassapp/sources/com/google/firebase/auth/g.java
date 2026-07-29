package com.google.firebase.auth;

import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class g implements Runnable {
    public final /* synthetic */ FirebaseAuth.b a;
    public final /* synthetic */ FirebaseAuth b;

    public g(FirebaseAuth firebaseAuth, FirebaseAuth.b bVar) {
        this.a = bVar;
        Objects.requireNonNull(firebaseAuth);
        this.b = firebaseAuth;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.onIdTokenChanged(this.b);
    }
}
