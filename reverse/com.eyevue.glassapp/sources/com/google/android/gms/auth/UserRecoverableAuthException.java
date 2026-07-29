package com.google.android.gms.auth;

import android.content.Intent;
import com.google.android.gms.common.annotation.KeepName;
import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
@KeepName
public class UserRecoverableAuthException extends GoogleAuthException {

    @l1b
    private final Intent zza;

    public UserRecoverableAuthException(@l1b String str, @l1b Intent intent) {
        super(str);
        this.zza = intent;
    }

    @l1b
    public Intent getIntent() {
        Intent intent = this.zza;
        if (intent == null) {
            return null;
        }
        return new Intent(intent);
    }
}
