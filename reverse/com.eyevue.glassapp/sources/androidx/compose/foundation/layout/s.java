package androidx.compose.foundation.layout;

import defpackage.ah8;
import defpackage.d92;
import defpackage.dof;
import defpackage.dza;
import defpackage.en6;
import defpackage.fy9;
import defpackage.gm6;
import defpackage.jm2;
import defpackage.jy9;
import defpackage.k1b;
import defpackage.ku2;
import defpackage.kw5;
import defpackage.ly2;
import defpackage.oo3;
import defpackage.qm2;
import defpackage.rk2;
import defpackage.t08;
import defpackage.u1h;
import defpackage.wk2;
import defpackage.wm6;
import defpackage.xj8;
import defpackage.yf4;
import defpackage.yqb;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class s implements q {
    public final boolean a;

    @dza
    public final androidx.compose.foundation.layout.c.e b;

    @dza
    public final androidx.compose.foundation.layout.c.m c;
    public final float d;

    @dza
    public final k e;
    public final float f;
    public final int g;
    public final int h;
    public final int i;

    @dza
    public final p j;

    @dza
    public final List<wm6<jm2, Integer, u1h>> k;

    @dza
    public final en6<Integer, kw5, jm2, Integer, u1h> l;

    public static final class a extends ah8 implements wm6<dof, ku2, jy9> {
        public a() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ jy9 invoke(dof dofVar, ku2 ku2Var) {
            return m409invoke0kLqBqw(dofVar, ku2Var.m2968unboximpl());
        }

        @dza
        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
        public final jy9 m409invoke0kLqBqw(@dza dof dofVar, long j) {
            return s.this.m407measure0kLqBqw(dofVar, j);
        }
    }

    public static final class b extends ah8 implements gm6<androidx.compose.ui.layout.t.a, u1h> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza androidx.compose.ui.layout.t.a aVar) {
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(androidx.compose.ui.layout.t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }
    }

    public static final class c extends ah8 implements wm6<Boolean, Integer, fy9> {
        public final /* synthetic */ dof b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(dof dofVar) {
            super(2);
            this.b = dofVar;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ fy9 invoke(Boolean bool, Integer num) {
            return invoke(bool.booleanValue(), num.intValue());
        }

        @k1b
        public final fy9 invoke(boolean z, int i) {
            wm6<? super jm2, ? super Integer, u1h> wm6Var = (wm6) d92.getOrNull(s.this.k, !z ? 1 : 0);
            if (wm6Var == null) {
                return null;
            }
            dof dofVar = this.b;
            s sVar = s.this;
            StringBuilder sb = new StringBuilder();
            sb.append(z);
            sb.append(sVar.g);
            sb.append(i);
            return (fy9) d92.getOrNull(dofVar.subcompose(sb.toString(), wm6Var), 0);
        }
    }

    public static final class d extends ah8 implements wm6<Integer, kw5, List<? extends fy9>> {
        public final /* synthetic */ dof a;
        public final /* synthetic */ s b;

        public static final class a extends ah8 implements wm6<jm2, Integer, u1h> {
            public final /* synthetic */ s a;
            public final /* synthetic */ int b;
            public final /* synthetic */ kw5 c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(s sVar, int i, kw5 kw5Var) {
                super(2);
                this.a = sVar;
                this.b = i;
                this.c = kw5Var;
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
                invoke(jm2Var, num.intValue());
                return u1h.a;
            }

            @rk2
            public final void invoke(@k1b jm2 jm2Var, int i) {
                if ((i & 3) == 2 && jm2Var.getSkipping()) {
                    jm2Var.skipToGroupEnd();
                    return;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-195060736, i, -1, "androidx.compose.foundation.layout.FlowMeasureLazyPolicy.measure.<anonymous>.<anonymous> (ContextualFlowLayout.kt:452)");
                }
                this.a.l.invoke(Integer.valueOf(this.b), this.c, jm2Var, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(dof dofVar, s sVar) {
            super(2);
            this.a = dofVar;
            this.b = sVar;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ List<? extends fy9> invoke(Integer num, kw5 kw5Var) {
            return invoke(num.intValue(), kw5Var);
        }

        @dza
        public final List<fy9> invoke(int i, @dza kw5 kw5Var) {
            return this.a.subcompose(Integer.valueOf(i), wk2.composableLambdaInstance(-195060736, true, new a(this.b, i, kw5Var)));
        }
    }

    public /* synthetic */ s(boolean z, androidx.compose.foundation.layout.c.e eVar, androidx.compose.foundation.layout.c.m mVar, float f, k kVar, float f2, int i, int i2, int i3, p pVar, List list, en6 en6Var, oo3 oo3Var) {
        this(z, eVar, mVar, f, kVar, f2, i, i2, i3, pVar, list, en6Var);
    }

    private final p component10() {
        return this.j;
    }

    private final List<wm6<jm2, Integer, u1h>> component11() {
        return this.k;
    }

    private final en6<Integer, kw5, jm2, Integer, u1h> component12() {
        return this.l;
    }

    /* JADX INFO: renamed from: component4-D9Ej5fM, reason: not valid java name */
    private final float m404component4D9Ej5fM() {
        return this.d;
    }

    /* JADX INFO: renamed from: component6-D9Ej5fM, reason: not valid java name */
    private final float m405component6D9Ej5fM() {
        return this.f;
    }

    private final int component7() {
        return this.g;
    }

    private final int component8() {
        return this.h;
    }

    private final int component9() {
        return this.i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: measure-0kLqBqw, reason: not valid java name */
    public final jy9 m407measure0kLqBqw(dof dofVar, long j) {
        if (this.g <= 0 || this.h == 0 || this.i == 0 || (ku2.m2961getMaxHeightimpl(j) == 0 && this.j.getType$foundation_layout_release() != o.a.Visible)) {
            return androidx.compose.ui.layout.n.layout$default(dofVar, 0, 0, null, b.a, 4, null);
        }
        ly2 ly2Var = new ly2(this.g, new d(dofVar, this));
        this.j.setItemCount$foundation_layout_release(this.g);
        this.j.m402setOverflowMeasurablesVKLhPVY$foundation_layout_release(this, j, new c(dofVar));
        return n.m396breakDownItemsdi9J0FM(dofVar, this, ly2Var, this.d, this.f, yqb.m5532constructorimpl(j, isHorizontal() ? xj8.Horizontal : xj8.Vertical), this.i, this.h, this.j);
    }

    public final boolean component1() {
        return this.a;
    }

    @dza
    public final androidx.compose.foundation.layout.c.e component2() {
        return this.b;
    }

    @dza
    public final androidx.compose.foundation.layout.c.m component3() {
        return this.c;
    }

    @dza
    public final k component5() {
        return this.e;
    }

    @dza
    /* JADX INFO: renamed from: copy-E4Q9ldg, reason: not valid java name */
    public final s m408copyE4Q9ldg(boolean z, @dza androidx.compose.foundation.layout.c.e eVar, @dza androidx.compose.foundation.layout.c.m mVar, float f, @dza k kVar, float f2, int i, int i2, int i3, @dza p pVar, @dza List<? extends wm6<? super jm2, ? super Integer, u1h>> list, @dza en6<? super Integer, ? super kw5, ? super jm2, ? super Integer, u1h> en6Var) {
        return new s(z, eVar, mVar, f, kVar, f2, i, i2, i3, pVar, list, en6Var, null);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.a == sVar.a && t08.areEqual(this.b, sVar.b) && t08.areEqual(this.c, sVar.c) && yf4.m5431equalsimpl0(this.d, sVar.d) && t08.areEqual(this.e, sVar.e) && yf4.m5431equalsimpl0(this.f, sVar.f) && this.g == sVar.g && this.h == sVar.h && this.i == sVar.i && t08.areEqual(this.j, sVar.j) && t08.areEqual(this.k, sVar.k) && t08.areEqual(this.l, sVar.l);
    }

    @Override // androidx.compose.foundation.layout.q
    @dza
    public k getCrossAxisAlignment() {
        return this.e;
    }

    @Override // androidx.compose.foundation.layout.q
    @dza
    public androidx.compose.foundation.layout.c.e getHorizontalArrangement() {
        return this.b;
    }

    @dza
    public final wm6<dof, ku2, jy9> getMeasurePolicy() {
        return new a();
    }

    @Override // androidx.compose.foundation.layout.q
    @dza
    public androidx.compose.foundation.layout.c.m getVerticalArrangement() {
        return this.c;
    }

    public int hashCode() {
        return (((((((((((((((((((((Boolean.hashCode(this.a) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + yf4.m5432hashCodeimpl(this.d)) * 31) + this.e.hashCode()) * 31) + yf4.m5432hashCodeimpl(this.f)) * 31) + Integer.hashCode(this.g)) * 31) + Integer.hashCode(this.h)) * 31) + Integer.hashCode(this.i)) * 31) + this.j.hashCode()) * 31) + this.k.hashCode()) * 31) + this.l.hashCode();
    }

    @Override // androidx.compose.foundation.layout.q
    public boolean isHorizontal() {
        return this.a;
    }

    @dza
    public String toString() {
        return "FlowMeasureLazyPolicy(isHorizontal=" + this.a + ", horizontalArrangement=" + this.b + ", verticalArrangement=" + this.c + ", mainAxisSpacing=" + ((Object) yf4.m5437toStringimpl(this.d)) + ", crossAxisAlignment=" + this.e + ", crossAxisArrangementSpacing=" + ((Object) yf4.m5437toStringimpl(this.f)) + ", itemCount=" + this.g + ", maxLines=" + this.h + ", maxItemsInMainAxis=" + this.i + ", overflow=" + this.j + ", overflowComposables=" + this.k + ", getComposable=" + this.l + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    private s(boolean z, androidx.compose.foundation.layout.c.e eVar, androidx.compose.foundation.layout.c.m mVar, float f, k kVar, float f2, int i, int i2, int i3, p pVar, List<? extends wm6<? super jm2, ? super Integer, u1h>> list, en6<? super Integer, ? super kw5, ? super jm2, ? super Integer, u1h> en6Var) {
        this.a = z;
        this.b = eVar;
        this.c = mVar;
        this.d = f;
        this.e = kVar;
        this.f = f2;
        this.g = i;
        this.h = i2;
        this.i = i3;
        this.j = pVar;
        this.k = list;
        this.l = en6Var;
    }
}
