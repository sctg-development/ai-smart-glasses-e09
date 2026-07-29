package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nInlineClassDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InlineClassDescriptor.kt\nkotlinx/serialization/internal/InlineClassDescriptor\n+ 2 PluginGeneratedSerialDescriptor.kt\nkotlinx/serialization/internal/PluginGeneratedSerialDescriptorKt\n*L\n1#1,44:1\n111#2,10:45\n*S KotlinDebug\n*F\n+ 1 InlineClassDescriptor.kt\nkotlinx/serialization/internal/InlineClassDescriptor\n*L\n22#1:45,10\n*E\n"})
@o1d
public final class lp7 extends ojc {
    public final boolean m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lp7(@dza String str, @dza oq6<?> oq6Var) {
        super(str, oq6Var, 1);
        t08.checkNotNullParameter(str, "name");
        t08.checkNotNullParameter(oq6Var, "generatedSerializer");
        this.m = true;
    }

    @Override // defpackage.ojc
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof lp7) {
            hhe hheVar = (hhe) obj;
            if (t08.areEqual(getSerialName(), hheVar.getSerialName())) {
                lp7 lp7Var = (lp7) obj;
                if (lp7Var.isInline() && Arrays.equals(getTypeParameterDescriptors$kotlinx_serialization_core(), lp7Var.getTypeParameterDescriptors$kotlinx_serialization_core()) && getElementsCount() == hheVar.getElementsCount()) {
                    int elementsCount = getElementsCount();
                    for (int i = 0; i < elementsCount; i++) {
                        if (t08.areEqual(getElementDescriptor(i).getSerialName(), hheVar.getElementDescriptor(i).getSerialName()) && t08.areEqual(getElementDescriptor(i).getKind(), hheVar.getElementDescriptor(i).getKind())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.ojc
    public int hashCode() {
        return super.hashCode() * 31;
    }

    @Override // defpackage.ojc, defpackage.hhe
    public boolean isInline() {
        return this.m;
    }
}
