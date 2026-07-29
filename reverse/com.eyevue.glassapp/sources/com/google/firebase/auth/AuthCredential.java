package com.google.firebase.auth;

import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.kya;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AuthCredential extends AbstractSafeParcelable {
    @kya
    public abstract String getProvider();

    @kya
    public abstract String getSignInMethod();

    @kya
    public abstract AuthCredential zza();
}
