package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLayoutCoordinates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutCoordinates.kt\nandroidx/compose/ui/layout/LayoutCoordinatesKt\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,293:1\n71#2,16:294\n71#2,16:310\n71#2,16:326\n71#2,16:342\n49#2:358\n60#2:359\n49#2:360\n60#2:361\n*S KotlinDebug\n*F\n+ 1 LayoutCoordinates.kt\nandroidx/compose/ui/layout/LayoutCoordinatesKt\n*L\n223#1:294,16\n224#1:310,16\n225#1:326,16\n226#1:342,16\n242#1:358\n243#1:359\n250#1:360\n251#1:361\n*E\n"})
public final class si8 {
    @dza
    public static final ocd boundsInParent(@dza ri8 ri8Var) {
        ocd ocdVarLocalBoundingBoxOf$default;
        ri8 parentLayoutCoordinates = ri8Var.getParentLayoutCoordinates();
        return (parentLayoutCoordinates == null || (ocdVarLocalBoundingBoxOf$default = ri8.localBoundingBoxOf$default(parentLayoutCoordinates, ri8Var, false, 2, null)) == null) ? new ocd(0.0f, 0.0f, xu7.m5248getWidthimpl(ri8Var.mo1626getSizeYbymL2g()), xu7.m5247getHeightimpl(ri8Var.mo1626getSizeYbymL2g())) : ocdVarLocalBoundingBoxOf$default;
    }

    @dza
    public static final ocd boundsInRoot(@dza ri8 ri8Var) {
        return ri8.localBoundingBoxOf$default(findRootCoordinates(ri8Var), ri8Var, false, 2, null);
    }

    @dza
    public static final ocd boundsInWindow(@dza ri8 ri8Var) {
        ri8 ri8VarFindRootCoordinates = findRootCoordinates(ri8Var);
        float fM5248getWidthimpl = xu7.m5248getWidthimpl(ri8VarFindRootCoordinates.mo1626getSizeYbymL2g());
        float fM5247getHeightimpl = xu7.m5247getHeightimpl(ri8VarFindRootCoordinates.mo1626getSizeYbymL2g());
        ocd ocdVarBoundsInRoot = boundsInRoot(ri8Var);
        float left = ocdVarBoundsInRoot.getLeft();
        if (left < 0.0f) {
            left = 0.0f;
        }
        if (left > fM5248getWidthimpl) {
            left = fM5248getWidthimpl;
        }
        float top = ocdVarBoundsInRoot.getTop();
        if (top < 0.0f) {
            top = 0.0f;
        }
        if (top > fM5247getHeightimpl) {
            top = fM5247getHeightimpl;
        }
        float right = ocdVarBoundsInRoot.getRight();
        if (right < 0.0f) {
            right = 0.0f;
        }
        if (right <= fM5248getWidthimpl) {
            fM5248getWidthimpl = right;
        }
        float bottom = ocdVarBoundsInRoot.getBottom();
        float f = bottom >= 0.0f ? bottom : 0.0f;
        if (f <= fM5247getHeightimpl) {
            fM5247getHeightimpl = f;
        }
        if (left == fM5248getWidthimpl || top == fM5247getHeightimpl) {
            return ocd.e.getZero();
        }
        long jMo1631localToWindowMKHz9U = ri8VarFindRootCoordinates.mo1631localToWindowMKHz9U(oib.Offset(left, top));
        long jMo1631localToWindowMKHz9U2 = ri8VarFindRootCoordinates.mo1631localToWindowMKHz9U(oib.Offset(fM5248getWidthimpl, top));
        long jMo1631localToWindowMKHz9U3 = ri8VarFindRootCoordinates.mo1631localToWindowMKHz9U(oib.Offset(fM5248getWidthimpl, fM5247getHeightimpl));
        long jMo1631localToWindowMKHz9U4 = ri8VarFindRootCoordinates.mo1631localToWindowMKHz9U(oib.Offset(left, fM5247getHeightimpl));
        float fM2899getXimpl = kib.m2899getXimpl(jMo1631localToWindowMKHz9U);
        float fM2899getXimpl2 = kib.m2899getXimpl(jMo1631localToWindowMKHz9U2);
        float fM2899getXimpl3 = kib.m2899getXimpl(jMo1631localToWindowMKHz9U4);
        float fM2899getXimpl4 = kib.m2899getXimpl(jMo1631localToWindowMKHz9U3);
        float fMin = Math.min(fM2899getXimpl, Math.min(fM2899getXimpl2, Math.min(fM2899getXimpl3, fM2899getXimpl4)));
        float fMax = Math.max(fM2899getXimpl, Math.max(fM2899getXimpl2, Math.max(fM2899getXimpl3, fM2899getXimpl4)));
        float fM2900getYimpl = kib.m2900getYimpl(jMo1631localToWindowMKHz9U);
        float fM2900getYimpl2 = kib.m2900getYimpl(jMo1631localToWindowMKHz9U2);
        float fM2900getYimpl3 = kib.m2900getYimpl(jMo1631localToWindowMKHz9U4);
        float fM2900getYimpl4 = kib.m2900getYimpl(jMo1631localToWindowMKHz9U3);
        return new ocd(fMin, Math.min(fM2900getYimpl, Math.min(fM2900getYimpl2, Math.min(fM2900getYimpl3, fM2900getYimpl4))), fMax, Math.max(fM2900getYimpl, Math.max(fM2900getYimpl2, Math.max(fM2900getYimpl3, fM2900getYimpl4))));
    }

    @dza
    public static final ri8 findRootCoordinates(@dza ri8 ri8Var) {
        ri8 ri8Var2;
        ri8 parentLayoutCoordinates = ri8Var.getParentLayoutCoordinates();
        while (true) {
            ri8 ri8Var3 = parentLayoutCoordinates;
            ri8Var2 = ri8Var;
            ri8Var = ri8Var3;
            if (ri8Var == null) {
                break;
            }
            parentLayoutCoordinates = ri8Var.getParentLayoutCoordinates();
        }
        nxa nxaVar = ri8Var2 instanceof nxa ? (nxa) ri8Var2 : null;
        if (nxaVar == null) {
            return ri8Var2;
        }
        nxa wrappedBy$ui_release = nxaVar.getWrappedBy$ui_release();
        while (true) {
            nxa nxaVar2 = wrappedBy$ui_release;
            nxa nxaVar3 = nxaVar;
            nxaVar = nxaVar2;
            if (nxaVar == null) {
                return nxaVar3;
            }
            wrappedBy$ui_release = nxaVar.getWrappedBy$ui_release();
        }
    }

    public static final long positionInParent(@dza ri8 ri8Var) {
        ri8 parentLayoutCoordinates = ri8Var.getParentLayoutCoordinates();
        return parentLayoutCoordinates != null ? parentLayoutCoordinates.mo1627localPositionOfR5De75A(ri8Var, kib.b.m2915getZeroF1C5BW0()) : kib.b.m2915getZeroF1C5BW0();
    }

    public static final long positionInRoot(@dza ri8 ri8Var) {
        return ri8Var.mo1629localToRootMKHz9U(kib.b.m2915getZeroF1C5BW0());
    }

    public static final long positionInWindow(@dza ri8 ri8Var) {
        return ri8Var.mo1631localToWindowMKHz9U(kib.b.m2915getZeroF1C5BW0());
    }

    public static final long positionOnScreen(@dza ri8 ri8Var) {
        return ri8Var.mo1630localToScreenMKHz9U(kib.b.m2915getZeroF1C5BW0());
    }
}
