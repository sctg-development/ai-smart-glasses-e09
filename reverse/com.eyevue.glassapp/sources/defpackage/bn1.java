package defpackage;

import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nCallingAppInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CallingAppInfo.kt\nandroidx/credentials/provider/CallingAppInfo\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,195:1\n1#2:196\n*E\n"})
public final class bn1 {

    @dza
    public static final a d = new a(null);

    @dza
    public static final String e = "CallingAppInfo";

    @dza
    public final String a;

    @dza
    public final SigningInfo b;

    @k1b
    public final String c;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    @smd(28)
    public static final class b {

        @dza
        public final SigningInfo a;

        public static final class a extends ah8 implements gm6<Byte, CharSequence> {
            public static final a a = new a();

            public a() {
                super(1);
            }

            @dza
            public final CharSequence invoke(byte b) {
                String str = String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
                t08.checkNotNullExpressionValue(str, "format(this, *args)");
                return str;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ CharSequence invoke(Byte b) {
                return invoke(b.byteValue());
            }
        }

        public b(@dza SigningInfo signingInfo) {
            t08.checkNotNullParameter(signingInfo, "signingInfo");
            this.a = signingInfo;
        }

        private final Set<String> convertToFingerprints(Signature[] signatureArr) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (Signature signature : signatureArr) {
                byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(signature.toByteArray());
                t08.checkNotNullExpressionValue(bArrDigest, "digest");
                linkedHashSet.add(a80.joinToString$default(bArrDigest, (CharSequence) j9h.c, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (gm6) a.a, 30, (Object) null));
            }
            return linkedHashSet;
        }

        private final Set<String> getSignatureFingerprints() {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            if (this.a.hasMultipleSigners() && this.a.getApkContentsSigners() != null) {
                Signature[] apkContentsSigners = this.a.getApkContentsSigners();
                t08.checkNotNullExpressionValue(apkContentsSigners, "signingInfo.apkContentsSigners");
                linkedHashSet.addAll(convertToFingerprints(apkContentsSigners));
            } else if (this.a.getSigningCertificateHistory() != null) {
                Signature signature = this.a.getSigningCertificateHistory()[0];
                t08.checkNotNullExpressionValue(signature, "signingInfo.signingCertificateHistory[0]");
                linkedHashSet.addAll(convertToFingerprints(new Signature[]{signature}));
            }
            return linkedHashSet;
        }

        public final boolean verifySignatureFingerprints(@dza Set<String> set) {
            t08.checkNotNullParameter(set, "candidateSigFingerprints");
            Set<String> signatureFingerprints = getSignatureFingerprints();
            if (this.a.hasMultipleSigners()) {
                return set.containsAll(signatureFingerprints);
            }
            return !d92.intersect(set, signatureFingerprints).isEmpty();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public bn1(@dza String str, @dza SigningInfo signingInfo) {
        this(str, signingInfo, null, 4, null);
        t08.checkNotNullParameter(str, "packageName");
        t08.checkNotNullParameter(signingInfo, "signingInfo");
    }

    private final boolean isAppPrivileged(List<ruc> list) {
        for (ruc rucVar : list) {
            if (t08.areEqual(rucVar.getPackageName(), this.a)) {
                return isAppPrivileged(rucVar.getFingerprints());
            }
        }
        return false;
    }

    @fpd({fpd.a.LIBRARY})
    @k1b
    public final String getOrigin() {
        return this.c;
    }

    @dza
    public final String getPackageName() {
        return this.a;
    }

    @dza
    public final SigningInfo getSigningInfo() {
        return this.b;
    }

    public final boolean isOriginPopulated() {
        return this.c != null;
    }

    @gb8
    public bn1(@dza String str, @dza SigningInfo signingInfo, @k1b String str2) {
        t08.checkNotNullParameter(str, "packageName");
        t08.checkNotNullParameter(signingInfo, "signingInfo");
        this.a = str;
        this.b = signingInfo;
        this.c = str2;
        if (str.length() <= 0) {
            throw new IllegalArgumentException("packageName must not be empty");
        }
    }

    @k1b
    public final String getOrigin(@dza String str) {
        t08.checkNotNullParameter(str, "privilegedAllowlist");
        if (!jmd.a.isValidJSON(str)) {
            throw new IllegalArgumentException("privilegedAllowlist must not be empty, and must be a valid JSON");
        }
        String str2 = this.c;
        if (str2 == null) {
            return str2;
        }
        try {
            if (isAppPrivileged(ruc.c.extractPrivilegedApps$credentials_release(new JSONObject(str)))) {
                return this.c;
            }
            throw new IllegalStateException("Origin is not being returned as the calling app did notmatch the privileged allowlist");
        } catch (JSONException unused) {
            throw new IllegalArgumentException("privilegedAllowlist must be formatted properly");
        }
    }

    private final boolean isAppPrivileged(Set<String> set) {
        if (Build.VERSION.SDK_INT >= 28) {
            return new b(this.b).verifySignatureFingerprints(set);
        }
        return false;
    }

    public /* synthetic */ bn1(String str, SigningInfo signingInfo, String str2, int i, oo3 oo3Var) {
        this(str, signingInfo, (i & 4) != 0 ? null : str2);
    }
}
