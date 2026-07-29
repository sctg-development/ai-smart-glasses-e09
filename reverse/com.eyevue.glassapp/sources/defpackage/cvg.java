package defpackage;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
@jp4
public final class cvg {
    public final c a;

    public class a extends mvg {
        public final /* synthetic */ Map b;
        public final /* synthetic */ Type c;

        public a(final Map val$mappings, final Type val$to) {
            this.b = val$mappings;
            this.c = val$to;
        }

        @Override // defpackage.mvg
        public void a(Class<?> fromClass) {
            if (this.c instanceof WildcardType) {
                return;
            }
            throw new IllegalArgumentException("No type mapping from " + fromClass + " to " + this.c);
        }

        @Override // defpackage.mvg
        public void b(GenericArrayType fromArrayType) {
            Type type = this.c;
            if (type instanceof WildcardType) {
                return;
            }
            Type typeG = owg.g(type);
            bqc.checkArgument(typeG != null, "%s is not an array type.", this.c);
            cvg.populateTypeMappings(this.b, fromArrayType.getGenericComponentType(), typeG);
        }

        @Override // defpackage.mvg
        public void c(ParameterizedType fromParameterizedType) {
            Type type = this.c;
            if (type instanceof WildcardType) {
                return;
            }
            ParameterizedType parameterizedType = (ParameterizedType) cvg.expectArgument(ParameterizedType.class, type);
            if (fromParameterizedType.getOwnerType() != null && parameterizedType.getOwnerType() != null) {
                cvg.populateTypeMappings(this.b, fromParameterizedType.getOwnerType(), parameterizedType.getOwnerType());
            }
            bqc.checkArgument(fromParameterizedType.getRawType().equals(parameterizedType.getRawType()), "Inconsistent raw type: %s vs. %s", fromParameterizedType, this.c);
            Type[] actualTypeArguments = fromParameterizedType.getActualTypeArguments();
            Type[] actualTypeArguments2 = parameterizedType.getActualTypeArguments();
            bqc.checkArgument(actualTypeArguments.length == actualTypeArguments2.length, "%s not compatible with %s", fromParameterizedType, parameterizedType);
            for (int i = 0; i < actualTypeArguments.length; i++) {
                cvg.populateTypeMappings(this.b, actualTypeArguments[i], actualTypeArguments2[i]);
            }
        }

        @Override // defpackage.mvg
        public void d(TypeVariable<?> typeVariable) {
            this.b.put(new d(typeVariable), this.c);
        }

        @Override // defpackage.mvg
        public void e(WildcardType fromWildcardType) {
            Type type = this.c;
            if (type instanceof WildcardType) {
                WildcardType wildcardType = (WildcardType) type;
                Type[] upperBounds = fromWildcardType.getUpperBounds();
                Type[] upperBounds2 = wildcardType.getUpperBounds();
                Type[] lowerBounds = fromWildcardType.getLowerBounds();
                Type[] lowerBounds2 = wildcardType.getLowerBounds();
                bqc.checkArgument(upperBounds.length == upperBounds2.length && lowerBounds.length == lowerBounds2.length, "Incompatible type: %s vs. %s", fromWildcardType, this.c);
                for (int i = 0; i < upperBounds.length; i++) {
                    cvg.populateTypeMappings(this.b, upperBounds[i], upperBounds2[i]);
                }
                for (int i2 = 0; i2 < lowerBounds.length; i2++) {
                    cvg.populateTypeMappings(this.b, lowerBounds[i2], lowerBounds2[i2]);
                }
            }
        }
    }

    public static final class b extends mvg {
        public final Map<d, Type> b = lg9.newHashMap();

        private b() {
        }

        public static uk7<d, Type> f(Type contextType) {
            bqc.checkNotNull(contextType);
            b bVar = new b();
            bVar.visit(contextType);
            return uk7.copyOf((Map) bVar.b);
        }

        private void map(d var, Type arg) {
            if (this.b.containsKey(var)) {
                return;
            }
            Type type = arg;
            while (type != null) {
                if (var.a(type)) {
                    while (arg != null) {
                        arg = this.b.remove(d.b(arg));
                    }
                    return;
                }
                type = this.b.get(d.b(type));
            }
            this.b.put(var, arg);
        }

        @Override // defpackage.mvg
        public void a(Class<?> clazz) {
            visit(clazz.getGenericSuperclass());
            visit(clazz.getGenericInterfaces());
        }

