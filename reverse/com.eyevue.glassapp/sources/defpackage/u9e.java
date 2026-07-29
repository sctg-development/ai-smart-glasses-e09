package defpackage;

import java.lang.annotation.Annotation;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nSealedSerializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SealedSerializer.kt\nkotlinx/serialization/SealedClassSerializer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Grouping.kt\nkotlin/collections/GroupingKt__GroupingKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,154:1\n1544#2:155\n1246#2,4:165\n53#3:156\n80#3,6:157\n462#4:163\n412#4:164\n82#5:169\n216#6,2:170\n*S KotlinDebug\n*F\n+ 1 SealedSerializer.kt\nkotlinx/serialization/SealedClassSerializer\n*L\n130#1:155\n140#1:165,4\n131#1:156\n131#1:157,6\n140#1:163\n140#1:164\n151#1:169\n109#1:170,2\n*E\n"})
@uy7
public final class u9e<T> extends c4<T> {

    @dza
    public final wb8<T> a;

    @dza
    public List<? extends Annotation> b;

    @dza
    public final kk8 c;

    @dza
    public final Map<wb8<? extends T>, tc8<? extends T>> d;

    @dza
    public final Map<String, tc8<? extends T>> e;

    @p9f({"SMAP\n_Collections.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt$groupingBy$1\n+ 2 SealedSerializer.kt\nkotlinx/serialization/SealedClassSerializer\n*L\n1#1,1546:1\n130#2:1547\n*E\n"})
    public static final class a implements jz6<Map.Entry<? extends wb8<? extends T>, ? extends tc8<? extends T>>, String> {
        public final /* synthetic */ Iterable a;

        public a(Iterable iterable) {
            this.a = iterable;
        }

        @Override // defpackage.jz6
        public String keyOf(Map.Entry<? extends wb8<? extends T>, ? extends tc8<? extends T>> entry) {
            return entry.getValue().getDescriptor().getSerialName();
        }

        @Override // defpackage.jz6
        public Iterator<Map.Entry<? extends wb8<? extends T>, ? extends tc8<? extends T>>> sourceIterator() {
            return this.a.iterator();
        }
    }

