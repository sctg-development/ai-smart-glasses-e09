package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAnimationSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationSpec.kt\nandroidx/compose/animation/core/KeyframesSpec\n+ 2 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1095:1\n382#2,4:1096\n354#2,6:1100\n364#2,3:1107\n367#2,2:1111\n387#2,2:1113\n370#2,6:1115\n389#2:1121\n1810#3:1106\n1672#3:1110\n*S KotlinDebug\n*F\n+ 1 AnimationSpec.kt\nandroidx/compose/animation/core/KeyframesSpec\n*L\n668#1:1096,4\n668#1:1100,6\n668#1:1107,3\n668#1:1111,2\n668#1:1113,2\n668#1:1115,6\n668#1:1121\n668#1:1106\n668#1:1110\n*E\n"})
@bk7
public final class uf8<T> implements el4<T> {
    public static final int b = 0;

    @dza
    public final b<T> a;

    @ddf(parameters = 0)
    public static final class a<T> extends rf8<T> {
        public static final int e = 8;
        public int d;

        public /* synthetic */ a(Object obj, en4 en4Var, int i, oo3 oo3Var) {
            this(obj, en4Var, i);
        }

        public boolean equals(@k1b Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return t08.areEqual(aVar.getValue$animation_core_release(), getValue$animation_core_release()) && t08.areEqual(aVar.getEasing$animation_core_release(), getEasing$animation_core_release()) && s40.m4262equalsimpl0(aVar.d, this.d);
        }

        /* JADX INFO: renamed from: getArcMode--9T-Mq4$animation_core_release, reason: not valid java name */
        public final int m4656getArcMode9TMq4$animation_core_release() {
            return this.d;
        }

        public int hashCode() {
            T value$animation_core_release = getValue$animation_core_release();
            return ((((value$animation_core_release != null ? value$animation_core_release.hashCode() : 0) * 31) + s40.m4263hashCodeimpl(this.d)) * 31) + getEasing$animation_core_release().hashCode();
        }

        /* JADX INFO: renamed from: setArcMode-Rur9ykg$animation_core_release, reason: not valid java name */
        public final void m4657setArcModeRur9ykg$animation_core_release(int i) {
            this.d = i;
        }

        public /* synthetic */ a(Object obj, en4 en4Var, int i, int i2, oo3 oo3Var) {
            this(obj, (i2 & 2) != 0 ? nn4.getLinearEasing() : en4Var, (i2 & 4) != 0 ? s40.b.m4268getArcLinear9TMq4() : i, null);
        }

        private a(T t, en4 en4Var, int i) {
            super(t, en4Var, null);
            this.d = i;
        }
    }

    @p9f({"SMAP\nAnimationSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationSpec.kt\nandroidx/compose/animation/core/KeyframesSpec$KeyframesSpecConfig\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1095:1\n26#2:1096\n*S KotlinDebug\n*F\n+ 1 AnimationSpec.kt\nandroidx/compose/animation/core/KeyframesSpec$KeyframesSpecConfig\n*L\n617#1:1096\n*E\n"})
    @ddf(parameters = 2)
    public static final class b<T> extends vf8<T, a<T>> {
        public static final int e = 0;

        public b() {
            super(null);
        }

        @dza
        @f55
        /* JADX INFO: renamed from: using-ngzHuyU, reason: not valid java name */
        public final a<T> m4658usingngzHuyU(@dza a<T> aVar, int i) {
            aVar.m4657setArcModeRur9ykg$animation_core_release(i);
            return aVar;
        }

        @qz3(message = "Use version that returns an instance of the entity so it can be re-used in other keyframe builders.", replaceWith = @bkd(expression = "this using easing", imports = {}))
        public final void with(@dza a<T> aVar, @dza en4 en4Var) {
            aVar.setEasing$animation_core_release(en4Var);
        }

        @Override // defpackage.vf8
        @dza
        public a<T> at(T t, @nu7(from = 0) int i) {
            a<T> aVar = new a<>(t, null, 0, 6, null);
            getKeyframes$animation_core_release().set(i, aVar);
            return aVar;
        }

        @Override // defpackage.vf8
        @dza
        public a<T> atFraction(T t, @it5(from = 0.0d, to = 1.0d) float f) {
            return at((Object) t, Math.round(getDurationMillis() * f));
        }

        @Override // defpackage.vf8
        @dza
        public a<T> createEntityFor$animation_core_release(T t) {
            return new a<>(t, null, 0, 6, null);
        }
    }

    public uf8(@dza b<T> bVar) {
        this.a = bVar;
    }

    @dza
    public final b<T> getConfig() {
        return this.a;
    }

    @Override // defpackage.dl5, defpackage.my
    @dza
    public <V extends wy> ech<V> vectorize(@dza wtg<T, V> wtgVar) {
        long[] jArr;
        int[] iArr;
        int i;
        qoa qoaVar = new qoa(this.a.getKeyframes$animation_core_release().getSize() + 2);
        soa soaVar = new soa(this.a.getKeyframes$animation_core_release().getSize());
        soa<a<T>> keyframes$animation_core_release = this.a.getKeyframes$animation_core_release();
        int[] iArr2 = keyframes$animation_core_release.b;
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
                            int i7 = iArr2[i6];
                            a aVar = (a) objArr[i6];
                            qoaVar.add(i7);
                            soaVar.set(i7, new dch(wtgVar.getConvertToVector().invoke(aVar.getValue$animation_core_release()), aVar.getEasing$animation_core_release(), aVar.m4656getArcMode9TMq4$animation_core_release(), null));
                            i = 8;
                        } else {
                            i = i3;
                        }
                        j >>= i;
                        i5++;
                        i3 = i;
                        jArr2 = jArr2;
                        iArr2 = iArr2;
                    }
                    jArr = jArr2;
                    iArr = iArr2;
                    if (i4 != i3) {
                        break;
                    }
                } else {
                    jArr = jArr2;
                    iArr = iArr2;
                }
                if (i2 == length) {
                    break;
                }
                i2++;
                jArr2 = jArr;
                iArr2 = iArr;
            }
        }
        if (!this.a.getKeyframes$animation_core_release().contains(0)) {
            qoaVar.add(0, 0);
        }
        if (!this.a.getKeyframes$animation_core_release().contains(this.a.getDurationMillis())) {
            qoaVar.add(this.a.getDurationMillis());
        }
        qoaVar.sort();
        return new ech<>(qoaVar, soaVar, this.a.getDurationMillis(), this.a.getDelayMillis(), nn4.getLinearEasing(), s40.b.m4268getArcLinear9TMq4(), null);
    }
}
