package com.google.android.recaptcha.internal;

import defpackage.a80;
import defpackage.d92;
import defpackage.dza;
import defpackage.gm6;
import defpackage.tu1;
import java.util.Collection;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class zzgp implements zzgx {

    @dza
    public static final zzgp zza = new zzgp();

    private zzgp() {
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int i, @dza zzgd zzgdVar, @dza zzue... zzueVarArr) throws zzce {
        String strJoinToString$default;
        String str;
        if (zzueVarArr.length != 1) {
            throw new zzce(4, 3, null);
        }
        Object objZza = zzgdVar.zzc().zza(zzueVarArr[0]);
        if (true != Objects.nonNull(objZza)) {
            objZza = null;
        }
        if (objZza == null) {
            throw new zzce(4, 5, null);
        }
        if (objZza instanceof int[]) {
            strJoinToString$default = a80.joinToString$default((int[]) objZza, (CharSequence) ",", (CharSequence) "[", (CharSequence) "]", 0, (CharSequence) null, (gm6) null, 56, (Object) null);
        } else {
            if (objZza instanceof byte[]) {
                str = new String((byte[]) objZza, tu1.b);
            } else if (objZza instanceof long[]) {
                strJoinToString$default = a80.joinToString$default((long[]) objZza, (CharSequence) ",", (CharSequence) "[", (CharSequence) "]", 0, (CharSequence) null, (gm6) null, 56, (Object) null);
            } else if (objZza instanceof short[]) {
                strJoinToString$default = a80.joinToString$default((short[]) objZza, (CharSequence) ",", (CharSequence) "[", (CharSequence) "]", 0, (CharSequence) null, (gm6) null, 56, (Object) null);
            } else if (objZza instanceof float[]) {
                strJoinToString$default = a80.joinToString$default((float[]) objZza, (CharSequence) ",", (CharSequence) "[", (CharSequence) "]", 0, (CharSequence) null, (gm6) null, 56, (Object) null);
            } else if (objZza instanceof double[]) {
                strJoinToString$default = a80.joinToString$default((double[]) objZza, ",", "[", "]", 0, (CharSequence) null, (gm6) null, 56, (Object) null);
            } else if (objZza instanceof char[]) {
                str = new String((char[]) objZza);
            } else if (objZza instanceof Object[]) {
                strJoinToString$default = a80.joinToString$default((Object[]) objZza, ",", "[", "]", 0, (CharSequence) null, (gm6) null, 56, (Object) null);
            } else {
                if (!(objZza instanceof Collection)) {
                    throw new zzce(4, 5, null);
                }
                strJoinToString$default = d92.joinToString$default((Iterable) objZza, ",", "[", "]", 0, null, null, 56, null);
            }
            strJoinToString$default = str;
        }
        zzgdVar.zzc().zze(i, strJoinToString$default);
    }
}