    public u9e(@dza final String str, @dza wb8<T> wb8Var, @dza wb8<? extends T>[] wb8VarArr, @dza tc8<? extends T>[] tc8VarArr) {
        t08.checkNotNullParameter(str, "serialName");
        t08.checkNotNullParameter(wb8Var, "baseClass");
        t08.checkNotNullParameter(wb8VarArr, "subclasses");
        t08.checkNotNullParameter(tc8VarArr, "subclassSerializers");
        this.a = wb8Var;
        this.b = t82.emptyList();
        this.c = mm8.lazy(mq8.PUBLICATION, new dm6() { // from class: r9e
            @Override // defpackage.dm6
            public final Object invoke() {
                return u9e.descriptor_delegate$lambda$3(str, this);
            }
        });
        if (wb8VarArr.length != tc8VarArr.length) {
            throw new IllegalArgumentException("All subclasses of sealed class " + getBaseClass().getSimpleName() + " should be marked @Serializable");
        }
        Map<wb8<? extends T>, tc8<? extends T>> map = pg9.toMap(a80.zip(wb8VarArr, tc8VarArr));
        this.d = map;
        jz6 aVar = new a(map.entrySet());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> itSourceIterator = aVar.sourceIterator();
        while (itSourceIterator.hasNext()) {
            T next = itSourceIterator.next();
            Object objKeyOf = aVar.keyOf(next);
            Object obj = linkedHashMap.get(objKeyOf);
            if (obj == null) {
                linkedHashMap.containsKey(objKeyOf);
            }
            Map.Entry entry = (Map.Entry) next;
            Map.Entry entry2 = (Map.Entry) obj;
            String str2 = (String) objKeyOf;
            if (entry2 != null) {
                throw new IllegalStateException(("Multiple sealed subclasses of '" + getBaseClass() + "' have the same serial name '" + str2 + "': '" + entry2.getKey() + "', '" + entry.getKey() + '\'').toString());
            }
            linkedHashMap.put(objKeyOf, entry);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(og9.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry3.getKey(), (tc8) ((Map.Entry) entry3.getValue()).getValue());
        }
        this.e = linkedHashMap2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final hhe descriptor_delegate$lambda$3(String str, final u9e u9eVar) {
        return phe.buildSerialDescriptor(str, dmc.b.a, new hhe[0], new gm6() { // from class: s9e
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return u9e.descriptor_delegate$lambda$3$lambda$2(this.a, (az1) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h descriptor_delegate$lambda$3$lambda$2(final u9e u9eVar, az1 az1Var) {
        t08.checkNotNullParameter(az1Var, "$this$buildSerialDescriptor");
        az1.element$default(az1Var, "type", qf1.serializer(yjf.a).getDescriptor(), null, false, 12, null);
        az1.element$default(az1Var, "value", phe.buildSerialDescriptor("kotlinx.serialization.Sealed<" + u9eVar.getBaseClass().getSimpleName() + '>', whe.a.a, new hhe[0], new gm6() { // from class: t9e
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return u9e.descriptor_delegate$lambda$3$lambda$2$lambda$1(this.a, (az1) obj);
            }
        }), null, false, 12, null);
        az1Var.setAnnotations(u9eVar.b);
        return u1h.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h descriptor_delegate$lambda$3$lambda$2$lambda$1(u9e u9eVar, az1 az1Var) {
        t08.checkNotNullParameter(az1Var, "$this$buildSerialDescriptor");
        for (Map.Entry<String, tc8<? extends T>> entry : u9eVar.e.entrySet()) {
            az1.element$default(az1Var, entry.getKey(), entry.getValue().getDescriptor(), null, false, 12, null);
        }
        return u1h.a;
    }

    @Override // defpackage.c4
    @k1b
    public t04<T> findPolymorphicSerializerOrNull(@dza vm2 vm2Var, @k1b String str) {
        t08.checkNotNullParameter(vm2Var, "decoder");
        tc8<? extends T> tc8Var = this.e.get(str);
        return tc8Var != null ? tc8Var : super.findPolymorphicSerializerOrNull(vm2Var, str);
    }

    @Override // defpackage.c4
    @dza
    public wb8<T> getBaseClass() {
        return this.a;
    }

    @Override // defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return (hhe) this.c.getValue();
    }

    @Override // defpackage.c4
    @k1b
    public gie<T> findPolymorphicSerializerOrNull(@dza et4 et4Var, @dza T t) {
        t08.checkNotNullParameter(et4Var, "encoder");
        t08.checkNotNullParameter(t, "value");
        tc8<? extends T> tc8VarFindPolymorphicSerializerOrNull = this.d.get(sdd.getOrCreateKotlinClass(t.getClass()));
        if (tc8VarFindPolymorphicSerializerOrNull == null) {
            tc8VarFindPolymorphicSerializerOrNull = super.findPolymorphicSerializerOrNull(et4Var, t);
        }
        if (tc8VarFindPolymorphicSerializerOrNull != null) {
            return tc8VarFindPolymorphicSerializerOrNull;
        }
        return null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @o1d
    public u9e(@dza String str, @dza wb8<T> wb8Var, @dza wb8<? extends T>[] wb8VarArr, @dza tc8<? extends T>[] tc8VarArr, @dza Annotation[] annotationArr) {
        this(str, wb8Var, wb8VarArr, tc8VarArr);
        t08.checkNotNullParameter(str, "serialName");
        t08.checkNotNullParameter(wb8Var, "baseClass");
        t08.checkNotNullParameter(wb8VarArr, "subclasses");
        t08.checkNotNullParameter(tc8VarArr, "subclassSerializers");
        t08.checkNotNullParameter(annotationArr, "classAnnotations");
        this.b = q70.asList(annotationArr);
    }
}
