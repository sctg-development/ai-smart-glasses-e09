package defpackage;

import java.lang.annotation.Annotation;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nSerialDescriptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SerialDescriptors.kt\nkotlinx/serialization/descriptors/SerialDescriptorsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,366:1\n1#2:367\n*E\n"})
public final class phe {
    @dza
    public static final hhe PrimitiveSerialDescriptor(@dza String str, @dza ptc ptcVar) {
        t08.checkNotNullParameter(str, "serialName");
        t08.checkNotNullParameter(ptcVar, "kind");
        if (zlf.isBlank(str)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        return auc.PrimitiveDescriptorSafe(str, ptcVar);
    }

    @j65
    @dza
    public static final hhe SerialDescriptor(@dza String str, @dza hhe hheVar) {
        t08.checkNotNullParameter(str, "serialName");
        t08.checkNotNullParameter(hheVar, "original");
        if (zlf.isBlank(str)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        if (hheVar.getKind() instanceof ptc) {
            throw new IllegalArgumentException("For primitive descriptors please use 'PrimitiveSerialDescriptor' instead");
        }
        if (!t08.areEqual(str, hheVar.getSerialName())) {
            return new kyh(str, hheVar);
        }
        throw new IllegalArgumentException(("The name of the wrapped descriptor (" + str + ") cannot be the same as the name of the original descriptor (" + hheVar.getSerialName() + ')').toString());
    }

    @dza
    public static final hhe buildClassSerialDescriptor(@dza String str, @dza hhe[] hheVarArr, @dza gm6<? super az1, u1h> gm6Var) {
        t08.checkNotNullParameter(str, "serialName");
        t08.checkNotNullParameter(hheVarArr, "typeParameters");
        t08.checkNotNullParameter(gm6Var, "builderAction");
        if (zlf.isBlank(str)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        az1 az1Var = new az1(str);
        gm6Var.invoke(az1Var);
        return new lhe(str, knf.a.a, az1Var.getElementNames$kotlinx_serialization_core().size(), a80.toList(hheVarArr), az1Var);
    }

    public static /* synthetic */ hhe buildClassSerialDescriptor$default(String str, hhe[] hheVarArr, gm6 gm6Var, int i, Object obj) {
        if ((i & 4) != 0) {
            gm6Var = new gm6() { // from class: nhe
                @Override // defpackage.gm6
                public final Object invoke(Object obj2) {
                    return phe.buildClassSerialDescriptor$lambda$0((az1) obj2);
                }
            };
        }
        return buildClassSerialDescriptor(str, hheVarArr, gm6Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h buildClassSerialDescriptor$lambda$0(az1 az1Var) {
        t08.checkNotNullParameter(az1Var, "<this>");
        return u1h.a;
    }

    @uy7
    @dza
    public static final hhe buildSerialDescriptor(@dza String str, @dza whe wheVar, @dza hhe[] hheVarArr, @dza gm6<? super az1, u1h> gm6Var) {
        t08.checkNotNullParameter(str, "serialName");
        t08.checkNotNullParameter(wheVar, "kind");
        t08.checkNotNullParameter(hheVarArr, "typeParameters");
        t08.checkNotNullParameter(gm6Var, "builder");
        if (zlf.isBlank(str)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        if (t08.areEqual(wheVar, knf.a.a)) {
            throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
        }
        az1 az1Var = new az1(str);
        gm6Var.invoke(az1Var);
        return new lhe(str, wheVar, az1Var.getElementNames$kotlinx_serialization_core().size(), a80.toList(hheVarArr), az1Var);
    }

    public static /* synthetic */ hhe buildSerialDescriptor$default(String str, whe wheVar, hhe[] hheVarArr, gm6 gm6Var, int i, Object obj) {
        if ((i & 8) != 0) {
            gm6Var = new gm6() { // from class: ohe
                @Override // defpackage.gm6
                public final Object invoke(Object obj2) {
                    return phe.buildSerialDescriptor$lambda$6((az1) obj2);
                }
            };
        }
        return buildSerialDescriptor(str, wheVar, hheVarArr, gm6Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h buildSerialDescriptor$lambda$6(az1 az1Var) {
        t08.checkNotNullParameter(az1Var, "<this>");
        return u1h.a;
    }

    public static final /* synthetic */ <T> void element(az1 az1Var, String str, List<? extends Annotation> list, boolean z) {
        t08.checkNotNullParameter(az1Var, "<this>");
        t08.checkNotNullParameter(str, "elementName");
        t08.checkNotNullParameter(list, "annotations");
        t08.reifiedOperationMarker(6, "T");
        kd9.voidMagicApiCall("kotlinx.serialization.serializer.simple");
        az1Var.element(str, kje.serializer((uc8) null).getDescriptor(), list, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void element$default(az1 az1Var, String str, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            list = t82.emptyList();
        }
        if ((i & 4) != 0) {
            z = false;
        }
        t08.checkNotNullParameter(az1Var, "<this>");
        t08.checkNotNullParameter(str, "elementName");
        t08.checkNotNullParameter(list, "annotations");
        t08.reifiedOperationMarker(6, "T");
        kd9.voidMagicApiCall("kotlinx.serialization.serializer.simple");
        az1Var.element(str, kje.serializer((uc8) null).getDescriptor(), list, z);
    }

    @dza
    public static final hhe getNonNullOriginal(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "<this>");
        return hheVar instanceof ihe ? ((ihe) hheVar).getOriginal$kotlinx_serialization_core() : hheVar;
    }

    @j65
    public static /* synthetic */ void getNonNullOriginal$annotations(hhe hheVar) {
    }

    @dza
    public static final hhe getNullable(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "<this>");
        return hheVar.isNullable() ? hheVar : new ihe(hheVar);
    }

    public static /* synthetic */ void getNullable$annotations(hhe hheVar) {
    }

    @j65
    @dza
    public static final hhe listSerialDescriptor(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "elementDescriptor");
        return new m60(hheVar);
    }

    @j65
    @dza
    public static final hhe mapSerialDescriptor(@dza hhe hheVar, @dza hhe hheVar2) {
        t08.checkNotNullParameter(hheVar, "keyDescriptor");
        t08.checkNotNullParameter(hheVar2, "valueDescriptor");
        return new e57(hheVar, hheVar2);
    }

    public static final /* synthetic */ <T> hhe serialDescriptor() {
        t08.reifiedOperationMarker(6, "T");
        kd9.voidMagicApiCall("kotlinx.serialization.serializer.simple");
        return kje.serializer((uc8) null).getDescriptor();
    }

    @j65
    @dza
    public static final hhe setSerialDescriptor(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "elementDescriptor");
        return new l57(hheVar);
    }

    @j65
    public static final /* synthetic */ <T> hhe listSerialDescriptor() {
        t08.reifiedOperationMarker(6, "T");
        kd9.voidMagicApiCall("kotlinx.serialization.serializer.simple");
        return listSerialDescriptor(kje.serializer((uc8) null).getDescriptor());
    }

    @j65
    public static final /* synthetic */ <K, V> hhe mapSerialDescriptor() {
        t08.reifiedOperationMarker(6, "K");
        kd9.voidMagicApiCall("kotlinx.serialization.serializer.simple");
        hhe descriptor = kje.serializer((uc8) null).getDescriptor();
        t08.reifiedOperationMarker(6, b15.X4);
        kd9.voidMagicApiCall("kotlinx.serialization.serializer.simple");
        return mapSerialDescriptor(descriptor, kje.serializer((uc8) null).getDescriptor());
    }

    @dza
    public static final hhe serialDescriptor(@dza uc8 uc8Var) {
        t08.checkNotNullParameter(uc8Var, "type");
        return kje.serializer(uc8Var).getDescriptor();
    }

    @j65
    public static final /* synthetic */ <T> hhe setSerialDescriptor() {
        t08.reifiedOperationMarker(6, "T");
        kd9.voidMagicApiCall("kotlinx.serialization.serializer.simple");
        return setSerialDescriptor(kje.serializer((uc8) null).getDescriptor());
    }
}
