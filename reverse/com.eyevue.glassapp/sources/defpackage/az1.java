package defpackage;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nSerialDescriptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SerialDescriptors.kt\nkotlinx/serialization/descriptors/ClassSerialDescriptorBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,366:1\n1#2:367\n*E\n"})
public final class az1 {

    @dza
    public final String a;
    public boolean b;

    @dza
    public List<? extends Annotation> c;

    @dza
    public final List<String> d;

    @dza
    public final Set<String> e;

    @dza
    public final List<hhe> f;

    @dza
    public final List<List<Annotation>> g;

    @dza
    public final List<Boolean> h;

    public az1(@dza String str) {
        t08.checkNotNullParameter(str, "serialName");
        this.a = str;
        this.c = t82.emptyList();
        this.d = new ArrayList();
        this.e = new HashSet();
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void element$default(az1 az1Var, String str, hhe hheVar, List list, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            list = t82.emptyList();
        }
        if ((i & 8) != 0) {
            z = false;
        }
        az1Var.element(str, hheVar, list, z);
    }

    @j65
    public static /* synthetic */ void getAnnotations$annotations() {
    }

    @j65
    @qz3(level = uz3.ERROR, message = "isNullable inside buildSerialDescriptor is deprecated. Please use SerialDescriptor.nullable extension on a builder result.")
    public static /* synthetic */ void isNullable$annotations() {
    }

    public final void element(@dza String str, @dza hhe hheVar, @dza List<? extends Annotation> list, boolean z) {
        t08.checkNotNullParameter(str, "elementName");
        t08.checkNotNullParameter(hheVar, "descriptor");
        t08.checkNotNullParameter(list, "annotations");
        if (this.e.add(str)) {
            this.d.add(str);
            this.f.add(hheVar);
            this.g.add(list);
            this.h.add(Boolean.valueOf(z));
            return;
        }
        throw new IllegalArgumentException(("Element with name '" + str + "' is already registered in " + this.a).toString());
    }

    @dza
    public final List<Annotation> getAnnotations() {
        return this.c;
    }

    @dza
    public final List<List<Annotation>> getElementAnnotations$kotlinx_serialization_core() {
        return this.g;
    }

    @dza
    public final List<hhe> getElementDescriptors$kotlinx_serialization_core() {
        return this.f;
    }

    @dza
    public final List<String> getElementNames$kotlinx_serialization_core() {
        return this.d;
    }

    @dza
    public final List<Boolean> getElementOptionality$kotlinx_serialization_core() {
        return this.h;
    }

    @dza
    public final String getSerialName() {
        return this.a;
    }

    public final boolean isNullable() {
        return this.b;
    }

    public final void setAnnotations(@dza List<? extends Annotation> list) {
        t08.checkNotNullParameter(list, "<set-?>");
        this.c = list;
    }

    public final void setNullable(boolean z) {
        this.b = z;
    }
}
