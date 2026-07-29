package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nMainDispatchers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainDispatchers.kt\nkotlinx/coroutines/internal/MainDispatcherLoader\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,130:1\n1971#2,14:131\n*S KotlinDebug\n*F\n+ 1 MainDispatchers.kt\nkotlinx/coroutines/internal/MainDispatcherLoader\n*L\n34#1:131,14\n*E\n"})
public final class yd9 {

    @dza
    public static final yd9 a;
    public static final boolean b = false;

    @dza
    @cb8
    public static final wd9 c;

    static {
        yd9 yd9Var = new yd9();
        a = yd9Var;
        avf.systemProp(zd9.a, true);
        c = yd9Var.loadMainDispatcher();
    }

    private yd9() {
    }

    private final wd9 loadMainDispatcher() {
        Object next;
        wd9 wd9VarTryCreateDispatcher;
        try {
            List list = xge.toList(kge.asSequence(ServiceLoader.load(xd9.class, xd9.class.getClassLoader()).iterator()));
            Iterator it = list.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int loadPriority = ((xd9) next).getLoadPriority();
                    do {
                        Object next2 = it.next();
                        int loadPriority2 = ((xd9) next2).getLoadPriority();
                        if (loadPriority < loadPriority2) {
                            next = next2;
                            loadPriority = loadPriority2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            xd9 xd9Var = (xd9) next;
            if (xd9Var != null && (wd9VarTryCreateDispatcher = zd9.tryCreateDispatcher(xd9Var, list)) != null) {
                return wd9VarTryCreateDispatcher;
            }
            return zd9.a(null, null, 3, null);
        } catch (Throwable th) {
            return zd9.a(th, null, 2, null);
        }
    }
}
