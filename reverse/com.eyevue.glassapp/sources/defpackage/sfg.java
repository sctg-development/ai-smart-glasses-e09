package defpackage;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public class sfg extends ula {
    public final String a;

    @l1b
    public final ufg b;

    @l1b
    public final String c;

    public sfg(@kya String str, @l1b ufg ufgVar, @l1b String str2) {
        this.a = Preconditions.checkNotEmpty(str);
        this.b = ufgVar;
        this.c = str2;
    }

    @Override // defpackage.ula
    @kya
    public String getFactorId() {
        return tfg.a;
    }

    @l1b
    public final ufg zza() {
        return this.b;
    }

    @l1b
    public final String zzb() {
        return this.c;
    }

    @kya
    public final String zzc() {
        return this.a;
    }
}
