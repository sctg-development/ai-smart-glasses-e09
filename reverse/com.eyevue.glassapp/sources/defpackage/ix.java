package defpackage;

import android.graphics.PointF;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class ix {
    public static final r98.a a = r98.a.of("a", "p", w32.h, "rz", "r", "o", "so", "eo", "sk", "sa");
    public static final r98.a b = r98.a.of("k");

    private ix() {
    }

    private static boolean isAnchorPointIdentity(yw ywVar) {
        return ywVar == null || (ywVar.isStatic() && ywVar.getKeyframes().get(0).b.equals(0.0f, 0.0f));
    }

    private static boolean isPositionIdentity(jx<PointF, PointF> jxVar) {
        return jxVar == null || (!(jxVar instanceof dx) && jxVar.isStatic() && jxVar.getKeyframes().get(0).b.equals(0.0f, 0.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean isRotationIdentity(uw uwVar) {
        return uwVar == null || (uwVar.isStatic() && ((Float) ((pf8) uwVar.getKeyframes().get(0)).b).floatValue() == 0.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean isScaleIdentity(bx bxVar) {
        return bxVar == null || (bxVar.isStatic() && ((i4e) ((pf8) bxVar.getKeyframes().get(0)).b).equals(1.0f, 1.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean isSkewAngleIdentity(uw uwVar) {
        return uwVar == null || (uwVar.isStatic() && ((Float) ((pf8) uwVar.getKeyframes().get(0)).b).floatValue() == 0.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean isSkewIdentity(uw uwVar) {
        return uwVar == null || (uwVar.isStatic() && ((Float) ((pf8) uwVar.getKeyframes().get(0)).b).floatValue() == 0.0f);
    }

    public static hx parse(r98 r98Var, s99 s99Var) throws IOException {
        boolean z;
        boolean z2 = false;
        boolean z3 = r98Var.peek() == r98.b.BEGIN_OBJECT;
        if (z3) {
            r98Var.beginObject();
        }
        uw uwVar = null;
        yw ywVar = null;
        jx<PointF, PointF> jxVarA = null;
        bx bxVarF = null;
        uw uwVar2 = null;
        uw uwVar3 = null;
        ww wwVarD = null;
        uw uwVar4 = null;
        uw uwVar5 = null;
        while (r98Var.hasNext()) {
            switch (r98Var.selectName(a)) {
                case 0:
                    boolean z4 = z2;
                    r98Var.beginObject();
                    while (r98Var.hasNext()) {
                        if (r98Var.selectName(b) != 0) {
                            r98Var.skipName();
                            r98Var.skipValue();
                        } else {
                            ywVar = zw.parse(r98Var, s99Var);
                        }
                    }
                    r98Var.endObject();
                    z2 = z4;
                    continue;
                case 1:
                    jxVarA = zw.a(r98Var, s99Var);
                    continue;
                case 2:
                    bxVarF = kx.f(r98Var, s99Var);
                    continue;
                case 3:
                    s99Var.addWarning("Lottie doesn't support 3D layers.");
                    break;
                case 4:
                    break;
                case 5:
                    wwVarD = kx.d(r98Var, s99Var);
                    continue;
                case 6:
                    uwVar4 = kx.parseFloat(r98Var, s99Var, z2);
                    continue;
                case 7:
                    uwVar5 = kx.parseFloat(r98Var, s99Var, z2);
                    continue;
                case 8:
                    uwVar2 = kx.parseFloat(r98Var, s99Var, z2);
                    continue;
                case 9:
                    uwVar3 = kx.parseFloat(r98Var, s99Var, z2);
                    continue;
                default:
                    r98Var.skipName();
                    r98Var.skipValue();
                    continue;
            }
            uw uwVar6 = kx.parseFloat(r98Var, s99Var, z2);
            if (uwVar6.getKeyframes().isEmpty()) {
                uwVar6.getKeyframes().add(new pf8(s99Var, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(s99Var.getEndFrame())));
            } else {
                if (((pf8) uwVar6.getKeyframes().get(0)).b == 0) {
                    z = false;
                    uwVar6.getKeyframes().set(0, new pf8(s99Var, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(s99Var.getEndFrame())));
                }
                z2 = z;
                uwVar = uwVar6;
            }
            z = false;
            z2 = z;
            uwVar = uwVar6;
        }
        if (z3) {
            r98Var.endObject();
        }
        yw ywVar2 = isAnchorPointIdentity(ywVar) ? null : ywVar;
        jx<PointF, PointF> jxVar = isPositionIdentity(jxVarA) ? null : jxVarA;
        uw uwVar7 = isRotationIdentity(uwVar) ? null : uwVar;
        if (isScaleIdentity(bxVarF)) {
            bxVarF = null;
        }
        return new hx(ywVar2, jxVar, bxVarF, uwVar7, wwVarD, uwVar4, uwVar5, isSkewIdentity(uwVar2) ? null : uwVar2, isSkewAngleIdentity(uwVar3) ? null : uwVar3);
    }
}
