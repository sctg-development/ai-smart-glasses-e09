package defpackage;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes5.dex */
public class c07 implements ParameterizedType {
    public final Class<?> a;
    public final Type[] b;
    public final Type c;

    public c07(Class<?> cls, Type[] typeArr, Type type) {
        this.a = cls;
        this.b = typeArr == null ? new Type[0] : typeArr;
        this.c = type;
    }

    @Override // java.lang.reflect.ParameterizedType
    @kya
    public Type[] getActualTypeArguments() {
        return this.b;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getOwnerType() {
        return this.c;
    }

    @Override // java.lang.reflect.ParameterizedType
    @kya
    public Type getRawType() {
        return this.a;
    }
}
