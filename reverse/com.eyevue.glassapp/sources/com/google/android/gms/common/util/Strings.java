package com.google.android.gms.common.util;

import android.text.TextUtils;
import com.google.android.gms.common.annotation.KeepForSdk;
import defpackage.l1b;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
public class Strings {
    private static final Pattern zza = Pattern.compile("\\$\\{(.*?)\\}");

    private Strings() {
    }

    @KeepForSdk
    @l1b
    public static String emptyToNull(@l1b String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str;
    }

    @KeepForSdk
    public static boolean isEmptyOrWhitespace(@l1b String str) {
        return str == null || str.trim().isEmpty();
    }
}
