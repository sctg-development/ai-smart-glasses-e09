package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class kz3 extends nz3 {
    public final List<oj2<?>> a;

    public kz3(List<oj2<?>> list) {
        super("Dependency cycle detected: " + Arrays.toString(list.toArray()));
        this.a = list;
    }

    public List<oj2<?>> getComponentsInCycle() {
        return this.a;
    }
}
