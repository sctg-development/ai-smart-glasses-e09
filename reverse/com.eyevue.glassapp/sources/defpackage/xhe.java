package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nSerializersModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SerializersModule.kt\nkotlinx/serialization/modules/SerialModuleImpl\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n*L\n1#1,245:1\n216#2,2:246\n216#2:248\n216#2:249\n217#2:251\n217#2:252\n216#2,2:253\n216#2,2:255\n78#3:250\n*S KotlinDebug\n*F\n+ 1 SerializersModule.kt\nkotlinx/serialization/modules/SerialModuleImpl\n*L\n186#1:246,2\n196#1:248\n197#1:249\n197#1:251\n196#1:252\n206#1:253,2\n210#1:255,2\n201#1:250\n*E\n"})
public final class xhe extends pje {

    @dza
    public final Map<wb8<?>, qy2> a;

    @dza
    @cb8
    public final Map<wb8<?>, Map<wb8<?>, tc8<?>>> b;

    @dza
    public final Map<wb8<?>, gm6<?, gie<?>>> c;

    @dza
    public final Map<wb8<?>, Map<String, tc8<?>>> d;

    @dza
    public final Map<wb8<?>, gm6<String, t04<?>>> e;
    public final boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public xhe(@dza Map<wb8<?>, ? extends qy2> map, @dza Map<wb8<?>, ? extends Map<wb8<?>, ? extends tc8<?>>> map2, @dza Map<wb8<?>, ? extends gm6<?, ? extends gie<?>>> map3, @dza Map<wb8<?>, ? extends Map<String, ? extends tc8<?>>> map4, @dza Map<wb8<?>, ? extends gm6<? super String, ? extends t04<?>>> map5, boolean z) {
        super(null);
        t08.checkNotNullParameter(map, "class2ContextualFactory");
        t08.checkNotNullParameter(map2, "polyBase2Serializers");
        t08.checkNotNullParameter(map3, "polyBase2DefaultSerializerProvider");
        t08.checkNotNullParameter(map4, "polyBase2NamedSerializers");
        t08.checkNotNullParameter(map5, "polyBase2DefaultDeserializerProvider");
        this.a = map;
        this.b = map2;
        this.c = map3;
        this.d = map4;
        this.e = map5;
        this.f = z;
    }

    @Override // defpackage.pje
    public void dumpTo(@dza tje tjeVar) {
        t08.checkNotNullParameter(tjeVar, "collector");
        for (Map.Entry<wb8<?>, qy2> entry : this.a.entrySet()) {
            wb8<?> key = entry.getKey();
            qy2 value = entry.getValue();
            if (value instanceof qy2.a) {
                t08.checkNotNull(key, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                tc8<?> serializer = ((qy2.a) value).getSerializer();
                t08.checkNotNull(serializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
                tjeVar.contextual(key, serializer);
            } else {
                if (!(value instanceof qy2.b)) {
                    throw new ixa();
                }
                tjeVar.contextual(key, ((qy2.b) value).getProvider());
            }
        }
        for (Map.Entry<wb8<?>, Map<wb8<?>, tc8<?>>> entry2 : this.b.entrySet()) {
            wb8<?> key2 = entry2.getKey();
            for (Map.Entry<wb8<?>, tc8<?>> entry3 : entry2.getValue().entrySet()) {
                wb8<?> key3 = entry3.getKey();
                tc8<?> value2 = entry3.getValue();
                t08.checkNotNull(key2, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                t08.checkNotNull(key3, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                t08.checkNotNull(value2, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                tjeVar.polymorphic(key2, key3, value2);
            }
        }
        for (Map.Entry<wb8<?>, gm6<?, gie<?>>> entry4 : this.c.entrySet()) {
            wb8<?> key4 = entry4.getKey();
            gm6<?, gie<?>> value3 = entry4.getValue();
            t08.checkNotNull(key4, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            t08.checkNotNull(value3, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = \"value\")] kotlin.Any, kotlinx.serialization.SerializationStrategy<kotlin.Any>?>");
            tjeVar.polymorphicDefaultSerializer(key4, (gm6) kug.beforeCheckcastToFunctionOfArity(value3, 1));
        }
        for (Map.Entry<wb8<?>, gm6<String, t04<?>>> entry5 : this.e.entrySet()) {
            wb8<?> key5 = entry5.getKey();
            gm6<String, t04<?>> value4 = entry5.getValue();
            t08.checkNotNull(key5, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            t08.checkNotNull(value4, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = \"className\")] kotlin.String?, kotlinx.serialization.DeserializationStrategy<kotlin.Any>?>");
            tjeVar.polymorphicDefaultDeserializer(key5, (gm6) kug.beforeCheckcastToFunctionOfArity(value4, 1));
        }
    }

    @Override // defpackage.pje
    @k1b
    public <T> tc8<T> getContextual(@dza wb8<T> wb8Var, @dza List<? extends tc8<?>> list) {
        t08.checkNotNullParameter(wb8Var, "kClass");
        t08.checkNotNullParameter(list, "typeArgumentsSerializers");
        qy2 qy2Var = this.a.get(wb8Var);
        tc8<?> tc8VarInvoke = qy2Var != null ? qy2Var.invoke(list) : null;
        if (tc8VarInvoke != null) {
            return (tc8<T>) tc8VarInvoke;
        }
        return null;
    }

    @Override // defpackage.pje
    public boolean getHasInterfaceContextualSerializers$kotlinx_serialization_core() {
        return this.f;
    }

    @Override // defpackage.pje
    @k1b
    public <T> gie<T> getPolymorphic(@dza wb8<? super T> wb8Var, @dza T t) {
        t08.checkNotNullParameter(wb8Var, "baseClass");
        t08.checkNotNullParameter(t, "value");
        if (!wb8Var.isInstance(t)) {
            return null;
        }
        Map<wb8<?>, tc8<?>> map = this.b.get(wb8Var);
        tc8<?> tc8Var = map != null ? map.get(sdd.getOrCreateKotlinClass(t.getClass())) : null;
        if (tc8Var == null) {
            tc8Var = null;
        }
        if (tc8Var != null) {
            return tc8Var;
        }
        gm6<?, gie<?>> gm6Var = this.c.get(wb8Var);
        gm6<?, gie<?>> gm6Var2 = kug.isFunctionOfArity(gm6Var, 1) ? gm6Var : null;
        if (gm6Var2 != null) {
            return (gie) gm6Var2.invoke(t);
        }
        return null;
    }

    @Override // defpackage.pje
    @k1b
    public <T> t04<T> getPolymorphic(@dza wb8<? super T> wb8Var, @k1b String str) {
        t08.checkNotNullParameter(wb8Var, "baseClass");
        Map<String, tc8<?>> map = this.d.get(wb8Var);
        tc8<?> tc8Var = map != null ? map.get(str) : null;
        if (tc8Var == null) {
            tc8Var = null;
        }
        if (tc8Var != null) {
            return tc8Var;
        }
        gm6<String, t04<?>> gm6Var = this.e.get(wb8Var);
        gm6<String, t04<?>> gm6Var2 = kug.isFunctionOfArity(gm6Var, 1) ? gm6Var : null;
        if (gm6Var2 != null) {
            return (t04) gm6Var2.invoke(str);
        }
        return null;
    }
}
