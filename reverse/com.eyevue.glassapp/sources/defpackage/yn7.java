package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@np4
public abstract class yn7<E> extends ml7<E> {

    public class a extends qk7<E> {
        public a() {
        }

        @Override // java.util.List
        public E get(int i) {
            return (E) yn7.this.get(i);
        }

        @Override // defpackage.gk7
        public boolean isPartialView() {
            return yn7.this.isPartialView();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return yn7.this.size();
        }

        @Override // defpackage.qk7, defpackage.gk7
        @g17
        @i48
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    @Override // defpackage.gk7
    @g17
    public int a(Object[] dst, int offset) {
        return asList().a(dst, offset);
    }

    public abstract E get(int index);

    @Override // defpackage.ml7
    public qk7<E> h() {
        return new a();
    }

    @Override // defpackage.ml7, defpackage.gk7
    @g17
    @i48
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // defpackage.ml7, defpackage.gk7, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public i3h<E> iterator() {
        return asList().iterator();
    }
}
