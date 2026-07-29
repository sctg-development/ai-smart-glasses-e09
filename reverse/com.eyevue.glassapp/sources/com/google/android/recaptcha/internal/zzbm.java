package com.google.android.recaptcha.internal;

import android.content.Context;
import defpackage.d92;
import defpackage.dza;
import defpackage.k1b;
import defpackage.s82;
import defpackage.st1;
import defpackage.t08;
import defpackage.t2c;
import defpackage.u82;
import defpackage.ulf;
import defpackage.xt1;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbm implements zzaq {

    @dza
    private final Context zza;

    @dza
    private final String zzb = "rce_";

    public zzbm(@dza Context context) {
        this.zza = context;
        new zzcd(context);
    }

    @Override // com.google.android.recaptcha.internal.zzaq
    @k1b
    public final String zza(@dza String str) {
        File file = new File(this.zza.getCacheDir(), this.zzb.concat(String.valueOf(str)));
        if (file.exists()) {
            return new String(zzcd.zza(file), StandardCharsets.UTF_8);
        }
        return null;
    }

    @Override // com.google.android.recaptcha.internal.zzaq
    public final void zzb() {
        try {
            File[] fileArrListFiles = this.zza.getCacheDir().listFiles();
            if (fileArrListFiles != null) {
                ArrayList arrayList = new ArrayList();
                for (File file : fileArrListFiles) {
                    if (ulf.startsWith$default(file.getName(), this.zzb, false, 2, null)) {
                        arrayList.add(file);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((File) it.next()).delete();
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.google.android.recaptcha.internal.zzaq
    public final void zzc(@dza String str, @dza String str2) throws GeneralSecurityException, IOException {
        xt1 xt1Var = new xt1(t2c.t, t2c.a);
        ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(xt1Var, 10));
        Iterator<Character> it = xt1Var.iterator();
        while (it.hasNext()) {
            arrayList.add(Character.valueOf(((st1) it).nextChar()));
        }
        String strJoinToString$default = d92.joinToString$default(s82.shuffled(arrayList).subList(0, 8), "", null, null, 0, null, null, 62, null);
        File file = new File(this.zza.getCacheDir(), this.zzb.concat(String.valueOf(strJoinToString$default)));
        zzcd.zzb(file, String.valueOf(str2).getBytes(StandardCharsets.UTF_8));
        file.renameTo(new File(this.zza.getCacheDir(), this.zzb.concat(String.valueOf(str))));
    }

    @Override // com.google.android.recaptcha.internal.zzaq
    public final boolean zzd(@dza String str) {
        try {
            File[] fileArrListFiles = this.zza.getCacheDir().listFiles();
            File file = null;
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    if (t08.areEqual(file2.getName(), this.zzb + str)) {
                        file = file2;
                        break;
                    }
                }
            }
            return file != null;
        } catch (Exception unused) {
            return false;
        }
    }
}
