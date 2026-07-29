package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nPathHitTester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathHitTester.kt\nandroidx/compose/ui/graphics/PathHitTester\n+ 2 FloatFloatPair.kt\nandroidx/collection/FloatFloatPair\n+ 3 PackingHelpers.jvm.kt\nandroidx/collection/internal/PackingHelpers_jvmKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 IntervalTree.kt\nandroidx/compose/ui/graphics/IntervalTree\n*L\n1#1,171:1\n67#2:172\n81#2:174\n22#3:173\n70#4:175\n73#4:176\n166#5,21:177\n*S KotlinDebug\n*F\n+ 1 PathHitTester.kt\nandroidx/compose/ui/graphics/PathHitTester\n*L\n108#1:172\n108#1:174\n108#1:173\n130#1:175\n133#1:176\n139#1:177,21\n*E\n"})
public final class e2c {

    @dza
    public w1c a = f2c.a;
    public float b = 0.5f;

    @dza
    public ocd c = ocd.e.getZero();

    @dza
    public final f08<c3c> d = new f08<>();

    @dza
    public final float[] e = new float[20];

    @dza
    public final float[] f = new float[2];

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[c3c.a.values().length];
            try {
                iArr[c3c.a.Line.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c3c.a.Quadratic.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c3c.a.Cubic.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[c3c.a.Done.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    public static /* synthetic */ void updatePath$default(e2c e2cVar, w1c w1cVar, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.5f;
        }
        e2cVar.updatePath(w1cVar, f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: contains-k-4lQ0M, reason: not valid java name */
    public final boolean m1518containsk4lQ0M(long j) {
        int i;
        int iLineWinding;
        if (!this.a.isEmpty() && this.c.m3553containsk4lQ0M(j)) {
            float fM2899getXimpl = kib.m2899getXimpl(j);
            float fM2900getYimpl = kib.m2900getYimpl(j);
            float[] fArr = this.e;
            float[] fArr2 = this.f;
            f08<c3c> f08Var = this.d;
            if (f08Var.b != f08Var.a) {
                ArrayList arrayList = f08Var.c;
                arrayList.add(f08Var.b);
                i = 0;
                while (arrayList.size() > 0) {
                    f08.a aVar = (f08.a) y82.removeLast(arrayList);
                    if (aVar.overlaps(fM2900getYimpl, fM2900getYimpl)) {
                        T data = aVar.getData();
                        t08.checkNotNull(data);
                        c3c c3cVar = (c3c) data;
                        float[] points = c3cVar.getPoints();
                        int i2 = a.a[c3cVar.getType().ordinal()];
                        if (i2 == 1) {
                            iLineWinding = zy0.lineWinding(points, fM2899getXimpl, fM2900getYimpl);
                        } else if (i2 == 2) {
                            iLineWinding = zy0.quadraticWinding(points, fM2899getXimpl, fM2900getYimpl, fArr, fArr2);
                        } else if (i2 == 3) {
                            iLineWinding = zy0.cubicWinding(points, fM2899getXimpl, fM2900getYimpl, fArr, fArr2);
                        }
                        i += iLineWinding;
                    }
                    if (aVar.getLeft() != f08Var.a && aVar.getLeft().getMax() >= fM2900getYimpl) {
                        arrayList.add(aVar.getLeft());
                    }
                    if (aVar.getRight() != f08Var.a && aVar.getRight().getMin() <= fM2900getYimpl) {
                        arrayList.add(aVar.getRight());
                    }
                }
                arrayList.clear();
            } else {
                i = 0;
            }
            if (c2c.m976equalsimpl0(this.a.mo781getFillTypeRgk1Os(), c2c.b.m980getEvenOddRgk1Os())) {
                i &= 1;
            }
            if (i != 0) {
                return true;
            }
        }
        return false;
    }

    public final void updatePath(@dza w1c w1cVar, @it5(from = 0.0d) float f) {
        this.a = w1cVar;
        this.b = f;
        this.c = w1cVar.getBounds();
        this.d.clear();
        j2c it = w1cVar.iterator(j2c.a.AsQuadratics, f);
        while (it.hasNext()) {
            c3c next = it.next();
            int i = a.a[next.getType().ordinal()];
            if (i == 1 || i == 2 || i == 3) {
                long jComputeVerticalBounds$default = zy0.computeVerticalBounds$default(next, this.e, 0, 4, null);
                this.d.addInterval(Float.intBitsToFloat((int) (jComputeVerticalBounds$default >> 32)), Float.intBitsToFloat((int) (jComputeVerticalBounds$default & 4294967295L)), next);
            } else if (i == 4) {
                return;
            }
        }
    }
}
