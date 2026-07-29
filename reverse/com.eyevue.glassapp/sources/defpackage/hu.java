package defpackage;

import android.graphics.Path;

/* JADX INFO: loaded from: classes.dex */
public final class hu {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[w1c.c.values().length];
            try {
                iArr[w1c.c.CounterClockwise.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[w1c.c.Clockwise.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final w1c Path() {
        return new au(null, 1, 0 == true ? 1 : 0);
    }

    @dza
    public static final Path asAndroidPath(@dza w1c w1cVar) {
        if (w1cVar instanceof au) {
            return ((au) w1cVar).getInternalPath();
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    @dza
    public static final w1c asComposePath(@dza Path path) {
        return new au(path);
    }

    public static final void throwIllegalStateException(@dza String str) {
        throw new IllegalStateException(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Path.Direction toPlatformPathDirection(w1c.c cVar) {
        int i = a.a[cVar.ordinal()];
        if (i == 1) {
            return Path.Direction.CCW;
        }
        if (i == 2) {
            return Path.Direction.CW;
        }
        throw new ixa();
    }
}
