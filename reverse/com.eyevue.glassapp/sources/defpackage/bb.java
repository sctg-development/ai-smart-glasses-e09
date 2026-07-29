package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class bb implements xr8 {
    public final Set<hs8> a = Collections.newSetFromMap(new WeakHashMap());
    public boolean b;
    public boolean c;

    public void a() {
        this.c = true;
        Iterator it = z8h.getSnapshot(this.a).iterator();
        while (it.hasNext()) {
            ((hs8) it.next()).onDestroy();
        }
    }

    @Override // defpackage.xr8
    public void addListener(@kya hs8 hs8Var) {
        this.a.add(hs8Var);
        if (this.c) {
            hs8Var.onDestroy();
        } else if (this.b) {
            hs8Var.onStart();
        } else {
            hs8Var.onStop();
        }
    }

    public void b() {
        this.b = true;
        Iterator it = z8h.getSnapshot(this.a).iterator();
        while (it.hasNext()) {
            ((hs8) it.next()).onStart();
        }
    }

    public void c() {
        this.b = false;
        Iterator it = z8h.getSnapshot(this.a).iterator();
        while (it.hasNext()) {
            ((hs8) it.next()).onStop();
        }
    }

    @Override // defpackage.xr8
    public void removeListener(@kya hs8 hs8Var) {
        this.a.remove(hs8Var);
    }
}
