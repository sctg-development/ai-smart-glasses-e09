package defpackage;

import android.graphics.Rect;
import java.io.Closeable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class dga implements Closeable {
    public static final int C = 1;
    public static final int F = 2;
    public static final int H = 3;
    public static final int L = 4;
    public static final int M = 5;
    public static final int N = 6;
    public static final int Q = 7;
    public static final int X = 8;
    public static final int Y = 9;
    public static final int Z = 1;
    public static final int g1 = 2;
    public static final int h1 = 3;
    public static final int m = 0;
    public final ndi a;
    public final int b;
    public final Rect c;
    public final int d;
    public final int e;
    public int f;

    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public static final class b {
        public final dga a;

        public /* synthetic */ b(dga dgaVar, ydi ydiVar) {
            this.a = dgaVar;
        }

        public void acquire() {
            this.a.zzd();
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    public dga(ndi ndiVar, int i, Rect rect, long j, int i2, int i3) {
        this.a = ndiVar;
        this.b = i;
        Rect rect2 = new Rect();
        this.c = rect2;
        rect2.set(rect);
        this.d = i2;
        this.e = i3;
        this.f = 1;
    }

    public static void c(int i) {
        if (i == 0 || i == 90 || i == 180 || i == 270) {
            return;
        }
        StringBuilder sb = new StringBuilder(68);
        sb.append("Rotation value ");
        sb.append(i);
        sb.append(" is not valid. Use only 0, 90, 180 or 270.");
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void zzd() {
        this.f++;
    }

    public final ndi a() {
        return this.a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        int i = this.f - 1;
        this.f = i;
        if (i == 0) {
            this.a.zzc();
        }
    }

    @kya
    public List<ti7> getContainedImageProperties() {
        return Collections.singletonList(this.a.zzb());
    }

    public int getHeight() {
        return this.e;
    }

    @kya
    public b getInternal() {
        return new b(this, null);
    }

    public int getRotation() {
        return this.b;
    }

    public int getWidth() {
        return this.d;
    }
}
