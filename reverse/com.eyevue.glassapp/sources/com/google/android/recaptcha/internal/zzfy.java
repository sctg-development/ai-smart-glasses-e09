package com.google.android.recaptcha.internal;

import defpackage.dza;
import defpackage.k1b;
import defpackage.t08;
import defpackage.t82;
import defpackage.wm6;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
public final class zzfy extends zzfx {

    @dza
    private final wm6 zza;

    @dza
    private final String zzb;

    public zzfy(@dza wm6 wm6Var, @dza String str, @k1b Object obj) {
        super(obj);
        this.zza = wm6Var;
        this.zzb = str;
    }

    @Override // com.google.android.recaptcha.internal.zzfx
    public final boolean zza(@dza Object obj, @dza Method method, @k1b Object[] objArr) {
        Collection collectionEmptyList;
        if (!t08.areEqual(method.getName(), this.zzb)) {
            return false;
        }
        zztf zztfVarZzf = zzti.zzf();
        if (objArr != null) {
            collectionEmptyList = new ArrayList(objArr.length);
            for (Object obj2 : objArr) {
                zztg zztgVarZzf = zzth.zzf();
                zztgVarZzf.zzw(obj2.toString());
                collectionEmptyList.add((zzth) zztgVarZzf.zzk());
            }
        } else {
            collectionEmptyList = t82.emptyList();
        }
        zztfVarZzf.zze(collectionEmptyList);
        zzti zztiVar = (zzti) zztfVarZzf.zzk();
        wm6 wm6Var = this.zza;
        byte[] bArrZzd = zztiVar.zzd();
        wm6Var.invoke(objArr, zzkh.zzh().zzi(bArrZzd, 0, bArrZzd.length));
        return true;
    }
}
