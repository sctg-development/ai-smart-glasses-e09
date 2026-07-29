package com.google.firebase.auth;

import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import defpackage.l1b;

/* JADX INFO: loaded from: classes5.dex */
public interface AuthResult extends SafeParcelable {
    @l1b
    AdditionalUserInfo getAdditionalUserInfo();

    @l1b
    AuthCredential getCredential();

    @l1b
    FirebaseUser getUser();
}
