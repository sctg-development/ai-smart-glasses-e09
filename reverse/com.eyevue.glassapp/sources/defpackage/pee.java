package defpackage;

import androidx.compose.ui.e;
import androidx.compose.ui.semantics.AppendedSemanticsElement;
import androidx.compose.ui.semantics.ClearAndSetSemanticsElement;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSemanticsModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsModifier.kt\nandroidx/compose/ui/semantics/SemanticsModifierKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,209:1\n1179#2,2:210\n1253#2,4:212\n*S KotlinDebug\n*F\n+ 1 SemanticsModifier.kt\nandroidx/compose/ui/semantics/SemanticsModifierKt\n*L\n205#1:210,2\n205#1:212,4\n*E\n"})
public final class pee {

    @dza
    public static AtomicInteger a = new AtomicInteger(0);

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addSemanticsPropertiesFrom(ms7 ms7Var, mee meeVar) {
        jah properties = ms7Var.getProperties();
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(u82.collectionSizeOrDefault(meeVar, 10)), 16));
        for (Map.Entry<? extends cfe<?>, ? extends Object> entry : meeVar) {
            cfe<?> key = entry.getKey();
            zvb zvbVar = rtg.to(key.getName(), entry.getValue());
            linkedHashMap.put(zvbVar.getFirst(), zvbVar.getSecond());
        }
        properties.set("properties", linkedHashMap);
    }

    @dza
    public static final e clearAndSetSemantics(@dza e eVar, @dza gm6<? super dfe, u1h> gm6Var) {
        return eVar.then(new ClearAndSetSemanticsElement(gm6Var));
    }

    public static final int generateSemanticsId() {
        return a.addAndGet(1);
    }

    @dza
    public static final e semantics(@dza e eVar, boolean z, @dza gm6<? super dfe, u1h> gm6Var) {
        return eVar.then(new AppendedSemanticsElement(z, gm6Var));
    }

    public static /* synthetic */ e semantics$default(e eVar, boolean z, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return semantics(eVar, z, gm6Var);
    }
}
