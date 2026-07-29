package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.common.api.ApiException;
import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements k {
    @Override // com.google.android.play.core.integrity.k
    @l1b
    public final ApiException a(Bundle bundle) {
        int i = bundle.getInt("error");
        if (i == 0) {
            return null;
        }
        return new StandardIntegrityException(i, null);
    }
}
