package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ht4 {
    public final List<a<?>> a = new ArrayList();

    public static final class a<T> {
        public final Class<T> a;
        public final ft4<T> b;

        public a(@kya Class<T> cls, @kya ft4<T> ft4Var) {
            this.a = cls;
            this.b = ft4Var;
        }

        public boolean a(@kya Class<?> cls) {
            return this.a.isAssignableFrom(cls);
        }
    }

    public synchronized <T> void append(@kya Class<T> cls, @kya ft4<T> ft4Var) {
        this.a.add(new a<>(cls, ft4Var));
    }

    @l1b
    public synchronized <T> ft4<T> getEncoder(@kya Class<T> cls) {
        for (a<?> aVar : this.a) {
            if (aVar.a(cls)) {
                return (ft4<T>) aVar.b;
            }
        }
        return null;
    }

    public synchronized <T> void prepend(@kya Class<T> cls, @kya ft4<T> ft4Var) {
        this.a.add(0, new a<>(cls, ft4Var));
    }
}
