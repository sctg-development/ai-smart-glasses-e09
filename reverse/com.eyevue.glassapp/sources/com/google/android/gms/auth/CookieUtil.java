package com.google.android.gms.auth;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import defpackage.kya;
import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
public final class CookieUtil {
    private CookieUtil() {
    }

    @kya
    public static String getCookieUrl(@kya String str, @l1b Boolean bool) {
        Preconditions.checkNotEmpty(str);
        return (true != zza(bool) ? "http" : "https") + "://" + str;
    }

    @kya
    public static String getCookieValue(@l1b String str, @l1b String str2, @l1b String str3, @l1b String str4, @l1b Boolean bool, @l1b Boolean bool2, @l1b Long l) {
        if (str == null) {
            str = "";
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append('=');
        if (!TextUtils.isEmpty(str2)) {
            sb.append(str2);
        }
        if (zza(bool)) {
            sb.append(";HttpOnly");
        }
        if (zza(bool2)) {
            sb.append(";Secure");
        }
        if (!TextUtils.isEmpty(str3)) {
            sb.append(";Domain=");
            sb.append(str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            sb.append(";Path=");
            sb.append(str4);
        }
        if (l != null && l.longValue() > 0) {
            sb.append(";Max-Age=");
            sb.append(l);
        }
        if (!TextUtils.isEmpty(null)) {
            sb.append(";Priority=null");
        }
        if (!TextUtils.isEmpty(null)) {
            sb.append(";SameSite=null");
        }
        if (zza(null)) {
            sb.append(";SameParty");
        }
        return sb.toString();
    }

    private static boolean zza(@l1b Boolean bool) {
        return bool != null && bool.booleanValue();
    }
}
