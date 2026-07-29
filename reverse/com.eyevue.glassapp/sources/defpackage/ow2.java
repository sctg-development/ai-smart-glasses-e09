package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class ow2 {
    public static final r98.a a = r98.a.of("ty", "d");

    private ow2() {
    }

    @l1b
    public static nw2 a(r98 r98Var, s99 s99Var) throws IOException {
        nw2 nw2VarA;
        String strNextString;
        byte b = 1;
        r98Var.beginObject();
        int iNextInt = 2;
        while (true) {
            nw2VarA = null;
            if (!r98Var.hasNext()) {
                strNextString = null;
                break;
            }
            int iSelectName = r98Var.selectName(a);
            if (iSelectName == 0) {
                strNextString = r98Var.nextString();
                break;
            }
            if (iSelectName != 1) {
                r98Var.skipName();
                r98Var.skipValue();
            } else {
                iNextInt = r98Var.nextInt();
            }
        }
        if (strNextString == null) {
            return null;
        }
        switch (strNextString.hashCode()) {
            case 3239:
                b = !strNextString.equals("el") ? (byte) -1 : (byte) 0;
                break;
            case 3270:
                if (!strNextString.equals("fl")) {
                    b = -1;
                }
                break;
            case 3295:
                b = !strNextString.equals("gf") ? (byte) -1 : (byte) 2;
                break;
            case 3307:
                b = !strNextString.equals("gr") ? (byte) -1 : (byte) 3;
                break;
            case 3308:
                b = !strNextString.equals("gs") ? (byte) -1 : (byte) 4;
                break;
            case 3488:
                b = !strNextString.equals("mm") ? (byte) -1 : (byte) 5;
                break;
            case 3633:
                b = !strNextString.equals("rc") ? (byte) -1 : (byte) 6;
                break;
            case 3634:
                b = !strNextString.equals("rd") ? (byte) -1 : (byte) 7;
                break;
            case 3646:
                b = !strNextString.equals("rp") ? (byte) -1 : (byte) 8;
                break;
            case 3669:
                b = !strNextString.equals("sh") ? (byte) -1 : (byte) 9;
                break;
            case 3679:
                b = !strNextString.equals("sr") ? (byte) -1 : (byte) 10;
                break;
            case 3681:
                b = !strNextString.equals(u32.q) ? (byte) -1 : (byte) 11;
                break;
            case 3705:
                b = !strNextString.equals("tm") ? (byte) -1 : (byte) 12;
                break;
            case 3710:
                b = !strNextString.equals("tr") ? (byte) -1 : (byte) 13;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                nw2VarA = vx1.a(r98Var, s99Var, iNextInt);
                break;
            case 1:
                nw2VarA = tpe.a(r98Var, s99Var);
                break;
            case 2:
                nw2VarA = ow6.a(r98Var, s99Var);
                break;
            case 3:
                nw2VarA = vpe.a(r98Var, s99Var);
                break;
            case 4:
                nw2VarA = rw6.a(r98Var, s99Var);
                break;
            case 5:
                nw2VarA = nba.a(r98Var);
                s99Var.addWarning("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                break;
            case 6:
                nw2VarA = add.a(r98Var, s99Var);
                break;
            case 7:
                nw2VarA = rtd.a(r98Var, s99Var);
                break;
            case 8:
                nw2VarA = zjd.a(r98Var, s99Var);
                break;
            case 9:
                nw2VarA = cqe.a(r98Var, s99Var);
                break;
            case 10:
                nw2VarA = pmc.a(r98Var, s99Var, iNextInt);
                break;
            case 11:
                nw2VarA = eqe.a(r98Var, s99Var);
                break;
            case 12:
                nw2VarA = gqe.a(r98Var, s99Var);
                break;
            case 13:
                nw2VarA = ix.parse(r98Var, s99Var);
                break;
            default:
                v59.warning("Unknown shape type " + strNextString);
                break;
        }
        while (r98Var.hasNext()) {
            r98Var.skipValue();
        }
        r98Var.endObject();
        return nw2VarA;
    }
}
