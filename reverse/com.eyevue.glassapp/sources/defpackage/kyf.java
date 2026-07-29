package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class kyf implements hs8 {
    public final Set<kxf<?>> a = Collections.newSetFromMap(new WeakHashMap());

    public void clear() {
        this.a.clear();
    }

    @kya
    public List<kxf<?>> getAll() {
        return z8h.getSnapshot(this.a);
    }

    @Override // defpackage.hs8
    public void onDestroy() {
        Iterator it = z8h.getSnapshot(this.a).iterator();
        while (it.hasNext()) {
            ((kxf) it.next()).onDestroy();
        }
    }

    @Override // defpackage.hs8
    public void onStart() {
        Iterator it = z8h.getSnapshot(this.a).iterator();
        while (it.hasNext()) {
            ((kxf) it.next()).onStart();
        }
    }

    @Override // defpackage.hs8
    public void onStop() {
        Iterator it = z8h.getSnapshot(this.a).iterator();
        while (it.hasNext()) {
            ((kxf) it.next()).onStop();
        }
    }

    public void track(@kya kxf<?> kxfVar) {
        this.a.add(kxfVar);
    }

    public void untrack(@kya kxf<?> kxfVar) {
        this.a.remove(kxfVar);
    }
}
