package androidx.compose.foundation;

import defpackage.ah8;
import defpackage.bff;
import defpackage.c9e;
import defpackage.dm6;
import defpackage.dza;
import defpackage.edf;
import defpackage.gm6;
import defpackage.h9e;
import defpackage.i9e;
import defpackage.j6f;
import defpackage.j7f;
import defpackage.k1b;
import defpackage.my;
import defpackage.o3e;
import defpackage.oo3;
import defpackage.p3e;
import defpackage.p9f;
import defpackage.pcf;
import defpackage.q3e;
import defpackage.tqa;
import defpackage.u1h;
import defpackage.uoa;
import defpackage.uy2;
import defpackage.v6f;
import defpackage.voa;
import defpackage.w08;
import defpackage.wm6;
import defpackage.ww7;
import defpackage.xw7;
import defpackage.y6d;
import defpackage.y8e;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scroll.kt\nandroidx/compose/foundation/ScrollState\n+ 2 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 3 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,487:1\n75#2:488\n108#2,2:489\n75#2:499\n108#2,2:500\n602#3,8:491\n81#4:502\n81#4:503\n*S KotlinDebug\n*F\n+ 1 Scroll.kt\nandroidx/compose/foundation/ScrollState\n*L\n95#1:488\n95#1:489,2\n116#1:499\n116#1:500,2\n105#1:491,8\n160#1:502\n162#1:503\n*E\n"})
@edf
public final class l implements h9e {
    public static final int j = 0;

    @dza
    public final uoa a;
    public float e;

    @dza
    public static final c i = new c(null);

    @dza
    public static final o3e<l, ?> k = p3e.Saver(a.a, b.a);

    @dza
    public final uoa b = v6f.mutableIntStateOf(0);

    @dza
    public final voa c = xw7.MutableInteractionSource();

    @dza
    public uoa d = v6f.mutableIntStateOf(Integer.MAX_VALUE);

    @dza
    public final h9e f = i9e.ScrollableState(new f());

    @dza
    public final bff g = j7f.derivedStateOf(new e());

    @dza
    public final bff h = j7f.derivedStateOf(new d());

    public static final class a extends ah8 implements wm6<q3e, l, Integer> {
        public static final a a = new a();

        public a() {
            super(2);
        }

        @Override // defpackage.wm6
        @k1b
        public final Integer invoke(@dza q3e q3eVar, @dza l lVar) {
            return Integer.valueOf(lVar.getValue());
        }
    }

    public static final class b extends ah8 implements gm6<Integer, l> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ l invoke(Integer num) {
            return invoke(num.intValue());
        }

        @k1b
        public final l invoke(int i) {
            return new l(i);
        }
    }

    public static final class c {
        public /* synthetic */ c(oo3 oo3Var) {
            this();
        }

        @dza
        public final o3e<l, ?> getSaver() {
            return l.k;
        }

        private c() {
        }
    }

    public static final class d extends ah8 implements dm6<Boolean> {
        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Boolean invoke() {
            return Boolean.valueOf(l.this.getValue() > 0);
        }
    }

    public static final class e extends ah8 implements dm6<Boolean> {
        public e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Boolean invoke() {
            return Boolean.valueOf(l.this.getValue() < l.this.getMaxValue());
        }
    }

    @p9f({"SMAP\nScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scroll.kt\nandroidx/compose/foundation/ScrollState$scrollableState$1\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,487:1\n26#2:488\n*S KotlinDebug\n*F\n+ 1 Scroll.kt\nandroidx/compose/foundation/ScrollState$scrollableState$1\n*L\n141#1:488\n*E\n"})
    public static final class f extends ah8 implements gm6<Float, Float> {
        public f() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Float invoke(Float f) {
            return invoke(f.floatValue());
        }

        @dza
        public final Float invoke(float f) {
            float value = l.this.getValue() + f + l.this.e;
            float fCoerceIn = y6d.coerceIn(value, 0.0f, l.this.getMaxValue());
            boolean z = value == fCoerceIn;
            float value2 = fCoerceIn - l.this.getValue();
            int iRound = Math.round(value2);
            l lVar = l.this;
            lVar.setValue(lVar.getValue() + iRound);
            l.this.e = value2 - iRound;
            if (!z) {
                f = value2;
            }
            return Float.valueOf(f);
        }
    }

    public l(int i2) {
        this.a = v6f.mutableIntStateOf(i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object animateScrollTo$default(l lVar, int i2, my myVar, uy2 uy2Var, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            myVar = new pcf(0.0f, 0.0f, null, 7, null);
        }
        return lVar.animateScrollTo(i2, myVar, uy2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setValue(int i2) {
        this.a.setIntValue(i2);
    }

    @k1b
    public final Object animateScrollTo(int i2, @dza my<Float> myVar, @dza uy2<? super u1h> uy2Var) {
        Object objAnimateScrollBy = y8e.animateScrollBy(this, i2 - getValue(), myVar, uy2Var);
        return objAnimateScrollBy == w08.getCOROUTINE_SUSPENDED() ? objAnimateScrollBy : u1h.a;
    }

    @Override // defpackage.h9e
    public float dispatchRawDelta(float f2) {
        return this.f.dispatchRawDelta(f2);
    }

    @Override // defpackage.h9e
    public boolean getCanScrollBackward() {
        return ((Boolean) this.h.getValue()).booleanValue();
    }

    @Override // defpackage.h9e
    public boolean getCanScrollForward() {
        return ((Boolean) this.g.getValue()).booleanValue();
    }

    @dza
    public final ww7 getInteractionSource() {
        return this.c;
    }

    @dza
    public final voa getInternalInteractionSource$foundation_release() {
        return this.c;
    }

    @Override // defpackage.h9e
    public boolean getLastScrolledBackward() {
        return this.f.getLastScrolledBackward();
    }

    @Override // defpackage.h9e
    public boolean getLastScrolledForward() {
        return this.f.getLastScrolledForward();
    }

    public final int getMaxValue() {
        return this.d.getIntValue();
    }

    public final int getValue() {
        return this.a.getIntValue();
    }

    public final int getViewportSize() {
        return this.b.getIntValue();
    }

    @Override // defpackage.h9e
    public boolean isScrollInProgress() {
        return this.f.isScrollInProgress();
    }

    @Override // defpackage.h9e
    @k1b
    public Object scroll(@dza tqa tqaVar, @dza wm6<? super c9e, ? super uy2<? super u1h>, ? extends Object> wm6Var, @dza uy2<? super u1h> uy2Var) {
        Object objScroll = this.f.scroll(tqaVar, wm6Var, uy2Var);
        return objScroll == w08.getCOROUTINE_SUSPENDED() ? objScroll : u1h.a;
    }

    @k1b
    public final Object scrollTo(int i2, @dza uy2<? super Float> uy2Var) {
        return y8e.scrollBy(this, i2 - getValue(), uy2Var);
    }

    public final void setMaxValue$foundation_release(int i2) {
        this.d.setIntValue(i2);
        j6f.a aVar = j6f.e;
        j6f currentThreadSnapshot = aVar.getCurrentThreadSnapshot();
        gm6<Object, u1h> readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        j6f j6fVarMakeCurrentNonObservable = aVar.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            if (getValue() > i2) {
                setValue(i2);
            }
            u1h u1hVar = u1h.a;
        } finally {
            aVar.restoreNonObservable(currentThreadSnapshot, j6fVarMakeCurrentNonObservable, readObserver);
        }
    }

    public final void setViewportSize$foundation_release(int i2) {
        this.b.setIntValue(i2);
    }
}
