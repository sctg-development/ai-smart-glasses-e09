package androidx.graphics.path;

import defpackage.dza;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    @dza
    public static final e.a[] a = e.a.values();

    /* JADX INFO: Access modifiers changed from: private */
    public static final e.a platformToAndroidXSegmentType(int i) {
        switch (i) {
            case 0:
                return e.a.Move;
            case 1:
                return e.a.Line;
            case 2:
                return e.a.Quadratic;
            case 3:
                return e.a.Conic;
            case 4:
                return e.a.Cubic;
            case 5:
                return e.a.Close;
            case 6:
                return e.a.Done;
            default:
                throw new IllegalArgumentException("Unknown path segment type " + i);
        }
    }
}
