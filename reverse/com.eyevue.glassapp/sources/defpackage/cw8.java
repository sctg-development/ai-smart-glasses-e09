package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class cw8 implements bw8 {
    public static <E> bx7.l<E> a(Object message, long offset) {
        return (bx7.l) v3h.F(message, offset);
    }

    @Override // defpackage.bw8
    public void makeImmutableListAt(Object message, long offset) {
        a(message, offset).makeImmutable();
    }

    @Override // defpackage.bw8
    public <E> void mergeListsAt(Object msg, Object otherMsg, long offset) {
        bx7.l lVarA = a(msg, offset);
        bx7.l lVarA2 = a(otherMsg, offset);
        int size = lVarA.size();
        int size2 = lVarA2.size();
        if (size > 0 && size2 > 0) {
            if (!lVarA.isModifiable()) {
                lVarA = lVarA.mutableCopyWithCapacity2(size2 + size);
            }
            lVarA.addAll(lVarA2);
        }
        if (size > 0) {
            lVarA2 = lVarA;
        }
        v3h.d0(msg, offset, lVarA2);
    }

    @Override // defpackage.bw8
    public <L> List<L> mutableListAt(Object message, long offset) {
        bx7.l lVarA = a(message, offset);
        if (lVarA.isModifiable()) {
            return lVarA;
        }
        int size = lVarA.size();
        bx7.l lVarMutableCopyWithCapacity2 = lVarA.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
        v3h.d0(message, offset, lVarMutableCopyWithCapacity2);
        return lVarMutableCopyWithCapacity2;
    }
}
