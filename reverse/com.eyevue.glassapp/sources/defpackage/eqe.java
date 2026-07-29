package defpackage;

import androidx.appcompat.widget.SearchView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public class eqe {
    public static final r98.a a = r98.a.of(SearchView.t2, "c", "w", "o", "lc", "lj", "ml", "hd", "d");
    public static final r98.a b = r98.a.of("n", "v");

    private eqe() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    public static dqe a(r98 r98Var, s99 s99Var) throws IOException {
        ArrayList arrayList = new ArrayList();
        float fNextDouble = 0.0f;
        boolean zNextBoolean = false;
        String strNextString = null;
        uw uwVar = null;
        tw twVarA = null;
        uw uwVar2 = null;
        dqe.b bVar = null;
        dqe.c cVar = null;
        ww wwVarD = null;
        while (r98Var.hasNext()) {
            switch (r98Var.selectName(a)) {
                case 0:
                    strNextString = r98Var.nextString();
                    break;
                case 1:
                    twVarA = kx.a(r98Var, s99Var);
                    break;
                case 2:
                    uwVar2 = kx.parseFloat(r98Var, s99Var);
                    break;
                case 3:
                    wwVarD = kx.d(r98Var, s99Var);
                    break;
                case 4:
                    bVar = dqe.b.values()[r98Var.nextInt() - 1];
                    break;
                case 5:
                    cVar = dqe.c.values()[r98Var.nextInt() - 1];
                    break;
                case 6:
                    fNextDouble = (float) r98Var.nextDouble();
                    break;
                case 7:
                    zNextBoolean = r98Var.nextBoolean();
                    break;
                case 8:
                    r98Var.beginArray();
                    while (r98Var.hasNext()) {
                        r98Var.beginObject();
                        String strNextString2 = null;
                        uw uwVar3 = null;
                        while (r98Var.hasNext()) {
                            int iSelectName = r98Var.selectName(b);
                            if (iSelectName == 0) {
                                strNextString2 = r98Var.nextString();
                            } else if (iSelectName != 1) {
                                r98Var.skipName();
                                r98Var.skipValue();
                            } else {
                                uwVar3 = kx.parseFloat(r98Var, s99Var);
                            }
                        }
                        r98Var.endObject();
                        strNextString2.hashCode();
                        switch (strNextString2) {
                            case "d":
                            case "g":
                                s99Var.setHasDashPattern(true);
                                arrayList.add(uwVar3);
                                break;
                            case "o":
                                uwVar = uwVar3;
                                break;
                        }
                    }
                    r98Var.endArray();
                    if (arrayList.size() == 1) {
                        arrayList.add((uw) arrayList.get(0));
                    }
                    break;
                default:
                    r98Var.skipValue();
                    break;
            }
        }
        return new dqe(strNextString, uwVar, arrayList, twVarA, wwVarD == null ? new ww(Collections.singletonList(new pf8(100))) : wwVarD, uwVar2, bVar, cVar, fNextDouble, zNextBoolean);
    }
}
