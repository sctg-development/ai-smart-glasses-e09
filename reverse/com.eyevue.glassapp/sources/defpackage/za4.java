package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class za4 implements vah<ya4> {
    public static final za4 a = new za4();
    public static final r98.a b = r98.a.of("t", "f", w32.h, "j", "tr", "lh", "ls", "fc", "sc", "sw", "of");

    private za4() {
    }

    @Override // defpackage.vah
    public ya4 parse(r98 r98Var, float f) throws IOException {
        ya4.a aVar = ya4.a.CENTER;
        r98Var.beginObject();
        ya4.a aVar2 = aVar;
        String strNextString = null;
        String strNextString2 = null;
        float fNextDouble = 0.0f;
        float fNextDouble2 = 0.0f;
        float fNextDouble3 = 0.0f;
        float fNextDouble4 = 0.0f;
        int iNextInt = 0;
        int iA = 0;
        int iA2 = 0;
        boolean zNextBoolean = true;
        while (r98Var.hasNext()) {
            switch (r98Var.selectName(b)) {
                case 0:
                    strNextString = r98Var.nextString();
                    break;
                case 1:
                    strNextString2 = r98Var.nextString();
                    break;
                case 2:
                    fNextDouble = (float) r98Var.nextDouble();
                    break;
                case 3:
                    int iNextInt2 = r98Var.nextInt();
                    aVar2 = ya4.a.CENTER;
                    if (iNextInt2 <= aVar2.ordinal() && iNextInt2 >= 0) {
                        aVar2 = ya4.a.values()[iNextInt2];
                    }
                    break;
                case 4:
                    iNextInt = r98Var.nextInt();
                    break;
                case 5:
                    fNextDouble2 = (float) r98Var.nextDouble();
                    break;
                case 6:
                    fNextDouble3 = (float) r98Var.nextDouble();
                    break;
                case 7:
                    iA = ha8.a(r98Var);
                    break;
                case 8:
                    iA2 = ha8.a(r98Var);
                    break;
                case 9:
                    fNextDouble4 = (float) r98Var.nextDouble();
                    break;
                case 10:
                    zNextBoolean = r98Var.nextBoolean();
                    break;
                default:
                    r98Var.skipName();
                    r98Var.skipValue();
                    break;
            }
        }
        r98Var.endObject();
        return new ya4(strNextString, strNextString2, fNextDouble, aVar2, iNextInt, fNextDouble2, fNextDouble3, iA, iA2, fNextDouble4, zNextBoolean);
    }
}
