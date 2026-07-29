package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nWriteMode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WriteMode.kt\nkotlinx/serialization/json/internal/WriteModeKt\n*L\n1#1,53:1\n36#1,9:54\n*S KotlinDebug\n*F\n+ 1 WriteMode.kt\nkotlinx/serialization/json/internal/WriteModeKt\n*L\n26#1:54,9\n*E\n"})
public final class ezh {
    @dza
    public static final hhe carrierDescriptor(@dza hhe hheVar, @dza pje pjeVar) {
        hhe hheVarCarrierDescriptor;
        t08.checkNotNullParameter(hheVar, "<this>");
        t08.checkNotNullParameter(pjeVar, "module");
        if (!t08.areEqual(hheVar.getKind(), whe.a.a)) {
            return hheVar.isInline() ? carrierDescriptor(hheVar.getElementDescriptor(0), pjeVar) : hheVar;
        }
        hhe contextualDescriptor = fx2.getContextualDescriptor(pjeVar, hheVar);
        return (contextualDescriptor == null || (hheVarCarrierDescriptor = carrierDescriptor(contextualDescriptor, pjeVar)) == null) ? hheVar : hheVarCarrierDescriptor;
    }

    public static final <T, R1 extends T, R2 extends T> T selectMapMode(@dza j78 j78Var, @dza hhe hheVar, @dza dm6<? extends R1> dm6Var, @dza dm6<? extends R2> dm6Var2) {
        t08.checkNotNullParameter(j78Var, "<this>");
        t08.checkNotNullParameter(hheVar, "mapDescriptor");
        t08.checkNotNullParameter(dm6Var, "ifMap");
        t08.checkNotNullParameter(dm6Var2, "ifList");
        hhe hheVarCarrierDescriptor = carrierDescriptor(hheVar.getElementDescriptor(0), j78Var.getSerializersModule());
        whe kind = hheVarCarrierDescriptor.getKind();
        if ((kind instanceof ptc) || t08.areEqual(kind, whe.b.a)) {
            return dm6Var.invoke();
        }
        if (j78Var.getConfiguration().getAllowStructuredMapKeys()) {
            return dm6Var2.invoke();
        }
        throw q88.InvalidKeyKindException(hheVarCarrierDescriptor);
    }

    @dza
    public static final dzh switchMode(@dza j78 j78Var, @dza hhe hheVar) {
        t08.checkNotNullParameter(j78Var, "<this>");
        t08.checkNotNullParameter(hheVar, ax4.g);
        whe kind = hheVar.getKind();
        if (kind instanceof dmc) {
            return dzh.POLY_OBJ;
        }
        if (t08.areEqual(kind, knf.b.a)) {
            return dzh.LIST;
        }
        if (!t08.areEqual(kind, knf.c.a)) {
            return dzh.OBJ;
        }
        hhe hheVarCarrierDescriptor = carrierDescriptor(hheVar.getElementDescriptor(0), j78Var.getSerializersModule());
        whe kind2 = hheVarCarrierDescriptor.getKind();
        if ((kind2 instanceof ptc) || t08.areEqual(kind2, whe.b.a)) {
            return dzh.MAP;
        }
        if (j78Var.getConfiguration().getAllowStructuredMapKeys()) {
            return dzh.LIST;
        }
        throw q88.InvalidKeyKindException(hheVarCarrierDescriptor);
    }
}
