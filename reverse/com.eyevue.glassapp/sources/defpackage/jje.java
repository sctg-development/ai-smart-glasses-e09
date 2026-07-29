package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nSerializersCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SerializersCache.kt\nkotlinx/serialization/SerializersCacheKt\n+ 2 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n*L\n1#1,79:1\n78#1:81\n78#1:82\n78#2:80\n78#2:83\n78#2:84\n*S KotlinDebug\n*F\n+ 1 SerializersCache.kt\nkotlinx/serialization/SerializersCacheKt\n*L\n22#1:81\n28#1:82\n54#1:80\n28#1:83\n45#1:84\n*E\n"})
public final class jje {

    @dza
    public static final aje<? extends Object> a = ll1.createCache(new gm6() { // from class: dje
        @Override // defpackage.gm6
        public final Object invoke(Object obj) {
            return jje.SERIALIZERS_CACHE$lambda$0((wb8) obj);
        }
    });

    @dza
    public static final aje<Object> b = ll1.createCache(new gm6() { // from class: eje
        @Override // defpackage.gm6
        public final Object invoke(Object obj) {
            return jje.SERIALIZERS_CACHE_NULLABLE$lambda$1((wb8) obj);
        }
    });

    @dza
    public static final uzb<? extends Object> c = ll1.createParametrizedCache(new wm6() { // from class: fje
        @Override // defpackage.wm6
        public final Object invoke(Object obj, Object obj2) {
            return jje.PARAMETRIZED_SERIALIZERS_CACHE$lambda$3((wb8) obj, (List) obj2);
        }
    });

    @dza
    public static final uzb<Object> d = ll1.createParametrizedCache(new wm6() { // from class: gje
        @Override // defpackage.wm6
        public final Object invoke(Object obj, Object obj2) {
            return jje.PARAMETRIZED_SERIALIZERS_CACHE_NULLABLE$lambda$5((wb8) obj, (List) obj2);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final tc8 PARAMETRIZED_SERIALIZERS_CACHE$lambda$3(wb8 wb8Var, final List list) {
        t08.checkNotNullParameter(wb8Var, "clazz");
        t08.checkNotNullParameter(list, "types");
        List<tc8<Object>> listSerializersForParameters = kje.serializersForParameters(rje.EmptySerializersModule(), list, true);
        t08.checkNotNull(listSerializersForParameters);
        return kje.parametrizedSerializerOrNull(wb8Var, listSerializersForParameters, new dm6() { // from class: hje
            @Override // defpackage.dm6
            public final Object invoke() {
                return jje.PARAMETRIZED_SERIALIZERS_CACHE$lambda$3$lambda$2(list);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final zb8 PARAMETRIZED_SERIALIZERS_CACHE$lambda$3$lambda$2(List list) {
        return ((uc8) list.get(0)).getClassifier();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final tc8 PARAMETRIZED_SERIALIZERS_CACHE_NULLABLE$lambda$5(wb8 wb8Var, final List list) {
        tc8 nullable;
        t08.checkNotNullParameter(wb8Var, "clazz");
        t08.checkNotNullParameter(list, "types");
        List<tc8<Object>> listSerializersForParameters = kje.serializersForParameters(rje.EmptySerializersModule(), list, true);
        t08.checkNotNull(listSerializersForParameters);
        tc8<? extends Object> tc8VarParametrizedSerializerOrNull = kje.parametrizedSerializerOrNull(wb8Var, listSerializersForParameters, new dm6() { // from class: ije
            @Override // defpackage.dm6
            public final Object invoke() {
                return jje.PARAMETRIZED_SERIALIZERS_CACHE_NULLABLE$lambda$5$lambda$4(list);
            }
        });
        if (tc8VarParametrizedSerializerOrNull == null || (nullable = qf1.getNullable(tc8VarParametrizedSerializerOrNull)) == null) {
            return null;
        }
        return nullable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final zb8 PARAMETRIZED_SERIALIZERS_CACHE_NULLABLE$lambda$5$lambda$4(List list) {
        return ((uc8) list.get(0)).getClassifier();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final tc8 SERIALIZERS_CACHE$lambda$0(wb8 wb8Var) {
        t08.checkNotNullParameter(wb8Var, "it");
        tc8 tc8VarSerializerOrNull = kje.serializerOrNull(wb8Var);
        if (tc8VarSerializerOrNull != null) {
            return tc8VarSerializerOrNull;
        }
        if (cgc.isInterface(wb8Var)) {
            return new kmc(wb8Var);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final tc8 SERIALIZERS_CACHE_NULLABLE$lambda$1(wb8 wb8Var) {
        tc8 nullable;
        t08.checkNotNullParameter(wb8Var, "it");
        tc8 tc8VarSerializerOrNull = kje.serializerOrNull(wb8Var);
        if (tc8VarSerializerOrNull == null) {
            tc8VarSerializerOrNull = cgc.isInterface(wb8Var) ? new kmc(wb8Var) : null;
        }
        if (tc8VarSerializerOrNull == null || (nullable = qf1.getNullable(tc8VarSerializerOrNull)) == null) {
            return null;
        }
        return nullable;
    }

    @k1b
    public static final tc8<Object> findCachedSerializer(@dza wb8<Object> wb8Var, boolean z) {
        t08.checkNotNullParameter(wb8Var, "clazz");
        if (z) {
            return b.get(wb8Var);
        }
        tc8<? extends Object> tc8Var = a.get(wb8Var);
        if (tc8Var != null) {
            return tc8Var;
        }
        return null;
    }

    @dza
    public static final Object findParametrizedCachedSerializer(@dza wb8<Object> wb8Var, @dza List<? extends uc8> list, boolean z) {
        t08.checkNotNullParameter(wb8Var, "clazz");
        t08.checkNotNullParameter(list, "types");
        return !z ? c.mo2401getgIAlus(wb8Var, list) : d.mo2401getgIAlus(wb8Var, list);
    }

    private static /* synthetic */ void getPARAMETRIZED_SERIALIZERS_CACHE$annotations() {
    }

    private static /* synthetic */ void getPARAMETRIZED_SERIALIZERS_CACHE_NULLABLE$annotations() {
    }

    @dza
    public static final aje<? extends Object> getSERIALIZERS_CACHE() {
        return a;
    }

    public static /* synthetic */ void getSERIALIZERS_CACHE$annotations() {
    }

    private static /* synthetic */ void getSERIALIZERS_CACHE_NULLABLE$annotations() {
    }

    @k1b
    public static final kmc<? extends Object> polymorphicIfInterface(@dza wb8<?> wb8Var) {
        t08.checkNotNullParameter(wb8Var, "<this>");
        if (cgc.isInterface(wb8Var)) {
            return new kmc<>(wb8Var);
        }
        return null;
    }
}
