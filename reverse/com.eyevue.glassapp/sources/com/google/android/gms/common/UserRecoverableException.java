package com.google.android.gms.common;

import android.content.Intent;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
public class UserRecoverableException extends Exception {
    private final Intent zza;

    public UserRecoverableException(@kya String str, @kya Intent intent) {
        super(str);
        this.zza = intent;
    }

    @kya
    public Intent getIntent() {
        return new Intent(this.zza);
    }
}
