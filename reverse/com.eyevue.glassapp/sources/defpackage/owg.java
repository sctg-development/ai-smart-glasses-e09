package defpackage;

import java.io.Serializable;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.security.AccessControlException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes5.dex */
@jp4
public final class owg {
    public static final g78 a = g78.on(", ").useForNull("null");

    public class a extends mvg {
        public final /* synthetic */ AtomicReference b;

        public a(final AtomicReference val$result) {
            this.b = val$result;
        }

        @Override // defpackage.mvg
        public void a(Class<?> t) {
            this.b.set(t.getComponentType());
        }

        @Override // defpackage.mvg
        public void b(GenericArrayType t) {
            this.b.set(t.getGenericComponentType());
        }

        @Override // defpackage.mvg
        public void d(TypeVariable<?> t) {
            this.b.set(owg.subtypeOfComponentType(t.getBounds()));
        }

        @Override // defpackage.mvg
        public void e(WildcardType t) {
            this.b.set(owg.subtypeOfComponentType(t.getUpperBounds()));
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class b {
        public static final b a = new a("OWNED_BY_ENCLOSING_CLASS", 0);
        public static final b b = new c("LOCAL_CLASS_HAS_NO_OWNER", 1);
        public static final /* synthetic */ b[] d = $values();
        public static final b c = detectJvmBehavior();

        public final enum a extends b {
            public a(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // owg.b
            @tv1
            public Class<?> a(Class<?> rawType) {
                return rawType.getEnclosingClass();
            }
        }

        /* JADX INFO: renamed from: owg$b$b, reason: collision with other inner class name */
        public class C0585b<T> {
        }

        public final enum c extends b {
            public c(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // owg.b
            @tv1
            public Class<?> a(Class<?> rawType) {
                if (rawType.isLocalClass()) {
                    return null;
                }
                return rawType.getEnclosingClass();
            }
        }

        public class d extends C0585b<String> {
        }

        private static /* synthetic */ b[] $values() {
            return new b[]{a, b};
        }

        private b(String $enum$name, int $enum$ordinal) {
            super($enum$name, $enum$ordinal);
        }

        private static b detectJvmBehavior() {
            new d();
            ParameterizedType parameterizedType = (ParameterizedType) d.class.getGenericSuperclass();
            Objects.requireNonNull(parameterizedType);
            ParameterizedType parameterizedType2 = parameterizedType;
            for (b bVar : values()) {
                if (bVar.a(C0585b.class) == parameterizedType2.getOwnerType()) {
                    return bVar;
                }
            }
            throw new AssertionError();
        }

        public static b valueOf(String name) {
            return (b) Enum.valueOf(b.class, name);
        }

        public static b[] values() {
            return (b[]) d.clone();
        }

        @tv1
        public abstract Class<?> a(Class<?> rawType);

        public /* synthetic */ b(String str, int i, a aVar) {
            this(str, i);
        }
    }

    public static final class c implements GenericArrayType, Serializable {
        private static final long serialVersionUID = 0;
        public final Type a;

        public c(Type componentType) {
            this.a = d.e.e(componentType);
        }

        public boolean equals(@tv1 Object obj) {
            if (obj instanceof GenericArrayType) {
                return v3b.equal(getGenericComponentType(), ((GenericArrayType) obj).getGenericComponentType());
            }
            return false;
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.a;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return owg.n(this.a) + HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class d {
        public static final d a;
        public static final d b;
        public static final d c;
        public static final d d;
        public static final d e;
        public static final /* synthetic */ d[] f;

        public final enum a extends d {
            public a(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // owg.d
            public Type e(Type type) {
                bqc.checkNotNull(type);
                if (!(type instanceof Class)) {
                    return type;
                }
                Class cls = (Class) type;
                return cls.isArray() ? new c(cls.getComponentType()) : type;
            }

            @Override // owg.d
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public GenericArrayType b(Type componentType) {
                return new c(componentType);
            }
        }

        public final enum b extends d {
            public b(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // owg.d
            public Type b(Type componentType) {
                return componentType instanceof Class ? owg.f((Class) componentType) : new c(componentType);
            }

            @Override // owg.d
            public Type e(Type type) {
                return (Type) bqc.checkNotNull(type);
            }
        }

        public final enum c extends d {
            public c(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // owg.d
            public Type b(Type componentType) {
                return d.b.b(componentType);
            }

            @Override // owg.d
            public String c(Type type) {
                try {
                    return (String) Type.class.getMethod("getTypeName", null).invoke(type, null);
                } catch (IllegalAccessException e) {
                    e = e;
                    throw new RuntimeException(e);
                } catch (NoSuchMethodException unused) {
                    throw new AssertionError("Type.getTypeName should be available in Java 8");
                } catch (InvocationTargetException e2) {
                    e = e2;
                    throw new RuntimeException(e);
                }
            }

            @Override // owg.d
            public Type e(Type type) {
                return d.b.e(type);
            }
        }

        /* JADX INFO: renamed from: owg$d$d, reason: collision with other inner class name */
        public final enum C0586d extends d {
            public C0586d(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // owg.d
            public boolean a() {
                return false;
            }

            @Override // owg.d
            public Type b(Type componentType) {
                return d.c.b(componentType);
            }

            @Override // owg.d
            public String c(Type type) {
                return d.c.c(type);
            }

            @Override // owg.d
            public Type e(Type type) {
                return d.c.e(type);
            }
        }

        public class e extends fug<Map.Entry<String, int[][]>> {
        }

        public class f extends fug<int[]> {
        }

        private static /* synthetic */ d[] $values() {
            return new d[]{a, b, c, d};
        }

        static {
            a aVar = new a("JAVA6", 0);
            a = aVar;
            b bVar = new b("JAVA7", 1);
            b = bVar;
            c cVar = new c("JAVA8", 2);
            c = cVar;
            C0586d c0586d = new C0586d("JAVA9", 3);
            d = c0586d;
            f = $values();
            if (AnnotatedElement.class.isAssignableFrom(TypeVariable.class)) {
                if (new e().a().toString().contains("java.util.Map.java.util.Map")) {
                    e = cVar;
                    return;
                } else {
                    e = c0586d;
                    return;
                }
            }
            if (new f().a() instanceof Class) {
                e = bVar;
            } else {
                e = aVar;
            }
        }

        private d(String $enum$name, int $enum$ordinal) {
            super($enum$name, $enum$ordinal);
        }

        public static d valueOf(String name) {
            return (d) Enum.valueOf(d.class, name);
        }

        public static d[] values() {
            return (d[]) f.clone();
        }

        public boolean a() {
            return true;
        }

        public abstract Type b(Type componentType);

        public String c(Type type) {
            return owg.n(type);
        }

        public final qk7<Type> d(Type[] types) {
            qk7.a aVarBuilder = qk7.builder();
            for (Type type : types) {
                aVarBuilder.add(e(type));
            }
            return aVarBuilder.build();
        }

        public abstract Type e(Type type);

        public /* synthetic */ d(String str, int i, a aVar) {
            this(str, i);
        }
    }

    public static final class e<X> {
        public static final boolean a = !e.class.getTypeParameters()[0].equals(owg.i(e.class, "X", new Type[0]));
    }

    public static final class f implements ParameterizedType, Serializable {
        private static final long serialVersionUID = 0;

        @tv1
        public final Type a;
        public final qk7<Type> b;
        public final Class<?> c;

        public f(@tv1 Type ownerType, Class<?> rawType, Type[] typeArguments) {
            bqc.checkNotNull(rawType);
            bqc.checkArgument(typeArguments.length == rawType.getTypeParameters().length);
            owg.disallowPrimitiveType(typeArguments, "type parameter");
            this.a = ownerType;
            this.c = rawType;
            this.b = d.e.d(typeArguments);
        }

        public boolean equals(@tv1 Object other) {
            if (!(other instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) other;
            return getRawType().equals(parameterizedType.getRawType()) && v3b.equal(getOwnerType(), parameterizedType.getOwnerType()) && Arrays.equals(getActualTypeArguments(), parameterizedType.getActualTypeArguments());
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return owg.toArray(this.b);
        }

        @Override // java.lang.reflect.ParameterizedType
        @tv1
        public Type getOwnerType() {
            return this.a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.c;
        }

        public int hashCode() {
            Type type = this.a;
            return ((type == null ? 0 : type.hashCode()) ^ this.b.hashCode()) ^ this.c.hashCode();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            if (this.a != null) {
                d dVar = d.e;
                if (dVar.a()) {
                    sb.append(dVar.c(this.a));
                    sb.append(jo7.c);
                }
            }
            sb.append(this.c.getName());
            sb.append('<');
            g78 g78Var = owg.a;
            qk7<Type> qk7Var = this.b;
            final d dVar2 = d.e;
            Objects.requireNonNull(dVar2);
            sb.append(g78Var.join(e48.transform(qk7Var, new bn6() { // from class: pwg
                @Override // defpackage.bn6
                public final Object apply(Object obj) {
                    return dVar2.c((Type) obj);
                }
            })));
            sb.append('>');
            return sb.toString();
        }
    }

    public static final class g<D extends GenericDeclaration> {
        public final D a;
        public final String b;
        public final qk7<Type> c;

        public g(D genericDeclaration, String name, Type[] bounds) {
            owg.disallowPrimitiveType(bounds, "bound for type variable");
            this.a = (D) bqc.checkNotNull(genericDeclaration);
            this.b = (String) bqc.checkNotNull(name);
            this.c = qk7.copyOf(bounds);
        }

        public boolean equals(@tv1 Object obj) {
            if (!e.a) {
                if (!(obj instanceof TypeVariable)) {
                    return false;
                }
                TypeVariable typeVariable = (TypeVariable) obj;
                return this.b.equals(typeVariable.getName()) && this.a.equals(typeVariable.getGenericDeclaration());
            }
            if (obj == null || !Proxy.isProxyClass(obj.getClass()) || !(Proxy.getInvocationHandler(obj) instanceof h)) {
                return false;
            }
            g gVar = ((h) Proxy.getInvocationHandler(obj)).a;
            return this.b.equals(gVar.getName()) && this.a.equals(gVar.getGenericDeclaration()) && this.c.equals(gVar.c);
        }

        public Type[] getBounds() {
            return owg.toArray(this.c);
        }

        public D getGenericDeclaration() {
            return this.a;
        }

        public String getName() {
            return this.b;
        }

        public String getTypeName() {
            return this.b;
        }

        public int hashCode() {
            return this.a.hashCode() ^ this.b.hashCode();
        }

        public String toString() {
            return this.b;
        }
    }

    public static final class h implements InvocationHandler {
        public static final uk7<String, Method> b;
        public final g<?> a;

        static {
            uk7.d dVarBuilder = uk7.builder();
            for (Method method : g.class.getMethods()) {
                if (method.getDeclaringClass().equals(g.class)) {
                    try {
                        method.setAccessible(true);
                    } catch (AccessControlException unused) {
                    }
                    dVarBuilder.put(method.getName(), method);
                }
            }
            b = dVarBuilder.buildKeepingLast();
        }

        public h(g<?> typeVariableImpl) {
            this.a = typeVariableImpl;
        }

        @Override // java.lang.reflect.InvocationHandler
        @tv1
        public Object invoke(Object proxy, Method method, @tv1 Object[] args) throws Throwable {
            String name = method.getName();
            Method method2 = b.get(name);
            if (method2 == null) {
                throw new UnsupportedOperationException(name);
            }
            try {
                return method2.invoke(this.a, args);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }
    }

    public static final class i implements WildcardType, Serializable {
        private static final long serialVersionUID = 0;
        public final qk7<Type> a;
        public final qk7<Type> b;

        public i(Type[] lowerBounds, Type[] upperBounds) {
            owg.disallowPrimitiveType(lowerBounds, "lower bound for wildcard");
            owg.disallowPrimitiveType(upperBounds, "upper bound for wildcard");
            d dVar = d.e;
            this.a = dVar.d(lowerBounds);
            this.b = dVar.d(upperBounds);
        }

        public boolean equals(@tv1 Object obj) {
            if (!(obj instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) obj;
            return this.a.equals(Arrays.asList(wildcardType.getLowerBounds())) && this.b.equals(Arrays.asList(wildcardType.getUpperBounds()));
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            return owg.toArray(this.a);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return owg.toArray(this.b);
        }

        public int hashCode() {
            return this.a.hashCode() ^ this.b.hashCode();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("?");
            i3h<Type> it = this.a.iterator();
            while (it.hasNext()) {
                Type next = it.next();
                sb.append(" super ");
                sb.append(d.e.c(next));
            }
            for (Type type : owg.filterUpperBounds(this.b)) {
                sb.append(" extends ");
                sb.append(d.e.c(type));
            }
            return sb.toString();
        }
    }

    private owg() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void disallowPrimitiveType(Type[] types, String usedAs) {
        for (Type type : types) {
            if (type instanceof Class) {
                Class cls = (Class) type;
                bqc.checkArgument(!cls.isPrimitive(), "Primitive type '%s' used as %s", cls, usedAs);
            }
        }
    }

    public static Class<?> f(Class<?> componentType) {
        return Array.newInstance(componentType, 0).getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Iterable<Type> filterUpperBounds(Iterable<Type> bounds) {
        return e48.filter(bounds, vqc.not(vqc.equalTo(Object.class)));
    }

    @tv1
    public static Type g(Type type) {
        bqc.checkNotNull(type);
        AtomicReference atomicReference = new AtomicReference();
        new a(atomicReference).visit(type);
        return (Type) atomicReference.get();
    }

    public static Type h(Type componentType) {
        if (!(componentType instanceof WildcardType)) {
            return d.e.b(componentType);
        }
        WildcardType wildcardType = (WildcardType) componentType;
        Type[] lowerBounds = wildcardType.getLowerBounds();
        bqc.checkArgument(lowerBounds.length <= 1, "Wildcard cannot have more than one lower bounds.");
        if (lowerBounds.length == 1) {
            return m(h(lowerBounds[0]));
        }
        Type[] upperBounds = wildcardType.getUpperBounds();
        bqc.checkArgument(upperBounds.length == 1, "Wildcard should have only one upper bound.");
        return l(h(upperBounds[0]));
    }

    public static <D extends GenericDeclaration> TypeVariable<D> i(D declaration, String name, Type... bounds) {
        if (bounds.length == 0) {
            bounds = new Type[]{Object.class};
        }
        return newTypeVariableImpl(declaration, name, bounds);
    }

    public static ParameterizedType j(Class<?> rawType, Type... arguments) {
        return new f(b.c.a(rawType), rawType, arguments);
    }

    public static ParameterizedType k(@tv1 Type ownerType, Class<?> rawType, Type... arguments) {
        if (ownerType == null) {
            return j(rawType, arguments);
        }
        bqc.checkNotNull(arguments);
        bqc.checkArgument(rawType.getEnclosingClass() != null, "Owner type for unenclosed %s", rawType);
        return new f(ownerType, rawType, arguments);
    }

    @nkh
    public static WildcardType l(Type upperBound) {
        return new i(new Type[0], new Type[]{upperBound});
    }

    @nkh
    public static WildcardType m(Type lowerBound) {
        return new i(new Type[]{lowerBound}, new Type[]{Object.class});
    }

    public static String n(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    private static <D extends GenericDeclaration> TypeVariable<D> newTypeVariableImpl(D genericDeclaration, String name, Type[] bounds) {
        return (TypeVariable) tdd.newProxy(TypeVariable.class, new h(new g(genericDeclaration, name, bounds)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @tv1
    public static Type subtypeOfComponentType(Type[] bounds) {
        for (Type type : bounds) {
            Type typeG = g(type);
            if (typeG != null) {
                if (typeG instanceof Class) {
                    Class cls = (Class) typeG;
                    if (cls.isPrimitive()) {
                        return cls;
                    }
                }
                return l(typeG);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Type[] toArray(Collection<Type> types) {
        return (Type[]) types.toArray(new Type[0]);
    }
}
