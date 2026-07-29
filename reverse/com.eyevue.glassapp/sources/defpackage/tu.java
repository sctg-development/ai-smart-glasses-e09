package defpackage;

import android.content.Context;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
public final class tu implements md8 {
    public final int c;
    public final md8 d;

    private tu(int i, md8 md8Var) {
        this.c = i;
        this.d = md8Var;
    }

    @kya
    public static md8 obtain(@kya Context context) {
        return new tu(context.getResources().getConfiguration().uiMode & 48, k40.obtain(context));
    }

    @Override // defpackage.md8
    public boolean equals(Object obj) {
        if (!(obj instanceof tu)) {
            return false;
        }
        tu tuVar = (tu) obj;
        return this.c == tuVar.c && this.d.equals(tuVar.d);
    }

    @Override // defpackage.md8
    public int hashCode() {
        return z8h.hashCode(this.d, this.c);
    }

    @Override // defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
        this.d.updateDiskCacheKey(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.c).array());
    }
}