        @Override // defpackage.mvg
        public void c(ParameterizedType parameterizedType) {
            Class cls = (Class) parameterizedType.getRawType();
            TypeVariable[] typeParameters = cls.getTypeParameters();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            bqc.checkState(typeParameters.length == actualTypeArguments.length);
            for (int i = 0; i < typeParameters.length; i++) {
                map(new d(typeParameters[i]), actualTypeArguments[i]);
            }
            visit(cls);
            visit(parameterizedType.getOwnerType());
        }

        @Override // defpackage.mvg
        public void d(TypeVariable<?> t) {
            visit(t.getBounds());
        }

        @Override // defpackage.mvg
        public void e(WildcardType t) {
            visit(t.getUpperBounds());
        }
    }

    public static final class d {
        public final TypeVariable<?> a;

        public d(TypeVariable<?> var) {
            this.a = (TypeVariable) bqc.checkNotNull(var);
        }

        @tv1
        public static d b(Type t) {
            if (t instanceof TypeVariable) {
                return new d((TypeVariable) t);
            }
            return null;
        }

        private boolean equalsTypeVariable(TypeVariable<?> that) {
            return this.a.getGenericDeclaration().equals(that.getGenericDeclaration()) && this.a.getName().equals(that.getName());
        }

        public boolean a(Type type) {
            if (type instanceof TypeVariable) {
                return equalsTypeVariable((TypeVariable) type);
            }
            return false;
        }

        public boolean equals(@tv1 Object obj) {
            if (obj instanceof d) {
                return equalsTypeVariable(((d) obj).a);
            }
            return false;
        }

        public int hashCode() {
            return v3b.hashCode(this.a.getGenericDeclaration(), this.a.getName());
        }

        public String toString() {
            return this.a.toString();
        }
    }

    public static class e {
        public static final e b = new e();
        public final AtomicInteger a;

        public class a extends e {
            public final /* synthetic */ TypeVariable c;
            public final /* synthetic */ e d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(final e this$0, AtomicInteger id, final TypeVariable val$typeParam) {
                super(id, null);
                this.c = val$typeParam;
                this.d = this$0;
            }

            @Override // cvg.e
            public TypeVariable<?> b(Type[] upperBounds) {
                LinkedHashSet linkedHashSet = new LinkedHashSet(Arrays.asList(upperBounds));
                linkedHashSet.addAll(Arrays.asList(this.c.getBounds()));
                if (linkedHashSet.size() > 1) {
                    linkedHashSet.remove(Object.class);
                }
                return super.b((Type[]) linkedHashSet.toArray(new Type[0]));
            }
        }

        public /* synthetic */ e(AtomicInteger atomicInteger, a aVar) {
            this(atomicInteger);
        }

        @tv1
        private Type captureNullable(@tv1 Type type) {
            if (type == null) {
                return null;
            }
            return a(type);
        }

        private e forTypeVariable(TypeVariable<?> typeParam) {
            return new a(this, this.a, typeParam);
        }

        private e notForTypeVariable() {
            return new e(this.a);
        }

        public final Type a(Type type) {
            bqc.checkNotNull(type);
            if ((type instanceof Class) || (type instanceof TypeVariable)) {
                return type;
            }
            if (type instanceof GenericArrayType) {
                return owg.h(notForTypeVariable().a(((GenericArrayType) type).getGenericComponentType()));
            }
            if (!(type instanceof ParameterizedType)) {
                if (!(type instanceof WildcardType)) {
                    throw new AssertionError("must have been one of the known types");
                }
                WildcardType wildcardType = (WildcardType) type;
                return wildcardType.getLowerBounds().length == 0 ? b(wildcardType.getUpperBounds()) : type;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Class cls = (Class) parameterizedType.getRawType();
            TypeVariable<?>[] typeParameters = cls.getTypeParameters();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            for (int i = 0; i < actualTypeArguments.length; i++) {
                actualTypeArguments[i] = forTypeVariable(typeParameters[i]).a(actualTypeArguments[i]);
            }
            return owg.k(notForTypeVariable().captureNullable(parameterizedType.getOwnerType()), cls, actualTypeArguments);
        }

        public TypeVariable<?> b(Type[] upperBounds) {
            return owg.i(e.class, "capture#" + this.a.incrementAndGet() + "-of ? extends " + g78.on('&').join(upperBounds), upperBounds);
        }

        private e() {
            this(new AtomicInteger());
        }

        private e(AtomicInteger id) {
            this.a = id;
        }
    }

    public /* synthetic */ cvg(c cVar, a aVar) {
        this(cVar);
    }

    public static cvg d(Type contextType) {
        return new cvg().g(b.f(contextType));
    }

