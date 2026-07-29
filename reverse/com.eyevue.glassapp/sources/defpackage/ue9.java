package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
@fb8(name = "MapAccessorsKt")
public final class ue9 {
    @bq7
    private static final <V, V1 extends V> V1 getValue(Map<? super String, ? extends V> map, Object obj, pc8<?> pc8Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(pc8Var, "property");
        return (V1) ng9.getOrImplicitDefaultNullable(map, pc8Var.getName());
    }

    @fb8(name = "getVar")
    @bq7
    private static final <V, V1 extends V> V1 getVar(Map<? super String, ? extends V> map, Object obj, pc8<?> pc8Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(pc8Var, "property");
        return (V1) ng9.getOrImplicitDefaultNullable(map, pc8Var.getName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @bq7
    private static final <V> void setValue(Map<? super String, ? super V> map, Object obj, pc8<?> pc8Var, V v) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(pc8Var, "property");
        map.put(pc8Var.getName(), v);
    }
}
