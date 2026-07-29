package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class wbh {
    public static final int a = Integer.MAX_VALUE;

    @p9f({"SMAP\nVectorizedAnimationSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorizedAnimationSpec.kt\nandroidx/compose/animation/core/VectorizedAnimationSpecKt$createSpringAnimations$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1076:1\n1549#2:1077\n1620#2,3:1078\n*S KotlinDebug\n*F\n+ 1 VectorizedAnimationSpec.kt\nandroidx/compose/animation/core/VectorizedAnimationSpecKt$createSpringAnimations$1\n*L\n934#1:1077\n934#1:1078,3\n*E\n"})
    public static final class a implements yy {

        @dza
        public final List<ot5> a;

        /* JADX WARN: Incorrect types in method signature: (TV;FF)V */
        public a(wy wyVar, float f, float f2) {
            lu7 lu7VarUntil = y6d.until(0, wyVar.getSize$animation_core_release());
            ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(lu7VarUntil, 10));
            Iterator<Integer> it = lu7VarUntil.iterator();
            while (it.hasNext()) {
                arrayList.add(new ot5(f, f2, wyVar.get$animation_core_release(((ut7) it).nextInt())));
            }
            this.a = arrayList;
        }

        @Override // defpackage.yy
        @dza
        public ot5 get(int i) {
            return this.a.get(i);
        }
    }

    public static final class b implements yy {

        @dza
        public final ot5 a;

        public b(float f, float f2) {
            this.a = new ot5(f, f2, 0.0f, 4, null);
        }

        @Override // defpackage.yy
        @dza
        public ot5 get(int i) {
            return this.a;
        }
    }

    public static final long clampPlayTime(@dza ybh<?> ybhVar, long j) {
        return y6d.coerceIn(j - ((long) ybhVar.getDelayMillis()), 0L, ybhVar.getDurationMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <V extends wy> yy createSpringAnimations(V v, float f, float f2) {
        return v != null ? new a(v, f, f2) : new b(f, f2);
    }

    public static final <V extends wy> long getDurationMillis(@dza vbh<V> vbhVar, @dza V v, @dza V v2, @dza V v3) {
        return vbhVar.getDurationNanos(v, v2, v3) / 1000000;
    }

    @dza
    public static final <V extends wy> V getValueFromMillis(@dza vbh<V> vbhVar, long j, @dza V v, @dza V v2, @dza V v3) {
        return (V) vbhVar.getValueFromNanos(j * 1000000, v, v2, v3);
    }
}
