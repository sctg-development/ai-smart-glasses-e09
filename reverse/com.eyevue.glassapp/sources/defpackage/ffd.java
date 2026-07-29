package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class ffd implements lh9.b {
    public final List<lh9> a;
    public final List<lh9> b;
    public final Set<lh9> c = new HashSet(3);

    public ffd(@kya List<lh9> list) {
        this.a = list;
        this.b = new ArrayList(list.size());
    }

    private void configure(@kya lh9 lh9Var) {
        if (this.b.contains(lh9Var)) {
            return;
        }
        if (this.c.contains(lh9Var)) {
            throw new IllegalStateException("Cyclic dependency chain found: " + this.c);
        }
        this.c.add(lh9Var);
        lh9Var.configure(this);
        this.c.remove(lh9Var);
        if (this.b.contains(lh9Var)) {
            return;
        }
        if (h03.class.isAssignableFrom(lh9Var.getClass())) {
            this.b.add(0, lh9Var);
        } else {
            this.b.add(lh9Var);
        }
    }

    @l1b
    private static <P extends lh9> P find(@kya List<lh9> list, @kya Class<P> cls) {
        Iterator<lh9> it = list.iterator();
        while (it.hasNext()) {
            P p = (P) it.next();
            if (cls.isAssignableFrom(p.getClass())) {
                return p;
            }
        }
        return null;
    }

    @kya
    private <P extends lh9> P get(@kya Class<P> cls) {
        P p = (P) find(this.b, cls);
        if (p == null) {
            p = (P) find(this.a, cls);
            if (p == null) {
                throw new IllegalStateException("Requested plugin is not added: " + cls.getName() + ", plugins: " + this.a);
            }
            configure(p);
        }
        return p;
    }

    @kya
    public List<lh9> a() {
        Iterator<lh9> it = this.a.iterator();
        while (it.hasNext()) {
            configure(it.next());
        }
        return this.b;
    }

    @Override // lh9.b
    @kya
    public <P extends lh9> P require(@kya Class<P> cls) {
        return (P) get(cls);
    }

    @Override // lh9.b
    public <P extends lh9> void require(@kya Class<P> cls, @kya lh9.a<? super P> aVar) {
        aVar.apply(get(cls));
    }
}
