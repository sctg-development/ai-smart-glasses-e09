package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes5.dex */
public interface sa4 {
    public static final Comparator<sa4> a = new Comparator() { // from class: pa4
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return sa4.lambda$static$0((sa4) obj, (sa4) obj2);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ int lambda$static$0(sa4 sa4Var, sa4 sa4Var2) {
        return sa4Var.getKey().compareTo(sa4Var2.getKey());
    }

    t3b getData();

    @l1b
    fah getField(yg5 yg5Var);

    fb4 getKey();

    v7f getReadTime();

    v7f getVersion();

    boolean hasCommittedMutations();

    boolean hasLocalMutations();

    boolean hasPendingWrites();

    boolean isFoundDocument();

    boolean isNoDocument();

    boolean isUnknownDocument();

    boolean isValidDocument();

    doa mutableCopy();
}
