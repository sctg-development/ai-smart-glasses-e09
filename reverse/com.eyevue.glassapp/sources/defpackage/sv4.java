package defpackage;

import com.iflytek.aikit.core.AiHelper;

/* JADX INFO: loaded from: classes7.dex */
public final class sv4 {
    @noh(markerClass = {l65.class})
    @nxe(version = AiHelper.i)
    public static final /* synthetic */ <T extends Enum<T>> qv4<T> enumEntries() {
        throw new bza(null, 1, null);
    }

    @dza
    @nxe(version = "1.8")
    @o1d
    public static final <E extends Enum<E>> qv4<E> enumEntries(@dza dm6<E[]> dm6Var) {
        t08.checkNotNullParameter(dm6Var, "entriesProvider");
        return new tv4(dm6Var.invoke());
    }

    @dza
    @nxe(version = "1.8")
    @o1d
    public static final <E extends Enum<E>> qv4<E> enumEntries(@dza E[] eArr) {
        t08.checkNotNullParameter(eArr, "entries");
        return new tv4(eArr);
    }
}
