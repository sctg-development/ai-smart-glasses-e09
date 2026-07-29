package androidx.compose.ui.layout;

import defpackage.ah8;
import defpackage.bkd;
import defpackage.crg;
import defpackage.ddf;
import defpackage.dof;
import defpackage.dza;
import defpackage.gm6;
import defpackage.jm2;
import defpackage.jn2;
import defpackage.jy9;
import defpackage.k1b;
import defpackage.ku2;
import defpackage.qj8;
import defpackage.qz3;
import defpackage.u1h;
import defpackage.wm6;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class y {
    public static final int f = 8;

    @dza
    public final z a;

    @k1b
    public i b;

    @dza
    public final wm6<qj8, y, u1h> c;

    @dza
    public final wm6<qj8, jn2, u1h> d;

    @dza
    public final wm6<qj8, wm6<? super dof, ? super ku2, ? extends jy9>, u1h> e;

    public interface a {
        void dispose();

        default int getPlaceablesCount() {
            return 0;
        }

        /* JADX INFO: renamed from: premeasure-0kLqBqw */
        default void mo654premeasure0kLqBqw(int i, long j) {
        }

        default void traverseDescendants(@k1b Object obj, @dza gm6<? super crg, ? extends crg.a.EnumC0305a> gm6Var) {
        }
    }

    public static final class b extends ah8 implements wm6<qj8, jn2, u1h> {
        public b() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(qj8 qj8Var, jn2 jn2Var) {
            invoke2(qj8Var, jn2Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza qj8 qj8Var, @dza jn2 jn2Var) {
            y.this.getState().setCompositionContext(jn2Var);
        }
    }

    public static final class c extends ah8 implements wm6<qj8, wm6<? super dof, ? super ku2, ? extends jy9>, u1h> {
        public c() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(qj8 qj8Var, wm6<? super dof, ? super ku2, ? extends jy9> wm6Var) {
            invoke2(qj8Var, wm6Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza qj8 qj8Var, @dza wm6<? super dof, ? super ku2, ? extends jy9> wm6Var) {
            qj8Var.setMeasurePolicy(y.this.getState().createMeasurePolicy(wm6Var));
        }
    }

    public static final class d extends ah8 implements wm6<qj8, y, u1h> {
        public d() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(qj8 qj8Var, y yVar) {
            invoke2(qj8Var, yVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza qj8 qj8Var, @dza y yVar) {
            y yVar2 = y.this;
            i subcompositionsState$ui_release = qj8Var.getSubcompositionsState$ui_release();
            if (subcompositionsState$ui_release == null) {
                subcompositionsState$ui_release = new i(qj8Var, y.this.a);
                qj8Var.setSubcompositionsState$ui_release(subcompositionsState$ui_release);
            }
            yVar2.b = subcompositionsState$ui_release;
            y.this.getState().makeSureStateIsConsistent();
            y.this.getState().setSlotReusePolicy(y.this.a);
        }
    }

    public y(@dza z zVar) {
        this.a = zVar;
        this.c = new d();
        this.d = new b();
        this.e = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final i getState() {
        i iVar = this.b;
        if (iVar != null) {
            return iVar;
        }
        throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout");
    }

    public final void forceRecomposeChildren$ui_release() {
        getState().forceRecomposeChildren();
    }

    @dza
    public final wm6<qj8, jn2, u1h> getSetCompositionContext$ui_release() {
        return this.d;
    }

    @dza
    public final wm6<qj8, wm6<? super dof, ? super ku2, ? extends jy9>, u1h> getSetMeasurePolicy$ui_release() {
        return this.e;
    }

    @dza
    public final wm6<qj8, y, u1h> getSetRoot$ui_release() {
        return this.c;
    }

    @dza
    public final a precompose(@k1b Object obj, @dza wm6<? super jm2, ? super Integer, u1h> wm6Var) {
        return getState().precompose(obj, wm6Var);
    }

    public y() {
        this(o.a);
    }

    @qz3(message = "This constructor is deprecated", replaceWith = @bkd(expression = "SubcomposeLayoutState(SubcomposeSlotReusePolicy(maxSlotsToRetainForReuse))", imports = {"androidx.compose.ui.layout.SubcomposeSlotReusePolicy"}))
    public y(int i) {
        this(x.SubcomposeSlotReusePolicy(i));
    }
}
