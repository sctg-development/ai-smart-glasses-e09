package defpackage;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nSerializersModuleBuilders.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SerializersModuleBuilders.kt\nkotlinx/serialization/modules/SerializersModuleBuilder\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,272:1\n381#2,7:273\n381#2,7:280\n1#3:287\n*S KotlinDebug\n*F\n+ 1 SerializersModuleBuilders.kt\nkotlinx/serialization/modules/SerializersModuleBuilder\n*L\n197#1:273,7\n199#1:280,7\n*E\n"})
public final class qje implements tje {

    @dza
    public final Map<wb8<?>, qy2> a = new HashMap();

    @dza
    public final Map<wb8<?>, Map<wb8<?>, tc8<?>>> b = new HashMap();

    @dza
    public final Map<wb8<?>, gm6<?, gie<?>>> c = new HashMap();

    @dza
    public final Map<wb8<?>, Map<String, tc8<?>>> d = new HashMap();

    @dza
    public final Map<wb8<?>, gm6<String, t04<?>>> e = new HashMap();
    public boolean f;

    @o1d
    public qje() {
    }

    public static /* synthetic */ void registerPolymorphicSerializer$default(qje qjeVar, wb8 wb8Var, wb8 wb8Var2, tc8 tc8Var, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        qjeVar.registerPolymorphicSerializer(wb8Var, wb8Var2, tc8Var, z);
    }

    public static /* synthetic */ void registerSerializer$default(qje qjeVar, wb8 wb8Var, qy2 qy2Var, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        qjeVar.registerSerializer(wb8Var, qy2Var, z);
    }

    @dza
    @o1d
    public final pje build() {
        return new xhe(this.a, this.b, this.c, this.d, this.e, this.f);
    }

    @Override // defpackage.tje
    public <T> void contextual(@dza wb8<T> wb8Var, @dza tc8<T> tc8Var) {
        t08.checkNotNullParameter(wb8Var, "kClass");
        t08.checkNotNullParameter(tc8Var, "serializer");
        registerSerializer$default(this, wb8Var, new qy2.a(tc8Var), false, 4, null);
    }

    public final void include(@dza pje pjeVar) {
        t08.checkNotNullParameter(pjeVar, "module");
        pjeVar.dumpTo(this);
    }

    @Override // defpackage.tje
    public <Base, Sub extends Base> void polymorphic(@dza wb8<Base> wb8Var, @dza wb8<Sub> wb8Var2, @dza tc8<Sub> tc8Var) {
        t08.checkNotNullParameter(wb8Var, "baseClass");
        t08.checkNotNullParameter(wb8Var2, "actualClass");
        t08.checkNotNullParameter(tc8Var, "actualSerializer");
        registerPolymorphicSerializer$default(this, wb8Var, wb8Var2, tc8Var, false, 8, null);
    }

    @Override // defpackage.tje
    @qz3(level = uz3.WARNING, message = "Deprecated in favor of function with more precise name: polymorphicDefaultDeserializer", replaceWith = @bkd(expression = "polymorphicDefaultDeserializer(baseClass, defaultDeserializerProvider)", imports = {}))
    public <Base> void polymorphicDefault(@dza wb8<Base> wb8Var, @dza gm6<? super String, ? extends t04<? extends Base>> gm6Var) {
        tje.a.polymorphicDefault(this, wb8Var, gm6Var);
    }

    @Override // defpackage.tje
    public <Base> void polymorphicDefaultDeserializer(@dza wb8<Base> wb8Var, @dza gm6<? super String, ? extends t04<? extends Base>> gm6Var) {
        t08.checkNotNullParameter(wb8Var, "baseClass");
        t08.checkNotNullParameter(gm6Var, "defaultDeserializerProvider");
        registerDefaultPolymorphicDeserializer(wb8Var, gm6Var, false);
    }

    @Override // defpackage.tje
    public <Base> void polymorphicDefaultSerializer(@dza wb8<Base> wb8Var, @dza gm6<? super Base, ? extends gie<? super Base>> gm6Var) {
        t08.checkNotNullParameter(wb8Var, "baseClass");
        t08.checkNotNullParameter(gm6Var, "defaultSerializerProvider");
        registerDefaultPolymorphicSerializer(wb8Var, gm6Var, false);
    }

    @fb8(name = "registerDefaultPolymorphicDeserializer")
    public final <Base> void registerDefaultPolymorphicDeserializer(@dza wb8<Base> wb8Var, @dza gm6<? super String, ? extends t04<? extends Base>> gm6Var, boolean z) {
        t08.checkNotNullParameter(wb8Var, "baseClass");
        t08.checkNotNullParameter(gm6Var, "defaultDeserializerProvider");
        gm6<String, t04<?>> gm6Var2 = this.e.get(wb8Var);
        if (gm6Var2 == null || t08.areEqual(gm6Var2, gm6Var) || z) {
            this.e.put(wb8Var, gm6Var);
            return;
        }
        throw new IllegalArgumentException("Default deserializers provider for " + wb8Var + " is already registered: " + gm6Var2);
    }

