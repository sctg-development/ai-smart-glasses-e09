package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes4.dex */
public class rm4 {
    public static final qm4.f e = new a();
    public static final qm4.e f = new b();

    @qnf
    public final int a;

    @kya
    public final qm4.f b;

    @kya
    public final qm4.e c;

    @l1b
    public Integer d;

    public class a implements qm4.f {
        @Override // qm4.f
        public boolean shouldApplyDynamicColors(@kya Activity activity, int i) {
            return true;
        }
    }

    public class b implements qm4.e {
        @Override // qm4.e
        public void onApplied(@kya Activity activity) {
        }
    }

    public static class c {

        @qnf
        public int a;

        @kya
        public qm4.f b = rm4.e;

        @kya
        public qm4.e c = rm4.f;

        @l1b
        public Bitmap d;

        @kya
        public rm4 build() {
            return new rm4(this, null);
        }

        @vn1
        @kya
        @fpd({fpd.a.LIBRARY_GROUP})
        public c setContentBasedSource(@kya Bitmap bitmap) {
            this.d = bitmap;
            return this;
        }

        @vn1
        @kya
        public c setOnAppliedCallback(@kya qm4.e eVar) {
            this.c = eVar;
            return this;
        }

        @vn1
        @kya
        public c setPrecondition(@kya qm4.f fVar) {
            this.b = fVar;
            return this;
        }

        @vn1
        @kya
        public c setThemeOverlay(@qnf int i) {
            this.a = i;
            return this;
        }
    }

    public /* synthetic */ rm4(c cVar, a aVar) {
        this(cVar);
    }

    private static int extractSeedColorFromImage(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        return k8e.score(p2d.quantize(iArr, 128)).get(0).intValue();
    }

    @l1b
    public Integer getContentBasedSeedColor() {
        return this.d;
    }

    @kya
    public qm4.e getOnAppliedCallback() {
        return this.c;
    }

    @kya
    public qm4.f getPrecondition() {
        return this.b;
    }

    @qnf
    public int getThemeOverlay() {
        return this.a;
    }

    private rm4(c cVar) {
        this.a = cVar.a;
        this.b = cVar.b;
        this.c = cVar.c;
        if (cVar.d != null) {
            this.d = Integer.valueOf(extractSeedColorFromImage(cVar.d));
        }
    }
}
