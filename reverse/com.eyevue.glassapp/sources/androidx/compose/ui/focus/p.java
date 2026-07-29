package androidx.compose.ui.focus;

import defpackage.ah8;
import defpackage.ddf;
import defpackage.dm6;
import defpackage.dza;
import defpackage.gm6;
import defpackage.ib6;
import defpackage.k1b;
import defpackage.ob6;
import defpackage.sn2;
import defpackage.vec;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class p extends androidx.compose.ui.e.d implements sn2, ib6, ob6 {
    public static final int h1 = 8;

    @k1b
    public dm6<l> X;

    @k1b
    public vec.a Y;

    @dza
    public final gm6<c, l> Z = new b();

    @dza
    public final gm6<c, l> g1 = new a();

    public static final class a extends ah8 implements gm6<c, l> {
        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ l invoke(c cVar) {
            return m509invoke3ESFkO8(cVar.m492unboximpl());
        }

        @dza
        /* JADX INFO: renamed from: invoke-3ESFkO8, reason: not valid java name */
        public final l m509invoke3ESFkO8(int i) {
            l lVarInvoke;
            if (n.restoreFocusedChild(p.this)) {
                lVarInvoke = l.b.getCancel();
            } else {
                dm6<l> onRestoreFailed = p.this.getOnRestoreFailed();
                lVarInvoke = onRestoreFailed != null ? onRestoreFailed.invoke() : null;
            }
            vec.a aVar = p.this.Y;
            if (aVar != null) {
                aVar.release();
            }
            p.this.Y = null;
            return lVarInvoke == null ? l.b.getDefault() : lVarInvoke;
        }
    }

    public static final class b extends ah8 implements gm6<c, l> {
        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ l invoke(c cVar) {
            return m510invoke3ESFkO8(cVar.m492unboximpl());
        }

        @dza
        /* JADX INFO: renamed from: invoke-3ESFkO8, reason: not valid java name */
        public final l m510invoke3ESFkO8(int i) {
            n.saveFocusedChild(p.this);
            vec.a aVar = p.this.Y;
            if (aVar != null) {
                aVar.release();
            }
            p pVar = p.this;
            pVar.Y = n.pinFocusedChild(pVar);
            return l.b.getDefault();
        }
    }

    public p(@k1b dm6<l> dm6Var) {
        this.X = dm6Var;
    }

    private static /* synthetic */ void getOnEnter$annotations() {
    }

    @Override // defpackage.ib6
    public void applyFocusProperties(@dza i iVar) {
        iVar.setEnter(this.g1);
        iVar.setExit(this.Z);
    }

    @k1b
    public final dm6<l> getOnRestoreFailed() {
        return this.X;
    }

    @Override // androidx.compose.ui.e.d
    public void onDetach() {
        vec.a aVar = this.Y;
        if (aVar != null) {
            aVar.release();
        }
        this.Y = null;
        super.onDetach();
    }

    public final void setOnRestoreFailed(@k1b dm6<l> dm6Var) {
        this.X = dm6Var;
    }
}
