package defpackage;

import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@l65
@p9f({"SMAP\nTypesJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypesJVM.kt\nkotlin/reflect/ParameterizedTypeImpl\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,230:1\n37#2:231\n36#2,3:232\n*S KotlinDebug\n*F\n+ 1 TypesJVM.kt\nkotlin/reflect/ParameterizedTypeImpl\n*L\n190#1:231\n190#1:232,3\n*E\n"})
public final class xyb implements ParameterizedType, jug {

    @dza
    public final Class<?> a;

    @k1b
    public final Type b;

    @dza
    public final Type[] c;

    public /* synthetic */ class a extends eo6 implements gm6<Type, String> {
        public static final a a = new a();

        public a() {
            super(1, qwg.class, "typeToString", "typeToString(Ljava/lang/reflect/Type;)Ljava/lang/String;", 1);
        }

        @Override // defpackage.gm6
        public final String invoke(Type type) {
            t08.checkNotNullParameter(type, "p0");
            return qwg.typeToString(type);
        }
    }

    public xyb(@dza Class<?> cls, @k1b Type type, @dza List<? extends Type> list) {
        t08.checkNotNullParameter(cls, "rawType");
        t08.checkNotNullParameter(list, "typeArguments");
        this.a = cls;
        this.b = type;
        this.c = (Type[]) list.toArray(new Type[0]);
    }

    public boolean equals(@k1b Object obj) {
        if (obj instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) obj;
            if (t08.areEqual(this.a, parameterizedType.getRawType()) && t08.areEqual(this.b, parameterizedType.getOwnerType()) && Arrays.equals(getActualTypeArguments(), parameterizedType.getActualTypeArguments())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.reflect.ParameterizedType
    @dza
    public Type[] getActualTypeArguments() {
        return this.c;
    }

    @Override // java.lang.reflect.ParameterizedType
    @k1b
    public Type getOwnerType() {
        return this.b;
    }

    @Override // java.lang.reflect.ParameterizedType
    @dza
    public Type getRawType() {
        return this.a;
    }

    @Override // java.lang.reflect.Type, defpackage.jug
    @dza
    public String getTypeName() throws IOException {
        StringBuilder sb = new StringBuilder();
        Type type = this.b;
        if (type != null) {
            sb.append(qwg.typeToString(type));
            sb.append("$");
            sb.append(this.a.getSimpleName());
        } else {
            sb.append(qwg.typeToString(this.a));
        }
        Type[] typeArr = this.c;
        if (!(typeArr.length == 0)) {
            a80.joinTo(typeArr, sb, (50 & 2) != 0 ? ", " : null, (50 & 4) != 0 ? "" : "<", (50 & 8) == 0 ? ">" : "", (50 & 16) != 0 ? -1 : 0, (50 & 32) != 0 ? "..." : null, (50 & 64) != 0 ? null : a.a);
        }
        return sb.toString();
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode();
        Type type = this.b;
        return (iHashCode ^ (type != null ? type.hashCode() : 0)) ^ Arrays.hashCode(getActualTypeArguments());
    }

    @dza
    public String toString() {
        return getTypeName();
    }
}
