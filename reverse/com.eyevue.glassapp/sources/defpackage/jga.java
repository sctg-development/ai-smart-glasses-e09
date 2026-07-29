package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface jga<Model, Data> {

    public static class a<Data> {
        public final md8 a;
        public final List<md8> b;
        public final lf3<Data> c;

        public a(@kya md8 md8Var, @kya lf3<Data> lf3Var) {
            this(md8Var, Collections.emptyList(), lf3Var);
        }

        public a(@kya md8 md8Var, @kya List<md8> list, @kya lf3<Data> lf3Var) {
            this.a = (md8) zpc.checkNotNull(md8Var);
            this.b = (List) zpc.checkNotNull(list);
            this.c = (lf3) zpc.checkNotNull(lf3Var);
        }
    }

    @l1b
    a<Data> buildLoadData(@kya Model model, int i, int i2, @kya oqb oqbVar);

    boolean handles(@kya Model model);
}
