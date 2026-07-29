package com.google.android.gms.fido.fido2.api.common;

import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import defpackage.kya;
import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
public abstract class RequestOptions extends AbstractSafeParcelable {
    @l1b
    public abstract AuthenticationExtensions getAuthenticationExtensions();

    @kya
    public abstract byte[] getChallenge();

    @l1b
    public abstract Integer getRequestId();

    @l1b
    public abstract Double getTimeoutSeconds();

    @l1b
    public abstract TokenBinding getTokenBinding();

    @kya
    public byte[] serializeToBytes() {
        return SafeParcelableSerializer.serializeToBytes(this);
    }
}
