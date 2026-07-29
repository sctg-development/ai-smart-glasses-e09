package defpackage;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes4.dex */
public class h2e {
    public final fc9<md8, String> a = new fc9<>(1000);
    public final wmc.a<b> b = md5.threadSafe(10, new a());

    public class a implements md5.d<b> {
        public a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // md5.d
        public b create() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static final class b implements md5.f {
        public final MessageDigest a;
        public final uff b = uff.newInstance();

        public b(MessageDigest messageDigest) {
            this.a = messageDigest;
        }

        @Override // md5.f
        @kya
        public uff getVerifier() {
            return this.b;
        }
    }

    private String calculateHexStringDigest(md8 md8Var) {
        b bVar = (b) zpc.checkNotNull(this.b.acquire());
        try {
            md8Var.updateDiskCacheKey(bVar.a);
            return z8h.sha256BytesToHex(bVar.a.digest());
        } finally {
            this.b.release(bVar);
        }
    }

    public String getSafeKey(md8 md8Var) {
        String strCalculateHexStringDigest;
        synchronized (this.a) {
            strCalculateHexStringDigest = this.a.get(md8Var);
        }
        if (strCalculateHexStringDigest == null) {
            strCalculateHexStringDigest = calculateHexStringDigest(md8Var);
        }
        synchronized (this.a) {
            this.a.put(md8Var, strCalculateHexStringDigest);
        }
        return strCalculateHexStringDigest;
    }
}
