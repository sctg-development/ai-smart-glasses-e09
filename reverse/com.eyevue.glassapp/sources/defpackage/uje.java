package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nSerializersModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SerializersModule.kt\nkotlinx/serialization/modules/SerializersModuleKt\n+ 2 SerializersModuleBuilders.kt\nkotlinx/serialization/modules/SerializersModuleBuildersKt\n*L\n1#1,245:1\n31#2,3:246\n31#2,3:249\n*S KotlinDebug\n*F\n+ 1 SerializersModule.kt\nkotlinx/serialization/modules/SerializersModuleKt\n*L\n97#1:246,3\n109#1:249,3\n*E\n"})
public final class uje {

    @dza
    public static final pje a = new xhe(pg9.emptyMap(), pg9.emptyMap(), pg9.emptyMap(), pg9.emptyMap(), pg9.emptyMap(), false);

    public static final class a implements tje {
        public final /* synthetic */ qje a;

        public a(qje qjeVar) {
            this.a = qjeVar;
        }

        @Override // defpackage.tje
        public <T> void contextual(wb8<T> wb8Var, tc8<T> tc8Var) {
            t08.checkNotNullParameter(wb8Var, "kClass");
            t08.checkNotNullParameter(tc8Var, "serializer");
            this.a.registerSerializer(wb8Var, new qy2.a(tc8Var), true);
        }

        @Override // defpackage.tje
        public <Base, Sub extends Base> void polymorphic(wb8<Base> wb8Var, wb8<Sub> wb8Var2, tc8<Sub> tc8Var) {
            t08.checkNotNullParameter(wb8Var, "baseClass");
            t08.checkNotNullParameter(wb8Var2, "actualClass");
            t08.checkNotNullParameter(tc8Var, "actualSerializer");
            this.a.registerPolymorphicSerializer(wb8Var, wb8Var2, tc8Var, true);
        }

        @Override // defpackage.tje
        @qz3(level = uz3.WARNING, message = "Deprecated in favor of function with more precise name: polymorphicDefaultDeserializer", replaceWith = @bkd(expression = "polymorphicDefaultDeserializer(baseClass, defaultDeserializerProvider)", imports = {}))
        public <Base> void polymorphicDefault(wb8<Base> wb8Var, gm6<? super String, ? extends t04<? extends Base>> gm6Var) {
            tje.a.polymorphicDefault(this, wb8Var, gm6Var);
        }

        @Override // defpackage.tje
        public <Base> void polymorphicDefaultDeserializer(wb8<Base> wb8Var, gm6<? super String, ? extends t04<? extends Base>> gm6Var) {
            t08.checkNotNullParameter(wb8Var, "baseClass");
            t08.checkNotNullParameter(gm6Var, "defaultDeserializerProvider");
            this.a.registerDefaultPolymorphicDeserializer(wb8Var, gm6Var, true);
        }

        @Override // defpackage.tje
        public <Base> void polymorphicDefaultSerializer(wb8<Base> wb8Var, gm6<? super Base, ? extends gie<? super Base>> gm6Var) {
            t08.checkNotNullParameter(wb8Var, "baseClass");
            t08.checkNotNullParameter(gm6Var, "defaultSerializerProvider");
            this.a.registerDefaultPolymorphicSerializer(wb8Var, gm6Var, true);
        }

        @Override // defpackage.tje
        public <T> void contextual(wb8<T> wb8Var, gm6<? super List<? extends tc8<?>>, ? extends tc8<?>> gm6Var) {
            t08.checkNotNullParameter(wb8Var, "kClass");
            t08.checkNotNullParameter(gm6Var, "provider");
            this.a.registerSerializer(wb8Var, new qy2.b(gm6Var), true);
        }
    }

    @dza
    public static final pje getEmptySerializersModule() {
        return a;
    }

    @qz3(level = uz3.WARNING, message = "Deprecated in the favour of 'EmptySerializersModule()'", replaceWith = @bkd(expression = "EmptySerializersModule()", imports = {}))
    public static /* synthetic */ void getEmptySerializersModule$annotations() {
    }

    @dza
    public static final pje overwriteWith(@dza pje pjeVar, @dza pje pjeVar2) {
        t08.checkNotNullParameter(pjeVar, "<this>");
        t08.checkNotNullParameter(pjeVar2, "other");
        qje qjeVar = new qje();
        qjeVar.include(pjeVar);
        pjeVar2.dumpTo(new a(qjeVar));
        return qjeVar.build();
    }

    @dza
    public static final pje plus(@dza pje pjeVar, @dza pje pjeVar2) {
        t08.checkNotNullParameter(pjeVar, "<this>");
        t08.checkNotNullParameter(pjeVar2, "other");
        qje qjeVar = new qje();
        qjeVar.include(pjeVar);
        qjeVar.include(pjeVar2);
        return qjeVar.build();
    }
}
