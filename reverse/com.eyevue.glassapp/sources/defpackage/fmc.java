package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nPolymorphicModuleBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PolymorphicModuleBuilder.kt\nkotlinx/serialization/modules/PolymorphicModuleBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n*L\n1#1,119:1\n1863#2:120\n1864#2:122\n78#3:121\n*S KotlinDebug\n*F\n+ 1 PolymorphicModuleBuilder.kt\nkotlinx/serialization/modules/PolymorphicModuleBuilder\n*L\n88#1:120\n88#1:122\n92#1:121\n*E\n"})
public final class fmc<Base> {

    @dza
    public final wb8<Base> a;

    @k1b
    public final tc8<Base> b;

    @dza
    public final List<zvb<wb8<? extends Base>, tc8<? extends Base>>> c;

    @k1b
    public gm6<? super Base, ? extends gie<? super Base>> d;

    @k1b
    public gm6<? super String, ? extends t04<? extends Base>> e;

    @o1d
    public fmc(@dza wb8<Base> wb8Var, @k1b tc8<Base> tc8Var) {
        t08.checkNotNullParameter(wb8Var, "baseClass");
        this.a = wb8Var;
        this.b = tc8Var;
        this.c = new ArrayList();
    }

    @o1d
    public final void buildTo(@dza qje qjeVar) {
        t08.checkNotNullParameter(qjeVar, "builder");
        tc8<Base> tc8Var = this.b;
        if (tc8Var != null) {
            wb8<Base> wb8Var = this.a;
            qje.registerPolymorphicSerializer$default(qjeVar, wb8Var, wb8Var, tc8Var, false, 8, null);
        }
        Iterator<T> it = this.c.iterator();
        while (it.hasNext()) {
            zvb zvbVar = (zvb) it.next();
            wb8 wb8Var2 = (wb8) zvbVar.component1();
            tc8 tc8Var2 = (tc8) zvbVar.component2();
            wb8<Base> wb8Var3 = this.a;
            t08.checkNotNull(wb8Var2, "null cannot be cast to non-null type kotlin.reflect.KClass<Base of kotlinx.serialization.modules.PolymorphicModuleBuilder>");
            t08.checkNotNull(tc8Var2, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            qje.registerPolymorphicSerializer$default(qjeVar, wb8Var3, wb8Var2, tc8Var2, false, 8, null);
        }
        gm6<? super Base, ? extends gie<? super Base>> gm6Var = this.d;
        if (gm6Var != null) {
            qjeVar.registerDefaultPolymorphicSerializer(this.a, gm6Var, false);
        }
        gm6<? super String, ? extends t04<? extends Base>> gm6Var2 = this.e;
        if (gm6Var2 != null) {
            qjeVar.registerDefaultPolymorphicDeserializer(this.a, gm6Var2, false);
        }
    }

    @qz3(level = uz3.WARNING, message = "Deprecated in favor of function with more precise name: defaultDeserializer", replaceWith = @bkd(expression = "defaultDeserializer(defaultSerializerProvider)", imports = {}))
    /* JADX INFO: renamed from: default, reason: not valid java name */
    public final void m1846default(@dza gm6<? super String, ? extends t04<? extends Base>> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "defaultSerializerProvider");
        defaultDeserializer(gm6Var);
    }

    public final void defaultDeserializer(@dza gm6<? super String, ? extends t04<? extends Base>> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "defaultDeserializerProvider");
        if (this.e == null) {
            this.e = gm6Var;
            return;
        }
        throw new IllegalArgumentException(("Default deserializer provider is already registered for class " + this.a + ": " + this.e).toString());
    }

    public final <T extends Base> void subclass(@dza wb8<T> wb8Var, @dza tc8<T> tc8Var) {
        t08.checkNotNullParameter(wb8Var, "subclass");
        t08.checkNotNullParameter(tc8Var, "serializer");
        this.c.add(rtg.to(wb8Var, tc8Var));
    }

    public /* synthetic */ fmc(wb8 wb8Var, tc8 tc8Var, int i, oo3 oo3Var) {
        this(wb8Var, (i & 2) != 0 ? null : tc8Var);
    }
}
