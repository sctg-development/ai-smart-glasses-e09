package defpackage;

import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class ktc implements ActionMode.Callback {
    public static final int b = 8;

    @dza
    public final z0g a;

    public ktc(@dza z0g z0gVar) {
        this.a = z0gVar;
    }

    @Override // android.view.ActionMode.Callback
    public boolean onActionItemClicked(@k1b ActionMode actionMode, @k1b MenuItem menuItem) {
        return this.a.onActionItemClicked(actionMode, menuItem);
    }

    @Override // android.view.ActionMode.Callback
    public boolean onCreateActionMode(@k1b ActionMode actionMode, @k1b Menu menu) {
        return this.a.onCreateActionMode(actionMode, menu);
    }

    @Override // android.view.ActionMode.Callback
    public void onDestroyActionMode(@k1b ActionMode actionMode) {
        this.a.onDestroyActionMode();
    }

    @Override // android.view.ActionMode.Callback
    public boolean onPrepareActionMode(@k1b ActionMode actionMode, @k1b Menu menu) {
        return this.a.onPrepareActionMode(actionMode, menu);
    }
}
