package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface uf7 {

    @dza
    public static final a a = a.a;

    public static final class a {
        public static final /* synthetic */ a a = new a();

        private a() {
        }
    }

    public static final class b {
    }

    static /* synthetic */ void readPixels$default(uf7 uf7Var, int[] iArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readPixels");
        }
        int i8 = (i7 & 2) != 0 ? 0 : i;
        int i9 = (i7 & 4) != 0 ? 0 : i2;
        int width = (i7 & 8) != 0 ? uf7Var.getWidth() : i3;
        uf7Var.readPixels(iArr, i8, i9, width, (i7 & 16) != 0 ? uf7Var.getHeight() : i4, (i7 & 32) == 0 ? i5 : 0, (i7 & 64) != 0 ? width : i6);
    }

    @dza
    na2 getColorSpace();

    /* JADX INFO: renamed from: getConfig-_sVssgQ */
    int mo778getConfig_sVssgQ();

    boolean getHasAlpha();

    int getHeight();

    int getWidth();

    void prepareToDraw();

    void readPixels(@dza int[] iArr, int i, int i2, int i3, int i4, int i5, int i6);
}
