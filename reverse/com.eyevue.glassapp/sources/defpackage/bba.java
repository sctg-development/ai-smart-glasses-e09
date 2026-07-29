package defpackage;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.lifecycle.j;
import androidx.lifecycle.n;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class bba {
    public final Runnable a;
    public final CopyOnWriteArrayList<iba> b = new CopyOnWriteArrayList<>();
    public final Map<iba, a> c = new HashMap();

    public static class a {
        public final j a;
        public n b;

        public a(@kya j jVar, @kya n nVar) {
            this.a = jVar;
            this.b = nVar;
            jVar.addObserver(nVar);
        }

        public void a() {
            this.a.removeObserver(this.b);
            this.b = null;
        }
    }

    public bba(@kya Runnable runnable) {
        this.a = runnable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addMenuProvider$0(iba ibaVar, js8 js8Var, j.a aVar) {
        if (aVar == j.a.ON_DESTROY) {
            removeMenuProvider(ibaVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addMenuProvider$1(j.b bVar, iba ibaVar, js8 js8Var, j.a aVar) {
        if (aVar == j.a.upTo(bVar)) {
            addMenuProvider(ibaVar);
            return;
        }
        if (aVar == j.a.ON_DESTROY) {
            removeMenuProvider(ibaVar);
        } else if (aVar == j.a.downFrom(bVar)) {
            this.b.remove(ibaVar);
            this.a.run();
        }
    }

    public void addMenuProvider(@kya iba ibaVar) {
        this.b.add(ibaVar);
        this.a.run();
    }

    public void onCreateMenu(@kya Menu menu, @kya MenuInflater menuInflater) {
        Iterator<iba> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onCreateMenu(menu, menuInflater);
        }
    }

    public void onMenuClosed(@kya Menu menu) {
        Iterator<iba> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onMenuClosed(menu);
        }
    }

    public boolean onMenuItemSelected(@kya MenuItem menuItem) {
        Iterator<iba> it = this.b.iterator();
        while (it.hasNext()) {
            if (it.next().onMenuItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void onPrepareMenu(@kya Menu menu) {
        Iterator<iba> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onPrepareMenu(menu);
        }
    }

    public void removeMenuProvider(@kya iba ibaVar) {
        this.b.remove(ibaVar);
        a aVarRemove = this.c.remove(ibaVar);
        if (aVarRemove != null) {
            aVarRemove.a();
        }
        this.a.run();
    }

    public void addMenuProvider(@kya final iba ibaVar, @kya js8 js8Var) {
        addMenuProvider(ibaVar);
        j lifecycle = js8Var.getLifecycle();
        a aVarRemove = this.c.remove(ibaVar);
        if (aVarRemove != null) {
            aVarRemove.a();
        }
        this.c.put(ibaVar, new a(lifecycle, new n() { // from class: aba
            @Override // androidx.lifecycle.n
            public final void onStateChanged(js8 js8Var2, j.a aVar) {
                this.a.lambda$addMenuProvider$0(ibaVar, js8Var2, aVar);
            }
        }));
    }

    @nrf({"LambdaLast"})
    public void addMenuProvider(@kya final iba ibaVar, @kya js8 js8Var, @kya final j.b bVar) {
        j lifecycle = js8Var.getLifecycle();
        a aVarRemove = this.c.remove(ibaVar);
        if (aVarRemove != null) {
            aVarRemove.a();
        }
        this.c.put(ibaVar, new a(lifecycle, new n() { // from class: zaa
            @Override // androidx.lifecycle.n
            public final void onStateChanged(js8 js8Var2, j.a aVar) {
                this.a.lambda$addMenuProvider$1(bVar, ibaVar, js8Var2, aVar);
            }
        }));
    }
}
