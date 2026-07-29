package defpackage;

import android.os.Build;
import android.util.Base64;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
public final class hph {

    @dza
    public static final a a = new a(null);

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final String appInfoToOrigin(@dza bn1 bn1Var) {
            t08.checkNotNullParameter(bn1Var, ruc.j);
            return Build.VERSION.SDK_INT >= 28 ? iph.a.appInfoToOrigin(bn1Var) : "";
        }

        @dza
        public final byte[] b64Decode(@dza String str) {
            t08.checkNotNullParameter(str, "str");
            byte[] bArrDecode = Base64.decode(str, 11);
            t08.checkNotNullExpressionValue(bArrDecode, "decode(str, Base64.NO_PA…_WRAP or Base64.URL_SAFE)");
            return bArrDecode;
        }

        @dza
        public final String b64Encode(@dza byte[] bArr) {
            t08.checkNotNullParameter(bArr, "data");
            String strEncodeToString = Base64.encodeToString(bArr, 11);
            t08.checkNotNullExpressionValue(strEncodeToString, "encodeToString(data, Bas…_WRAP or Base64.URL_SAFE)");
            return strEncodeToString;
        }

        private a() {
        }
    }
}
