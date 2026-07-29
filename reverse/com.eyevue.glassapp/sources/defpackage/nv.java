package defpackage;

import android.view.ActionMode;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class nv implements u6g {
    public static final int e = 8;

    @dza
    public final View a;

    @k1b
    public ActionMode b;

    @dza
    public final z0g c = new z0g(new a(), null, null, null, null, null, 62, null);

    @dza
    public x6g d = x6g.Hidden;

    public static final class a extends ah8 implements dm6<u1h> {
        public a() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            nv.this.b = null;
        }
    }

    public nv(@dza View view) {
        this.a = view;
    }

    @Override // defpackage.u6g
    @dza
    public x6g getStatus() {
        return this.d;
    }

    @Override // defpackage.u6g
    public void hide() {
        this.d = x6g.Hidden;
        ActionMode actionMode = this.b;
        if (actionMode != null) {
            actionMode.finish();
        }
        this.b = null;
    }

    @Override // defpackage.u6g
    public void showMenu(@dza ocd ocdVar, @k1b dm6<u1h> dm6Var, @k1b dm6<u1h> dm6Var2, @k1b dm6<u1h> dm6Var3, @k1b dm6<u1h> dm6Var4) {
        this.c.setRect(ocdVar);
        this.c.setOnCopyRequested(dm6Var);
        this.c.setOnCutRequested(dm6Var3);
        this.c.setOnPasteRequested(dm6Var2);
        this.c.setOnSelectAllRequested(dm6Var4);
        ActionMode actionMode = this.b;
        if (actionMode == null) {
            this.d = x6g.Shown;
            this.b = v6g.a.startActionMode(this.a, new bu5(this.c), 1);
        } else if (actionMode != null) {
            actionMode.invalidate();
        }
    }
}
