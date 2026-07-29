package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nTextFieldScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldScroll.kt\nandroidx/compose/foundation/text/TextFieldScrollerPosition\n+ 2 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,371:1\n76#2:372\n109#2,2:373\n76#2:375\n109#2,2:376\n81#3:378\n107#3,2:379\n*S KotlinDebug\n*F\n+ 1 TextFieldScroll.kt\nandroidx/compose/foundation/text/TextFieldScrollerPosition\n*L\n254#1:372\n254#1:373,2\n260#1:375\n260#1:376,2\n275#1:378\n275#1:379,2\n*E\n"})
@edf
public final class j3g {
    public static final int g = 0;

    @dza
    public final loa a;

    @dza
    public final loa b;

    @dza
    public ocd c;
    public long d;

    @dza
    public final jqa e;

    @dza
    public static final c f = new c(null);

    @dza
    public static final o3e<j3g, Object> h = sw8.listSaver(a.a, b.a);

    public static final class a extends ah8 implements wm6<q3e, j3g, List<? extends Object>> {
        public static final a a = new a();

        public a() {
            super(2);
        }

        @Override // defpackage.wm6
        @dza
        public final List<Object> invoke(@dza q3e q3eVar, @dza j3g j3gVar) {
            return t82.listOf(Float.valueOf(j3gVar.getOffset()), Boolean.valueOf(j3gVar.getOrientation() == xqb.Vertical));
        }
    }

    public static final class b extends ah8 implements gm6<List<? extends Object>, j3g> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        public final j3g invoke(@dza List<? extends Object> list) {
            Object obj = list.get(1);
            t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
            xqb xqbVar = ((Boolean) obj).booleanValue() ? xqb.Vertical : xqb.Horizontal;
            Object obj2 = list.get(0);
            t08.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Float");
            return new j3g(xqbVar, ((Float) obj2).floatValue());
        }
    }

    public static final class c {
        public /* synthetic */ c(oo3 oo3Var) {
            this();
        }

        @dza
        public final o3e<j3g, Object> getSaver() {
            return j3g.h;
        }

        private c() {
        }
    }

    public j3g(@dza xqb xqbVar, float f2) {
        this.a = vtc.mutableFloatStateOf(f2);
        this.b = vtc.mutableFloatStateOf(0.0f);
        this.c = ocd.e.getZero();
        this.d = e6g.b.m1558getZerod9O1mEE();
        this.e = j7f.mutableStateOf(xqbVar, j7f.structuralEqualityPolicy());
    }

    private final void setMaximum(float f2) {
        this.b.setFloatValue(f2);
    }

    public final void coerceOffset$foundation_release(float f2, float f3, int i) {
        float f4;
        float offset = getOffset();
        float f5 = i;
        float f6 = offset + f5;
        if (f3 <= f6 && (f2 >= offset || f3 - f2 <= f5)) {
            f4 = (f2 >= offset || f3 - f2 > f5) ? 0.0f : f2 - offset;
        } else {
            f4 = f3 - f6;
        }
        setOffset(getOffset() + f4);
    }

    public final float getMaximum() {
        return this.b.getFloatValue();
    }

    public final float getOffset() {
        return this.a.getFloatValue();
    }

    /* JADX INFO: renamed from: getOffsetToFollow-5zc-tL8, reason: not valid java name */
    public final int m2412getOffsetToFollow5zctL8(long j) {
        if (e6g.m1553getStartimpl(j) != e6g.m1553getStartimpl(this.d)) {
            return e6g.m1553getStartimpl(j);
        }
        return e6g.m1548getEndimpl(j) != e6g.m1548getEndimpl(this.d) ? e6g.m1548getEndimpl(j) : e6g.m1551getMinimpl(j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public final xqb getOrientation() {
        return (xqb) this.e.getValue();
    }

    /* JADX INFO: renamed from: getPreviousSelection-d9O1mEE, reason: not valid java name */
    public final long m2413getPreviousSelectiond9O1mEE() {
        return this.d;
    }

    public final void setOffset(float f2) {
        this.a.setFloatValue(f2);
    }

    public final void setOrientation(@dza xqb xqbVar) {
        this.e.setValue(xqbVar);
    }

    /* JADX INFO: renamed from: setPreviousSelection-5zc-tL8, reason: not valid java name */
    public final void m2414setPreviousSelection5zctL8(long j) {
        this.d = j;
    }

    public final void update(@dza xqb xqbVar, @dza ocd ocdVar, int i, int i2) {
        float f2 = i2 - i;
        setMaximum(f2);
        if (ocdVar.getLeft() != this.c.getLeft() || ocdVar.getTop() != this.c.getTop()) {
            boolean z = xqbVar == xqb.Vertical;
            coerceOffset$foundation_release(z ? ocdVar.getTop() : ocdVar.getLeft(), z ? ocdVar.getBottom() : ocdVar.getRight(), i);
            this.c = ocdVar;
        }
        setOffset(y6d.coerceIn(getOffset(), 0.0f, f2));
    }

    public /* synthetic */ j3g(xqb xqbVar, float f2, int i, oo3 oo3Var) {
        this(xqbVar, (i & 2) != 0 ? 0.0f : f2);
    }

    public j3g() {
        this(xqb.Vertical, 0.0f, 2, null);
    }
}
