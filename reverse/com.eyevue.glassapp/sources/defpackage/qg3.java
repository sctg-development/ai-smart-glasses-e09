package defpackage;

import android.net.Uri;
import com.blankj.utilcode.util.f;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class qg3 {
    public static final int l = 1;
    public static final int m = 2;
    public static final int n = 4;
    public static final int o = 8;
    public static final int p = 1;
    public static final int q = 2;
    public static final int r = 3;
    public final Uri a;
    public final long b;
    public final int c;

    @l1b
    public final byte[] d;
    public final Map<String, String> e;

    @Deprecated
    public final long f;
    public final long g;
    public final long h;

    @l1b
    public final String i;
    public final int j;

    @l1b
    public final Object k;

    public static final class b {

        @l1b
        public Uri a;
        public long b;
        public int c;

        @l1b
        public byte[] d;
        public Map<String, String> e;
        public long f;
        public long g;

        @l1b
        public String h;
        public int i;

        @l1b
        public Object j;

        public qg3 build() {
            r80.checkStateNotNull(this.a, "The uri must be set.");
            return new qg3(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j);
        }

        @vn1
        public b setCustomData(@l1b Object obj) {
            this.j = obj;
            return this;
        }

        @vn1
        public b setFlags(int i) {
            this.i = i;
            return this;
        }

        @vn1
        public b setHttpBody(@l1b byte[] bArr) {
            this.d = bArr;
            return this;
        }

        @vn1
        public b setHttpMethod(int i) {
            this.c = i;
            return this;
        }

        @vn1
        public b setHttpRequestHeaders(Map<String, String> map) {
            this.e = map;
            return this;
        }

        @vn1
        public b setKey(@l1b String str) {
            this.h = str;
            return this;
        }

        @vn1
        public b setLength(long j) {
            this.g = j;
            return this;
        }

        @vn1
        public b setPosition(long j) {
            this.f = j;
            return this;
        }

        @vn1
        public b setUri(String str) {
            this.a = Uri.parse(str);
            return this;
        }

        @vn1
        public b setUriPositionOffset(long j) {
            this.b = j;
            return this;
        }

        public b() {
            this.c = 1;
            this.e = Collections.emptyMap();
            this.g = -1L;
        }

        @vn1
        public b setUri(Uri uri) {
            this.a = uri;
            return this;
        }

        private b(qg3 qg3Var) {
            this.a = qg3Var.a;
            this.b = qg3Var.b;
            this.c = qg3Var.c;
            this.d = qg3Var.d;
            this.e = qg3Var.e;
            this.f = qg3Var.g;
            this.g = qg3Var.h;
            this.h = qg3Var.i;
            this.i = qg3Var.j;
            this.j = qg3Var.k;
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    static {
        o1a.registerModule("media3.datasource");
    }

    public static String getStringForHttpMethod(int i) {
        if (i == 1) {
            return "GET";
        }
        if (i == 2) {
            return "POST";
        }
        if (i == 3) {
            return "HEAD";
        }
        throw new IllegalStateException();
    }

    public b buildUpon() {
        return new b();
    }

    public final String getHttpMethodString() {
        return getStringForHttpMethod(this.c);
    }

    public boolean isFlagSet(int i) {
        return (this.j & i) == i;
    }

    public qg3 subrange(long j) {
        long j2 = this.h;
        return subrange(j, j2 != -1 ? j2 - j : -1L);
    }

    public String toString() {
        return "DataSpec[" + getHttpMethodString() + f.z + this.a + ", " + this.g + ", " + this.h + ", " + this.i + ", " + this.j + "]";
    }

    public qg3 withAdditionalHeaders(Map<String, String> map) {
        HashMap map2 = new HashMap(this.e);
        map2.putAll(map);
        return new qg3(this.a, this.b, this.c, this.d, map2, this.g, this.h, this.i, this.j, this.k);
    }

    public qg3 withRequestHeaders(Map<String, String> map) {
        return new qg3(this.a, this.b, this.c, this.d, map, this.g, this.h, this.i, this.j, this.k);
    }

    public qg3 withUri(Uri uri) {
        return new qg3(uri, this.b, this.c, this.d, this.e, this.g, this.h, this.i, this.j, this.k);
    }

    public qg3(Uri uri) {
        this(uri, 0L, -1L);
    }

    public qg3 subrange(long j, long j2) {
        return (j == 0 && this.h == j2) ? this : new qg3(this.a, this.b, this.c, this.d, this.e, this.g + j, j2, this.i, this.j, this.k);
    }

    public qg3(Uri uri, long j, long j2) {
        this(uri, j, j2, null);
    }

    @Deprecated
    public qg3(Uri uri, long j, long j2, @l1b String str) {
        this(uri, 0L, 1, null, Collections.emptyMap(), j, j2, str, 0, null);
    }

    private qg3(Uri uri, long j, int i, @l1b byte[] bArr, Map<String, String> map, long j2, long j3, @l1b String str, int i2, @l1b Object obj) {
        byte[] bArr2 = bArr;
        long j4 = j + j2;
        r80.checkArgument(j4 >= 0);
        r80.checkArgument(j2 >= 0);
        r80.checkArgument(j3 > 0 || j3 == -1);
        this.a = (Uri) r80.checkNotNull(uri);
        this.b = j;
        this.c = i;
        this.d = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.e = Collections.unmodifiableMap(new HashMap(map));
        this.g = j2;
        this.f = j4;
        this.h = j3;
        this.i = str;
        this.j = i2;
        this.k = obj;
    }
}