    @fb8(name = "registerDefaultPolymorphicSerializer")
    public final <Base> void registerDefaultPolymorphicSerializer(@dza wb8<Base> wb8Var, @dza gm6<? super Base, ? extends gie<? super Base>> gm6Var, boolean z) {
        t08.checkNotNullParameter(wb8Var, "baseClass");
        t08.checkNotNullParameter(gm6Var, "defaultSerializerProvider");
        gm6<?, gie<?>> gm6Var2 = this.c.get(wb8Var);
        if (gm6Var2 == null || t08.areEqual(gm6Var2, gm6Var) || z) {
            this.c.put(wb8Var, gm6Var);
            return;
        }
        throw new IllegalArgumentException("Default serializers provider for " + wb8Var + " is already registered: " + gm6Var2);
    }

    @fb8(name = "registerPolymorphicSerializer")
    public final <Base, Sub extends Base> void registerPolymorphicSerializer(@dza wb8<Base> wb8Var, @dza wb8<Sub> wb8Var2, @dza tc8<Sub> tc8Var, boolean z) {
        t08.checkNotNullParameter(wb8Var, "baseClass");
        t08.checkNotNullParameter(wb8Var2, "concreteClass");
        t08.checkNotNullParameter(tc8Var, "concreteSerializer");
        String serialName = tc8Var.getDescriptor().getSerialName();
        Map<wb8<?>, Map<wb8<?>, tc8<?>>> map = this.b;
        Map<wb8<?>, tc8<?>> map2 = map.get(wb8Var);
        if (map2 == null) {
            map2 = new HashMap<>();
            map.put(wb8Var, map2);
        }
        Map<wb8<?>, tc8<?>> map3 = map2;
        tc8<?> tc8Var2 = map3.get(wb8Var2);
        Map<wb8<?>, Map<String, tc8<?>>> map4 = this.d;
        Map<String, tc8<?>> map5 = map4.get(wb8Var);
        if (map5 == null) {
            map5 = new HashMap<>();
            map4.put(wb8Var, map5);
        }
        Map<String, tc8<?>> map6 = map5;
        if (z) {
            if (tc8Var2 != null) {
                map6.remove(tc8Var2.getDescriptor().getSerialName());
            }
            map3.put(wb8Var2, tc8Var);
            map6.put(serialName, tc8Var);
            return;
        }
        if (tc8Var2 != null) {
            if (!t08.areEqual(tc8Var2, tc8Var)) {
                throw new zie(wb8Var, wb8Var2);
            }
            map6.remove(tc8Var2.getDescriptor().getSerialName());
        }
        tc8<?> tc8Var3 = map6.get(serialName);
        if (tc8Var3 == null) {
            map3.put(wb8Var2, tc8Var);
            map6.put(serialName, tc8Var);
            return;
        }
        Map<wb8<?>, tc8<?>> map7 = this.b.get(wb8Var);
        t08.checkNotNull(map7);
        for (Object obj : rg9.asSequence(map7)) {
            if (((Map.Entry) obj).getValue() == tc8Var3) {
                throw new IllegalArgumentException("Multiple polymorphic serializers for base class '" + wb8Var + "' have the same serial name '" + serialName + "': '" + wb8Var2 + "' and '" + ((Map.Entry) obj) + '\'');
            }
        }
        obj = null;
        throw new IllegalArgumentException("Multiple polymorphic serializers for base class '" + wb8Var + "' have the same serial name '" + serialName + "': '" + wb8Var2 + "' and '" + ((Map.Entry) obj) + '\'');
    }

    @fb8(name = "registerSerializer")
    public final <T> void registerSerializer(@dza wb8<T> wb8Var, @dza qy2 qy2Var, boolean z) {
        qy2 qy2Var2;
        t08.checkNotNullParameter(wb8Var, "forClass");
        t08.checkNotNullParameter(qy2Var, "provider");
        if (z || (qy2Var2 = this.a.get(wb8Var)) == null || t08.areEqual(qy2Var2, qy2Var)) {
            this.a.put(wb8Var, qy2Var);
            if (cgc.isInterface(wb8Var)) {
                this.f = true;
                return;
            }
            return;
        }
        throw new zie("Contextual serializer or serializer provider for " + wb8Var + " already registered in this module");
    }

    @Override // defpackage.tje
    public <T> void contextual(@dza wb8<T> wb8Var, @dza gm6<? super List<? extends tc8<?>>, ? extends tc8<?>> gm6Var) {
        t08.checkNotNullParameter(wb8Var, "kClass");
        t08.checkNotNullParameter(gm6Var, "provider");
        registerSerializer$default(this, wb8Var, new qy2.b(gm6Var), false, 4, null);
    }
}
