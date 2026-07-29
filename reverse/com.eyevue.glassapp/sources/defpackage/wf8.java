package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAnimationSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationSpec.kt\nandroidx/compose/animation/core/KeyframesWithSplineSpec\n+ 2 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1095:1\n382#2,4:1096\n354#2,6:1100\n364#2,3:1107\n367#2,2:1111\n387#2,2:1113\n370#2,6:1115\n389#2:1121\n1810#3:1106\n1672#3:1110\n*S KotlinDebug\n*F\n+ 1 AnimationSpec.kt\nandroidx/compose/animation/core/KeyframesWithSplineSpec\n*L\n780#1:1096,4\n780#1:1100,6\n780#1:1107,3\n780#1:1111,2\n780#1:1113,2\n780#1:1115,6\n780#1:1121\n780#1:1106\n780#1:1110\n*E\n"})
@bk7
@f55
public final class wf8<T> implements el4<T> {
    public static final int c = 0;

    @dza
    public final a<T> a;
    public float b;

    @ddf(parameters = 2)
    @f55
    public static final class a<T> extends vf8<T, uf8.a<T>> {
        public static final int e = 0;

        public a() {
            super(null);
        }

        @Override // defpackage.vf8
        @dza
        public uf8.a<T> createEntityFor$animation_core_release(T t) {
            return new uf8.a<>(t, null, 0, 6, null);
        }
    }

    public wf8(@dza a<T> aVar) {
        this.a = aVar;
        this.b = Float.NaN;
    }

    @dza
    public final a<T> getConfig() {
        return this.a;
    }

    @Override // defpackage.dl5, defpackage.my
    @dza
    public <V extends wy> ybh<V> vectorize(@dza wtg<T, V> wtgVar) {
        long[] jArr;
        int i;
        qoa qoaVar = new qoa(this.a.getKeyframes$animation_core_release().getSize() + 2);
        soa soaVar = new soa(this.a.getKeyframes$animation_core_release().getSize());
        soa<uf8.a<T>> keyframes$animation_core_release = this.a.getKeyframes$animation_core_release();
        int[] iArr = keyframes$animation_core_release.b;
        Object[] objArr = keyframes$animation_core_release.c;
        long[] jArr2 = keyframes$animation_core_release.a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j = jArr2[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8;
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    int i5 = 0;
                    while (i5 < i4) {
                        if ((255 & j) < 128) {
                            int i6 = (i2 << 3) + i5;
                            int i7 = iArr[i6];
                            uf8.a aVar = (uf8.a) objArr[i6];
                            qoaVar.add(i7);
                            soaVar.set(i7, new zvb(wtgVar.getConvertToVector().invoke(aVar.getValue$animation_core_release()), aVar.getEasing$animation_core_release()));
                            i = 8;
                        } else {
                            i = i3;
                        }
                        j >>= i;
                        i5++;
                        i3 = i;
                        jArr2 = jArr2;
                    }
                    jArr = jArr2;
                    if (i4 != i3) {
                        break;
                    }
                } else {
                    jArr = jArr2;
                }
                if (i2 == length) {
                    break;
                }
                i2++;
                jArr2 = jArr;
            }
        }
        if (!this.a.getKeyframes$animation_core_release().contains(0)) {
            qoaVar.add(0, 0);
        }
        if (!this.a.getKeyframes$animation_core_release().contains(this.a.getDurationMillis())) {
            qoaVar.add(this.a.getDurationMillis());
        }
        qoaVar.sort();
        return new fch(qoaVar, soaVar, this.a.getDurationMillis(), this.a.getDelayMillis(), this.b);
    }

    public wf8(@dza a<T> aVar, @it5(from = 0.0d, to = 1.0d) float f) {
        this(aVar);
        this.b = f;
    }
}
