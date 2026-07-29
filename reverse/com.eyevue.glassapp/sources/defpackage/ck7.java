package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true, serializable = true)
@np4
public abstract class ck7<E> extends qk7<E> {

    @g17
    @i48
    public static class a implements Serializable {
        private static final long serialVersionUID = 0;
        public final gk7<?> a;

        public a(gk7<?> collection) {
            this.a = collection;
        }

        public Object readResolve() {
            return this.a.asList();
        }
    }

    @g17
    @i48
    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // defpackage.qk7, defpackage.gk7, java.util.AbstractCollection, java.util.Collection
    public boolean contains(@tv1 Object target) {
        return h().contains(target);
    }

    public abstract gk7<E> h();

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return h().isEmpty();
    }

    @Override // defpackage.gk7
    public boolean isPartialView() {
        return h().isPartialView();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return h().size();
    }

    @Override // defpackage.qk7, defpackage.gk7
    @g17
    @i48
    public Object writeReplace() {
        return new a(h());
    }
}
