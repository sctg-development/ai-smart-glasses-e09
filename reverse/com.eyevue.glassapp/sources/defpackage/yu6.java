package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class yu6 implements md8 {
    public static final String j = "@#&=*+-_.,:!?()/~'%;$";
    public final a67 c;

    @l1b
    public final URL d;

    @l1b
    public final String e;

    @l1b
    public String f;

    @l1b
    public URL g;

    @l1b
    public volatile byte[] h;
    public int i;

    public yu6(URL url) {
        this(url, a67.b);
    }

    private byte[] getCacheKeyBytes() {
        if (this.h == null) {
            this.h = getCacheKey().getBytes(md8.b);
        }
        return this.h;
    }

    private String getSafeStringUrl() {
        if (TextUtils.isEmpty(this.f)) {
            String string = this.e;
            if (TextUtils.isEmpty(string)) {
                string = ((URL) zpc.checkNotNull(this.d)).toString();
            }
            this.f = Uri.encode(string, j);
        }
        return this.f;
    }

    private URL getSafeUrl() throws MalformedURLException {
        if (this.g == null) {
            this.g = new URL(getSafeStringUrl());
        }
        return this.g;
    }

    @Override // defpackage.md8
    public boolean equals(Object obj) {
        if (!(obj instanceof yu6)) {
            return false;
        }
        yu6 yu6Var = (yu6) obj;
        return getCacheKey().equals(yu6Var.getCacheKey()) && this.c.equals(yu6Var.c);
    }

    public String getCacheKey() {
        String str = this.e;
        return str != null ? str : ((URL) zpc.checkNotNull(this.d)).toString();
    }

    public Map<String, String> getHeaders() {
        return this.c.getHeaders();
    }

    @Override // defpackage.md8
    public int hashCode() {
        if (this.i == 0) {
            int iHashCode = getCacheKey().hashCode();
            this.i = iHashCode;
            this.i = (iHashCode * 31) + this.c.hashCode();
        }
        return this.i;
    }

    public String toString() {
        return getCacheKey();
    }

    public String toStringUrl() {
        return getSafeStringUrl();
    }

    public URL toURL() throws MalformedURLException {
        return getSafeUrl();
    }

    @Override // defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
        messageDigest.update(getCacheKeyBytes());
    }

    public yu6(String str) {
        this(str, a67.b);
    }

    public yu6(URL url, a67 a67Var) {
        this.d = (URL) zpc.checkNotNull(url);
        this.e = null;
        this.c = (a67) zpc.checkNotNull(a67Var);
    }

    public yu6(String str, a67 a67Var) {
        this.d = null;
        this.e = zpc.checkNotEmpty(str);
        this.c = (a67) zpc.checkNotNull(a67Var);
    }
}
