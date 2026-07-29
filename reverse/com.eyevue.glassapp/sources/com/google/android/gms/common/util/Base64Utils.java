package com.google.android.gms.common.util;

import android.util.Base64;
import com.google.android.gms.common.annotation.KeepForSdk;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
public final class Base64Utils {
    @kya
    @KeepForSdk
    public static byte[] decode(@kya String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    @kya
    @KeepForSdk
    public static byte[] decodeUrlSafe(@kya String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 10);
    }

    @kya
    @KeepForSdk
    public static byte[] decodeUrlSafeNoPadding(@kya String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 11);
    }

    @kya
    @KeepForSdk
    public static String encode(@kya byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return Base64.encodeToString(bArr, 0);
    }

    @kya
    @KeepForSdk
    public static String encodeUrlSafe(@kya byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return Base64.encodeToString(bArr, 10);
    }

    @kya
    @KeepForSdk
    public static String encodeUrlSafeNoPadding(@kya byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return Base64.encodeToString(bArr, 11);
    }
}
