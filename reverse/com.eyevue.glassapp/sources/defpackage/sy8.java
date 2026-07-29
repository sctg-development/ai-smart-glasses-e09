package defpackage;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLiveLiteral.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LiveLiteral.kt\nandroidx/compose/runtime/internal/LiveLiteralKt\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,100:1\n361#2,7:101\n361#2,7:108\n*S KotlinDebug\n*F\n+ 1 LiveLiteral.kt\nandroidx/compose/runtime/internal/LiveLiteralKt\n*L\n81#1:101,7\n92#1:108,7\n*E\n"})
public final class sy8 {

    @dza
    public static final HashMap<String, jqa<Object>> a = new HashMap<>();
    public static boolean b;

    @nx7
    public static final void enableLiveLiterals() {
        b = true;
    }

    public static final boolean isLiveLiteralsEnabled() {
        return b;
    }

    @nx7
    @pl2
    public static /* synthetic */ void isLiveLiteralsEnabled$annotations() {
    }

    @nx7
    @dza
    @pl2
    public static final <T> bff<T> liveLiteral(@dza String str, T t) {
        HashMap<String, jqa<Object>> map = a;
        jqa<Object> jqaVarMutableStateOf$default = map.get(str);
        if (jqaVarMutableStateOf$default == null) {
            jqaVarMutableStateOf$default = o7f.mutableStateOf$default(t, null, 2, null);
            map.put(str, jqaVarMutableStateOf$default);
        }
        t08.checkNotNull(jqaVarMutableStateOf$default, "null cannot be cast to non-null type androidx.compose.runtime.State<T of androidx.compose.runtime.internal.LiveLiteralKt.liveLiteral>");
        return jqaVarMutableStateOf$default;
    }

    @nx7
    public static final void updateLiveLiteralValue(@dza String str, @k1b Object obj) {
        boolean z;
        HashMap<String, jqa<Object>> map = a;
        jqa<Object> jqaVarMutableStateOf$default = map.get(str);
        if (jqaVarMutableStateOf$default == null) {
            jqaVarMutableStateOf$default = o7f.mutableStateOf$default(obj, null, 2, null);
            map.put(str, jqaVarMutableStateOf$default);
            z = false;
        } else {
            z = true;
        }
        jqa<Object> jqaVar = jqaVarMutableStateOf$default;
        if (z) {
            jqaVar.setValue(obj);
        }
    }
}
