package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nKClasses.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KClasses.kt\nkotlin/reflect/KClasses\n+ 2 KClassesImpl.kt\nkotlin/reflect/KClassesImplKt\n*L\n1#1,46:1\n9#2:47\n*S KotlinDebug\n*F\n+ 1 KClasses.kt\nkotlin/reflect/KClasses\n*L\n25#1:47\n*E\n"})
@fb8(name = "KClasses")
public final class xb8 {
    /* JADX WARN: Multi-variable type inference failed */
    @zb9
    @dza
    @nxe(version = "1.4")
    public static final <T> T cast(@dza wb8<T> wb8Var, @k1b Object obj) {
        t08.checkNotNullParameter(wb8Var, "<this>");
        if (wb8Var.isInstance(obj)) {
            t08.checkNotNull(obj, "null cannot be cast to non-null type T of kotlin.reflect.KClasses.cast");
            return obj;
        }
        throw new ClassCastException("Value cannot be cast to " + wb8Var.getQualifiedName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @zb9
    @nxe(version = "1.4")
    @k1b
    public static final <T> T safeCast(@dza wb8<T> wb8Var, @k1b Object obj) {
        t08.checkNotNullParameter(wb8Var, "<this>");
        if (!wb8Var.isInstance(obj)) {
            return null;
        }
        t08.checkNotNull(obj, "null cannot be cast to non-null type T of kotlin.reflect.KClasses.safeCast");
        return obj;
    }
}
