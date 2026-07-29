package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class oud extends yff {
    public final yff a;
    public final Object b;
    public final List<ek6> c;

    public oud(yff yffVar, List<ek6> list, Object obj) {
        this.a = yffVar;
        this.c = list;
        this.b = obj;
    }

    @Override // defpackage.yff
    public void evaluate() throws Throwable {
        Iterator<ek6> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().invokeExplosively(this.b, new Object[0]);
        }
        this.a.evaluate();
    }
}
