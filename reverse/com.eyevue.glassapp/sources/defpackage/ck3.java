package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class ck3 {
    public static final int f = 0;
    public static final int g = 1;
    public static final int h = 2;
    public static final int i = 3;
    public static final int j = 1;
    public static final int k = 2;
    public static final int l = 4;
    public static final int m = 8;
    public static final int n = 16;
    public static final int o = 32;
    public static final int p = 64;
    public static final int q = 128;
    public static final int r = 256;
    public static final int s = 512;
    public static final int t = 1024;
    public static final int u = 2048;
    public static final int v = 4096;
    public static final int w = 8192;
    public static final int x = 16384;
    public static final int y = 32768;
    public final String a;
    public final androidx.media3.common.a b;
    public final androidx.media3.common.a c;
    public final int d;
    public final int e;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public ck3(String str, androidx.media3.common.a aVar, androidx.media3.common.a aVar2, int i2, int i3) {
        r80.checkArgument(i2 == 0 || i3 == 0);
        this.a = r80.checkNotEmpty(str);
        this.b = (androidx.media3.common.a) r80.checkNotNull(aVar);
        this.c = (androidx.media3.common.a) r80.checkNotNull(aVar2);
        this.d = i2;
        this.e = i3;
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ck3.class != obj.getClass()) {
            return false;
        }
        ck3 ck3Var = (ck3) obj;
        return this.d == ck3Var.d && this.e == ck3Var.e && this.a.equals(ck3Var.a) && this.b.equals(ck3Var.b) && this.c.equals(ck3Var.c);
    }

    public int hashCode() {
        return ((((((((527 + this.d) * 31) + this.e) * 31) + this.a.hashCode()) * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }
}
