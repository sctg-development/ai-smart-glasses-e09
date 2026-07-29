package defpackage;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nSerializersJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SerializersJvm.kt\nkotlinx/serialization/SerializersKt__SerializersJvmKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,201:1\n11165#2:202\n11500#2,3:203\n1557#3:206\n1628#3,3:207\n37#4,2:210\n1#5:212\n*S KotlinDebug\n*F\n+ 1 SerializersJvm.kt\nkotlinx/serialization/SerializersKt__SerializersJvmKt\n*L\n113#1:202\n113#1:203,3\n140#1:206\n140#1:207,3\n169#1:210,2\n*E\n"})
public final /* synthetic */ class lje {
    public static /* synthetic */ tc8 a(pje pjeVar, Type type, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return serializerByJavaTypeImpl$SerializersKt__SerializersJvmKt(pjeVar, type, z);
    }

    private static final tc8<Object> genericArraySerializer$SerializersKt__SerializersJvmKt(pje pjeVar, GenericArrayType genericArrayType, boolean z) {
        tc8<Object> tc8VarSerializerOrNull;
        wb8 kotlinClass;
        Type genericComponentType = genericArrayType.getGenericComponentType();
        if (genericComponentType instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) genericComponentType).getUpperBounds();
            t08.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
            genericComponentType = (Type) a80.first(upperBounds);
        }
        t08.checkNotNull(genericComponentType);
        if (z) {
            tc8VarSerializerOrNull = kje.serializer(pjeVar, genericComponentType);
        } else {
            tc8VarSerializerOrNull = kje.serializerOrNull(pjeVar, genericComponentType);
            if (tc8VarSerializerOrNull == null) {
                return null;
            }
        }
        if (genericComponentType instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) genericComponentType).getRawType();
            t08.checkNotNull(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
            kotlinClass = pa8.getKotlinClass((Class) rawType);
        } else {
            if (!(genericComponentType instanceof wb8)) {
                throw new IllegalStateException("unsupported type in GenericArray: " + sdd.getOrCreateKotlinClass(genericComponentType.getClass()));
            }
            kotlinClass = (wb8) genericComponentType;
        }
        t08.checkNotNull(kotlinClass, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
        tc8<Object> tc8VarArraySerializer = qf1.ArraySerializer(kotlinClass, tc8VarSerializerOrNull);
        t08.checkNotNull(tc8VarArraySerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
        return tc8VarArraySerializer;
    }

    private static final Class<?> prettyClass$SerializersKt__SerializersJvmKt(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            t08.checkNotNullExpressionValue(rawType, "getRawType(...)");
            return prettyClass$SerializersKt__SerializersJvmKt(rawType);
        }
        if (type instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) type).getUpperBounds();
            t08.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
            Object objFirst = a80.first(upperBounds);
            t08.checkNotNullExpressionValue(objFirst, "first(...)");
            return prettyClass$SerializersKt__SerializersJvmKt((Type) objFirst);
        }
        if (type instanceof GenericArrayType) {
            Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
            t08.checkNotNullExpressionValue(genericComponentType, "getGenericComponentType(...)");
            return prettyClass$SerializersKt__SerializersJvmKt(genericComponentType);
        }
        throw new IllegalArgumentException("type should be an instance of Class<?>, GenericArrayType, ParametrizedType or WildcardType, but actual argument " + type + " has type " + sdd.getOrCreateKotlinClass(type.getClass()));
    }

    private static final <T> tc8<T> reflectiveOrContextual$SerializersKt__SerializersJvmKt(pje pjeVar, Class<T> cls, List<? extends tc8<Object>> list) {
        tc8[] tc8VarArr = (tc8[]) list.toArray(new tc8[0]);
        tc8<T> tc8VarConstructSerializerForGivenTypeArgs = cgc.constructSerializerForGivenTypeArgs(cls, (tc8<Object>[]) Arrays.copyOf(tc8VarArr, tc8VarArr.length));
        if (tc8VarConstructSerializerForGivenTypeArgs != null) {
            return tc8VarConstructSerializerForGivenTypeArgs;
        }
        wb8<T> kotlinClass = pa8.getKotlinClass(cls);
        tc8<T> tc8VarBuiltinSerializerOrNull = auc.builtinSerializerOrNull(kotlinClass);
        if (tc8VarBuiltinSerializerOrNull != null) {
            return tc8VarBuiltinSerializerOrNull;
        }
        tc8<T> contextual = pjeVar.getContextual(kotlinClass, list);
        if (contextual != null) {
            return contextual;
        }
        if (cls.isInterface()) {
            return new kmc(pa8.getKotlinClass(cls));
        }
        return null;
    }

    @dza
    public static final tc8<Object> serializer(@dza Type type) {
        t08.checkNotNullParameter(type, "type");
        return kje.serializer(rje.EmptySerializersModule(), type);
    }

    private static final tc8<Object> serializerByJavaTypeImpl$SerializersKt__SerializersJvmKt(pje pjeVar, Type type, boolean z) {
        ArrayList<tc8> arrayList;
        if (type instanceof GenericArrayType) {
            return genericArraySerializer$SerializersKt__SerializersJvmKt(pjeVar, (GenericArrayType) type, z);
        }
        if (type instanceof Class) {
            return typeSerializer$SerializersKt__SerializersJvmKt(pjeVar, (Class) type, z);
        }
        if (!(type instanceof ParameterizedType)) {
            if (type instanceof WildcardType) {
                Type[] upperBounds = ((WildcardType) type).getUpperBounds();
                t08.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
                Object objFirst = a80.first(upperBounds);
                t08.checkNotNullExpressionValue(objFirst, "first(...)");
                return a(pjeVar, (Type) objFirst, false, 2, null);
            }
            throw new IllegalArgumentException("type should be an instance of Class<?>, GenericArrayType, ParametrizedType or WildcardType, but actual argument " + type + " has type " + sdd.getOrCreateKotlinClass(type.getClass()));
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        Type rawType = parameterizedType.getRawType();
        t08.checkNotNull(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
        Class cls = (Class) rawType;
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        t08.checkNotNull(actualTypeArguments);
        if (z) {
            arrayList = new ArrayList(actualTypeArguments.length);
            for (Type type2 : actualTypeArguments) {
                t08.checkNotNull(type2);
                arrayList.add(kje.serializer(pjeVar, type2));
            }
        } else {
            arrayList = new ArrayList(actualTypeArguments.length);
            for (Type type3 : actualTypeArguments) {
                t08.checkNotNull(type3);
                tc8<Object> tc8VarSerializerOrNull = kje.serializerOrNull(pjeVar, type3);
                if (tc8VarSerializerOrNull == null) {
                    return null;
                }
                arrayList.add(tc8VarSerializerOrNull);
            }
        }
        if (Set.class.isAssignableFrom(cls)) {
            tc8<Object> tc8VarSetSerializer = qf1.SetSerializer((tc8) arrayList.get(0));
            t08.checkNotNull(tc8VarSetSerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
            return tc8VarSetSerializer;
        }
        if (List.class.isAssignableFrom(cls) || Collection.class.isAssignableFrom(cls)) {
            tc8<Object> tc8VarListSerializer = qf1.ListSerializer((tc8) arrayList.get(0));
            t08.checkNotNull(tc8VarListSerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
            return tc8VarListSerializer;
        }
        if (Map.class.isAssignableFrom(cls)) {
            tc8<Object> tc8VarMapSerializer = qf1.MapSerializer((tc8) arrayList.get(0), (tc8) arrayList.get(1));
            t08.checkNotNull(tc8VarMapSerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
            return tc8VarMapSerializer;
        }
        if (Map.Entry.class.isAssignableFrom(cls)) {
            tc8<Object> tc8VarMapEntrySerializer = qf1.MapEntrySerializer((tc8) arrayList.get(0), (tc8) arrayList.get(1));
            t08.checkNotNull(tc8VarMapEntrySerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
            return tc8VarMapEntrySerializer;
        }
        if (zvb.class.isAssignableFrom(cls)) {
            tc8<Object> tc8VarPairSerializer = qf1.PairSerializer((tc8) arrayList.get(0), (tc8) arrayList.get(1));
            t08.checkNotNull(tc8VarPairSerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
            return tc8VarPairSerializer;
        }
        if (msg.class.isAssignableFrom(cls)) {
            tc8<Object> tc8VarTripleSerializer = qf1.TripleSerializer((tc8) arrayList.get(0), (tc8) arrayList.get(1), (tc8) arrayList.get(2));
            t08.checkNotNull(tc8VarTripleSerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
            return tc8VarTripleSerializer;
        }
        ArrayList arrayList2 = new ArrayList(u82.collectionSizeOrDefault(arrayList, 10));
        for (tc8 tc8Var : arrayList) {
            t08.checkNotNull(tc8Var, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any?>");
            arrayList2.add(tc8Var);
        }
        return reflectiveOrContextual$SerializersKt__SerializersJvmKt(pjeVar, cls, arrayList2);
    }

    @k1b
    public static final tc8<Object> serializerOrNull(@dza Type type) {
        t08.checkNotNullParameter(type, "type");
        return kje.serializerOrNull(rje.EmptySerializersModule(), type);
    }

    private static final tc8<Object> typeSerializer$SerializersKt__SerializersJvmKt(pje pjeVar, Class<?> cls, boolean z) {
        tc8<Object> tc8VarSerializerOrNull;
        if (!cls.isArray() || cls.getComponentType().isPrimitive()) {
            t08.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<kotlin.Any>");
            return reflectiveOrContextual$SerializersKt__SerializersJvmKt(pjeVar, cls, t82.emptyList());
        }
        Class<?> componentType = cls.getComponentType();
        t08.checkNotNullExpressionValue(componentType, "getComponentType(...)");
        if (z) {
            tc8VarSerializerOrNull = kje.serializer(pjeVar, componentType);
        } else {
            tc8VarSerializerOrNull = kje.serializerOrNull(pjeVar, componentType);
            if (tc8VarSerializerOrNull == null) {
                return null;
            }
        }
        wb8 kotlinClass = pa8.getKotlinClass(componentType);
        t08.checkNotNull(kotlinClass, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
        tc8<Object> tc8VarArraySerializer = qf1.ArraySerializer(kotlinClass, tc8VarSerializerOrNull);
        t08.checkNotNull(tc8VarArraySerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
        return tc8VarArraySerializer;
    }

    @dza
    public static final tc8<Object> serializer(@dza pje pjeVar, @dza Type type) {
        t08.checkNotNullParameter(pjeVar, "<this>");
        t08.checkNotNullParameter(type, "type");
        tc8<Object> tc8VarSerializerByJavaTypeImpl$SerializersKt__SerializersJvmKt = serializerByJavaTypeImpl$SerializersKt__SerializersJvmKt(pjeVar, type, true);
        if (tc8VarSerializerByJavaTypeImpl$SerializersKt__SerializersJvmKt != null) {
            return tc8VarSerializerByJavaTypeImpl$SerializersKt__SerializersJvmKt;
        }
        cgc.serializerNotRegistered(prettyClass$SerializersKt__SerializersJvmKt(type));
        throw new bg8();
    }

    @k1b
    public static final tc8<Object> serializerOrNull(@dza pje pjeVar, @dza Type type) {
        t08.checkNotNullParameter(pjeVar, "<this>");
        t08.checkNotNullParameter(type, "type");
        return serializerByJavaTypeImpl$SerializersKt__SerializersJvmKt(pjeVar, type, false);
    }
}
