package defpackage;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nPluginGeneratedSerialDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PluginGeneratedSerialDescriptor.kt\nkotlinx/serialization/internal/PluginGeneratedSerialDescriptor\n+ 2 Platform.kt\nkotlinx/serialization/internal/PlatformKt\n+ 3 PluginGeneratedSerialDescriptor.kt\nkotlinx/serialization/internal/PluginGeneratedSerialDescriptorKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,134:1\n16#2:135\n21#2:136\n16#2:137\n16#2:138\n111#3,10:139\n11165#4:149\n11500#4,3:150\n*S KotlinDebug\n*F\n+ 1 PluginGeneratedSerialDescriptor.kt\nkotlinx/serialization/internal/PluginGeneratedSerialDescriptor\n*L\n76#1:135\n79#1:136\n81#1:137\n82#1:138\n93#1:139,10\n40#1:149\n40#1:150,3\n*E\n"})
@o1d
public class ojc implements hhe, il1 {

    @dza
    public final String a;

    @k1b
    public final oq6<?> b;
    public final int c;
    public int d;

    @dza
    public final String[] e;

    @dza
    public final List<Annotation>[] f;

    @k1b
    public List<Annotation> g;

    @dza
    public final boolean[] h;

    @dza
    public Map<String, Integer> i;

    @dza
    public final kk8 j;

    @dza
    public final kk8 k;

    @dza
    public final kk8 l;

