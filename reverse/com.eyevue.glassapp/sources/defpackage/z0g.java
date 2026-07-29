package defpackage;

import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nTextActionModeCallback.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextActionModeCallback.android.kt\nandroidx/compose/ui/platform/actionmodecallback/TextActionModeCallback\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,120:1\n1#2:121\n*E\n"})
public final class z0g {
    public static final int g = 8;

    @k1b
    public final dm6<u1h> a;

    @dza
    public ocd b;

    @k1b
    public dm6<u1h> c;

    @k1b
    public dm6<u1h> d;

    @k1b
    public dm6<u1h> e;

    @k1b
    public dm6<u1h> f;

    public z0g() {
        this(null, null, null, null, null, null, 63, null);
    }

    private final void addOrRemoveMenuItem(Menu menu, eba ebaVar, dm6<u1h> dm6Var) {
        if (dm6Var != null && menu.findItem(ebaVar.getId()) == null) {
            addMenuItem$ui_release(menu, ebaVar);
        } else {
            if (dm6Var != null || menu.findItem(ebaVar.getId()) == null) {
                return;
            }
            menu.removeItem(ebaVar.getId());
        }
    }

    public final void addMenuItem$ui_release(@dza Menu menu, @dza eba ebaVar) {
        menu.add(0, ebaVar.getId(), ebaVar.getOrder(), ebaVar.getTitleResource()).setShowAsAction(1);
    }

    @k1b
    public final dm6<u1h> getOnActionModeDestroy() {
        return this.a;
    }

    @k1b
    public final dm6<u1h> getOnCopyRequested() {
        return this.c;
    }

    @k1b
    public final dm6<u1h> getOnCutRequested() {
        return this.e;
    }

    @k1b
    public final dm6<u1h> getOnPasteRequested() {
        return this.d;
    }

    @k1b
    public final dm6<u1h> getOnSelectAllRequested() {
        return this.f;
    }

    @dza
    public final ocd getRect() {
        return this.b;
    }

    public final boolean onActionItemClicked(@k1b ActionMode actionMode, @k1b MenuItem menuItem) {
        t08.checkNotNull(menuItem);
        int itemId = menuItem.getItemId();
        if (itemId == eba.Copy.getId()) {
            dm6<u1h> dm6Var = this.c;
            if (dm6Var != null) {
                dm6Var.invoke();
            }
        } else if (itemId == eba.Paste.getId()) {
            dm6<u1h> dm6Var2 = this.d;
            if (dm6Var2 != null) {
                dm6Var2.invoke();
            }
        } else if (itemId == eba.Cut.getId()) {
            dm6<u1h> dm6Var3 = this.e;
            if (dm6Var3 != null) {
                dm6Var3.invoke();
            }
        } else {
            if (itemId != eba.SelectAll.getId()) {
                return false;
            }
            dm6<u1h> dm6Var4 = this.f;
            if (dm6Var4 != null) {
                dm6Var4.invoke();
            }
        }
        if (actionMode == null) {
            return true;
        }
        actionMode.finish();
        return true;
    }

    public final boolean onCreateActionMode(@k1b ActionMode actionMode, @k1b Menu menu) {
        if (menu == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null menu");
        }
        if (actionMode == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null mode");
        }
        if (this.c != null) {
            addMenuItem$ui_release(menu, eba.Copy);
        }
        if (this.d != null) {
            addMenuItem$ui_release(menu, eba.Paste);
        }
        if (this.e != null) {
            addMenuItem$ui_release(menu, eba.Cut);
        }
        if (this.f == null) {
            return true;
        }
        addMenuItem$ui_release(menu, eba.SelectAll);
        return true;
    }

    public final void onDestroyActionMode() {
        dm6<u1h> dm6Var = this.a;
        if (dm6Var != null) {
            dm6Var.invoke();
        }
    }

    public final boolean onPrepareActionMode(@k1b ActionMode actionMode, @k1b Menu menu) {
        if (actionMode == null || menu == null) {
            return false;
        }
        updateMenuItems$ui_release(menu);
        return true;
    }

    public final void setOnCopyRequested(@k1b dm6<u1h> dm6Var) {
        this.c = dm6Var;
    }

    public final void setOnCutRequested(@k1b dm6<u1h> dm6Var) {
        this.e = dm6Var;
    }

    public final void setOnPasteRequested(@k1b dm6<u1h> dm6Var) {
        this.d = dm6Var;
    }

    public final void setOnSelectAllRequested(@k1b dm6<u1h> dm6Var) {
        this.f = dm6Var;
    }

    public final void setRect(@dza ocd ocdVar) {
        this.b = ocdVar;
    }

    @mkh
    public final void updateMenuItems$ui_release(@dza Menu menu) {
        addOrRemoveMenuItem(menu, eba.Copy, this.c);
        addOrRemoveMenuItem(menu, eba.Paste, this.d);
        addOrRemoveMenuItem(menu, eba.Cut, this.e);
        addOrRemoveMenuItem(menu, eba.SelectAll, this.f);
    }

    public z0g(@k1b dm6<u1h> dm6Var, @dza ocd ocdVar, @k1b dm6<u1h> dm6Var2, @k1b dm6<u1h> dm6Var3, @k1b dm6<u1h> dm6Var4, @k1b dm6<u1h> dm6Var5) {
        this.a = dm6Var;
        this.b = ocdVar;
        this.c = dm6Var2;
        this.d = dm6Var3;
        this.e = dm6Var4;
        this.f = dm6Var5;
    }

    public /* synthetic */ z0g(dm6 dm6Var, ocd ocdVar, dm6 dm6Var2, dm6 dm6Var3, dm6 dm6Var4, dm6 dm6Var5, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? null : dm6Var, (i & 2) != 0 ? ocd.e.getZero() : ocdVar, (i & 4) != 0 ? null : dm6Var2, (i & 8) != 0 ? null : dm6Var3, (i & 16) != 0 ? null : dm6Var4, (i & 32) != 0 ? null : dm6Var5);
    }
}
