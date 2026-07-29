package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class jj7 {

    @dza
    public static final b k = new b(null);
    public static final int l = 0;
    public static int m;

    @dza
    public final String a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;

    @dza
    public final mbh f;
    public final long g;
    public final int h;
    public final boolean i;
    public final int j;

    @p9f({"SMAP\nImageVector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageVector.kt\nandroidx/compose/ui/graphics/vector/ImageVector$Builder\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,783:1\n42#2,7:784\n*S KotlinDebug\n*F\n+ 1 ImageVector.kt\nandroidx/compose/ui/graphics/vector/ImageVector$Builder\n*L\n369#1:784,7\n*E\n"})
    @ddf(parameters = 0)
    public static final class a {
        public static final int l = 8;

        @dza
        public final String a;
        public final float b;
        public final float c;
        public final float d;
        public final float e;
        public final long f;
        public final int g;
        public final boolean h;

        @dza
        public final ArrayList<C0448a> i;

        @dza
        public C0448a j;
        public boolean k;

        /* JADX INFO: renamed from: jj7$a$a, reason: collision with other inner class name */
        public static final class C0448a {

            @dza
            public String a;
            public float b;
            public float c;
            public float d;
            public float e;
            public float f;
            public float g;
            public float h;

            @dza
            public List<? extends r2c> i;

            @dza
            public List<obh> j;

            public C0448a() {
                this(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 1023, null);
            }

            @dza
            public final List<obh> getChildren() {
                return this.j;
            }

            @dza
            public final List<r2c> getClipPathData() {
                return this.i;
            }

            @dza
            public final String getName() {
                return this.a;
            }

            public final float getPivotX() {
                return this.c;
            }

            public final float getPivotY() {
                return this.d;
            }

            public final float getRotate() {
                return this.b;
            }

            public final float getScaleX() {
                return this.e;
            }

            public final float getScaleY() {
                return this.f;
            }

            public final float getTranslationX() {
                return this.g;
            }

            public final float getTranslationY() {
                return this.h;
            }

            public final void setChildren(@dza List<obh> list) {
                this.j = list;
            }

            public final void setClipPathData(@dza List<? extends r2c> list) {
                this.i = list;
            }

            public final void setName(@dza String str) {
                this.a = str;
            }

            public final void setPivotX(float f) {
                this.c = f;
            }

            public final void setPivotY(float f) {
                this.d = f;
            }

            public final void setRotate(float f) {
                this.b = f;
            }

            public final void setScaleX(float f) {
                this.e = f;
            }

            public final void setScaleY(float f) {
                this.f = f;
            }

            public final void setTranslationX(float f) {
                this.g = f;
            }

            public final void setTranslationY(float f) {
                this.h = f;
            }

            public C0448a(@dza String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, @dza List<? extends r2c> list, @dza List<obh> list2) {
                this.a = str;
                this.b = f;
                this.c = f2;
                this.d = f3;
                this.e = f4;
                this.f = f5;
                this.g = f6;
                this.h = f7;
                this.i = list;
                this.j = list2;
            }

            public /* synthetic */ C0448a(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, List list, List list2, int i, oo3 oo3Var) {
                this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? 0.0f : f, (i & 4) != 0 ? 0.0f : f2, (i & 8) != 0 ? 0.0f : f3, (i & 16) != 0 ? 1.0f : f4, (i & 32) == 0 ? f5 : 1.0f, (i & 64) != 0 ? 0.0f : f6, (i & 128) == 0 ? f7 : 0.0f, (i & 256) != 0 ? nbh.getEmptyPath() : list, (i & 512) != 0 ? new ArrayList() : list2);
            }
        }

        @qz3(level = uz3.HIDDEN, message = "Replace with ImageVector.Builder that consumes an optional auto mirror parameter", replaceWith = @bkd(expression = "Builder(name, defaultWidth, defaultHeight, viewportWidth, viewportHeight, tintColor, tintBlendMode, false)", imports = {"androidx.compose.ui.graphics.vector"}))
        public /* synthetic */ a(String str, float f, float f2, float f3, float f4, long j, int i, oo3 oo3Var) {
            this(str, f, f2, f3, f4, j, i);
        }

        /* JADX INFO: renamed from: addPath-oIyEayM$default, reason: not valid java name */
        public static /* synthetic */ a m2478addPathoIyEayM$default(a aVar, List list, int i, String str, qc1 qc1Var, float f, qc1 qc1Var2, float f2, float f3, int i2, int i3, float f4, float f5, float f6, float f7, int i4, Object obj) {
            return aVar.m2479addPathoIyEayM(list, (i4 & 2) != 0 ? nbh.getDefaultFillType() : i, (i4 & 4) != 0 ? "" : str, (i4 & 8) != 0 ? null : qc1Var, (i4 & 16) != 0 ? 1.0f : f, (i4 & 32) == 0 ? qc1Var2 : null, (i4 & 64) != 0 ? 1.0f : f2, (i4 & 128) != 0 ? 0.0f : f3, (i4 & 256) != 0 ? nbh.getDefaultStrokeLineCap() : i2, (i4 & 512) != 0 ? nbh.getDefaultStrokeLineJoin() : i3, (i4 & 1024) != 0 ? 4.0f : f4, (i4 & 2048) != 0 ? 0.0f : f5, (i4 & 4096) == 0 ? f6 : 1.0f, (i4 & 8192) == 0 ? f7 : 0.0f);
        }

        private final mbh asVectorGroup(C0448a c0448a) {
            return new mbh(c0448a.getName(), c0448a.getRotate(), c0448a.getPivotX(), c0448a.getPivotY(), c0448a.getScaleX(), c0448a.getScaleY(), c0448a.getTranslationX(), c0448a.getTranslationY(), c0448a.getClipPathData(), c0448a.getChildren());
        }

        private final void ensureNotConsumed() {
            if (this.k) {
                op7.throwIllegalStateException("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
            }
        }

        private final C0448a getCurrentGroup() {
            return (C0448a) lj7.peek(this.i);
        }

        @dza
        public final a addGroup(@dza String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, @dza List<? extends r2c> list) {
            ensureNotConsumed();
            lj7.push(this.i, new C0448a(str, f, f2, f3, f4, f5, f6, f7, list, null, 512, null));
            return this;
        }

        @dza
        /* JADX INFO: renamed from: addPath-oIyEayM, reason: not valid java name */
        public final a m2479addPathoIyEayM(@dza List<? extends r2c> list, int i, @dza String str, @k1b qc1 qc1Var, float f, @k1b qc1 qc1Var2, float f2, float f3, int i2, int i3, float f4, float f5, float f6, float f7) {
            ensureNotConsumed();
            getCurrentGroup().getChildren().add(new rbh(str, list, i, qc1Var, f, qc1Var2, f2, f3, i2, i3, f4, f5, f6, f7, null));
            return this;
        }

        @dza
        public final jj7 build() {
            ensureNotConsumed();
            while (this.i.size() > 1) {
                clearGroup();
            }
            jj7 jj7Var = new jj7(this.a, this.b, this.c, this.d, this.e, asVectorGroup(this.j), this.f, this.g, this.h, 0, 512, null);
            this.k = true;
            return jj7Var;
        }

        @dza
        public final a clearGroup() {
            ensureNotConsumed();
            getCurrentGroup().getChildren().add(asVectorGroup((C0448a) lj7.pop(this.i)));
            return this;
        }

        public /* synthetic */ a(String str, float f, float f2, float f3, float f4, long j, int i, boolean z, oo3 oo3Var) {
            this(str, f, f2, f3, f4, j, i, z);
        }

        private a(String str, float f, float f2, float f3, float f4, long j, int i, boolean z) {
            this.a = str;
            this.b = f;
            this.c = f2;
            this.d = f3;
            this.e = f4;
            this.f = j;
            this.g = i;
            this.h = z;
            ArrayList<C0448a> arrayList = new ArrayList<>();
            this.i = arrayList;
            C0448a c0448a = new C0448a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 1023, null);
            this.j = c0448a;
            lj7.push(arrayList, c0448a);
        }

        public /* synthetic */ a(String str, float f, float f2, float f3, float f4, long j, int i, boolean z, int i2, oo3 oo3Var) {
            this((i2 & 1) != 0 ? "" : str, f, f2, f3, f4, (i2 & 32) != 0 ? e92.b.m1620getUnspecified0d7_KjU() : j, (i2 & 64) != 0 ? u31.b.m4620getSrcIn0nO6VwU() : i, (i2 & 128) != 0 ? false : z, (oo3) null);
        }

        public /* synthetic */ a(String str, float f, float f2, float f3, float f4, long j, int i, int i2, oo3 oo3Var) {
            this((i2 & 1) != 0 ? "" : str, f, f2, f3, f4, (i2 & 32) != 0 ? e92.b.m1620getUnspecified0d7_KjU() : j, (i2 & 64) != 0 ? u31.b.m4620getSrcIn0nO6VwU() : i, (oo3) null);
        }

        private a(String str, float f, float f2, float f3, float f4, long j, int i) {
            this(str, f, f2, f3, f4, j, i, false, (oo3) null);
        }
    }

    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        public final int generateImageVectorId$ui_release() {
            int i;
            synchronized (this) {
                b bVar = jj7.k;
                i = jj7.m;
                jj7.m = i + 1;
            }
            return i;
        }

        private b() {
        }
    }

    public /* synthetic */ jj7(String str, float f, float f2, float f3, float f4, mbh mbhVar, long j, int i, boolean z, int i2, oo3 oo3Var) {
        this(str, f, f2, f3, f4, mbhVar, j, i, z, i2);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jj7)) {
            return false;
        }
        jj7 jj7Var = (jj7) obj;
        return t08.areEqual(this.a, jj7Var.a) && yf4.m5431equalsimpl0(this.b, jj7Var.b) && yf4.m5431equalsimpl0(this.c, jj7Var.c) && this.d == jj7Var.d && this.e == jj7Var.e && t08.areEqual(this.f, jj7Var.f) && e92.m1585equalsimpl0(this.g, jj7Var.g) && u31.m4591equalsimpl0(this.h, jj7Var.h) && this.i == jj7Var.i;
    }

    public final boolean getAutoMirror() {
        return this.i;
    }

    /* JADX INFO: renamed from: getDefaultHeight-D9Ej5fM, reason: not valid java name */
    public final float m2474getDefaultHeightD9Ej5fM() {
        return this.c;
    }

    /* JADX INFO: renamed from: getDefaultWidth-D9Ej5fM, reason: not valid java name */
    public final float m2475getDefaultWidthD9Ej5fM() {
        return this.b;
    }

    public final int getGenId$ui_release() {
        return this.j;
    }

    @dza
    public final String getName() {
        return this.a;
    }

    @dza
    public final mbh getRoot() {
        return this.f;
    }

    /* JADX INFO: renamed from: getTintBlendMode-0nO6VwU, reason: not valid java name */
    public final int m2476getTintBlendMode0nO6VwU() {
        return this.h;
    }

    /* JADX INFO: renamed from: getTintColor-0d7_KjU, reason: not valid java name */
    public final long m2477getTintColor0d7_KjU() {
        return this.g;
    }

    public final float getViewportHeight() {
        return this.e;
    }

    public final float getViewportWidth() {
        return this.d;
    }

    public int hashCode() {
        return (((((((((((((((this.a.hashCode() * 31) + yf4.m5432hashCodeimpl(this.b)) * 31) + yf4.m5432hashCodeimpl(this.c)) * 31) + Float.hashCode(this.d)) * 31) + Float.hashCode(this.e)) * 31) + this.f.hashCode()) * 31) + e92.m1591hashCodeimpl(this.g)) * 31) + u31.m4592hashCodeimpl(this.h)) * 31) + Boolean.hashCode(this.i);
    }

    private jj7(String str, float f, float f2, float f3, float f4, mbh mbhVar, long j, int i, boolean z, int i2) {
        this.a = str;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = mbhVar;
        this.g = j;
        this.h = i;
        this.i = z;
        this.j = i2;
    }

    public /* synthetic */ jj7(String str, float f, float f2, float f3, float f4, mbh mbhVar, long j, int i, boolean z, int i2, int i3, oo3 oo3Var) {
        this(str, f, f2, f3, f4, mbhVar, j, i, z, (i3 & 512) != 0 ? k.generateImageVectorId$ui_release() : i2, null);
    }
}
