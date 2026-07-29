package defpackage;

import android.graphics.Rect;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@smd(23)
public final class bu5 extends ActionMode.Callback2 {
    public static final int b = 8;

    @dza
    public final z0g a;

    public bu5(@dza z0g z0gVar) {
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

    @Override // android.view.ActionMode.Callback2
    public void onGetContentRect(@k1b ActionMode actionMode, @k1b View view, @k1b Rect rect) {
        ocd rect2 = this.a.getRect();
        if (rect != null) {
            rect.set((int) rect2.getLeft(), (int) rect2.getTop(), (int) rect2.getRight(), (int) rect2.getBottom());
        }
    }

    @Override // android.view.ActionMode.Callback
    public boolean onPrepareActionMode(@k1b ActionMode actionMode, @k1b Menu menu) {
        return this.a.onPrepareActionMode(actionMode, menu);
    }
}
