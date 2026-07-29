package com.google.android.recaptcha.internal;

import android.content.Context;
import defpackage.dza;
import defpackage.kj5;
import java.io.File;
import java.io.IOException;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class zzcd {
    public zzcd(@dza Context context) {
    }

    @dza
    public static final byte[] zza(@dza File file) throws GeneralSecurityException, IOException {
        return kj5.readBytes(file);
    }

    public static final void zzb(@dza File file, @dza byte[] bArr) throws GeneralSecurityException, IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException("Unable to delete existing encrypted file");
        }
        kj5.writeBytes(file, bArr);
    }
}
