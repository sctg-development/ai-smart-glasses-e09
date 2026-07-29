package defpackage;

import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nPluginGeneratedSerialDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PluginGeneratedSerialDescriptor.kt\nkotlinx/serialization/internal/PluginGeneratedSerialDescriptorKt\n+ 2 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,134:1\n160#2:135\n160#2:139\n1797#3,3:136\n1797#3,3:140\n*S KotlinDebug\n*F\n+ 1 PluginGeneratedSerialDescriptor.kt\nkotlinx/serialization/internal/PluginGeneratedSerialDescriptorKt\n*L\n128#1:135\n129#1:139\n128#1:136,3\n129#1:140,3\n*E\n"})
public final class pjc {
    public static final /* synthetic */ <SD extends hhe> boolean equalsImpl(SD sd, Object obj, gm6<? super SD, Boolean> gm6Var) {
        t08.checkNotNullParameter(sd, "<this>");
        t08.checkNotNullParameter(gm6Var, "typeParamsAreEqual");
        if (sd == obj) {
            return true;
        }
        t08.reifiedOperationMarker(3, "SD");
        if (!(obj instanceof hhe)) {
            return false;
        }
        hhe hheVar = (hhe) obj;
        if (!t08.areEqual(sd.getSerialName(), hheVar.getSerialName()) || !gm6Var.invoke(obj).booleanValue() || sd.getElementsCount() != hheVar.getElementsCount()) {
            return false;
        }
        int elementsCount = sd.getElementsCount();
        for (int i = 0; i < elementsCount; i++) {
            if (!t08.areEqual(sd.getElementDescriptor(i).getSerialName(), hheVar.getElementDescriptor(i).getSerialName()) || !t08.areEqual(sd.getElementDescriptor(i).getKind(), hheVar.getElementDescriptor(i).getKind())) {
                return false;
            }
        }
        return true;
    }

    public static final int hashCodeImpl(@dza hhe hheVar, @dza hhe[] hheVarArr) {
        t08.checkNotNullParameter(hheVar, "<this>");
        t08.checkNotNullParameter(hheVarArr, "typeParams");
        int iHashCode = (hheVar.getSerialName().hashCode() * 31) + Arrays.hashCode(hheVarArr);
        Iterable<hhe> elementDescriptors = mhe.getElementDescriptors(hheVar);
        Iterator<hhe> it = elementDescriptors.iterator();
        int iHashCode2 = 1;
        int i = 1;
        while (true) {
            int iHashCode3 = 0;
            if (!it.hasNext()) {
                break;
            }
            int i2 = i * 31;
            String serialName = it.next().getSerialName();
            if (serialName != null) {
                iHashCode3 = serialName.hashCode();
            }
            i = i2 + iHashCode3;
        }
        Iterator<hhe> it2 = elementDescriptors.iterator();
        while (it2.hasNext()) {
            int i3 = iHashCode2 * 31;
            whe kind = it2.next().getKind();
            iHashCode2 = i3 + (kind != null ? kind.hashCode() : 0);
        }
        return (((iHashCode * 31) + i) * 31) + iHashCode2;
    }
}
