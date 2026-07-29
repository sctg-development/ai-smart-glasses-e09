package androidx.compose.ui;

import defpackage.bhb;
import defpackage.ddf;
import defpackage.dm6;
import defpackage.dza;
import defpackage.edf;
import defpackage.fha;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.nxa;
import defpackage.o55;
import defpackage.op7;
import defpackage.p9f;
import defpackage.r13;
import defpackage.s13;
import defpackage.s68;
import defpackage.u1h;
import defpackage.wm6;
import defpackage.ww3;
import defpackage.x68;
import defpackage.xw3;

/* JADX INFO: loaded from: classes.dex */
@edf
public interface e {

    @dza
    public static final a m0 = a.a;

    public static final class a implements e {
        public static final /* synthetic */ a a = new a();

        private a() {
        }

        @Override // androidx.compose.ui.e
        public boolean all(@dza gm6<? super c, Boolean> gm6Var) {
            return true;
        }

        @Override // androidx.compose.ui.e
        public boolean any(@dza gm6<? super c, Boolean> gm6Var) {
            return false;
        }

        @Override // androidx.compose.ui.e
        public <R> R foldIn(R r, @dza wm6<? super R, ? super c, ? extends R> wm6Var) {
            return r;
        }

        @Override // androidx.compose.ui.e
        public <R> R foldOut(R r, @dza wm6<? super c, ? super R, ? extends R> wm6Var) {
            return r;
        }

        @Override // androidx.compose.ui.e
        @dza
        public e then(@dza e eVar) {
            return eVar;
        }

        @dza
        public String toString() {
            return "Modifier";
        }
    }

    public static final class b {
        @dza
        @Deprecated
        public static e then(@dza e eVar, @dza e eVar2) {
            return e.super.then(eVar2);
        }
    }

    public interface c extends e {

        public static final class a {
            @Deprecated
            public static boolean all(@dza c cVar, @dza gm6<? super c, Boolean> gm6Var) {
                return c.super.all(gm6Var);
            }

            @Deprecated
            public static boolean any(@dza c cVar, @dza gm6<? super c, Boolean> gm6Var) {
                return c.super.any(gm6Var);
            }

            @Deprecated
            public static <R> R foldIn(@dza c cVar, R r, @dza wm6<? super R, ? super c, ? extends R> wm6Var) {
                return (R) c.super.foldIn(r, wm6Var);
            }

            @Deprecated
            public static <R> R foldOut(@dza c cVar, R r, @dza wm6<? super c, ? super R, ? extends R> wm6Var) {
                return (R) c.super.foldOut(r, wm6Var);
            }

            @dza
            @Deprecated
            public static e then(@dza c cVar, @dza e eVar) {
                return c.super.then(eVar);
            }
        }

        @Override // androidx.compose.ui.e
        default boolean all(@dza gm6<? super c, Boolean> gm6Var) {
            return gm6Var.invoke(this).booleanValue();
        }

        @Override // androidx.compose.ui.e
        default boolean any(@dza gm6<? super c, Boolean> gm6Var) {
            return gm6Var.invoke(this).booleanValue();
        }

        @Override // androidx.compose.ui.e
        default <R> R foldIn(R r, @dza wm6<? super R, ? super c, ? extends R> wm6Var) {
            return wm6Var.invoke(r, this);
        }

        @Override // androidx.compose.ui.e
        default <R> R foldOut(R r, @dza wm6<? super c, ? super R, ? extends R> wm6Var) {
            return wm6Var.invoke(this, r);
        }
    }

    @p9f({"SMAP\nModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,429:1\n42#2,7:430\n42#2,7:437\n42#2,7:444\n42#2,7:451\n42#2,7:458\n42#2,7:465\n42#2,7:472\n42#2,7:479\n42#2,7:486\n42#2,7:493\n42#2,7:500\n*S KotlinDebug\n*F\n+ 1 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n*L\n267#1:430,7\n268#1:437,7\n276#1:444,7\n279#1:451,7\n288#1:458,7\n289#1:465,7\n292#1:472,7\n301#1:479,7\n302#1:486,7\n305#1:493,7\n317#1:500,7\n*E\n"})
    @ddf(parameters = 0)
    public static abstract class d implements ww3 {
        public static final int Q = 8;

        @k1b
        public nxa C;
        public boolean F;
        public boolean H;
        public boolean L;
        public boolean M;
        public boolean N;

        @k1b
        public r13 b;
        public int c;

        @k1b
        public d e;

        @k1b
        public d f;

        @k1b
        public bhb m;

        @dza
        public d a = this;
        public int d = -1;

        public static /* synthetic */ void getNode$annotations() {
        }

        public static /* synthetic */ void getShouldAutoInvalidate$annotations() {
        }

        public final int getAggregateChildKindSet$ui_release() {
            return this.d;
        }

        @k1b
        public final d getChild$ui_release() {
            return this.f;
        }

        @k1b
        public final nxa getCoordinator$ui_release() {
            return this.C;
        }

