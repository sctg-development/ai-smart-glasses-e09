package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public enum gv8 implements ez0<List, Object, List> {
    INSTANCE;

    public static <T> ez0<List<T>, T, List<T>> instance() {
        return INSTANCE;
    }

    @Override // defpackage.ez0
    public List apply(List t1, Object t2) {
        t1.add(t2);
        return t1;
    }
}
