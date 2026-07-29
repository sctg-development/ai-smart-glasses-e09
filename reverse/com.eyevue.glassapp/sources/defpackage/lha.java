package defpackage;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nDebugMetadata.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugMetadata.kt\nkotlin/coroutines/jvm/internal/ModuleNameRetriever\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,134:1\n1#2:135\n*E\n"})
public final class lha {

    @dza
    public static final lha a = new lha();

    @dza
    public static final a b = new a(null, null, null);

    @k1b
    public static a c;

    public static final class a {

        @cb8
        @k1b
        public final Method a;

        @cb8
        @k1b
        public final Method b;

        @cb8
        @k1b
        public final Method c;

        public a(@k1b Method method, @k1b Method method2, @k1b Method method3) {
            this.a = method;
            this.b = method2;
            this.c = method3;
        }
    }

    private lha() {
    }

    private final a buildCache(wo0 wo0Var) {
        try {
            a aVar = new a(Class.class.getDeclaredMethod("getModule", null), wo0Var.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), wo0Var.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
            c = aVar;
            return aVar;
        } catch (Exception unused) {
            a aVar2 = b;
            c = aVar2;
            return aVar2;
        }
    }

    @k1b
    public final String getModuleName(@dza wo0 wo0Var) {
        Method method;
        Object objInvoke;
        Method method2;
        Object objInvoke2;
        t08.checkNotNullParameter(wo0Var, "continuation");
        a aVarBuildCache = c;
        if (aVarBuildCache == null) {
            aVarBuildCache = buildCache(wo0Var);
        }
        if (aVarBuildCache == b || (method = aVarBuildCache.a) == null || (objInvoke = method.invoke(wo0Var.getClass(), null)) == null || (method2 = aVarBuildCache.b) == null || (objInvoke2 = method2.invoke(objInvoke, null)) == null) {
            return null;
        }
        Method method3 = aVarBuildCache.c;
        Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
        if (objInvoke3 instanceof String) {
            return (String) objInvoke3;
        }
        return null;
    }
}