        @dza
        public final r13 getCoroutineScope() {
            r13 r13Var = this.b;
            if (r13Var != null) {
                return r13Var;
            }
            r13 r13VarCoroutineScope = s13.CoroutineScope(xw3.requireOwner(this).getCoroutineContext().plus(x68.m5171Job((s68) xw3.requireOwner(this).getCoroutineContext().get(s68.y))));
            this.b = r13VarCoroutineScope;
            return r13VarCoroutineScope;
        }

        public final boolean getInsertedNodeAwaitingAttachForInvalidation$ui_release() {
            return this.F;
        }

        public final int getKindSet$ui_release() {
            return this.c;
        }

        @Override // defpackage.ww3
        @dza
        public final d getNode() {
            return this.a;
        }

        @k1b
        public final bhb getOwnerScope$ui_release() {
            return this.m;
        }

        @k1b
        public final d getParent$ui_release() {
            return this.e;
        }

        public boolean getShouldAutoInvalidate() {
            return true;
        }

        public final boolean getUpdatedNodeAwaitingAttachForInvalidation$ui_release() {
            return this.H;
        }

        public final boolean isAttached() {
            return this.N;
        }

        /* JADX INFO: renamed from: isKind-H91voCI$ui_release, reason: not valid java name */
        public final boolean m472isKindH91voCI$ui_release(int i) {
            return (i & getKindSet$ui_release()) != 0;
        }

        public void markAsAttached$ui_release() {
            if (this.N) {
                op7.throwIllegalStateException("node attached multiple times");
            }
            if (!(this.C != null)) {
                op7.throwIllegalStateException("attach invoked on a node without a coordinator");
            }
            this.N = true;
            this.L = true;
        }

        public void markAsDetached$ui_release() {
            if (!this.N) {
                op7.throwIllegalStateException("Cannot detach a node that is not attached");
            }
            if (this.L) {
                op7.throwIllegalStateException("Must run runAttachLifecycle() before markAsDetached()");
            }
            if (this.M) {
                op7.throwIllegalStateException("Must run runDetachLifecycle() before markAsDetached()");
            }
            this.N = false;
            r13 r13Var = this.b;
            if (r13Var != null) {
                s13.cancel(r13Var, new fha());
                this.b = null;
            }
        }

        public void onAttach() {
        }

        public void onDetach() {
        }

        public void onReset() {
        }

        public void reset$ui_release() {
            if (!this.N) {
                op7.throwIllegalStateException("reset() called on an unattached node");
            }
            onReset();
        }

        public void runAttachLifecycle$ui_release() {
            if (!this.N) {
                op7.throwIllegalStateException("Must run markAsAttached() prior to runAttachLifecycle");
            }
            if (!this.L) {
                op7.throwIllegalStateException("Must run runAttachLifecycle() only once after markAsAttached()");
            }
            this.L = false;
            onAttach();
            this.M = true;
        }

        public void runDetachLifecycle$ui_release() {
            if (!this.N) {
                op7.throwIllegalStateException("node detached multiple times");
            }
            if (!(this.C != null)) {
                op7.throwIllegalStateException("detach invoked on a node without a coordinator");
            }
            if (!this.M) {
                op7.throwIllegalStateException("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
            }
            this.M = false;
            onDetach();
        }

        public final void setAggregateChildKindSet$ui_release(int i) {
            this.d = i;
        }

        public void setAsDelegateTo$ui_release(@dza d dVar) {
            this.a = dVar;
        }

        public final void setChild$ui_release(@k1b d dVar) {
            this.f = dVar;
        }

        public final void setInsertedNodeAwaitingAttachForInvalidation$ui_release(boolean z) {
            this.F = z;
        }

        public final void setKindSet$ui_release(int i) {
            this.c = i;
        }

        public final void setOwnerScope$ui_release(@k1b bhb bhbVar) {
            this.m = bhbVar;
        }

        public final void setParent$ui_release(@k1b d dVar) {
            this.e = dVar;
        }

        public final void setUpdatedNodeAwaitingAttachForInvalidation$ui_release(boolean z) {
            this.H = z;
        }

        @o55
        public final void sideEffect(@dza dm6<u1h> dm6Var) {
            xw3.requireOwner(this).registerOnEndApplyChangesListener(dm6Var);
        }

        public void updateCoordinator$ui_release(@k1b nxa nxaVar) {
            this.C = nxaVar;
        }
    }

    boolean all(@dza gm6<? super c, Boolean> gm6Var);

    boolean any(@dza gm6<? super c, Boolean> gm6Var);

    <R> R foldIn(R r, @dza wm6<? super R, ? super c, ? extends R> wm6Var);

    <R> R foldOut(R r, @dza wm6<? super c, ? super R, ? extends R> wm6Var);

    @dza
    default e then(@dza e eVar) {
        return eVar == m0 ? this : new androidx.compose.ui.a(this, eVar);
    }
}
