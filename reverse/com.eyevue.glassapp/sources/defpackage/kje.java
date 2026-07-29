package defpackage;

import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class kje {
    @dza
    @o1d
    public static final tc8<?> moduleThenPolymorphic(@dza pje pjeVar, @dza wb8<?> wb8Var) {
        return oje.moduleThenPolymorphic(pjeVar, wb8Var);
    }

    @dza
    @o1d
    public static final tc8<?> noCompiledSerializer(@dza pje pjeVar, @dza wb8<?> wb8Var) {
        return oje.noCompiledSerializer(pjeVar, wb8Var);
    }

    @k1b
    public static final tc8<? extends Object> parametrizedSerializerOrNull(@dza wb8<Object> wb8Var, @dza List<? extends tc8<Object>> list, @dza dm6<? extends zb8> dm6Var) {
        return oje.parametrizedSerializerOrNull(wb8Var, list, dm6Var);
    }

    public static final /* synthetic */ <T> tc8<T> serializer() {
        t08.reifiedOperationMarker(6, "T");
        kd9.voidMagicApiCall("kotlinx.serialization.serializer.simple");
        return (tc8<T>) serializer((uc8) null);
    }

    @uy7
    @k1b
    public static final <T> tc8<T> serializerOrNull(@dza wb8<T> wb8Var) {
        return oje.serializerOrNull(wb8Var);
    }

    @k1b
    public static final List<tc8<Object>> serializersForParameters(@dza pje pjeVar, @dza List<? extends uc8> list, boolean z) {
        return oje.serializersForParameters(pjeVar, list, z);
    }

    @dza
    @o1d
    public static final tc8<?> moduleThenPolymorphic(@dza pje pjeVar, @dza wb8<?> wb8Var, @dza tc8<?>[] tc8VarArr) {
        return oje.moduleThenPolymorphic(pjeVar, wb8Var, tc8VarArr);
    }

    @dza
    @o1d
    public static final tc8<?> noCompiledSerializer(@dza pje pjeVar, @dza wb8<?> wb8Var, @dza tc8<?>[] tc8VarArr) {
        return oje.noCompiledSerializer(pjeVar, wb8Var, tc8VarArr);
    }

    @uy7
    @dza
    public static final <T> tc8<T> serializer(@dza wb8<T> wb8Var) {
        return oje.serializer(wb8Var);
    }

    @k1b
    public static final tc8<Object> serializerOrNull(@dza uc8 uc8Var) {
        return oje.serializerOrNull(uc8Var);
    }

    @dza
    @o1d
    public static final tc8<?> noCompiledSerializer(@dza String str) {
        return oje.noCompiledSerializer(str);
    }

    @j65
    @dza
    public static final tc8<Object> serializer(@dza wb8<?> wb8Var, @dza List<? extends tc8<?>> list, boolean z) {
        return oje.serializer(wb8Var, list, z);
    }

    @k1b
    public static final tc8<Object> serializerOrNull(@dza pje pjeVar, @dza uc8 uc8Var) {
        return oje.serializerOrNull(pjeVar, uc8Var);
    }

    @dza
    public static final tc8<Object> serializer(@dza uc8 uc8Var) {
        return oje.serializer(uc8Var);
    }

    @k1b
    public static final tc8<Object> serializerOrNull(@dza pje pjeVar, @dza Type type) {
        return lje.serializerOrNull(pjeVar, type);
    }

    public static final /* synthetic */ <T> tc8<T> serializer(pje pjeVar) {
        t08.reifiedOperationMarker(6, "T");
        kd9.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
        return (tc8<T>) serializer(pjeVar, (uc8) null);
    }

    @k1b
    public static final tc8<Object> serializerOrNull(@dza Type type) {
        return lje.serializerOrNull(type);
    }

    @j65
    @dza
    public static final tc8<Object> serializer(@dza pje pjeVar, @dza wb8<?> wb8Var, @dza List<? extends tc8<?>> list, boolean z) {
        return oje.serializer(pjeVar, wb8Var, list, z);
    }

    @dza
    public static final tc8<Object> serializer(@dza pje pjeVar, @dza uc8 uc8Var) {
        return oje.serializer(pjeVar, uc8Var);
    }

    @dza
    public static final tc8<Object> serializer(@dza pje pjeVar, @dza Type type) {
        return lje.serializer(pjeVar, type);
    }

    @dza
    public static final tc8<Object> serializer(@dza Type type) {
        return lje.serializer(type);
    }
}
