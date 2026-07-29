package defpackage;

import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class vq3 implements ez8 {
    public static final int d = 3;
    public static final int e = 6;
    public static final long f = 60000;

    @Deprecated
    public static final long g = 60000;
    public static final long h = 300000;
    public static final int i = -1;
    public final int c;

    public vq3() {
        this(-1);
    }

    public boolean a(IOException iOException) {
        if (!(iOException instanceof ka7.f)) {
            return false;
        }
        int i2 = ((ka7.f) iOException).C;
        return i2 == 403 || i2 == 404 || i2 == 410 || i2 == 416 || i2 == 500 || i2 == 503;
    }

    @Override // defpackage.ez8
    @l1b
    public ez8.b getFallbackSelectionFor(ez8.a aVar, ez8.d dVar) {
        if (!a(dVar.c)) {
            return null;
        }
        if (aVar.isFallbackAvailable(1)) {
            return new ez8.b(1, 300000L);
        }
        if (aVar.isFallbackAvailable(2)) {
            return new ez8.b(2, 60000L);
        }
        return null;
    }

    @Override // defpackage.ez8
    public int getMinimumLoadableRetryCount(int i2) {
        int i3 = this.c;
        if (i3 == -1) {
            return i2 == 7 ? 6 : 3;
        }
        return i3;
    }

    @Override // defpackage.ez8
    public long getRetryDelayMsFor(ez8.d dVar) {
        IOException iOException = dVar.c;
        return ((iOException instanceof b1c) || (iOException instanceof FileNotFoundException) || (iOException instanceof ka7.b) || (iOException instanceof pz8.h) || ng3.isCausedByPositionOutOfRange(iOException)) ? ij1.b : Math.min((dVar.d - 1) * 1000, 5000);
    }

    public vq3(int i2) {
        this.c = i2;
    }
}
