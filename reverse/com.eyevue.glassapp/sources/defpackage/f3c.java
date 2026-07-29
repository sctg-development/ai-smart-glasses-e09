package defpackage;

import com.blankj.utilcode.util.f;

/* JADX INFO: loaded from: classes.dex */
public final class f3c {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[c3c.a.values().length];
            try {
                iArr[c3c.a.Move.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c3c.a.Line.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c3c.a.Quadratic.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[c3c.a.Conic.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[c3c.a.Cubic.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[c3c.a.Close.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[c3c.a.Done.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            a = iArr;
        }
    }

    public static final void addSvg(@dza w1c w1cVar, @dza String str) {
        new y2c().parsePathString(str).toPath(w1cVar);
    }

    private static final String command(c3c.a aVar, c3c.a aVar2) {
        if (aVar == aVar2) {
            return f.z;
        }
        int i = a.a[aVar.ordinal()];
        if (i == 1) {
            return "M";
        }
        if (i == 2) {
            return "L";
        }
        if (i == 3) {
            return "Q";
        }
        if (i != 5) {
            return i != 6 ? "" : "Z";
        }
        return "C";
    }

    @dza
    public static final String toSvg(@dza w1c w1cVar, boolean z) {
        StringBuilder sb = new StringBuilder();
        ocd bounds = w1cVar.getBounds();
        if (z) {
            sb.append("<svg xmlns=\"http://www.w3.org/2000/svg\" ");
            sb.append("viewBox=\"" + bounds.getLeft() + ' ' + bounds.getTop() + ' ' + bounds.getWidth() + ' ' + bounds.getHeight() + "\">");
            t08.checkNotNullExpressionValue(sb, "append(value)");
            sb.append('\n');
            t08.checkNotNullExpressionValue(sb, "append('\\n')");
        }
        j2c it = w1cVar.iterator();
        float[] fArr = new float[8];
        c3c.a aVar = c3c.a.Done;
        if (it.hasNext()) {
            if (z) {
                if (c2c.m976equalsimpl0(w1cVar.mo781getFillTypeRgk1Os(), c2c.b.m980getEvenOddRgk1Os())) {
                    sb.append("  <path fill-rule=\"evenodd\" d=\"");
                } else {
                    sb.append("  <path d=\"");
                }
            }
            while (it.hasNext()) {
                c3c.a aVarNext$default = j2c.next$default(it, fArr, 0, 2, null);
                switch (a.a[aVarNext$default.ordinal()]) {
                    case 1:
                        sb.append(command(c3c.a.Move, aVar) + fArr[0] + ' ' + fArr[1]);
                        break;
                    case 2:
                        sb.append(command(c3c.a.Line, aVar) + fArr[2] + ' ' + fArr[3]);
                        break;
                    case 3:
                        sb.append(command(c3c.a.Quadratic, aVar));
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(fArr[2]);
                        sb2.append(' ');
                        sb2.append(fArr[3]);
                        sb2.append(' ');
                        sb2.append(fArr[4]);
                        sb2.append(' ');
                        sb2.append(fArr[5]);
                        sb.append(sb2.toString());
                        break;
                    case 4:
                    case 7:
                        continue;
                    case 5:
                        sb.append(command(c3c.a.Cubic, aVar));
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(fArr[2]);
                        sb3.append(' ');
                        sb3.append(fArr[3]);
                        sb3.append(' ');
                        sb.append(sb3.toString());
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(fArr[4]);
                        sb4.append(' ');
                        sb4.append(fArr[5]);
                        sb4.append(' ');
                        sb.append(sb4.toString());
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append(fArr[6]);
                        sb5.append(' ');
                        sb5.append(fArr[7]);
                        sb.append(sb5.toString());
                        break;
                    case 6:
                        sb.append(command(c3c.a.Close, aVar));
                        break;
                }
                aVar = aVarNext$default;
            }
            if (z) {
                sb.append("\"/>");
                t08.checkNotNullExpressionValue(sb, "append(value)");
                sb.append('\n');
                t08.checkNotNullExpressionValue(sb, "append('\\n')");
            }
        }
        if (z) {
            sb.append("</svg>");
            t08.checkNotNullExpressionValue(sb, "append(value)");
            sb.append('\n');
            t08.checkNotNullExpressionValue(sb, "append('\\n')");
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public static /* synthetic */ String toSvg$default(w1c w1cVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return toSvg(w1cVar, z);
    }
}
