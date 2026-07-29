package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Status;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
public interface StatusExceptionMapper {
    @kya
    @KeepForSdk
    Exception getException(@kya Status status);
}
