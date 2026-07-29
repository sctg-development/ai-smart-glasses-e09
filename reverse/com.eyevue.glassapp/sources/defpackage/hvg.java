package defpackage;

import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@jp4
public abstract class hvg<T> extends fug<T> implements Serializable {
    private static final long serialVersionUID = 3637540370352322684L;
    public final Type a;

    @tv1
    @jm8
    public transient cvg b;

    @tv1
    @jm8
    public transient cvg c;

    public class a extends c28.b<T> {
        public a(Method method) {
            super(method);
        }

        @Override // c28.b, defpackage.c28
        public Type[] a() {
            return hvg.this.getCovariantTypeResolver().f(super.a());
        }

        @Override // c28.b, defpackage.c28
        public Type[] b() {
            return hvg.this.getInvariantTypeResolver().f(super.b());
        }

        @Override // c28.b, defpackage.c28
        public Type c() {
            return hvg.this.getCovariantTypeResolver().resolveType(super.c());
        }

        @Override // defpackage.c28
        public hvg<T> getOwnerType() {
            return hvg.this;
        }

        @Override // defpackage.c28
        public String toString() {
            return getOwnerType() + "." + super.toString();
        }
    }

    public class b extends c28.a<T> {
        public b(Constructor constructor) {
            super(constructor);
        }

        @Override // c28.a, defpackage.c28
        public Type[] a() {
            return hvg.this.getCovariantTypeResolver().f(super.a());
        }

        @Override // c28.a, defpackage.c28
        public Type[] b() {
            return hvg.this.getInvariantTypeResolver().f(super.b());
        }

        @Override // c28.a, defpackage.c28
        public Type c() {
            return hvg.this.getCovariantTypeResolver().resolveType(super.c());
        }

        @Override // defpackage.c28
        public hvg<T> getOwnerType() {
            return hvg.this;
        }

        @Override // defpackage.c28
        public String toString() {
            return getOwnerType() + wja.c + g78.on(", ").join(b()) + wja.d;
        }
    }

    public class c extends mvg {
        public c() {
        }

        @Override // defpackage.mvg
        public void b(GenericArrayType type) {
            visit(type.getGenericComponentType());
        }

        @Override // defpackage.mvg
        public void c(ParameterizedType type) {
            visit(type.getActualTypeArguments());
            visit(type.getOwnerType());
        }

        @Override // defpackage.mvg
        public void d(TypeVariable<?> type) {
            throw new IllegalArgumentException(hvg.this.a + "contains a type variable and is not safe for the operation");
        }

        @Override // defpackage.mvg
        public void e(WildcardType type) {
            visit(type.getLowerBounds());
            visit(type.getUpperBounds());
        }
    }

    public class d extends mvg {
        public final /* synthetic */ ml7.a b;
        public final /* synthetic */ hvg c;

        public d(final hvg this$0, final ml7.a val$builder) {
            this.b = val$builder;
            this.c = this$0;
        }

        @Override // defpackage.mvg
        public void a(Class<?> t) {
            this.b.add(t);
        }

        @Override // defpackage.mvg
        public void b(GenericArrayType t) {
            this.b.add(owg.f(hvg.of(t.getGenericComponentType()).getRawType()));
        }

