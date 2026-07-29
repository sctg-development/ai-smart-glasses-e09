package defpackage;

import androidx.compose.foundation.layout.e;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nBoxWithConstraints.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BoxWithConstraints.kt\nandroidx/compose/foundation/layout/BoxWithConstraintsScopeImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,124:1\n1#2:125\n*E\n"})
public final class eb1 implements db1, za1 {

    @dza
    public final cz3 a;
    public final long b;
    public final /* synthetic */ e c;

    public /* synthetic */ eb1(cz3 cz3Var, long j, oo3 oo3Var) {
        this(cz3Var, j);
    }

    private final cz3 component1() {
        return this.a;
    }

    /* JADX INFO: renamed from: copy-0kLqBqw$default, reason: not valid java name */
    public static /* synthetic */ eb1 m1653copy0kLqBqw$default(eb1 eb1Var, cz3 cz3Var, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            cz3Var = eb1Var.a;
        }
        if ((i & 2) != 0) {
            j = eb1Var.b;
        }
        return eb1Var.m1655copy0kLqBqw(cz3Var, j);
    }

    @Override // defpackage.za1
    @dza
    @edf
    public androidx.compose.ui.e align(@dza androidx.compose.ui.e eVar, @dza om omVar) {
        return this.c.align(eVar, omVar);
    }

    /* JADX INFO: renamed from: component2-msEJaDk, reason: not valid java name */
    public final long m1654component2msEJaDk() {
        return this.b;
    }

    @dza
    /* JADX INFO: renamed from: copy-0kLqBqw, reason: not valid java name */
    public final eb1 m1655copy0kLqBqw(@dza cz3 cz3Var, long j) {
        return new eb1(cz3Var, j, null);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eb1)) {
            return false;
        }
        eb1 eb1Var = (eb1) obj;
        return t08.areEqual(this.a, eb1Var.a) && ku2.m2955equalsimpl0(this.b, eb1Var.b);
    }

    @Override // defpackage.db1
    /* JADX INFO: renamed from: getConstraints-msEJaDk */
    public long mo1295getConstraintsmsEJaDk() {
        return this.b;
    }

    @Override // defpackage.db1
    /* JADX INFO: renamed from: getMaxHeight-D9Ej5fM */
    public float mo1296getMaxHeightD9Ej5fM() {
        return ku2.m2957getHasBoundedHeightimpl(mo1295getConstraintsmsEJaDk()) ? this.a.mo645toDpu2uoSUM(ku2.m2961getMaxHeightimpl(mo1295getConstraintsmsEJaDk())) : yf4.b.m5445getInfinityD9Ej5fM();
    }

    @Override // defpackage.db1
    /* JADX INFO: renamed from: getMaxWidth-D9Ej5fM */
    public float mo1297getMaxWidthD9Ej5fM() {
        return ku2.m2958getHasBoundedWidthimpl(mo1295getConstraintsmsEJaDk()) ? this.a.mo645toDpu2uoSUM(ku2.m2962getMaxWidthimpl(mo1295getConstraintsmsEJaDk())) : yf4.b.m5445getInfinityD9Ej5fM();
    }

    @Override // defpackage.db1
    /* JADX INFO: renamed from: getMinHeight-D9Ej5fM */
    public float mo1298getMinHeightD9Ej5fM() {
        return this.a.mo645toDpu2uoSUM(ku2.m2963getMinHeightimpl(mo1295getConstraintsmsEJaDk()));
    }

    @Override // defpackage.db1
    /* JADX INFO: renamed from: getMinWidth-D9Ej5fM */
    public float mo1299getMinWidthD9Ej5fM() {
        return this.a.mo645toDpu2uoSUM(ku2.m2964getMinWidthimpl(mo1295getConstraintsmsEJaDk()));
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + ku2.m2965hashCodeimpl(this.b);
    }

    @Override // defpackage.za1
    @dza
    @edf
    public androidx.compose.ui.e matchParentSize(@dza androidx.compose.ui.e eVar) {
        return this.c.matchParentSize(eVar);
    }

    @dza
    public String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.a + ", constraints=" + ((Object) ku2.m2967toStringimpl(this.b)) + ')';
    }

    private eb1(cz3 cz3Var, long j) {
        this.a = cz3Var;
        this.b = j;
        this.c = e.a;
    }
}
