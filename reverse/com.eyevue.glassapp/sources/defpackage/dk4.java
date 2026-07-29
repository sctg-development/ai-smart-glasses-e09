package defpackage;

import androidx.appcompat.widget.SearchView;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class dk4 {
    public static final r98.a f = r98.a.of("ef");
    public static final r98.a g = r98.a.of(SearchView.t2, "v");
    public tw a;
    public uw b;
    public uw c;
    public uw d;
    public uw e;

    private void maybeParseInnerEffect(r98 r98Var, s99 s99Var) throws IOException {
        r98Var.beginObject();
        String strNextString = "";
        while (r98Var.hasNext()) {
            int iSelectName = r98Var.selectName(g);
            if (iSelectName == 0) {
                strNextString = r98Var.nextString();
            } else if (iSelectName == 1) {
                strNextString.hashCode();
                switch (strNextString) {
                    case "Distance":
                        this.d = kx.parseFloat(r98Var, s99Var);
                        break;
                    case "Opacity":
                        this.b = kx.parseFloat(r98Var, s99Var, false);
                        break;
                    case "Direction":
                        this.c = kx.parseFloat(r98Var, s99Var, false);
                        break;
                    case "Shadow Color":
                        this.a = kx.a(r98Var, s99Var);
                        break;
                    case "Softness":
                        this.e = kx.parseFloat(r98Var, s99Var);
                        break;
                    default:
                        r98Var.skipValue();
                        break;
                }
            } else {
                r98Var.skipName();
                r98Var.skipValue();
            }
        }
        r98Var.endObject();
    }

    @l1b
    public ck4 a(r98 r98Var, s99 s99Var) throws IOException {
        uw uwVar;
        uw uwVar2;
        uw uwVar3;
        uw uwVar4;
        while (r98Var.hasNext()) {
            if (r98Var.selectName(f) != 0) {
                r98Var.skipName();
                r98Var.skipValue();
            } else {
                r98Var.beginArray();
                while (r98Var.hasNext()) {
                    maybeParseInnerEffect(r98Var, s99Var);
                }
                r98Var.endArray();
            }
        }
        tw twVar = this.a;
        if (twVar == null || (uwVar = this.b) == null || (uwVar2 = this.c) == null || (uwVar3 = this.d) == null || (uwVar4 = this.e) == null) {
            return null;
        }
        return new ck4(twVar, uwVar, uwVar2, uwVar3, uwVar4);
    }
}
