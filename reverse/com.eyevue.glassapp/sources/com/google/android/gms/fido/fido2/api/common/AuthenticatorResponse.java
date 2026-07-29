package com.google.android.gms.fido.fido2.api.common;

import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AuthenticatorResponse extends AbstractSafeParcelable {
    @kya
    public abstract byte[] getClientDataJSON();

    @kya
    public abstract byte[] serializeToBytes();
}
