package defpackage;

import androidx.media3.exoplayer.offline.DownloadRequest;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class be4 {
    public static final int i = 0;
    public static final int j = 1;
    public static final int k = 2;
    public static final int l = 3;
    public static final int m = 4;
    public static final int n = 5;
    public static final int o = 7;
    public static final int p = 0;
    public static final int q = 1;
    public static final int r = 0;
    public final DownloadRequest a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;
    public final int g;
    public final jf4 h;

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public be4(DownloadRequest downloadRequest, int i2, long j2, long j3, long j4, int i3, int i4) {
        this(downloadRequest, i2, j2, j3, j4, i3, i4, new jf4());
    }

    public long getBytesDownloaded() {
        return this.h.a;
    }

    public float getPercentDownloaded() {
        return this.h.b;
    }

    public boolean isTerminalState() {
        int i2 = this.b;
        return i2 == 3 || i2 == 4;
    }

    public be4(DownloadRequest downloadRequest, int i2, long j2, long j3, long j4, int i3, int i4, jf4 jf4Var) {
        r80.checkNotNull(jf4Var);
        boolean z = false;
        r80.checkArgument((i4 == 0) == (i2 != 4));
        if (i3 != 0) {
            if (i2 != 2 && i2 != 0) {
                z = true;
            }
            r80.checkArgument(z);
        }
        this.a = downloadRequest;
        this.b = i2;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = i3;
        this.g = i4;
        this.h = jf4Var;
    }
}
