package com.google.android.recaptcha.internal;

import defpackage.dza;
import defpackage.k1b;
import defpackage.q70;
import defpackage.t08;
import defpackage.t82;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzga extends zzfx {

    @dza
    private final zzfz zza;

    @dza
    private final String zzb;

    public zzga(@dza zzfz zzfzVar, @dza String str, @k1b Object obj) {
        super(obj);
        this.zza = zzfzVar;
        this.zzb = str;
    }

    @Override // com.google.android.recaptcha.internal.zzfx
    public final boolean zza(@dza Object obj, @dza Method method, @k1b Object[] objArr) {
        List listEmptyList;
        if (!t08.areEqual(method.getName(), this.zzb)) {
            return false;
        }
        zzfz zzfzVar = this.zza;
        if (objArr == null || (listEmptyList = q70.asList(objArr)) == null) {
            listEmptyList = t82.emptyList();
        }
        zzfzVar.zzb(listEmptyList);
        return true;
    }
}
