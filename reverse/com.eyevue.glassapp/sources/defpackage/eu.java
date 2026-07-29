package defpackage;

import androidx.graphics.path.e;

/* JADX INFO: loaded from: classes.dex */
public final class eu {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[e.a.values().length];
            try {
                iArr[e.a.Move.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e.a.Line.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[e.a.Quadratic.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[e.a.Conic.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[e.a.Cubic.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[e.a.Close.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[e.a.Done.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            a = iArr;
        }
    }

    @dza
    public static final j2c PathIterator(@dza w1c w1cVar, @dza j2c.a aVar, float f) {
        return new du(w1cVar, aVar, f);
    }

    public static /* synthetic */ j2c PathIterator$default(w1c w1cVar, j2c.a aVar, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            aVar = j2c.a.AsQuadratics;
        }
        if ((i & 4) != 0) {
            f = 0.25f;
        }
        return PathIterator(w1cVar, aVar, f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c3c.a toPathSegmentType(e.a aVar) {
        switch (a.a[aVar.ordinal()]) {
            case 1:
                return c3c.a.Move;
            case 2:
                return c3c.a.Line;
            case 3:
                return c3c.a.Quadratic;
            case 4:
                return c3c.a.Conic;
            case 5:
                return c3c.a.Cubic;
            case 6:
                return c3c.a.Close;
            case 7:
                return c3c.a.Done;
            default:
                throw new ixa();
        }
    }
}
