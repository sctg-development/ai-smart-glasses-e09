package defpackage;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;

/* JADX INFO: loaded from: classes3.dex */
public interface iba {
    void onCreateMenu(@kya Menu menu, @kya MenuInflater menuInflater);

    default void onMenuClosed(@kya Menu menu) {
    }

    boolean onMenuItemSelected(@kya MenuItem menuItem);

    default void onPrepareMenu(@kya Menu menu) {
    }
}
