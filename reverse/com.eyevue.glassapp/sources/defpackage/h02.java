package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
public final class h02 extends e.d implements qee {
    public boolean X;

    @k1b
    public String Y;

    @k1b
    public asd Z;

    @dza
    public dm6<u1h> g1;

    @k1b
    public String h1;

    @k1b
    public dm6<u1h> i1;

    public static final class a extends ah8 implements dm6<Boolean> {
        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Boolean invoke() {
            h02.this.g1.invoke();
            return Boolean.TRUE;
        }
    }

    public static final class b extends ah8 implements dm6<Boolean> {
        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Boolean invoke() {
            dm6 dm6Var = h02.this.i1;
            if (dm6Var != null) {
                dm6Var.invoke();
            }
            return Boolean.TRUE;
        }
    }

    public /* synthetic */ h02(boolean z, String str, asd asdVar, dm6 dm6Var, String str2, dm6 dm6Var2, oo3 oo3Var) {
        this(z, str, asdVar, dm6Var, str2, dm6Var2);
    }

    @Override // defpackage.qee
    public void applySemantics(@dza dfe dfeVar) {
        asd asdVar = this.Z;
        if (asdVar != null) {
            t08.checkNotNull(asdVar);
            afe.m127setRolekuIjeqM(dfeVar, asdVar.m770unboximpl());
        }
        afe.onClick(dfeVar, this.Y, new a());
        if (this.i1 != null) {
            afe.onLongClick(dfeVar, this.h1, new b());
        }
        if (this.X) {
            return;
        }
        afe.disabled(dfeVar);
    }

    @Override // defpackage.qee
    public boolean getShouldMergeDescendantSemantics() {
        return true;
    }

    /* JADX INFO: renamed from: update-UMe6uN4, reason: not valid java name */
    public final void m2121updateUMe6uN4(boolean z, @k1b String str, @k1b asd asdVar, @dza dm6<u1h> dm6Var, @k1b String str2, @k1b dm6<u1h> dm6Var2) {
        this.X = z;
        this.Y = str;
        this.Z = asdVar;
        this.g1 = dm6Var;
        this.h1 = str2;
        this.i1 = dm6Var2;
    }

    private h02(boolean z, String str, asd asdVar, dm6<u1h> dm6Var, String str2, dm6<u1h> dm6Var2) {
        this.X = z;
        this.Y = str;
        this.Z = asdVar;
        this.g1 = dm6Var;
        this.h1 = str2;
        this.i1 = dm6Var2;
    }
}
