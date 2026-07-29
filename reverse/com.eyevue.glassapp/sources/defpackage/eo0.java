package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes7.dex */
public final class eo0 {
    @bq7
    @nxe(version = "1.8")
    @r55
    private static final byte[] platformCharsToBytes(co0 co0Var, CharSequence charSequence, int i, int i2) {
        t08.checkNotNullParameter(co0Var, "<this>");
        t08.checkNotNullParameter(charSequence, "source");
        if (!(charSequence instanceof String)) {
            return co0Var.charsToBytesImpl$kotlin_stdlib(charSequence, i, i2);
        }
        String str = (String) charSequence;
        co0Var.checkSourceBounds$kotlin_stdlib(str.length(), i, i2);
        String strSubstring = str.substring(i, i2);
        t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
        Charset charset = tu1.g;
        t08.checkNotNull(strSubstring, "null cannot be cast to non-null type java.lang.String");
        byte[] bytes = strSubstring.getBytes(charset);
        t08.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }

    @bq7
    @nxe(version = "1.8")
    @r55
    private static final int platformEncodeIntoByteArray(co0 co0Var, byte[] bArr, byte[] bArr2, int i, int i2, int i3) {
        t08.checkNotNullParameter(co0Var, "<this>");
        t08.checkNotNullParameter(bArr, "source");
        t08.checkNotNullParameter(bArr2, FirebaseAnalytics.d.z);
        return co0Var.encodeIntoByteArrayImpl$kotlin_stdlib(bArr, bArr2, i, i2, i3);
    }

    @bq7
    @nxe(version = "1.8")
    @r55
    private static final byte[] platformEncodeToByteArray(co0 co0Var, byte[] bArr, int i, int i2) {
        t08.checkNotNullParameter(co0Var, "<this>");
        t08.checkNotNullParameter(bArr, "source");
        return co0Var.encodeToByteArrayImpl$kotlin_stdlib(bArr, i, i2);
    }

    @bq7
    @nxe(version = "1.8")
    @r55
    private static final String platformEncodeToString(co0 co0Var, byte[] bArr, int i, int i2) {
        t08.checkNotNullParameter(co0Var, "<this>");
        t08.checkNotNullParameter(bArr, "source");
        return new String(co0Var.encodeToByteArrayImpl$kotlin_stdlib(bArr, i, i2), tu1.g);
    }
}
