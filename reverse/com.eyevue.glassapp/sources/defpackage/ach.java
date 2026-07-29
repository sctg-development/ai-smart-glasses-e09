package defpackage;

import defpackage.wy;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nVectorizedAnimationSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorizedAnimationSpec.kt\nandroidx/compose/animation/core/VectorizedFloatAnimationSpec\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1076:1\n1855#2,2:1077\n*S KotlinDebug\n*F\n+ 1 VectorizedAnimationSpec.kt\nandroidx/compose/animation/core/VectorizedFloatAnimationSpec\n*L\n1067#1:1077,2\n*E\n"})
public final class ach<V extends wy> implements zbh<V> {
    public static final int e = 8;

    @dza
    public final yy a;
    public V b;
    public V c;
    public V d;

    public static final class a implements yy {
        public final /* synthetic */ hs5 a;

        public a(hs5 hs5Var) {
            this.a = hs5Var;
        }

        @Override // defpackage.yy
        @dza
        public hs5 get(int i) {
            return this.a;
        }
    }

    public ach(@dza yy yyVar) {
        this.a = yyVar;
    }

    @Override // defpackage.vbh
    public long getDurationNanos(@dza V v, @dza V v2, @dza V v3) {
        Iterator<Integer> it = y6d.until(0, v.getSize$animation_core_release()).iterator();
        long jMax = 0;
        while (it.hasNext()) {
            int iNextInt = ((ut7) it).nextInt();
            jMax = Math.max(jMax, this.a.get(iNextInt).getDurationNanos(v.get$animation_core_release(iNextInt), v2.get$animation_core_release(iNextInt), v3.get$animation_core_release(iNextInt)));
        }
        return jMax;
    }

    @Override // defpackage.vbh
    @dza
    public V getEndVelocity(@dza V v, @dza V v2, @dza V v3) {
        if (this.d == null) {
            this.d = (V) xy.newInstance(v3);
        }
        V v4 = this.d;
        if (v4 == null) {
            t08.throwUninitializedPropertyAccessException("endVelocityVector");
            v4 = null;
        }
        int size$animation_core_release = v4.getSize$animation_core_release();
        for (int i = 0; i < size$animation_core_release; i++) {
            V v5 = this.d;
            if (v5 == null) {
                t08.throwUninitializedPropertyAccessException("endVelocityVector");
                v5 = null;
            }
            v5.set$animation_core_release(i, this.a.get(i).getEndVelocity(v.get$animation_core_release(i), v2.get$animation_core_release(i), v3.get$animation_core_release(i)));
        }
        V v6 = this.d;
        if (v6 != null) {
            return v6;
        }
        t08.throwUninitializedPropertyAccessException("endVelocityVector");
        return null;
    }

    @Override // defpackage.vbh
    @dza
    public V getValueFromNanos(long j, @dza V v, @dza V v2, @dza V v3) {
        if (this.b == null) {
            this.b = (V) xy.newInstance(v);
        }
        V v4 = this.b;
        if (v4 == null) {
            t08.throwUninitializedPropertyAccessException("valueVector");
            v4 = null;
        }
        int size$animation_core_release = v4.getSize$animation_core_release();
        for (int i = 0; i < size$animation_core_release; i++) {
            V v5 = this.b;
            if (v5 == null) {
                t08.throwUninitializedPropertyAccessException("valueVector");
                v5 = null;
            }
            v5.set$animation_core_release(i, this.a.get(i).getValueFromNanos(j, v.get$animation_core_release(i), v2.get$animation_core_release(i), v3.get$animation_core_release(i)));
        }
        V v6 = this.b;
        if (v6 != null) {
            return v6;
        }
        t08.throwUninitializedPropertyAccessException("valueVector");
        return null;
    }

    @Override // defpackage.vbh
    @dza
    public V getVelocityFromNanos(long j, @dza V v, @dza V v2, @dza V v3) {
        if (this.c == null) {
            this.c = (V) xy.newInstance(v3);
        }
        V v4 = this.c;
        if (v4 == null) {
            t08.throwUninitializedPropertyAccessException("velocityVector");
            v4 = null;
        }
        int size$animation_core_release = v4.getSize$animation_core_release();
        for (int i = 0; i < size$animation_core_release; i++) {
            V v5 = this.c;
            if (v5 == null) {
                t08.throwUninitializedPropertyAccessException("velocityVector");
                v5 = null;
            }
            v5.set$animation_core_release(i, this.a.get(i).getVelocityFromNanos(j, v.get$animation_core_release(i), v2.get$animation_core_release(i), v3.get$animation_core_release(i)));
        }
        V v6 = this.c;
        if (v6 != null) {
            return v6;
        }
        t08.throwUninitializedPropertyAccessException("velocityVector");
        return null;
    }

    public ach(@dza hs5 hs5Var) {
        this(new a(hs5Var));
    }
}
