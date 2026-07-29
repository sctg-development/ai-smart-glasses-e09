package androidx.graphics.path;

import android.graphics.Path;
import android.graphics.PointF;
import defpackage.dza;
import defpackage.oo3;
import defpackage.p9f;
import defpackage.t08;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nPathIteratorImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathIteratorImpl.kt\nandroidx/graphics/path/PathIteratorImpl\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,304:1\n26#2:305\n*S KotlinDebug\n*F\n+ 1 PathIteratorImpl.kt\nandroidx/graphics/path/PathIteratorImpl\n*L\n104#1:305\n*E\n"})
public abstract class c {

    @dza
    public static final a e = new a(null);

    @dza
    public final Path a;

    @dza
    public final androidx.graphics.path.a.EnumC0128a b;
    public final float c;

    @dza
    public final float[] d;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ class b {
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
            a = iArr;
        }
    }

    static {
        System.loadLibrary("androidx.graphics.path");
    }

    public c(@dza Path path, @dza androidx.graphics.path.a.EnumC0128a enumC0128a, float f) {
        t08.checkNotNullParameter(path, "path");
        t08.checkNotNullParameter(enumC0128a, "conicEvaluation");
        this.a = path;
        this.b = enumC0128a;
        this.c = f;
        this.d = new float[8];
    }

    private final PointF[] floatsToPoints(float[] fArr, e.a aVar) {
        PointF[] pointFArr;
        int i = b.a[aVar.ordinal()];
        if (i == 1) {
            pointFArr = new PointF[]{new PointF(fArr[0], fArr[1])};
        } else if (i == 2) {
            pointFArr = new PointF[]{new PointF(fArr[0], fArr[1]), new PointF(fArr[2], fArr[3])};
        } else if (i == 3 || i == 4) {
            pointFArr = new PointF[]{new PointF(fArr[0], fArr[1]), new PointF(fArr[2], fArr[3]), new PointF(fArr[4], fArr[5])};
        } else {
            if (i != 5) {
                return new PointF[0];
            }
            pointFArr = new PointF[]{new PointF(fArr[0], fArr[1]), new PointF(fArr[2], fArr[3]), new PointF(fArr[4], fArr[5]), new PointF(fArr[6], fArr[7])};
        }
        return pointFArr;
    }

    public static /* synthetic */ e.a next$default(c cVar, float[] fArr, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: next");
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return cVar.next(fArr, i);
    }

    public abstract int calculateSize(boolean z);

    @dza
    public final androidx.graphics.path.a.EnumC0128a getConicEvaluation() {
        return this.b;
    }

    @dza
    public final Path getPath() {
        return this.a;
    }

    public final float getTolerance() {
        return this.c;
    }

    public abstract boolean hasNext();

    @dza
    public abstract e.a next(@dza float[] fArr, int i);

    @dza
    public final e next() {
        e.a next = next(this.d, 0);
        if (next == e.a.Done) {
            return f.getDoneSegment();
        }
        if (next == e.a.Close) {
            return f.getCloseSegment();
        }
        return new e(next, floatsToPoints(this.d, next), next == e.a.Conic ? this.d[6] : 0.0f);
    }

    @dza
    public abstract e.a peek();

    public /* synthetic */ c(Path path, androidx.graphics.path.a.EnumC0128a enumC0128a, float f, int i, oo3 oo3Var) {
        this(path, (i & 2) != 0 ? androidx.graphics.path.a.EnumC0128a.AsQuadratics : enumC0128a, (i & 4) != 0 ? 0.25f : f);
    }
}
