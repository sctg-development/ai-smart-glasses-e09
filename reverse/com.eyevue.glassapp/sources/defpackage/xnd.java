package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class xnd {
    public final List<a<?>> a = new ArrayList();

    public static final class a<T> {
        public final Class<T> a;
        public final wnd<T> b;

        public a(@kya Class<T> cls, @kya wnd<T> wndVar) {
            this.a = cls;
            this.b = wndVar;
        }

        public boolean a(@kya Class<?> cls) {
            return this.a.isAssignableFrom(cls);
        }
    }

    public synchronized <Z> void append(@kya Class<Z> cls, @kya wnd<Z> wndVar) {
        this.a.add(new a<>(cls, wndVar));
    }

    @l1b
    public synchronized <Z> wnd<Z> get(@kya Class<Z> cls) {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            a<?> aVar = this.a.get(i);
            if (aVar.a(cls)) {
                return (wnd<Z>) aVar.b;
            }
        }
        return null;
    }

    public synchronized <Z> void prepend(@kya Class<Z> cls, @kya wnd<Z> wndVar) {
        this.a.add(0, new a<>(cls, wndVar));
    }
}
