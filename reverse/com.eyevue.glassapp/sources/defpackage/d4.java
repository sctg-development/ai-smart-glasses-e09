package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class d4 {
    @fb8(name = "throwSubtypeNotRegistered")
    @dza
    public static final Void throwSubtypeNotRegistered(@k1b String str, @dza wb8<?> wb8Var) {
        String str2;
        t08.checkNotNullParameter(wb8Var, "baseClass");
        String str3 = "in the polymorphic scope of '" + wb8Var.getSimpleName() + '\'';
        if (str == null) {
            str2 = "Class discriminator was missing and no default serializers were registered " + str3 + jo7.c;
        } else {
            str2 = "Serializer for subclass '" + str + "' is not found " + str3 + ".\nCheck if class with serial name '" + str + "' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '" + str + "' has to be '@Serializable', and the base class '" + wb8Var.getSimpleName() + "' has to be sealed and '@Serializable'.";
        }
        throw new fie(str2);
    }

    @fb8(name = "throwSubtypeNotRegistered")
    @dza
    public static final Void throwSubtypeNotRegistered(@dza wb8<?> wb8Var, @dza wb8<?> wb8Var2) {
        t08.checkNotNullParameter(wb8Var, "subClass");
        t08.checkNotNullParameter(wb8Var2, "baseClass");
        String simpleName = wb8Var.getSimpleName();
        if (simpleName == null) {
            simpleName = String.valueOf(wb8Var);
        }
        throwSubtypeNotRegistered(simpleName, wb8Var2);
        throw new bg8();
    }
}
