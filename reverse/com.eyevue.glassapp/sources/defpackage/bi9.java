package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class bi9 {
    private bi9() {
    }

    public static wh9 a(r98 r98Var, s99 s99Var) throws IOException {
        r98Var.beginObject();
        wh9.a aVar = null;
        cx cxVarG = null;
        ww wwVarD = null;
        boolean zNextBoolean = false;
        while (r98Var.hasNext()) {
            String strNextName = r98Var.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "o":
                    wwVarD = kx.d(r98Var, s99Var);
                    break;
                case "pt":
                    cxVarG = kx.g(r98Var, s99Var);
                    break;
                case "inv":
                    zNextBoolean = r98Var.nextBoolean();
                    break;
                case "mode":
                    String strNextString = r98Var.nextString();
                    strNextString.hashCode();
                    switch (strNextString) {
                        case "a":
                            aVar = wh9.a.MASK_MODE_ADD;
                            break;
                        case "i":
                            s99Var.addWarning("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            aVar = wh9.a.MASK_MODE_INTERSECT;
                            break;
                        case "n":
                            aVar = wh9.a.MASK_MODE_NONE;
                            break;
                        case "s":
                            aVar = wh9.a.MASK_MODE_SUBTRACT;
                            break;
                        default:
                            v59.warning("Unknown mask mode " + strNextName + ". Defaulting to Add.");
                            aVar = wh9.a.MASK_MODE_ADD;
                            break;
                    }
                    break;
                default:
                    r98Var.skipValue();
                    break;
            }
        }
        r98Var.endObject();
        return new wh9(aVar, cxVarG, wwVarD, zNextBoolean);
    }
}
