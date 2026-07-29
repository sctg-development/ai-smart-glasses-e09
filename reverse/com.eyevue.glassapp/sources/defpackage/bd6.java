package defpackage;

import android.util.Base64;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class bd6 {
    public final String a;
    public final String b;
    public final String c;
    public final List<List<byte[]>> d;
    public final int e;
    public final String f;

    public bd6(@kya String str, @kya String str2, @kya String str3, @kya List<List<byte[]>> list) {
        this.a = (String) fqc.checkNotNull(str);
        this.b = (String) fqc.checkNotNull(str2);
        this.c = (String) fqc.checkNotNull(str3);
        this.d = (List) fqc.checkNotNull(list);
        this.e = 0;
        this.f = createIdentifier(str, str2, str3);
    }

    private String createIdentifier(@kya String str, @kya String str2, @kya String str3) {
        return str + "-" + str2 + "-" + str3;
    }

    @kya
    @fpd({fpd.a.LIBRARY})
    public String a() {
        return this.f;
    }

    @l1b
    public List<List<byte[]>> getCertificates() {
        return this.d;
    }

    @z60
    public int getCertificatesArrayResId() {
        return this.e;
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public String getIdentifier() {
        return this.f;
    }

    @kya
    public String getProviderAuthority() {
        return this.a;
    }

    @kya
    public String getProviderPackage() {
        return this.b;
    }

    @kya
    public String getQuery() {
        return this.c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.a + ", mProviderPackage: " + this.b + ", mQuery: " + this.c + ", mCertificates:");
        for (int i = 0; i < this.d.size(); i++) {
            sb.append(" [");
            List<byte[]> list = this.d.get(i);
            for (int i2 = 0; i2 < list.size(); i2++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString(list.get(i2), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append(qqh.e);
        sb.append("mCertificatesArray: " + this.e);
        return sb.toString();
    }

    public bd6(@kya String str, @kya String str2, @kya String str3, @z60 int i) {
        this.a = (String) fqc.checkNotNull(str);
        this.b = (String) fqc.checkNotNull(str2);
        this.c = (String) fqc.checkNotNull(str3);
        this.d = null;
        fqc.checkArgument(i != 0);
        this.e = i;
        this.f = createIdentifier(str, str2, str3);
    }
}
