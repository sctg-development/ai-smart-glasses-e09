package defpackage;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes3.dex */
@smd(28)
@fpd({fpd.a.LIBRARY})
public final class iph {

    @dza
    public static final a a = new a(null);

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final String appInfoToOrigin(@dza bn1 bn1Var) {
            t08.checkNotNullParameter(bn1Var, ruc.j);
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bn1Var.getSigningInfo().getApkContentsSigners()[0].toByteArray());
            StringBuilder sb = new StringBuilder();
            sb.append("android:apk-key-hash:");
            hph.a aVar = hph.a;
            t08.checkNotNullExpressionValue(bArrDigest, "certHash");
            sb.append(aVar.b64Encode(bArrDigest));
            return sb.toString();
        }

        private a() {
        }
    }
}
