package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public enum g57 implements sqf<Map<Object, Object>> {
    INSTANCE;

    public static <K, V> sqf<Map<K, V>> asSupplier() {
        return INSTANCE;
    }

    @Override // defpackage.sqf
    public Map<Object, Object> get() {
        return new HashMap();
    }
}