    public static cvg e(Type contextType) {
        return new cvg().g(b.f(e.b.a(contextType)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> T expectArgument(Class<T> type, Object arg) {
        try {
            return type.cast(arg);
        } catch (ClassCastException unused) {
            throw new IllegalArgumentException(arg + " is not a " + type.getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void populateTypeMappings(Map<d, Type> mappings, Type from, Type to) {
        if (from.equals(to)) {
            return;
        }
        new a(mappings, to).visit(from);
    }

    private Type resolveGenericArrayType(GenericArrayType type) {
        return owg.h(resolveType(type.getGenericComponentType()));
    }

    private ParameterizedType resolveParameterizedType(ParameterizedType type) {
        Type ownerType = type.getOwnerType();
        return owg.k(ownerType == null ? null : resolveType(ownerType), (Class) resolveType(type.getRawType()), resolveTypes(type.getActualTypeArguments()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Type[] resolveTypes(Type[] types) {
        Type[] typeArr = new Type[types.length];
        for (int i = 0; i < types.length; i++) {
            typeArr[i] = resolveType(types[i]);
        }
        return typeArr;
    }

    private WildcardType resolveWildcardType(WildcardType type) {
        return new owg.i(resolveTypes(type.getLowerBounds()), resolveTypes(type.getUpperBounds()));
    }

    public Type[] f(Type[] types) {
        for (int i = 0; i < types.length; i++) {
            types[i] = resolveType(types[i]);
        }
        return types;
    }

    public cvg g(Map<d, ? extends Type> mappings) {
        return new cvg(this.a.b(mappings));
    }

    public Type resolveType(Type type) {
        bqc.checkNotNull(type);
        if (type instanceof TypeVariable) {
            return this.a.a((TypeVariable) type);
        }
        if (type instanceof ParameterizedType) {
            return resolveParameterizedType((ParameterizedType) type);
        }
        if (type instanceof GenericArrayType) {
            return resolveGenericArrayType((GenericArrayType) type);
        }
        return type instanceof WildcardType ? resolveWildcardType((WildcardType) type) : type;
    }

    public cvg where(Type formal, Type actual) {
        HashMap mapNewHashMap = lg9.newHashMap();
        populateTypeMappings(mapNewHashMap, (Type) bqc.checkNotNull(formal), (Type) bqc.checkNotNull(actual));
        return g(mapNewHashMap);
    }

    public static class c {
        public final uk7<d, Type> a;

        public class a extends c {
            public final /* synthetic */ TypeVariable b;
            public final /* synthetic */ c c;
            public final /* synthetic */ c d;

            public a(final c this$0, final TypeVariable val$var, final c val$unguarded) {
                this.b = val$var;
                this.c = val$unguarded;
                this.d = this$0;
            }

            @Override // cvg.c
            public Type resolveInternal(TypeVariable<?> intermediateVar, c forDependent) {
                return intermediateVar.getGenericDeclaration().equals(this.b.getGenericDeclaration()) ? intermediateVar : this.c.resolveInternal(intermediateVar, forDependent);
            }
        }

        public c() {
            this.a = uk7.of();
        }

        public final Type a(TypeVariable<?> var) {
            return resolveInternal(var, new a(this, var, this));
        }

        public final c b(Map<d, ? extends Type> mappings) {
            uk7.d dVarBuilder = uk7.builder();
            dVarBuilder.putAll(this.a);
            for (Map.Entry<d, ? extends Type> entry : mappings.entrySet()) {
                d key = entry.getKey();
                Type value = entry.getValue();
                bqc.checkArgument(!key.a(value), "Type variable %s bound to itself", key);
                dVarBuilder.put(key, value);
            }
            return new c(dVarBuilder.buildOrThrow());
        }

        public Type resolveInternal(TypeVariable<?> var, c forDependants) {
            Type type = this.a.get(new d(var));
            a aVar = null;
            if (type != null) {
                return new cvg(forDependants, aVar).resolveType(type);
            }
            Type[] bounds = var.getBounds();
            if (bounds.length == 0) {
                return var;
            }
            Type[] typeArrResolveTypes = new cvg(forDependants, aVar).resolveTypes(bounds);
            return (owg.e.a && Arrays.equals(bounds, typeArrResolveTypes)) ? var : owg.i(var.getGenericDeclaration(), var.getName(), typeArrResolveTypes);
        }

        private c(uk7<d, Type> map) {
            this.a = map;
        }
    }

    public cvg() {
        this.a = new c();
    }

    private cvg(c typeTable) {
        this.a = typeTable;
    }
}
