package defpackage;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class pv3 implements d7h {
    public final String a;
    public final av6 b;

    public pv3(Set<tr8> set, av6 av6Var) {
        this.a = toUserAgent(set);
        this.b = av6Var;
    }

    public static oj2<d7h> component() {
        return oj2.builder(d7h.class).add(iz3.setOf((Class<?>) tr8.class)).factory(new dk2() { // from class: ov3
            @Override // defpackage.dk2
            public final Object create(wj2 wj2Var) {
                return pv3.lambda$component$0(wj2Var);
            }
        }).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ d7h lambda$component$0(wj2 wj2Var) {
        return new pv3(wj2Var.setOf(tr8.class), av6.getInstance());
    }

    private static String toUserAgent(Set<tr8> set) {
        StringBuilder sb = new StringBuilder();
        Iterator<tr8> it = set.iterator();
        while (it.hasNext()) {
            tr8 next = it.next();
            sb.append(next.getLibraryName());
            sb.append(tqh.j);
            sb.append(next.getVersion());
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    @Override // defpackage.d7h
    public String getUserAgent() {
        if (this.b.a().isEmpty()) {
            return this.a;
        }
        return this.a + ' ' + toUserAgent(this.b.a());
    }
}