    public ojc(@dza String str, @k1b oq6<?> oq6Var, int i) {
        t08.checkNotNullParameter(str, "serialName");
        this.a = str;
        this.b = oq6Var;
        this.c = i;
        this.d = -1;
        String[] strArr = new String[i];
        for (int i2 = 0; i2 < i; i2++) {
            strArr[i2] = "[UNINITIALIZED]";
        }
        this.e = strArr;
        int i3 = this.c;
        this.f = new List[i3];
        this.h = new boolean[i3];
        this.i = pg9.emptyMap();
        mq8 mq8Var = mq8.PUBLICATION;
        this.j = mm8.lazy(mq8Var, new dm6() { // from class: ljc
            @Override // defpackage.dm6
            public final Object invoke() {
                return ojc.childSerializers_delegate$lambda$0(this.a);
            }
        });
        this.k = mm8.lazy(mq8Var, new dm6() { // from class: mjc
            @Override // defpackage.dm6
            public final Object invoke() {
                return ojc.typeParameterDescriptors_delegate$lambda$2(this.a);
            }
        });
        this.l = mm8.lazy(mq8Var, new dm6() { // from class: njc
            @Override // defpackage.dm6
            public final Object invoke() {
                return Integer.valueOf(ojc._hashCode_delegate$lambda$3(this.a));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int _hashCode_delegate$lambda$3(ojc ojcVar) {
        return pjc.hashCodeImpl(ojcVar, ojcVar.getTypeParameterDescriptors$kotlinx_serialization_core());
    }

    public static /* synthetic */ void addElement$default(ojc ojcVar, String str, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addElement");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        ojcVar.addElement(str, z);
    }

    private final Map<String, Integer> buildIndices() {
        HashMap map = new HashMap();
        int length = this.e.length;
        for (int i = 0; i < length; i++) {
            map.put(this.e[i], Integer.valueOf(i));
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final tc8[] childSerializers_delegate$lambda$0(ojc ojcVar) {
        tc8<?>[] tc8VarArrChildSerializers;
        oq6<?> oq6Var = ojcVar.b;
        return (oq6Var == null || (tc8VarArrChildSerializers = oq6Var.childSerializers()) == null) ? qjc.a : tc8VarArrChildSerializers;
    }

    private final tc8<?>[] getChildSerializers() {
        return (tc8[]) this.j.getValue();
    }

    private final int get_hashCode() {
        return ((Number) this.l.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence toString$lambda$6(ojc ojcVar, int i) {
        return ojcVar.getElementName(i) + ": " + ojcVar.getElementDescriptor(i).getSerialName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final hhe[] typeParameterDescriptors_delegate$lambda$2(ojc ojcVar) {
        ArrayList arrayList;
        tc8<?>[] tc8VarArrTypeParametersSerializers;
        oq6<?> oq6Var = ojcVar.b;
        if (oq6Var == null || (tc8VarArrTypeParametersSerializers = oq6Var.typeParametersSerializers()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(tc8VarArrTypeParametersSerializers.length);
            for (tc8<?> tc8Var : tc8VarArrTypeParametersSerializers) {
                arrayList.add(tc8Var.getDescriptor());
            }
        }
        return fhc.compactArray(arrayList);
    }

    public final void addElement(@dza String str, boolean z) {
        t08.checkNotNullParameter(str, "name");
        String[] strArr = this.e;
        int i = this.d + 1;
        this.d = i;
        strArr[i] = str;
        this.h[i] = z;
        this.f[i] = null;
        if (i == this.c - 1) {
            this.i = buildIndices();
        }
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ojc) {
            hhe hheVar = (hhe) obj;
            if (t08.areEqual(getSerialName(), hheVar.getSerialName()) && Arrays.equals(getTypeParameterDescriptors$kotlinx_serialization_core(), ((ojc) obj).getTypeParameterDescriptors$kotlinx_serialization_core()) && getElementsCount() == hheVar.getElementsCount()) {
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
        List<Annotation> list = this.g;
        return list == null ? t82.emptyList() : list;
    }

    @Override // defpackage.hhe
    @dza
    public List<Annotation> getElementAnnotations(int i) {
        List<Annotation> list = this.f[i];
        return list == null ? t82.emptyList() : list;
    }

    @Override // defpackage.hhe
    @dza
    public hhe getElementDescriptor(int i) {
        return getChildSerializers()[i].getDescriptor();
    }

    @Override // defpackage.hhe
    public int getElementIndex(@dza String str) {
        t08.checkNotNullParameter(str, "name");
        Integer num = this.i.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // defpackage.hhe
    @dza
    public String getElementName(int i) {
        return this.e[i];
    }

    @Override // defpackage.hhe
    public final int getElementsCount() {
        return this.c;
    }

    @Override // defpackage.hhe
    @dza
    public whe getKind() {
        return knf.a.a;
    }

    @Override // defpackage.hhe
    @dza
    public String getSerialName() {
        return this.a;
    }

    @Override // defpackage.il1
    @dza
    public Set<String> getSerialNames() {
        return this.i.keySet();
    }

    @dza
    public final hhe[] getTypeParameterDescriptors$kotlinx_serialization_core() {
        return (hhe[]) this.k.getValue();
    }

    public int hashCode() {
        return get_hashCode();
    }

    @Override // defpackage.hhe
    public boolean isElementOptional(int i) {
        return this.h[i];
    }

    @Override // defpackage.hhe
    public boolean isInline() {
        return hhe.a.isInline(this);
    }

    @Override // defpackage.hhe
    public boolean isNullable() {
        return hhe.a.isNullable(this);
    }

    public final void pushAnnotation(@dza Annotation annotation) {
        t08.checkNotNullParameter(annotation, aa7.c);
        List<Annotation> arrayList = this.f[this.d];
        if (arrayList == null) {
            arrayList = new ArrayList<>(1);
            this.f[this.d] = arrayList;
        }
        arrayList.add(annotation);
    }

    public final void pushClassAnnotation(@dza Annotation annotation) {
        t08.checkNotNullParameter(annotation, "a");
        if (this.g == null) {
            this.g = new ArrayList(1);
        }
        List<Annotation> list = this.g;
        t08.checkNotNull(list);
        list.add(annotation);
    }

    @dza
    public String toString() {
        return d92.joinToString$default(y6d.until(0, this.c), ", ", getSerialName() + '(', wja.d, 0, null, new gm6() { // from class: kjc
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return ojc.toString$lambda$6(this.a, ((Integer) obj).intValue());
            }
        }, 24, null);
    }

    public /* synthetic */ ojc(String str, oq6 oq6Var, int i, int i2, oo3 oo3Var) {
        this(str, (i2 & 2) != 0 ? null : oq6Var, i);
    }
}
