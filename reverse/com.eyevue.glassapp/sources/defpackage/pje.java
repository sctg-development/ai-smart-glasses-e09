package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public abstract class pje {
    public /* synthetic */ pje(oo3 oo3Var) {
        this();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ tc8 getContextual$default(pje pjeVar, wb8 wb8Var, List list, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getContextual");
        }
        if ((i & 2) != 0) {
            list = t82.emptyList();
        }
        return pjeVar.getContextual(wb8Var, list);
    }

    @uy7
    public static /* synthetic */ void getHasInterfaceContextualSerializers$kotlinx_serialization_core$annotations() {
    }

    @j65
    public abstract void dumpTo(@dza tje tjeVar);

    @j65
    @qz3(level = uz3.HIDDEN, message = "Deprecated in favor of overload with default parameter", replaceWith = @bkd(expression = "getContextual(kclass)", imports = {}))
    public final /* synthetic */ tc8 getContextual(wb8 wb8Var) {
        t08.checkNotNullParameter(wb8Var, "kclass");
        return getContextual(wb8Var, t82.emptyList());
    }

    @j65
    @k1b
    public abstract <T> tc8<T> getContextual(@dza wb8<T> wb8Var, @dza List<? extends tc8<?>> list);

    public abstract boolean getHasInterfaceContextualSerializers$kotlinx_serialization_core();

    @j65
    @k1b
    public abstract <T> gie<T> getPolymorphic(@dza wb8<? super T> wb8Var, @dza T t);

    @j65
    @k1b
    public abstract <T> t04<T> getPolymorphic(@dza wb8<? super T> wb8Var, @k1b String str);

    private pje() {
    }
}
