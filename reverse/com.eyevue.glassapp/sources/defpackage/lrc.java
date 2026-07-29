package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nPreferencesFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreferencesFactory.kt\nandroidx/datastore/preferences/core/PreferencesFactory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,59:1\n1#2:60\n*E\n"})
@fb8(name = "PreferencesFactory")
public final class lrc {
    @fb8(name = "create")
    @dza
    public static final jrc create(@dza jrc.b<?>... bVarArr) {
        t08.checkNotNullParameter(bVarArr, "pairs");
        return createMutable((jrc.b[]) Arrays.copyOf(bVarArr, bVarArr.length));
    }

    @fb8(name = "createEmpty")
    @dza
    public static final jrc createEmpty() {
        return new spa(null, true, 1, null);
    }

    @fb8(name = "createMutable")
    @dza
    public static final spa createMutable(@dza jrc.b<?>... bVarArr) {
        t08.checkNotNullParameter(bVarArr, "pairs");
        spa spaVar = new spa(null, false, 1, null);
        spaVar.putAll((jrc.b[]) Arrays.copyOf(bVarArr, bVarArr.length));
        return spaVar;
    }
}
