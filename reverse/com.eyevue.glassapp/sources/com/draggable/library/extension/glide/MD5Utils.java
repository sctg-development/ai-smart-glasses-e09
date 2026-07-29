package com.draggable.library.extension.glide;

import defpackage.b15;
import defpackage.dh3;
import defpackage.dza;
import defpackage.gug;
import defpackage.t08;
import defpackage.tqh;
import defpackage.tu1;
import defpackage.u33;
import java.nio.charset.Charset;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
public final class MD5Utils {
    public static final MD5Utils INSTANCE = new MD5Utils();
    private static final String[] hexDigIts = {u33.l, "1", b15.Y4, b15.Z4, "4", "5", "6", "7", "8", "9", "a", tqh.r, "c", "d", "e", "f"};

    private MD5Utils() {
    }

    @dza
    public final String byteArrayToHexString(@dza byte[] bArr) {
        t08.checkParameterIsNotNull(bArr, tqh.r);
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(byteToHexString(b));
        }
        String string = sb.toString();
        t08.checkExpressionValueIsNotNull(string, "resultSb.toString()");
        return string;
    }

    @dza
    public final String byteToHexString(byte b) {
        int i = b;
        if (b < 0) {
            i = b + 256;
        }
        StringBuilder sb = new StringBuilder();
        String[] strArr = hexDigIts;
        sb.append(strArr[i / 16]);
        sb.append(strArr[i % 16]);
        return sb.toString();
    }

    @dza
    public final String md5Encode(@dza String str) {
        t08.checkParameterIsNotNull(str, "origin");
        return md5Encode(str, dh3.c);
    }

    private final String md5Encode(String str, String str2) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            if (str2 == null || t08.areEqual("", str2)) {
                Charset charset = tu1.b;
                if (str == null) {
                    throw new gug("null cannot be cast to non-null type java.lang.String");
                }
                byte[] bytes = str.getBytes(charset);
                t08.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
                byte[] bArrDigest = messageDigest.digest(bytes);
                t08.checkExpressionValueIsNotNull(bArrDigest, "md.digest(resultString.toByteArray())");
                str = byteArrayToHexString(bArrDigest);
            } else {
                Charset charsetForName = Charset.forName(str2);
                t08.checkExpressionValueIsNotNull(charsetForName, "Charset.forName(charsetName)");
                if (str == null) {
                    throw new gug("null cannot be cast to non-null type java.lang.String");
                }
                byte[] bytes2 = str.getBytes(charsetForName);
                t08.checkExpressionValueIsNotNull(bytes2, "(this as java.lang.String).getBytes(charset)");
                byte[] bArrDigest2 = messageDigest.digest(bytes2);
                t08.checkExpressionValueIsNotNull(bArrDigest2, "md.digest(resultString.t…ay(charset(charsetName)))");
                str = byteArrayToHexString(bArrDigest2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return str != null ? str : "";
    }
}
