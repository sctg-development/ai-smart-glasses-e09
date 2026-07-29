package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class kjd implements jjd {
    public final Map<qxc, Object> a = new HashMap(3);

    @Override // defpackage.jjd
    public <T> void clear(@kya qxc<T> qxcVar) {
        this.a.remove(qxcVar);
    }

    @Override // defpackage.jjd
    public void clearAll() {
        this.a.clear();
    }

    @Override // defpackage.jjd
    @l1b
    public <T> T get(@kya qxc<T> qxcVar) {
        return (T) this.a.get(qxcVar);
    }

    @Override // defpackage.jjd
    public <T> void set(@kya qxc<T> qxcVar, @l1b T t) {
        if (t == null) {
            this.a.remove(qxcVar);
        } else {
            this.a.put(qxcVar, t);
        }
    }

    @Override // defpackage.jjd
    @kya
    public <T> T get(@kya qxc<T> qxcVar, @kya T t) {
        T t2 = (T) this.a.get(qxcVar);
        return t2 != null ? t2 : t;
    }
}
