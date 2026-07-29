package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class uoc {
    public final Map<voc, Integer> a;
    public final List<voc> b;
    public int c;
    public int d;

    public uoc(Map<voc, Integer> map) {
        this.a = map;
        this.b = new ArrayList(map.keySet());
        Iterator<Integer> it = map.values().iterator();
        while (it.hasNext()) {
            this.c += it.next().intValue();
        }
    }

    public int getSize() {
        return this.c;
    }

    public boolean isEmpty() {
        return this.c == 0;
    }

    public voc remove() {
        voc vocVar = this.b.get(this.d);
        Integer num = this.a.get(vocVar);
        if (num.intValue() == 1) {
            this.a.remove(vocVar);
            this.b.remove(this.d);
        } else {
            this.a.put(vocVar, Integer.valueOf(num.intValue() - 1));
        }
        this.c--;
        this.d = this.b.isEmpty() ? 0 : (this.d + 1) % this.b.size();
        return vocVar;
    }
}
