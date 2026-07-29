package defpackage;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nSerialDescriptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SerialDescriptors.kt\nkotlinx/serialization/descriptors/SerialDescriptorImpl\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Platform.kt\nkotlinx/serialization/internal/PlatformKt\n+ 5 PluginGeneratedSerialDescriptor.kt\nkotlinx/serialization/internal/PluginGeneratedSerialDescriptorKt\n*L\n1#1,366:1\n37#2,2:367\n37#2,2:369\n1557#3:371\n1628#3,3:372\n16#4:375\n16#4:376\n16#4:377\n21#4:378\n111#5,10:379\n*S KotlinDebug\n*F\n+ 1 SerialDescriptors.kt\nkotlinx/serialization/descriptors/SerialDescriptorImpl\n*L\n336#1:367,2\n338#1:369,2\n340#1:371\n340#1:372,3\n344#1:375\n346#1:376\n347#1:377\n348#1:378\n351#1:379,10\n*E\n"})
public final class lhe implements hhe, il1 {

    @dza
    public final String a;

    @dza
    public final whe b;
    public final int c;

    @dza
    public final List<Annotation> d;

    @dza
    public final Set<String> e;

    @dza
    public final String[] f;

    @dza
    public final hhe[] g;

    @dza
    public final List<Annotation>[] h;

    @dza
    public final boolean[] i;

    @dza
    public final Map<String, Integer> j;

    @dza
    public final hhe[] k;

    @dza
    public final kk8 l;

    public lhe(@dza String str, @dza whe wheVar, int i, @dza List<? extends hhe> list, @dza az1 az1Var) {
        t08.checkNotNullParameter(str, "serialName");
        t08.checkNotNullParameter(wheVar, "kind");
        t08.checkNotNullParameter(list, "typeParameters");
        t08.checkNotNullParameter(az1Var, "builder");
        this.a = str;
        this.b = wheVar;
        this.c = i;
        this.d = az1Var.getAnnotations();
        this.e = d92.toHashSet(az1Var.getElementNames$kotlinx_serialization_core());
        String[] strArr = (String[]) az1Var.getElementNames$kotlinx_serialization_core().toArray(new String[0]);
        this.f = strArr;
        this.g = fhc.compactArray(az1Var.getElementDescriptors$kotlinx_serialization_core());
        this.h = (List[]) az1Var.getElementAnnotations$kotlinx_serialization_core().toArray(new List[0]);
        this.i = d92.toBooleanArray(az1Var.getElementOptionality$kotlinx_serialization_core());
        Iterable<zn7> iterableWithIndex = a80.withIndex(strArr);
        ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(iterableWithIndex, 10));
        for (zn7 zn7Var : iterableWithIndex) {
            arrayList.add(rtg.to(zn7Var.getValue(), Integer.valueOf(zn7Var.getIndex())));
        }
        this.j = pg9.toMap(arrayList);
        this.k = fhc.compactArray(list);
        this.l = mm8.lazy(new dm6() { // from class: jhe
            @Override // defpackage.dm6
            public final Object invoke() {
                return Integer.valueOf(lhe._hashCode_delegate$lambda$1(this.a));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int _hashCode_delegate$lambda$1(lhe lheVar) {
        return pjc.hashCodeImpl(lheVar, lheVar.k);
    }

    private final int get_hashCode() {
        return ((Number) this.l.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence toString$lambda$3(lhe lheVar, int i) {
        return lheVar.getElementName(i) + ": " + lheVar.getElementDescriptor(i).getSerialName();
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof lhe) {
            hhe hheVar = (hhe) obj;
            if (t08.areEqual(getSerialName(), hheVar.getSerialName()) && Arrays.equals(this.k, ((lhe) obj).k) && getElementsCount() == hheVar.getElementsCount()) {
                int elementsCount = getElementsCount();
                for (int i = 0; i < elementsCount; i++) {
                    if (t08.areEqual(getElementDescriptor(i).getSerialName(), hheVar.getElementDescriptor(i).getSerialName()) && t08.areEqual(getElementDescriptor(i).getKind(), hheVar.getElementDescriptor(i).getKind())) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.hhe
    @dza
    public List<Annotation> getAnnotations() {
        return this.d;
    }

    @Override // defpackage.hhe
    @dza
    public List<Annotation> getElementAnnotations(int i) {
        return this.h[i];
    }

    @Override // defpackage.hhe
    @dza
    public hhe getElementDescriptor(int i) {
        return this.g[i];
    }

    @Override // defpackage.hhe
    public int getElementIndex(@dza String str) {
        t08.checkNotNullParameter(str, "name");
        Integer num = this.j.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // defpackage.hhe
    @dza
    public String getElementName(int i) {
        return this.f[i];
    }

    @Override // defpackage.hhe
    public int getElementsCount() {
        return this.c;
    }

    @Override // defpackage.hhe
    @dza
    public whe getKind() {
        return this.b;
    }

    @Override // defpackage.hhe
    @dza
    public String getSerialName() {
        return this.a;
    }

    @Override // defpackage.il1
    @dza
    public Set<String> getSerialNames() {
        return this.e;
    }

    public int hashCode() {
        return get_hashCode();
    }

    @Override // defpackage.hhe
    public boolean isElementOptional(int i) {
        return this.i[i];
    }

    @Override // defpackage.hhe
    public boolean isInline() {
        return hhe.a.isInline(this);
    }

    @Override // defpackage.hhe
    public boolean isNullable() {
        return hhe.a.isNullable(this);
    }

    @dza
    public String toString() {
        return d92.joinToString$default(y6d.until(0, getElementsCount()), ", ", getSerialName() + '(', wja.d, 0, null, new gm6() { // from class: khe
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return lhe.toString$lambda$3(this.a, ((Integer) obj).intValue());
            }
        }, 24, null);
    }
}
