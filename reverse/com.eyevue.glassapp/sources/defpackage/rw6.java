package defpackage;

import androidx.appcompat.widget.SearchView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public class rw6 {
    public static final r98.a a = r98.a.of(SearchView.t2, "g", "o", "t", w32.h, "e", "w", "lc", "lj", "ml", "hd", "d");
    public static final r98.a b = r98.a.of("p", "k");
    public static final r98.a c = r98.a.of("n", "v");

    private rw6() {
    }

    public static pw6 a(r98 r98Var, s99 s99Var) throws IOException {
        ArrayList arrayList = new ArrayList();
        float fNextDouble = 0.0f;
        String strNextString = null;
        sw6 sw6Var = null;
        vw vwVarC = null;
        ax axVarE = null;
        ax axVarE2 = null;
        uw uwVar = null;
        dqe.b bVar = null;
        dqe.c cVar = null;
        uw uwVar2 = null;
        boolean zNextBoolean = false;
        ww wwVar = null;
        while (r98Var.hasNext()) {
            switch (r98Var.selectName(a)) {
                case 0:
                    strNextString = r98Var.nextString();
                    continue;
                case 1:
                    r98Var.beginObject();
                    int iNextInt = -1;
                    while (r98Var.hasNext()) {
                        int iSelectName = r98Var.selectName(b);
                        if (iSelectName == 0) {
                            iNextInt = r98Var.nextInt();
                        } else if (iSelectName != 1) {
                            r98Var.skipName();
                            r98Var.skipValue();
                        } else {
                            vwVarC = kx.c(r98Var, s99Var, iNextInt);
                        }
                        vwVarC = vwVarC;
                    }
                    r98Var.endObject();
                    break;
                case 2:
                    wwVar = kx.d(r98Var, s99Var);
                    continue;
                case 3:
                    sw6Var = r98Var.nextInt() == 1 ? sw6.LINEAR : sw6.RADIAL;
                    break;
                case 4:
                    axVarE = kx.e(r98Var, s99Var);
                    continue;
                case 5:
                    axVarE2 = kx.e(r98Var, s99Var);
                    continue;
                case 6:
                    uwVar = kx.parseFloat(r98Var, s99Var);
                    continue;
                case 7:
                    bVar = dqe.b.values()[r98Var.nextInt() - 1];
                    break;
                case 8:
                    cVar = dqe.c.values()[r98Var.nextInt() - 1];
                    break;
                case 9:
                    fNextDouble = (float) r98Var.nextDouble();
                    break;
                case 10:
                    zNextBoolean = r98Var.nextBoolean();
                    continue;
                case 11:
                    r98Var.beginArray();
                    while (r98Var.hasNext()) {
                        r98Var.beginObject();
                        String strNextString2 = null;
                        uw uwVar3 = null;
                        while (r98Var.hasNext()) {
                            int iSelectName2 = r98Var.selectName(c);
                            if (iSelectName2 != 0) {
                                uw uwVar4 = uwVar2;
                                if (iSelectName2 != 1) {
                                    r98Var.skipName();
                                    r98Var.skipValue();
                                } else {
                                    uwVar3 = kx.parseFloat(r98Var, s99Var);
                                }
                                uwVar2 = uwVar4;
                            } else {
                                strNextString2 = r98Var.nextString();
                            }
                        }
                        uw uwVar5 = uwVar2;
                        r98Var.endObject();
                        if (strNextString2.equals("o")) {
                            uwVar2 = uwVar3;
                        } else {
                            if (strNextString2.equals("d") || strNextString2.equals("g")) {
                                s99Var.setHasDashPattern(true);
                                arrayList.add(uwVar3);
                            }
                            uwVar2 = uwVar5;
                        }
                    }
                    uw uwVar6 = uwVar2;
                    r98Var.endArray();
                    if (arrayList.size() == 1) {
                        arrayList.add((uw) arrayList.get(0));
                    }
                    uwVar2 = uwVar6;
                    continue;
                default:
                    r98Var.skipName();
                    r98Var.skipValue();
                    continue;
            }
            strNextString = strNextString;
        }
        String str = strNextString;
        if (wwVar == null) {
            wwVar = new ww(Collections.singletonList(new pf8(100)));
        }
        return new pw6(str, sw6Var, vwVarC, wwVar, axVarE, axVarE2, uwVar, bVar, cVar, fNextDouble, arrayList, uwVar2, zNextBoolean);
    }
}
