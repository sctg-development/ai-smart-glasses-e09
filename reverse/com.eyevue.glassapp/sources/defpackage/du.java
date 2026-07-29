package defpackage;

import android.graphics.Path;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidPathIterator.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPathIterator.android.kt\nandroidx/compose/ui/graphics/AndroidPathIterator\n+ 2 AndroidPath.android.kt\nandroidx/compose/ui/graphics/AndroidPath_androidKt\n*L\n1#1,86:1\n38#2,5:87\n*S KotlinDebug\n*F\n+ 1 AndroidPathIterator.android.kt\nandroidx/compose/ui/graphics/AndroidPathIterator\n*L\n37#1:87,5\n*E\n"})
public final class du implements j2c {

    @dza
    public final w1c a;

    @dza
    public final j2c.a b;
    public final float c;

    @dza
    public final float[] d = new float[8];

    @dza
    public final androidx.graphics.path.a e;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[j2c.a.values().length];
            try {
                iArr[j2c.a.AsConic.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[j2c.a.AsQuadratics.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
            int[] iArr2 = new int[c3c.a.values().length];
            try {
                iArr2[c3c.a.Move.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[c3c.a.Line.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[c3c.a.Quadratic.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[c3c.a.Conic.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[c3c.a.Cubic.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            b = iArr2;
        }
    }

    public du(@dza w1c w1cVar, @dza j2c.a aVar, float f) {
        androidx.graphics.path.a.EnumC0128a enumC0128a;
        this.a = w1cVar;
        this.b = aVar;
        this.c = f;
        w1c path = getPath();
        if (!(path instanceof au)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path internalPath = ((au) path).getInternalPath();
        int i = a.a[getConicEvaluation().ordinal()];
        if (i == 1) {
            enumC0128a = androidx.graphics.path.a.EnumC0128a.AsConic;
        } else {
            if (i != 2) {
                throw new ixa();
            }
            enumC0128a = androidx.graphics.path.a.EnumC0128a.AsQuadratics;
        }
        this.e = new androidx.graphics.path.a(internalPath, enumC0128a, getTolerance());
    }

    @Override // defpackage.j2c
    public int calculateSize(boolean z) {
        return this.e.calculateSize(z);
    }

    @Override // defpackage.j2c
    @dza
    public j2c.a getConicEvaluation() {
        return this.b;
    }

    @Override // defpackage.j2c
    @dza
    public w1c getPath() {
        return this.a;
    }

    @Override // defpackage.j2c
    public float getTolerance() {
        return this.c;
    }

    @Override // defpackage.j2c, java.util.Iterator
    public boolean hasNext() {
        return this.e.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // defpackage.j2c
    @dza
    public c3c.a next(@dza float[] fArr, int i) {
        return eu.toPathSegmentType(this.e.next(fArr, i));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Code duplicated, block: B:27:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:28:0x00bf  */
    @Override // java.util.Iterator
    @dza
    public c3c next() {
        float[] fArr;
        float[] fArr2;
        float f;
        float[] fArr3 = this.d;
        c3c.a pathSegmentType = eu.toPathSegmentType(this.e.next(fArr3, 0));
        if (pathSegmentType == c3c.a.Done) {
            return e3c.getDoneSegment();
        }
        if (pathSegmentType == c3c.a.Close) {
            return e3c.getCloseSegment();
        }
        int i = a.b[pathSegmentType.ordinal()];
        if (i == 1) {
            fArr = new float[]{fArr3[0], fArr3[1]};
        } else if (i == 2) {
            fArr = new float[]{fArr3[0], fArr3[1], fArr3[2], fArr3[3]};
        } else if (i == 3 || i == 4) {
            fArr = new float[]{fArr3[0], fArr3[1], fArr3[2], fArr3[3], fArr3[4], fArr3[5]};
        } else {
            if (i != 5) {
                fArr2 = new float[0];
            } else {
                fArr = new float[]{fArr3[0], fArr3[1], fArr3[2], fArr3[3], fArr3[4], fArr3[5], fArr3[6], fArr3[7]};
            }
            if (pathSegmentType == c3c.a.Conic) {
                f = fArr3[6];
            } else {
                f = 0.0f;
            }
            return new c3c(pathSegmentType, fArr2, f);
        }
        fArr2 = fArr;
        if (pathSegmentType == c3c.a.Conic) {
            f = fArr3[6];
        } else {
            f = 0.0f;
        }
        return new c3c(pathSegmentType, fArr2, f);
    }
}
