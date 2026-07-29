package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nSerializers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Serializers.kt\nkotlinx/serialization/SerializersKt__SerializersKt\n+ 2 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 SerializersCache.kt\nkotlinx/serialization/SerializersCacheKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,421:1\n78#2:422\n78#2:423\n78#2:430\n78#2:431\n1557#3:424\n1628#3,3:425\n1557#3:432\n1628#3,3:433\n1557#3:436\n1628#3,3:437\n78#4:428\n78#4:429\n37#5,2:440\n*S KotlinDebug\n*F\n+ 1 Serializers.kt\nkotlinx/serialization/SerializersKt__SerializersKt\n*L\n35#1:422\n54#1:423\n232#1:430\n256#1:431\n190#1:424\n190#1:425,3\n267#1:432\n267#1:433,3\n269#1:436\n269#1:437,3\n223#1:428\n230#1:429\n334#1:440,2\n*E\n"})
public final /* synthetic */ class oje {
    private static final tc8<? extends Object> builtinParametrizedSerializer$SerializersKt__SerializersKt(wb8<Object> wb8Var, List<? extends tc8<Object>> list, dm6<? extends zb8> dm6Var) {
        if (t08.areEqual(wb8Var, sdd.getOrCreateKotlinClass(Collection.class)) || t08.areEqual(wb8Var, sdd.getOrCreateKotlinClass(List.class)) || t08.areEqual(wb8Var, sdd.getOrCreateKotlinClass(List.class)) || t08.areEqual(wb8Var, sdd.getOrCreateKotlinClass(ArrayList.class))) {
            return new p60(list.get(0));
        }
        if (t08.areEqual(wb8Var, sdd.getOrCreateKotlinClass(HashSet.class))) {
            return new m57(list.get(0));
        }
        if (t08.areEqual(wb8Var, sdd.getOrCreateKotlinClass(Set.class)) || t08.areEqual(wb8Var, sdd.getOrCreateKotlinClass(Set.class)) || t08.areEqual(wb8Var, sdd.getOrCreateKotlinClass(LinkedHashSet.class))) {
            return new xu8(list.get(0));
        }
        if (t08.areEqual(wb8Var, sdd.getOrCreateKotlinClass(HashMap.class))) {
            return new f57(list.get(0), list.get(1));
        }
        if (t08.areEqual(wb8Var, sdd.getOrCreateKotlinClass(Map.class)) || t08.areEqual(wb8Var, sdd.getOrCreateKotlinClass(Map.class)) || t08.areEqual(wb8Var, sdd.getOrCreateKotlinClass(LinkedHashMap.class))) {
            return new su8(list.get(0), list.get(1));
        }
        if (t08.areEqual(wb8Var, sdd.getOrCreateKotlinClass(Map.Entry.class))) {
            return qf1.MapEntrySerializer(list.get(0), list.get(1));
        }
        if (t08.areEqual(wb8Var, sdd.getOrCreateKotlinClass(zvb.class))) {
            return qf1.PairSerializer(list.get(0), list.get(1));
        }
        if (t08.areEqual(wb8Var, sdd.getOrCreateKotlinClass(msg.class))) {
            return qf1.TripleSerializer(list.get(0), list.get(1), list.get(2));
        }
        if (!cgc.isReferenceArray(wb8Var)) {
            return null;
        }
        zb8 zb8VarInvoke = dm6Var.invoke();
        t08.checkNotNull(zb8VarInvoke, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
        return qf1.ArraySerializer((wb8) zb8VarInvoke, list.get(0));
    }

    private static final tc8<? extends Object> compiledParametrizedSerializer$SerializersKt__SerializersKt(wb8<Object> wb8Var, List<? extends tc8<Object>> list) {
        tc8[] tc8VarArr = (tc8[]) list.toArray(new tc8[0]);
        return cgc.constructSerializerForGivenTypeArgs(wb8Var, (tc8<Object>[]) Arrays.copyOf(tc8VarArr, tc8VarArr.length));
    }

    @dza
    @o1d
    public static final tc8<?> moduleThenPolymorphic(@dza pje pjeVar, @dza wb8<?> wb8Var) {
        t08.checkNotNullParameter(pjeVar, "module");
        t08.checkNotNullParameter(wb8Var, "kClass");
        tc8<?> contextual$default = pje.getContextual$default(pjeVar, wb8Var, null, 2, null);
        return contextual$default == null ? new kmc(wb8Var) : contextual$default;
    }

    @dza
    @o1d
    public static final tc8<?> noCompiledSerializer(@dza String str) {
        t08.checkNotNullParameter(str, "forClass");
        throw new fie(fhc.notRegisteredMessage(str));
    }

    private static final <T> tc8<T> nullable$SerializersKt__SerializersKt(tc8<T> tc8Var, boolean z) {
        if (z) {
            return qf1.getNullable(tc8Var);
        }
        t08.checkNotNull(tc8Var, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.SerializersKt__SerializersKt.nullable?>");
        return tc8Var;
    }

    @k1b
    public static final tc8<? extends Object> parametrizedSerializerOrNull(@dza wb8<Object> wb8Var, @dza List<? extends tc8<Object>> list, @dza dm6<? extends zb8> dm6Var) {
        t08.checkNotNullParameter(wb8Var, "<this>");
        t08.checkNotNullParameter(list, "serializers");
        t08.checkNotNullParameter(dm6Var, "elementClassifierIfArray");
        tc8<? extends Object> tc8VarBuiltinParametrizedSerializer$SerializersKt__SerializersKt = builtinParametrizedSerializer$SerializersKt__SerializersKt(wb8Var, list, dm6Var);
        return tc8VarBuiltinParametrizedSerializer$SerializersKt__SerializersKt == null ? compiledParametrizedSerializer$SerializersKt__SerializersKt(wb8Var, list) : tc8VarBuiltinParametrizedSerializer$SerializersKt__SerializersKt;
    }

    public static final /* synthetic */ <T> tc8<T> serializer() {
        t08.reifiedOperationMarker(6, "T");
        tc8<T> tc8Var = (tc8<T>) kje.serializer((uc8) null);
        t08.checkNotNull(tc8Var, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        return tc8Var;
    }

    private static final tc8<Object> serializerByKClassImpl$SerializersKt__SerializersKt(pje pjeVar, wb8<Object> wb8Var, List<? extends tc8<Object>> list, boolean z) {
        tc8<? extends Object> contextual;
        if (list.isEmpty()) {
            contextual = kje.serializerOrNull(wb8Var);
            if (contextual == null) {
                contextual = pje.getContextual$default(pjeVar, wb8Var, null, 2, null);
            }
        } else {
            try {
                tc8<? extends Object> tc8VarParametrizedSerializerOrNull = kje.parametrizedSerializerOrNull(wb8Var, list, new dm6() { // from class: mje
                    @Override // defpackage.dm6
                    public final Object invoke() {
                        return oje.serializerByKClassImpl$lambda$1$SerializersKt__SerializersKt();
                    }
                });
                contextual = tc8VarParametrizedSerializerOrNull == null ? pjeVar.getContextual(wb8Var, list) : tc8VarParametrizedSerializerOrNull;
            } catch (IndexOutOfBoundsException e) {
                throw new fie("Unable to retrieve a serializer, the number of passed type serializers differs from the actual number of generic parameters", e);
            }
        }
        if (contextual != null) {
            return nullable$SerializersKt__SerializersKt(contextual, z);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final zb8 serializerByKClassImpl$lambda$1$SerializersKt__SerializersKt() {
        throw new fie("It is not possible to retrieve an array serializer using KClass alone, use KType instead or ArraySerializer factory");
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0045  */
    /* JADX WARN: Code duplicated, block: B:33:0x0082  */
    private static final tc8<Object> serializerByKTypeImpl$SerializersKt__SerializersKt(pje pjeVar, uc8 uc8Var, boolean z) {
        tc8<Object> tc8VarFindCachedSerializer;
        tc8<? extends Object> contextual;
        kmc kmcVar;
        wb8<Object> wb8VarKclass = fhc.kclass(uc8Var);
        boolean zIsMarkedNullable = uc8Var.isMarkedNullable();
        List<xc8> arguments = uc8Var.getArguments();
        final ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(arguments, 10));
        Iterator<T> it = arguments.iterator();
        while (it.hasNext()) {
            arrayList.add(fhc.typeOrThrow((xc8) it.next()));
        }
        if (arrayList.isEmpty()) {
            if (!cgc.isInterface(wb8VarKclass) || pje.getContextual$default(pjeVar, wb8VarKclass, null, 2, null) == null) {
                tc8VarFindCachedSerializer = jje.findCachedSerializer(wb8VarKclass, zIsMarkedNullable);
            } else {
                tc8VarFindCachedSerializer = null;
            }
        } else if (pjeVar.getHasInterfaceContextualSerializers$kotlinx_serialization_core()) {
            tc8VarFindCachedSerializer = null;
        } else {
            Object objFindParametrizedCachedSerializer = jje.findParametrizedCachedSerializer(wb8VarKclass, arrayList, zIsMarkedNullable);
            if (lpd.m3131isFailureimpl(objFindParametrizedCachedSerializer)) {
                objFindParametrizedCachedSerializer = null;
            }
            tc8VarFindCachedSerializer = (tc8) objFindParametrizedCachedSerializer;
        }
        if (tc8VarFindCachedSerializer != null) {
            return tc8VarFindCachedSerializer;
        }
        if (arrayList.isEmpty()) {
            contextual = kje.serializerOrNull(wb8VarKclass);
            if (contextual == null && (contextual = pje.getContextual$default(pjeVar, wb8VarKclass, null, 2, null)) == null) {
                if (cgc.isInterface(wb8VarKclass)) {
                    kmcVar = new kmc(wb8VarKclass);
                    contextual = kmcVar;
                } else {
                    contextual = null;
                }
            }
        } else {
            List<tc8<Object>> listSerializersForParameters = kje.serializersForParameters(pjeVar, arrayList, z);
            if (listSerializersForParameters == null) {
                return null;
            }
            tc8<? extends Object> tc8VarParametrizedSerializerOrNull = kje.parametrizedSerializerOrNull(wb8VarKclass, listSerializersForParameters, new dm6() { // from class: nje
                @Override // defpackage.dm6
                public final Object invoke() {
                    return oje.serializerByKTypeImpl$lambda$0$SerializersKt__SerializersKt(arrayList);
                }
            });
            if (tc8VarParametrizedSerializerOrNull == null) {
                contextual = pjeVar.getContextual(wb8VarKclass, listSerializersForParameters);
                if (contextual == null) {
                    if (cgc.isInterface(wb8VarKclass)) {
                        kmcVar = new kmc(wb8VarKclass);
                        contextual = kmcVar;
                    } else {
                        contextual = null;
                    }
                }
            } else {
                contextual = tc8VarParametrizedSerializerOrNull;
            }
        }
        if (contextual != null) {
            return nullable$SerializersKt__SerializersKt(contextual, zIsMarkedNullable);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final zb8 serializerByKTypeImpl$lambda$0$SerializersKt__SerializersKt(List list) {
        return ((uc8) list.get(0)).getClassifier();
    }

    @k1b
    public static final tc8<Object> serializerOrNull(@dza uc8 uc8Var) {
        t08.checkNotNullParameter(uc8Var, "type");
        return kje.serializerOrNull(rje.EmptySerializersModule(), uc8Var);
    }

    @k1b
    public static final List<tc8<Object>> serializersForParameters(@dza pje pjeVar, @dza List<? extends uc8> list, boolean z) {
        ArrayList arrayList;
        t08.checkNotNullParameter(pjeVar, "<this>");
        t08.checkNotNullParameter(list, "typeArguments");
        if (z) {
            List<? extends uc8> list2 = list;
            arrayList = new ArrayList(u82.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(kje.serializer(pjeVar, (uc8) it.next()));
            }
        } else {
            List<? extends uc8> list3 = list;
            arrayList = new ArrayList(u82.collectionSizeOrDefault(list3, 10));
            Iterator<T> it2 = list3.iterator();
            while (it2.hasNext()) {
                tc8<Object> tc8VarSerializerOrNull = kje.serializerOrNull(pjeVar, (uc8) it2.next());
                if (tc8VarSerializerOrNull == null) {
                    return null;
                }
                arrayList.add(tc8VarSerializerOrNull);
            }
        }
        return arrayList;
    }

    @dza
    @o1d
    public static final tc8<?> moduleThenPolymorphic(@dza pje pjeVar, @dza wb8<?> wb8Var, @dza tc8<?>[] tc8VarArr) {
        t08.checkNotNullParameter(pjeVar, "module");
        t08.checkNotNullParameter(wb8Var, "kClass");
        t08.checkNotNullParameter(tc8VarArr, "argSerializers");
        tc8<?> contextual = pjeVar.getContextual(wb8Var, q70.asList(tc8VarArr));
        return contextual == null ? new kmc(wb8Var) : contextual;
    }

    @dza
    @o1d
    public static final tc8<?> noCompiledSerializer(@dza pje pjeVar, @dza wb8<?> wb8Var) {
        t08.checkNotNullParameter(pjeVar, "module");
        t08.checkNotNullParameter(wb8Var, "kClass");
        tc8<?> contextual$default = pje.getContextual$default(pjeVar, wb8Var, null, 2, null);
        if (contextual$default != null) {
            return contextual$default;
        }
        fhc.serializerNotRegistered(wb8Var);
        throw new bg8();
    }

    @k1b
    public static final tc8<Object> serializerOrNull(@dza pje pjeVar, @dza uc8 uc8Var) {
        t08.checkNotNullParameter(pjeVar, "<this>");
        t08.checkNotNullParameter(uc8Var, "type");
        return serializerByKTypeImpl$SerializersKt__SerializersKt(pjeVar, uc8Var, false);
    }

    @dza
    @o1d
    public static final tc8<?> noCompiledSerializer(@dza pje pjeVar, @dza wb8<?> wb8Var, @dza tc8<?>[] tc8VarArr) {
        t08.checkNotNullParameter(pjeVar, "module");
        t08.checkNotNullParameter(wb8Var, "kClass");
        t08.checkNotNullParameter(tc8VarArr, "argSerializers");
        tc8<?> contextual = pjeVar.getContextual(wb8Var, q70.asList(tc8VarArr));
        if (contextual != null) {
            return contextual;
        }
        fhc.serializerNotRegistered(wb8Var);
        throw new bg8();
    }

    public static final /* synthetic */ <T> tc8<T> serializer(pje pjeVar) {
        t08.checkNotNullParameter(pjeVar, "<this>");
        t08.reifiedOperationMarker(6, "T");
        tc8<T> tc8Var = (tc8<T>) kje.serializer(pjeVar, (uc8) null);
        t08.checkNotNull(tc8Var, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        return tc8Var;
    }

    @uy7
    @k1b
    public static final <T> tc8<T> serializerOrNull(@dza wb8<T> wb8Var) {
        t08.checkNotNullParameter(wb8Var, "<this>");
        tc8<T> tc8VarCompiledSerializerImpl = cgc.compiledSerializerImpl(wb8Var);
        return tc8VarCompiledSerializerImpl == null ? auc.builtinSerializerOrNull(wb8Var) : tc8VarCompiledSerializerImpl;
    }

    @dza
    public static final tc8<Object> serializer(@dza uc8 uc8Var) {
        t08.checkNotNullParameter(uc8Var, "type");
        return kje.serializer(rje.EmptySerializersModule(), uc8Var);
    }

    @j65
    @dza
    public static final tc8<Object> serializer(@dza wb8<?> wb8Var, @dza List<? extends tc8<?>> list, boolean z) {
        t08.checkNotNullParameter(wb8Var, "kClass");
        t08.checkNotNullParameter(list, "typeArgumentsSerializers");
        return kje.serializer(rje.EmptySerializersModule(), wb8Var, list, z);
    }

    @dza
    public static final tc8<Object> serializer(@dza pje pjeVar, @dza uc8 uc8Var) {
        t08.checkNotNullParameter(pjeVar, "<this>");
        t08.checkNotNullParameter(uc8Var, "type");
        tc8<Object> tc8VarSerializerByKTypeImpl$SerializersKt__SerializersKt = serializerByKTypeImpl$SerializersKt__SerializersKt(pjeVar, uc8Var, true);
        if (tc8VarSerializerByKTypeImpl$SerializersKt__SerializersKt != null) {
            return tc8VarSerializerByKTypeImpl$SerializersKt__SerializersKt;
        }
        cgc.platformSpecificSerializerNotRegistered(fhc.kclass(uc8Var));
        throw new bg8();
    }

    @j65
    @dza
    public static final tc8<Object> serializer(@dza pje pjeVar, @dza wb8<?> wb8Var, @dza List<? extends tc8<?>> list, boolean z) {
        t08.checkNotNullParameter(pjeVar, "<this>");
        t08.checkNotNullParameter(wb8Var, "kClass");
        t08.checkNotNullParameter(list, "typeArgumentsSerializers");
        tc8<Object> tc8VarSerializerByKClassImpl$SerializersKt__SerializersKt = serializerByKClassImpl$SerializersKt__SerializersKt(pjeVar, wb8Var, list, z);
        if (tc8VarSerializerByKClassImpl$SerializersKt__SerializersKt != null) {
            return tc8VarSerializerByKClassImpl$SerializersKt__SerializersKt;
        }
        cgc.platformSpecificSerializerNotRegistered(wb8Var);
        throw new bg8();
    }

    @uy7
    @dza
    public static final <T> tc8<T> serializer(@dza wb8<T> wb8Var) {
        t08.checkNotNullParameter(wb8Var, "<this>");
        tc8<T> tc8VarSerializerOrNull = kje.serializerOrNull(wb8Var);
        if (tc8VarSerializerOrNull != null) {
            return tc8VarSerializerOrNull;
        }
        fhc.serializerNotRegistered(wb8Var);
        throw new bg8();
    }
}