        @Override // defpackage.mvg
        public void c(ParameterizedType t) {
            this.b.add((Class) t.getRawType());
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

    public static class e {
        public final Type[] a;
        public final boolean b;

        public e(Type[] bounds, boolean target) {
            this.a = bounds;
            this.b = target;
        }

        public boolean a(Type supertype) {
            for (Type type : this.a) {
                boolean zIsSubtypeOf = hvg.of(type).isSubtypeOf(supertype);
                boolean z = this.b;
                if (zIsSubtypeOf == z) {
                    return z;
                }
            }
            return !this.b;
        }

        public boolean b(Type subtype) {
            hvg<?> hvgVarOf = hvg.of(subtype);
            for (Type type : this.a) {
                boolean zIsSubtypeOf = hvgVarOf.isSubtypeOf(type);
                boolean z = this.b;
                if (zIsSubtypeOf == z) {
                    return z;
                }
            }
            return !this.b;
        }
    }

    public final class f extends hvg<T>.k {
        private static final long serialVersionUID = 0;

        @tv1
        public transient ml7<hvg<? super T>> c;

        private f() {
            super();
        }

        private Object readResolve() {
            return hvg.this.getTypes().classes();
        }

        @Override // hvg.k
        public hvg<T>.k classes() {
            return this;
        }

        @Override // hvg.k
        public hvg<T>.k interfaces() {
            throw new UnsupportedOperationException("classes().interfaces() not supported.");
        }

        @Override // hvg.k, defpackage.lh6, defpackage.pf6, defpackage.ch6
        public Set<hvg<? super T>> m() {
            ml7<hvg<? super T>> ml7Var = this.c;
            if (ml7Var != null) {
                return ml7Var;
            }
            ml7<hvg<? super T>> set = oa6.from(i.a.a().c(hvg.this)).filter(j.a).toSet();
            this.c = set;
            return set;
        }

        @Override // hvg.k
        public Set<Class<? super T>> rawTypes() {
            return ml7.copyOf((Collection) i.b.a().b(hvg.this.getRawTypes()));
        }

        public /* synthetic */ f(hvg hvgVar, a aVar) {
            this();
        }
    }

    public final class g extends hvg<T>.k {
        private static final long serialVersionUID = 0;
        public final transient hvg<T>.k c;

        @tv1
        public transient ml7<hvg<? super T>> d;

        public g(hvg<T>.k allTypes) {
            super();
            this.c = allTypes;
        }

        private Object readResolve() {
            return hvg.this.getTypes().interfaces();
        }

        @Override // hvg.k
        public hvg<T>.k classes() {
            throw new UnsupportedOperationException("interfaces().classes() not supported.");
        }

        @Override // hvg.k
        public hvg<T>.k interfaces() {
            return this;
        }

        @Override // hvg.k, defpackage.lh6, defpackage.pf6, defpackage.ch6
        public Set<hvg<? super T>> m() {
            ml7<hvg<? super T>> ml7Var = this.d;
            if (ml7Var != null) {
                return ml7Var;
            }
            ml7<hvg<? super T>> set = oa6.from(this.c).filter(j.b).toSet();
            this.d = set;
            return set;
        }

        @Override // hvg.k
        public Set<Class<? super T>> rawTypes() {
            return oa6.from(i.b.b(hvg.this.getRawTypes())).filter(new rqc() { // from class: ivg
                @Override // defpackage.rqc
                public final boolean apply(Object obj) {
                    return ((Class) obj).isInterface();
                }
            }).toSet();
        }
    }

    public static final class h<T> extends hvg<T> {
        private static final long serialVersionUID = 0;

        public h(Type type) {
            super(type, null);
        }
    }

    public static abstract class i<K> {
        public static final i<hvg<?>> a = new a();
        public static final i<Class<?>> b = new b();

        public class a extends i<hvg<?>> {
            public a() {
                super(null);
            }

            @Override // hvg.i
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public Iterable<? extends hvg<?>> d(hvg<?> type) {
                return type.f();
            }

            @Override // hvg.i
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public Class<?> e(hvg<?> type) {
                return type.getRawType();
            }

            @Override // hvg.i
            @tv1
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public hvg<?> f(hvg<?> type) {
                return type.g();
            }
        }

        public class b extends i<Class<?>> {
            public b() {
                super(null);
            }

            @Override // hvg.i
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public Iterable<? extends Class<?>> d(Class<?> type) {
                return Arrays.asList(type.getInterfaces());
            }

            @Override // hvg.i
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public Class<?> e(Class<?> type) {
                return type;
            }

            @Override // hvg.i
            @tv1
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public Class<?> f(Class<?> type) {
                return type.getSuperclass();
            }
        }

        public class c extends e<K> {
            public c(i delegate) {
                super(delegate);
            }

            @Override // hvg.i
            public qk7<K> b(Iterable<? extends K> types) {
                qk7.a aVarBuilder = qk7.builder();
                for (K k : types) {
                    if (!e(k).isInterface()) {
                        aVarBuilder.add(k);
                    }
                }
                return super.b(aVarBuilder.build());
            }

            @Override // hvg.i.e, hvg.i
            public Iterable<? extends K> d(K type) {
                return ml7.of();
            }
        }

        public class d extends wqb<K> {
            public final /* synthetic */ Comparator c;
            public final /* synthetic */ Map d;

            public d(final Comparator val$valueComparator, final Map val$map) {
                this.c = val$valueComparator;
                this.d = val$map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.wqb, java.util.Comparator
            public int compare(K left, K right) {
                Comparator comparator = this.c;
                Object obj = this.d.get(left);
                Objects.requireNonNull(obj);
                Object obj2 = this.d.get(right);
                Objects.requireNonNull(obj2);
                return comparator.compare(obj, obj2);
            }
        }

        public static class e<K> extends i<K> {
            public final i<K> c;

            public e(i<K> delegate) {
                super(null);
                this.c = delegate;
            }

            @Override // hvg.i
            public Iterable<? extends K> d(K type) {
                return this.c.d(type);
            }

            @Override // hvg.i
            public Class<?> e(K type) {
                return this.c.e(type);
            }

            @Override // hvg.i
            @tv1
            public K f(K type) {
                return this.c.f(type);
            }
        }

        private i() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @vn1
        private int collectTypes(K k, Map<? super K, Integer> map) {
            Integer num = map.get(k);
            if (num != null) {
                return num.intValue();
            }
            boolean zIsInterface = e(k).isInterface();
            Iterator<? extends K> it = d(k).iterator();
            int iMax = zIsInterface;
            while (it.hasNext()) {
                iMax = Math.max(iMax, collectTypes(it.next(), map));
            }
            K kF = f(k);
            int iMax2 = iMax;
            if (kF != null) {
                iMax2 = Math.max(iMax, collectTypes(kF, map));
            }
            int i = iMax2 + 1;
            map.put(k, Integer.valueOf(i));
            return i;
        }

        private static <K, V> qk7<K> sortKeysByValue(Map<K, V> map, Comparator<? super V> comparator) {
            return (qk7<K>) new d(comparator, map).immutableSortedCopy(map.keySet());
        }

        public final i<K> a() {
            return new c(this);
        }

        public qk7<K> b(Iterable<? extends K> types) {
            HashMap mapNewHashMap = lg9.newHashMap();
            Iterator<? extends K> it = types.iterator();
            while (it.hasNext()) {
                collectTypes(it.next(), mapNewHashMap);
            }
            return sortKeysByValue(mapNewHashMap, wqb.natural().reverse());
        }

        public final qk7<K> c(K type) {
            return b(qk7.of(type));
        }

        public abstract Iterable<? extends K> d(K type);

        public abstract Class<?> e(K type);

        @tv1
        public abstract K f(K type);

        public /* synthetic */ i(a aVar) {
            this();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class j implements rqc<hvg<?>> {
        public static final j a = new a("IGNORE_TYPE_VARIABLE_OR_WILDCARD", 0);
        public static final j b = new b("INTERFACE_ONLY", 1);
        public static final /* synthetic */ j[] c = $values();

        public final enum a extends j {
            public a(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // defpackage.rqc
            public boolean apply(hvg<?> type) {
                return ((type.a instanceof TypeVariable) || (type.a instanceof WildcardType)) ? false : true;
            }
        }

        public final enum b extends j {
            public b(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // defpackage.rqc
            public boolean apply(hvg<?> type) {
                return type.getRawType().isInterface();
            }
        }

        private static /* synthetic */ j[] $values() {
            return new j[]{a, b};
        }

        private j(String $enum$name, int $enum$ordinal) {
            super($enum$name, $enum$ordinal);
        }

        public static j valueOf(String name) {
            return (j) Enum.valueOf(j.class, name);
        }

        public static j[] values() {
            return (j[]) c.clone();
        }

        public /* synthetic */ j(String str, int i, a aVar) {
            this(str, i);
        }
    }

    public class k extends lh6<hvg<? super T>> implements Serializable {
        private static final long serialVersionUID = 0;

        @tv1
        public transient ml7<hvg<? super T>> a;

        public k() {
        }

        public hvg<T>.k classes() {
            return new f(hvg.this, null);
        }

        public hvg<T>.k interfaces() {
            return new g(this);
        }

        @Override // defpackage.lh6, defpackage.pf6, defpackage.ch6
        public Set<hvg<? super T>> m() {
            ml7<hvg<? super T>> ml7Var = this.a;
            if (ml7Var != null) {
                return ml7Var;
            }
            ml7<hvg<? super T>> set = oa6.from(i.a.c(hvg.this)).filter(j.a).toSet();
            this.a = set;
            return set;
        }

        public Set<Class<? super T>> rawTypes() {
            return ml7.copyOf((Collection) i.b.b(hvg.this.getRawTypes()));
        }
    }

    public /* synthetic */ hvg(Type type, a aVar) {
        this(type);
    }

    private static e any(Type[] bounds) {
        return new e(bounds, true);
    }

    @tv1
    private hvg<? super T> boundAsSuperclass(Type type) {
        hvg<? super T> hvgVar = (hvg<? super T>) of(type);
        if (hvgVar.getRawType().isInterface()) {
            return null;
        }
        return hvgVar;
    }

    private qk7<hvg<? super T>> boundsAsInterfaces(Type[] bounds) {
        qk7.a aVarBuilder = qk7.builder();
        for (Type type : bounds) {
            hvg<?> hvgVarOf = of(type);
            if (hvgVarOf.getRawType().isInterface()) {
                aVarBuilder.add(hvgVarOf);
            }
        }
        return aVarBuilder.build();
    }

    private static Type canonicalizeTypeArg(TypeVariable<?> declaration, Type typeArg) {
        return typeArg instanceof WildcardType ? canonicalizeWildcardType(declaration, (WildcardType) typeArg) : canonicalizeWildcardsInType(typeArg);
    }

    private static WildcardType canonicalizeWildcardType(TypeVariable<?> declaration, WildcardType type) {
        Type[] bounds = declaration.getBounds();
        ArrayList arrayList = new ArrayList();
        for (Type type2 : type.getUpperBounds()) {
            if (!any(bounds).a(type2)) {
                arrayList.add(canonicalizeWildcardsInType(type2));
            }
        }
        return new owg.i(type.getLowerBounds(), (Type[]) arrayList.toArray(new Type[0]));
    }

    private static ParameterizedType canonicalizeWildcardsInParameterizedType(ParameterizedType type) {
        Class cls = (Class) type.getRawType();
        TypeVariable<Class<T>>[] typeParameters = cls.getTypeParameters();
        Type[] actualTypeArguments = type.getActualTypeArguments();
        for (int i2 = 0; i2 < actualTypeArguments.length; i2++) {
            actualTypeArguments[i2] = canonicalizeTypeArg(typeParameters[i2], actualTypeArguments[i2]);
        }
        return owg.k(type.getOwnerType(), cls, actualTypeArguments);
    }

    private static Type canonicalizeWildcardsInType(Type type) {
        if (type instanceof ParameterizedType) {
            return canonicalizeWildcardsInParameterizedType((ParameterizedType) type);
        }
        return type instanceof GenericArrayType ? owg.h(canonicalizeWildcardsInType(((GenericArrayType) type).getGenericComponentType())) : type;
    }

    private static e every(Type[] bounds) {
        return new e(bounds, false);
    }

    private hvg<? extends T> getArraySubtype(Class<?> cls) {
        Class<?> componentType = cls.getComponentType();
        if (componentType != null) {
            hvg<?> componentType2 = getComponentType();
            Objects.requireNonNull(componentType2);
            return (hvg<? extends T>) of(newArrayClassOrGenericArrayType(componentType2.getSubtype(componentType).a));
        }
        throw new IllegalArgumentException(cls + " does not appear to be a subtype of " + this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private hvg<? super T> getArraySupertype(Class<? super T> cls) {
        hvg<?> componentType = getComponentType();
        if (componentType != 0) {
            Class<?> componentType2 = cls.getComponentType();
            Objects.requireNonNull(componentType2);
            return (hvg<? super T>) of(newArrayClassOrGenericArrayType(componentType.getSupertype(componentType2).a));
        }
        throw new IllegalArgumentException(cls + " isn't a super type of " + this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public cvg getCovariantTypeResolver() {
        cvg cvgVar = this.c;
        if (cvgVar != null) {
            return cvgVar;
        }
        cvg cvgVarD = cvg.d(this.a);
        this.c = cvgVarD;
        return cvgVarD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public cvg getInvariantTypeResolver() {
        cvg cvgVar = this.b;
        if (cvgVar != null) {
            return cvgVar;
        }
        cvg cvgVarE = cvg.e(this.a);
        this.b = cvgVarE;
        return cvgVarE;
    }

    @tv1
    private Type getOwnerTypeIfPresent() {
        Type type = this.a;
        if (type instanceof ParameterizedType) {
            return ((ParameterizedType) type).getOwnerType();
        }
        if (type instanceof Class) {
            return ((Class) type).getEnclosingClass();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ml7<Class<? super T>> getRawTypes() {
        ml7.a aVarBuilder = ml7.builder();
        new d(this, aVarBuilder).visit(this.a);
        return aVarBuilder.build();
    }

    private hvg<? extends T> getSubtypeFromLowerBounds(Class<?> cls, Type[] typeArr) {
        if (typeArr.length > 0) {
            return (hvg<? extends T>) of(typeArr[0]).getSubtype(cls);
        }
        throw new IllegalArgumentException(cls + " isn't a subclass of " + this);
    }

    private hvg<? super T> getSupertypeFromUpperBounds(Class<? super T> cls, Type[] typeArr) {
        for (Type type : typeArr) {
            hvg<?> hvgVarOf = of(type);
            if (hvgVarOf.isSubtypeOf(cls)) {
                return (hvg<? super T>) hvgVarOf.getSupertype(cls);
            }
        }
        throw new IllegalArgumentException(cls + " isn't a super type of " + this);
    }

    @nkh
    public static <T> hvg<? extends T> i(Class<T> cls) {
        if (cls.isArray()) {
            return (hvg<? extends T>) of(owg.h(i(cls.getComponentType()).a));
        }
        TypeVariable<Class<T>>[] typeParameters = cls.getTypeParameters();
        Type type = (!cls.isMemberClass() || Modifier.isStatic(cls.getModifiers())) ? null : i(cls.getEnclosingClass()).a;
        return (typeParameters.length > 0 || !(type == null || type == cls.getEnclosingClass())) ? (hvg<? extends T>) of(owg.k(type, cls, typeParameters)) : of((Class) cls);
    }

    private boolean is(Type formalType, TypeVariable<?> declaration) {
        if (this.a.equals(formalType)) {
            return true;
        }
        if (!(formalType instanceof WildcardType)) {
            return canonicalizeWildcardsInType(this.a).equals(canonicalizeWildcardsInType(formalType));
        }
        WildcardType wildcardTypeCanonicalizeWildcardType = canonicalizeWildcardType(declaration, (WildcardType) formalType);
        return every(wildcardTypeCanonicalizeWildcardType.getUpperBounds()).b(this.a) && every(wildcardTypeCanonicalizeWildcardType.getLowerBounds()).a(this.a);
    }

    private boolean isOwnedBySubtypeOf(Type supertype) {
        Iterator<hvg<? super T>> it = getTypes().iterator();
        while (it.hasNext()) {
            Type ownerTypeIfPresent = it.next().getOwnerTypeIfPresent();
            if (ownerTypeIfPresent != null && of(ownerTypeIfPresent).isSubtypeOf(supertype)) {
                return true;
            }
        }
        return false;
    }

    private boolean isSubtypeOfArrayType(GenericArrayType supertype) {
        Type type = this.a;
        if (!(type instanceof Class)) {
            if (type instanceof GenericArrayType) {
                return of(((GenericArrayType) type).getGenericComponentType()).isSubtypeOf(supertype.getGenericComponentType());
            }
            return false;
        }
        Class cls = (Class) type;
        if (cls.isArray()) {
            return of((Class) cls.getComponentType()).isSubtypeOf(supertype.getGenericComponentType());
        }
        return false;
    }

    private boolean isSubtypeOfParameterizedType(ParameterizedType supertype) {
        Class<? super Object> rawType = of(supertype).getRawType();
        if (!someRawTypeIsSubclassOf(rawType)) {
            return false;
        }
        TypeVariable<Class<? super Object>>[] typeParameters = rawType.getTypeParameters();
        Type[] actualTypeArguments = supertype.getActualTypeArguments();
        for (int i2 = 0; i2 < typeParameters.length; i2++) {
            if (!of(getCovariantTypeResolver().resolveType(typeParameters[i2])).is(actualTypeArguments[i2], typeParameters[i2])) {
                return false;
            }
        }
        return Modifier.isStatic(((Class) supertype.getRawType()).getModifiers()) || supertype.getOwnerType() == null || isOwnedBySubtypeOf(supertype.getOwnerType());
    }

    private boolean isSupertypeOfArray(GenericArrayType subtype) {
        Type type = this.a;
        if (type instanceof Class) {
            Class cls = (Class) type;
            return !cls.isArray() ? cls.isAssignableFrom(Object[].class) : of(subtype.getGenericComponentType()).isSubtypeOf(cls.getComponentType());
        }
        if (type instanceof GenericArrayType) {
            return of(subtype.getGenericComponentType()).isSubtypeOf(((GenericArrayType) this.a).getGenericComponentType());
        }
        return false;
    }

    private boolean isWrapper() {
        return ztc.allWrapperTypes().contains(this.a);
    }

    private static Type newArrayClassOrGenericArrayType(Type componentType) {
        return owg.d.b.b(componentType);
    }

    public static <T> hvg<T> of(Class<T> type) {
        return new h(type);
    }

    private hvg<?> resolveSupertype(Type type) {
        hvg<?> hvgVarOf = of(getCovariantTypeResolver().resolveType(type));
        hvgVarOf.c = this.c;
        hvgVarOf.b = this.b;
        return hvgVarOf;
    }

    private Type resolveTypeArgsForSubclass(Class<?> subclass) {
        if ((this.a instanceof Class) && (subclass.getTypeParameters().length == 0 || getRawType().getTypeParameters().length != 0)) {
            return subclass;
        }
        hvg hvgVarI = i(subclass);
        return new cvg().where(hvgVarI.getSupertype(getRawType()).a, this.a).resolveType(hvgVarI.a);
    }

    private boolean someRawTypeIsSubclassOf(Class<?> superclass) {
        i3h<Class<? super T>> it = getRawTypes().iterator();
        while (it.hasNext()) {
            if (superclass.isAssignableFrom(it.next())) {
                return true;
            }
        }
        return false;
    }

    public final c28<T, T> constructor(Constructor<?> constructor) {
        bqc.checkArgument(constructor.getDeclaringClass() == getRawType(), "%s not declared by %s", constructor, getRawType());
        return new b(constructor);
    }

    public boolean equals(@tv1 Object o) {
        if (o instanceof hvg) {
            return this.a.equals(((hvg) o).a);
        }
        return false;
    }

    public final qk7<hvg<? super T>> f() {
        Type type = this.a;
        if (type instanceof TypeVariable) {
            return boundsAsInterfaces(((TypeVariable) type).getBounds());
        }
        if (type instanceof WildcardType) {
            return boundsAsInterfaces(((WildcardType) type).getUpperBounds());
        }
        qk7.a aVarBuilder = qk7.builder();
        for (Type type2 : getRawType().getGenericInterfaces()) {
            aVarBuilder.add(resolveSupertype(type2));
        }
        return aVarBuilder.build();
    }

    @tv1
    public final hvg<? super T> g() {
        Type type = this.a;
        if (type instanceof TypeVariable) {
            return boundAsSuperclass(((TypeVariable) type).getBounds()[0]);
        }
        if (type instanceof WildcardType) {
            return boundAsSuperclass(((WildcardType) type).getUpperBounds()[0]);
        }
        Type genericSuperclass = getRawType().getGenericSuperclass();
        if (genericSuperclass == null) {
            return null;
        }
        return (hvg<? super T>) resolveSupertype(genericSuperclass);
    }

    @tv1
    public final hvg<?> getComponentType() {
        Type typeG = owg.g(this.a);
        if (typeG == null) {
            return null;
        }
        return of(typeG);
    }

    public final Class<? super T> getRawType() {
        return getRawTypes().iterator().next();
    }

    public final hvg<? extends T> getSubtype(Class<?> cls) {
        bqc.checkArgument(!(this.a instanceof TypeVariable), "Cannot get subtype of type variable <%s>", this);
        Type type = this.a;
        if (type instanceof WildcardType) {
            return getSubtypeFromLowerBounds(cls, ((WildcardType) type).getLowerBounds());
        }
        if (isArray()) {
            return getArraySubtype(cls);
        }
        bqc.checkArgument(getRawType().isAssignableFrom(cls), "%s isn't a subclass of %s", cls, this);
        hvg<? extends T> hvgVar = (hvg<? extends T>) of(resolveTypeArgsForSubclass(cls));
        bqc.checkArgument(hvgVar.isSubtypeOf((hvg<?>) this), "%s does not appear to be a subtype of %s", hvgVar, this);
        return hvgVar;
    }

    public final hvg<? super T> getSupertype(Class<? super T> cls) {
        bqc.checkArgument(someRawTypeIsSubclassOf(cls), "%s is not a super class of %s", cls, this);
        Type type = this.a;
        if (type instanceof TypeVariable) {
            return getSupertypeFromUpperBounds(cls, ((TypeVariable) type).getBounds());
        }
        if (type instanceof WildcardType) {
            return getSupertypeFromUpperBounds(cls, ((WildcardType) type).getUpperBounds());
        }
        return cls.isArray() ? getArraySupertype(cls) : (hvg<? super T>) resolveSupertype(i(cls).a);
    }

    public final Type getType() {
        return this.a;
    }

    public final hvg<T>.k getTypes() {
        return new k();
    }

    @vn1
    public final hvg<T> h() {
        new c().visit(this.a);
        return this;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public final boolean isArray() {
        return getComponentType() != null;
    }

    public final boolean isPrimitive() {
        Type type = this.a;
        return (type instanceof Class) && ((Class) type).isPrimitive();
    }

    public final boolean isSubtypeOf(hvg<?> type) {
        return isSubtypeOf(type.getType());
    }

    public final boolean isSupertypeOf(hvg<?> type) {
        return type.isSubtypeOf(getType());
    }

    public final c28<T, Object> method(Method method) {
        bqc.checkArgument(someRawTypeIsSubclassOf(method.getDeclaringClass()), "%s not declared by %s", method, this);
        return new a(method);
    }

    public final hvg<?> resolveType(Type type) {
        bqc.checkNotNull(type);
        return of(getInvariantTypeResolver().resolveType(type));
    }

    public String toString() {
        return owg.n(this.a);
    }

    public final hvg<T> unwrap() {
        return isWrapper() ? of(ztc.unwrap((Class) this.a)) : this;
    }

    public final <X> hvg<T> where(pug<X> typeParam, hvg<X> typeArg) {
        return new h(new cvg().g(uk7.of(new cvg.d(typeParam.a), typeArg.a)).resolveType(this.a));
    }

    public final hvg<T> wrap() {
        return isPrimitive() ? of(ztc.wrap((Class) this.a)) : this;
    }

    public Object writeReplace() {
        return of(new cvg().resolveType(this.a));
    }

    public hvg() {
        Type typeA = a();
        this.a = typeA;
        bqc.checkState(!(typeA instanceof TypeVariable), "Cannot construct a TypeToken for a type variable.\nYou probably meant to call new TypeToken<%s>(getClass()) that can resolve the type variable for you.\nIf you do need to create a TypeToken of a type variable, please use TypeToken.of() instead.", typeA);
    }

    public static hvg<?> of(Type type) {
        return new h(type);
    }

    public final boolean isSubtypeOf(Type supertype) {
        bqc.checkNotNull(supertype);
        if (supertype instanceof WildcardType) {
            return any(((WildcardType) supertype).getLowerBounds()).b(this.a);
        }
        Type type = this.a;
        if (type instanceof WildcardType) {
            return any(((WildcardType) type).getUpperBounds()).a(supertype);
        }
        if (type instanceof TypeVariable) {
            return type.equals(supertype) || any(((TypeVariable) this.a).getBounds()).a(supertype);
        }
        if (type instanceof GenericArrayType) {
            return of(supertype).isSupertypeOfArray((GenericArrayType) this.a);
        }
        if (supertype instanceof Class) {
            return someRawTypeIsSubclassOf((Class) supertype);
        }
        if (supertype instanceof ParameterizedType) {
            return isSubtypeOfParameterizedType((ParameterizedType) supertype);
        }
        if (supertype instanceof GenericArrayType) {
            return isSubtypeOfArrayType((GenericArrayType) supertype);
        }
        return false;
    }

    public final boolean isSupertypeOf(Type type) {
        return of(type).isSubtypeOf(getType());
    }

    public hvg(Class<?> declaringClass) {
        Type typeA = super.a();
        if (typeA instanceof Class) {
            this.a = typeA;
        } else {
            this.a = cvg.d(declaringClass).resolveType(typeA);
        }
    }

    public final <X> hvg<T> where(pug<X> typeParam, Class<X> typeArg) {
        return where(typeParam, of((Class) typeArg));
    }

    private hvg(Type type) {
        this.a = (Type) bqc.checkNotNull(type);
    }
}
