package com.google.android.gms.fido.fido2.api.common;

import android.net.Uri;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BrowserRequestOptions extends RequestOptions {
    @kya
    public abstract byte[] getClientDataHash();

    @kya
    public abstract Uri getOrigin();
}
