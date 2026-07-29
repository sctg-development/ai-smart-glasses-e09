package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nEnums.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Enums.kt\nkotlinx/serialization/internal/EnumDescriptor\n+ 2 Platform.kt\nkotlinx/serialization/internal/PlatformKt\n+ 3 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,148:1\n16#2:149\n160#3:150\n1797#4,3:151\n*S KotlinDebug\n*F\n+ 1 Enums.kt\nkotlinx/serialization/internal/EnumDescriptor\n*L\n28#1:149\n46#1:150\n46#1:151,3\n*E\n"})
@o1d
public final class ov4 extends ojc {

    @dza
    public final whe m;

    @dza
    public final kk8 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ov4(@dza final String str, final int i) {
        super(str, null, i, 2, null);
        t08.checkNotNullParameter(str, "name");
        this.m = whe.b.a;
        this.n = mm8.lazy(new dm6() { // from class: nv4
            @Override // defpackage.dm6
            public final Object invoke() {
                return ov4.elementDescriptors_delegate$lambda$0(i, str, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final hhe[] elementDescriptors_delegate$lambda$0(int i, String str, ov4 ov4Var) {
        hhe[] hheVarArr = new hhe[i];
        for (int i2 = 0; i2 < i; i2++) {
            hheVarArr[i2] = phe.buildSerialDescriptor$default(str + jo7.c + ov4Var.getElementName(i2), knf.d.a, new hhe[0], null, 8, null);
        }
        return hheVarArr;
    }

    private final hhe[] getElementDescriptors() {
        return (hhe[]) this.n.getValue();
    }

    @Override // defpackage.ojc
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof hhe)) {
            return false;
        }
        hhe hheVar = (hhe) obj;
        return hheVar.getKind() == whe.b.a && t08.areEqual(getSerialName(), hheVar.getSerialName()) && t08.areEqual(fhc.cachedSerialNames(this), fhc.cachedSerialNames(hheVar));
    }

    @Override // defpackage.ojc, defpackage.hhe
    @dza
    public hhe getElementDescriptor(int i) {
        return getElementDescriptors()[i];
    }

    @Override // defpackage.ojc, defpackage.hhe
    @dza
    public whe getKind() {
        return this.m;
    }

    @Override // defpackage.ojc
    public int hashCode() {
        int iHashCode = getSerialName().hashCode();
        Iterator<String> it = mhe.getElementNames(this).iterator();
        int iHashCode2 = 1;
        while (it.hasNext()) {
            int i = iHashCode2 * 31;
            String next = it.next();
            iHashCode2 = i + (next != null ? next.hashCode() : 0);
        }
        return (iHashCode * 31) + iHashCode2;
    }

    @Override // defpackage.ojc
    @dza
    public String toString() {
        return d92.joinToString$default(mhe.getElementNames(this), ", ", getSerialName() + '(', wja.d, 0, null, null, 56, null);
    }
}
