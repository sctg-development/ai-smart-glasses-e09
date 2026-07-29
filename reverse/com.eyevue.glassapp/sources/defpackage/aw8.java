package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@xv1
public abstract class aw8 {
    public static final aw8 a;
    public static final aw8 b;

    public static final class b extends aw8 {
        public static final Class<?> c = Collections.unmodifiableList(Collections.emptyList()).getClass();

        private b() {
            super();
        }

        public static <E> List<E> f(Object message, long offset) {
            return (List) u3h.F(message, offset);
        }

        private static <L> List<L> mutableListAt(Object obj, long j, int i) {
            Object obj2;
            List<L> listMutableCopyWithCapacity2;
            List<L> listF = f(obj, j);
            if (listF.isEmpty()) {
                if (listF instanceof kq8) {
                    listMutableCopyWithCapacity2 = new jq8(i);
                } else {
                    listMutableCopyWithCapacity2 = ((listF instanceof qtc) && (listF instanceof cx7.k)) ? ((cx7.k) listF).mutableCopyWithCapacity2(i) : new ArrayList<>(i);
                }
                u3h.d0(obj, j, listMutableCopyWithCapacity2);
                return listMutableCopyWithCapacity2;
            }
            if (c.isAssignableFrom(listF.getClass())) {
                ArrayList arrayList = new ArrayList(listF.size() + i);
                arrayList.addAll(listF);
                u3h.d0(obj, j, arrayList);
                obj2 = arrayList;
            } else {
                if (!(listF instanceof j3h)) {
                    if (!(listF instanceof qtc) || !(listF instanceof cx7.k)) {
                        return listF;
                    }
                    cx7.k kVar = (cx7.k) listF;
                    if (kVar.isModifiable()) {
                        return listF;
                    }
                    cx7.k kVarMutableCopyWithCapacity2 = kVar.mutableCopyWithCapacity2(listF.size() + i);
                    u3h.d0(obj, j, kVarMutableCopyWithCapacity2);
                    return kVarMutableCopyWithCapacity2;
                }
                jq8 jq8Var = new jq8(listF.size() + i);
                jq8Var.addAll((j3h) listF);
                u3h.d0(obj, j, jq8Var);
                obj2 = jq8Var;
            }
            return (List<L>) obj2;
        }

        @Override // defpackage.aw8
        public void c(Object message, long offset) {
            Object objUnmodifiableList;
            List list = (List) u3h.F(message, offset);
            if (list instanceof kq8) {
                objUnmodifiableList = ((kq8) list).getUnmodifiableView();
            } else {
                if (c.isAssignableFrom(list.getClass())) {
                    return;
                }
                if ((list instanceof qtc) && (list instanceof cx7.k)) {
                    cx7.k kVar = (cx7.k) list;
                    if (kVar.isModifiable()) {
                        kVar.makeImmutable();
                        return;
                    }
                    return;
                }
                objUnmodifiableList = Collections.unmodifiableList(list);
            }
            u3h.d0(message, offset, objUnmodifiableList);
        }

        @Override // defpackage.aw8
        public <E> void d(Object msg, Object otherMsg, long offset) {
            List listF = f(otherMsg, offset);
            List listMutableListAt = mutableListAt(msg, offset, listF.size());
            int size = listMutableListAt.size();
            int size2 = listF.size();
            if (size > 0 && size2 > 0) {
                listMutableListAt.addAll(listF);
            }
            if (size > 0) {
                listF = listMutableListAt;
            }
            u3h.d0(msg, offset, listF);
        }

        @Override // defpackage.aw8
        public <L> List<L> e(Object message, long offset) {
            return mutableListAt(message, offset, 10);
        }
    }

    public static final class c extends aw8 {
        private c() {
            super();
        }

        public static <E> cx7.k<E> f(Object message, long offset) {
            return (cx7.k) u3h.F(message, offset);
        }

        @Override // defpackage.aw8
        public void c(Object message, long offset) {
            f(message, offset).makeImmutable();
        }

        @Override // defpackage.aw8
        public <E> void d(Object msg, Object otherMsg, long offset) {
            cx7.k kVarF = f(msg, offset);
            cx7.k kVarF2 = f(otherMsg, offset);
            int size = kVarF.size();
            int size2 = kVarF2.size();
            if (size > 0 && size2 > 0) {
                if (!kVarF.isModifiable()) {
                    kVarF = kVarF.mutableCopyWithCapacity2(size2 + size);
                }
                kVarF.addAll(kVarF2);
            }
            if (size > 0) {
                kVarF2 = kVarF;
            }
            u3h.d0(msg, offset, kVarF2);
        }

        @Override // defpackage.aw8
        public <L> List<L> e(Object message, long offset) {
            cx7.k kVarF = f(message, offset);
            if (kVarF.isModifiable()) {
                return kVarF;
            }
            int size = kVarF.size();
            cx7.k kVarMutableCopyWithCapacity2 = kVarF.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
            u3h.d0(message, offset, kVarMutableCopyWithCapacity2);
            return kVarMutableCopyWithCapacity2;
        }
    }

    static {
        a = new b();
        b = new c();
    }

    public static aw8 a() {
        return a;
    }

    public static aw8 b() {
        return b;
    }

    public abstract void c(Object msg, long offset);

    public abstract <L> void d(Object msg, Object otherMsg, long offset);

    public abstract <L> List<L> e(Object msg, long offset);

    private aw8() {
    }
}
