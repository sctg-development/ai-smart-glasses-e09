package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public enum q60 implements sqf<List<Object>>, im6<Object, List<Object>> {
    INSTANCE;

    public static <T, O> im6<O, List<T>> asFunction() {
        return INSTANCE;
    }

    public static <T> sqf<List<T>> asSupplier() {
        return INSTANCE;
    }

    @Override // defpackage.im6
    public List<Object> apply(Object o) {
        return new ArrayList();
    }

    @Override // defpackage.sqf
    public List<Object> get() {
        return new ArrayList();
    }
}
