package defpackage;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
public final class ns4 implements md8 {
    public static final ns4 c = new ns4();

    private ns4() {
    }

    @kya
    public static ns4 obtain() {
        return c;
    }

    public String toString() {
        return "EmptySignature";
    }

    @Override // defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
    }
}
