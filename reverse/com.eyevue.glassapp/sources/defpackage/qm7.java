package defpackage;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public final class qm7 extends xq1 {

    public static class a extends vq1.a {
        public a(List<Class<?>> list) {
            this(new HashSet(list));
        }

        @Override // vq1.a, defpackage.sj5
        public String describe() {
            return "includes " + super.describe();
        }

        public a(Set<Class<?>> set) {
            super(true, set, true, null);
        }
    }

    @Override // defpackage.xq1
    public sj5 a(List<Class<?>> list) {
        return new a(list);
    }
}
