package com.google.android.gms.internal.p002firebaseauthapi;

import defpackage.i1b;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: classes4.dex */
final class zzir extends ThreadLocal<Cipher> {
    @i1b
    private static Cipher zza() {
        try {
            Cipher cipherZza = zzzj.zza.zza("AES/GCM-SIV/NoPadding");
            if (zzgz.zza(cipherZza)) {
                return cipherZza;
            }
            return null;
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }

    @Override // java.lang.ThreadLocal
    @i1b
    public final /* synthetic */ Cipher initialValue() {
        return zza();
    }
}
