package com.google.firebase.auth;

import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.tasks.Task;
import defpackage.kya;
import defpackage.ula;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MultiFactorResolver extends AbstractSafeParcelable {
    @kya
    public abstract FirebaseAuth getFirebaseAuth();

    @kya
    public abstract List<MultiFactorInfo> getHints();

    @kya
    public abstract MultiFactorSession getSession();

    @kya
    public abstract Task<AuthResult> resolveSignIn(@kya ula ulaVar);
}
