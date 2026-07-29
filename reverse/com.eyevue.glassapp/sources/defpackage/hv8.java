package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public enum hv8 implements fz0<List, Object, List> {
    INSTANCE;

    public static <T> fz0<List<T>, T, List<T>> instance() {
        return INSTANCE;
    }

    @Override // defpackage.fz0
    public List apply(List list, Object obj) throws Exception {
        list.add(obj);
        return list;
    }
}
