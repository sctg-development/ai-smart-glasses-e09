package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class me8 {

    public interface a {
        int get(int i);
    }

    public interface b {
        int get(String str);
    }

    public static void main(String[] strArr) {
        parseAttributes("{frame:22,\ntarget:'widget1',\neasing:'easeIn',\ncurveFit:'spline',\nprogress:0.3,\nalpha:0.2,\nelevation:0.7,\nrotationZ:23,\nrotationX:25.0,\nrotationY:27.0,\npivotX:15,\npivotY:17,\npivotTarget:'32',\npathRotate:23,\nscaleX:0.5,\nscaleY:0.7,\ntranslationX:5,\ntranslationY:7,\ntranslationZ:11,\n}");
    }

    private static qvg parse(String str, b bVar, a aVar) {
        qvg qvgVar = new qvg();
        try {
            sj1 sj1Var = tj1.parse(str);
            int size = sj1Var.size();
            for (int i = 0; i < size; i++) {
                qj1 qj1Var = (qj1) sj1Var.get(i);
                String strContent = qj1Var.content();
                pj1 value = qj1Var.getValue();
                int i2 = bVar.get(strContent);
                if (i2 == -1) {
                    System.err.println("unknown type " + strContent);
                } else {
                    int i3 = aVar.get(i2);
                    if (i3 == 1) {
                        qvgVar.add(i2, sj1Var.getBoolean(i));
                    } else if (i3 == 2) {
                        qvgVar.add(i2, value.getInt());
                        System.out.println("parse " + strContent + " INT_MASK > " + value.getInt());
                    } else if (i3 == 4) {
                        qvgVar.add(i2, value.getFloat());
                        System.out.println("parse " + strContent + " FLOAT_MASK > " + value.getFloat());
                    } else if (i3 == 8) {
                        qvgVar.add(i2, value.content());
                        System.out.println("parse " + strContent + " STRING_MASK > " + value.content());
                    }
                }
            }
        } catch (uj1 e) {
            e.printStackTrace();
        }
        return qvgVar;
    }

    public static qvg parseAttributes(String str) {
        return parse(str, new b() { // from class: ke8
            @Override // me8.b
            public final int get(String str2) {
                return svg.a.getId(str2);
            }
        }, new a() { // from class: le8
            @Override // me8.a
            public final int get(int i) {
                return svg.a.getType(i);
            }
        });
    }
}
