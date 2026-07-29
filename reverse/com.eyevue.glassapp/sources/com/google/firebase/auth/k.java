package com.google.firebase.auth;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import defpackage.l1b;
import defpackage.vbi;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class k extends vbi<AuthResult> {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ FirebaseAuth c;

    public k(FirebaseAuth firebaseAuth, String str, String str2) {
        this.a = str;
        this.b = str2;
        Objects.requireNonNull(firebaseAuth);
        this.c = firebaseAuth;
    }

    @Override // defpackage.vbi
    public final Task<AuthResult> zza(@l1b String str) {
        if (TextUtils.isEmpty(str)) {
            Log.i("FirebaseAuth", "Creating user with " + this.a + " with empty reCAPTCHA token");
        } else {
            Log.i("FirebaseAuth", "Got reCAPTCHA token for sign up with email " + this.a);
        }
        FirebaseAuth firebaseAuth = this.c;
        return firebaseAuth.e.zza(firebaseAuth.a, this.a, this.b, this.c.k, str, new FirebaseAuth.c(this.c));
    }
}
