package defpackage;

import com.blankj.utilcode.util.f;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class lrh {
    public static final boolean u = true;
    public static float v = Float.NaN;
    public iu2 a;
    public int b;
    public int c;
    public int d;
    public int e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public int r;
    public final HashMap<String, qd3> s;
    public String t;

    public lrh() {
        this.a = null;
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.f = Float.NaN;
        this.g = Float.NaN;
        this.h = Float.NaN;
        this.i = Float.NaN;
        this.j = Float.NaN;
        this.k = Float.NaN;
        this.l = Float.NaN;
        this.m = Float.NaN;
        this.n = Float.NaN;
        this.o = Float.NaN;
        this.p = Float.NaN;
        this.q = Float.NaN;
        this.r = 0;
        this.s = new HashMap<>();
        this.t = null;
    }

    private static void add(StringBuilder sb, String str, int i) {
        sb.append(str);
        sb.append(": ");
        sb.append(i);
        sb.append(",\n");
    }

    public static void interpolate(int i, int i2, lrh lrhVar, lrh lrhVar2, lrh lrhVar3, iog iogVar, float f) {
        int i3;
        float f2;
        int i4;
        int i5;
        int i6;
        float f3;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        float f4 = 100.0f * f;
        int i12 = (int) f4;
        int i13 = lrhVar2.b;
        int i14 = lrhVar2.c;
        int i15 = lrhVar3.b;
        int i16 = lrhVar3.c;
        int i17 = lrhVar2.d - i13;
        int i18 = lrhVar2.e - i14;
        int i19 = lrhVar3.d - i15;
        int i20 = lrhVar3.e - i16;
        float f5 = lrhVar2.p;
        float f6 = lrhVar3.p;
        if (lrhVar2.r == 8) {
            i14 = (int) (i14 - (i20 / 2.0f));
            i5 = (int) (i13 - (i19 / 2.0f));
            if (Float.isNaN(f5)) {
                i4 = i20;
                i3 = i19;
                f2 = 0.0f;
            } else {
                f2 = f5;
                i3 = i19;
                i4 = i20;
            }
        } else {
            i3 = i17;
            f2 = f5;
            i4 = i18;
            i5 = i13;
        }
        if (lrhVar3.r == 8) {
            i15 = (int) (i15 - (i3 / 2.0f));
            i16 = (int) (i16 - (i4 / 2.0f));
            i19 = i3;
            i20 = i4;
            if (Float.isNaN(f6)) {
                f6 = 0.0f;
            }
        }
        if (Float.isNaN(f2) && !Float.isNaN(f6)) {
            f2 = 1.0f;
        }
        if (!Float.isNaN(f2) && Float.isNaN(f6)) {
            f6 = 1.0f;
        }
        float f7 = lrhVar2.r == 4 ? 0.0f : f2;
        float f8 = lrhVar3.r == 4 ? 0.0f : f6;
        if (lrhVar.a == null || !iogVar.hasPositionKeyframes()) {
            i6 = i14;
            f3 = f;
            i7 = i5;
            i8 = i15;
        } else {
            iog.a aVarFindPreviousPosition = iogVar.findPreviousPosition(lrhVar.a.o, i12);
            i6 = i14;
            iog.a aVarFindNextPosition = iogVar.findNextPosition(lrhVar.a.o, i12);
            if (aVarFindPreviousPosition == aVarFindNextPosition) {
                aVarFindNextPosition = null;
            }
            if (aVarFindPreviousPosition != null) {
                i5 = (int) (aVarFindPreviousPosition.d * i);
                i9 = i2;
                i6 = (int) (aVarFindPreviousPosition.e * i9);
                i10 = aVarFindPreviousPosition.a;
            } else {
                i9 = i2;
                i10 = 0;
            }
            i7 = i5;
            if (aVarFindNextPosition != null) {
                i8 = (int) (aVarFindNextPosition.d * i);
                i16 = (int) (aVarFindNextPosition.e * i9);
                i11 = aVarFindNextPosition.a;
            } else {
                i11 = 100;
                i8 = i15;
            }
            f3 = (f4 - i10) / (i11 - i10);
        }
        int i21 = i6;
        lrhVar.a = lrhVar2.a;
        int i22 = (int) (i7 + ((i8 - i7) * f3));
        lrhVar.b = i22;
        int i23 = (int) (i21 + (f3 * (i16 - i21)));
        lrhVar.c = i23;
        float f9 = 1.0f - f;
        lrhVar.d = i22 + ((int) ((i3 * f9) + (i19 * f)));
        lrhVar.e = i23 + ((int) ((f9 * i4) + (i20 * f)));
        lrhVar.f = interpolate(lrhVar2.f, lrhVar3.f, 0.5f, f);
        lrhVar.g = interpolate(lrhVar2.g, lrhVar3.g, 0.5f, f);
        lrhVar.h = interpolate(lrhVar2.h, lrhVar3.h, 0.0f, f);
        lrhVar.i = interpolate(lrhVar2.i, lrhVar3.i, 0.0f, f);
        lrhVar.j = interpolate(lrhVar2.j, lrhVar3.j, 0.0f, f);
        lrhVar.n = interpolate(lrhVar2.n, lrhVar3.n, 1.0f, f);
        lrhVar.o = interpolate(lrhVar2.o, lrhVar3.o, 1.0f, f);
        lrhVar.k = interpolate(lrhVar2.k, lrhVar3.k, 0.0f, f);
        lrhVar.l = interpolate(lrhVar2.l, lrhVar3.l, 0.0f, f);
        lrhVar.m = interpolate(lrhVar2.m, lrhVar3.m, 0.0f, f);
        lrhVar.p = interpolate(f7, f8, 1.0f, f);
        Set<String> setKeySet = lrhVar3.s.keySet();
        lrhVar.s.clear();
        for (String str : setKeySet) {
            if (lrhVar2.s.containsKey(str)) {
                qd3 qd3Var = lrhVar2.s.get(str);
                qd3 qd3Var2 = lrhVar3.s.get(str);
                qd3 qd3Var3 = new qd3(qd3Var);
                lrhVar.s.put(str, qd3Var3);
                if (qd3Var.numberOfInterpolatedValues() == 1) {
                    qd3Var3.setValue(Float.valueOf(interpolate(qd3Var.getValueToInterpolate(), qd3Var2.getValueToInterpolate(), 0.0f, f)));
                } else {
                    int iNumberOfInterpolatedValues = qd3Var.numberOfInterpolatedValues();
                    float[] fArr = new float[iNumberOfInterpolatedValues];
                    float[] fArr2 = new float[iNumberOfInterpolatedValues];
                    qd3Var.getValuesToInterpolate(fArr);
                    qd3Var2.getValuesToInterpolate(fArr2);
                    for (int i24 = 0; i24 < iNumberOfInterpolatedValues; i24++) {
                        fArr[i24] = interpolate(fArr[i24], fArr2[i24], 0.0f, f);
                        qd3Var3.setValue(fArr);
                    }
                }
            }
        }
    }

    private void serializeAnchor(StringBuilder sb, cu2.b bVar) {
        cu2 anchor = this.a.getAnchor(bVar);
        if (anchor == null || anchor.f == null) {
            return;
        }
        sb.append("Anchor");
        sb.append(bVar.name());
        sb.append(": ['");
        String str = anchor.f.getOwner().o;
        if (str == null) {
            str = "#PARENT";
        }
        sb.append(str);
        sb.append("', '");
        sb.append(anchor.f.getType().name());
        sb.append("', '");
        sb.append(anchor.g);
        sb.append("'],\n");
    }

    public void a(String str) {
        String str2;
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        String str3 = (".(" + stackTraceElement.getFileName() + j9h.c + stackTraceElement.getLineNumber() + ") " + stackTraceElement.getMethodName()) + f.z + (hashCode() % 1000);
        if (this.a != null) {
            str2 = str3 + rc4.b + (this.a.hashCode() % 1000);
        } else {
            str2 = str3 + "/NULL";
        }
        System.out.println(str2 + f.z + str);
    }

    public void addCustomColor(String str, int i) {
        setCustomAttribute(str, 902, i);
    }

    public void addCustomFloat(String str, float f) {
        setCustomAttribute(str, 901, f);
    }

    public void b(pj1 pj1Var) throws uj1 {
        sj1 sj1Var = (sj1) pj1Var;
        int size = sj1Var.size();
        for (int i = 0; i < size; i++) {
            qj1 qj1Var = (qj1) sj1Var.get(i);
            qj1Var.content();
            pj1 value = qj1Var.getValue();
            String strContent = value.content();
            if (strContent.matches("#[0-9a-fA-F]+")) {
                setCustomAttribute(qj1Var.content(), 902, Integer.parseInt(strContent.substring(1), 16));
            } else if (value instanceof rj1) {
                setCustomAttribute(qj1Var.content(), 901, value.getFloat());
            } else {
                setCustomAttribute(qj1Var.content(), svg.b.m, strContent);
            }
        }
    }

    public void c() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        String str = (".(" + stackTraceElement.getFileName() + j9h.c + stackTraceElement.getLineNumber() + ") " + stackTraceElement.getMethodName()) + f.z + (hashCode() % 1000);
        String str2 = this.a != null ? str + rc4.b + (this.a.hashCode() % 1000) + f.z : str + "/NULL ";
        HashMap<String, qd3> map = this.s;
        if (map != null) {
            for (String str3 : map.keySet()) {
                System.out.println(str2 + this.s.get(str3).toString());
            }
        }
    }

    public float centerX() {
        int i = this.b;
        return i + ((this.d - i) / 2.0f);
    }

    public float centerY() {
        int i = this.c;
        return i + ((this.e - i) / 2.0f);
    }

    public qd3 getCustomAttribute(String str) {
        return this.s.get(str);
    }

    public Set<String> getCustomAttributeNames() {
        return this.s.keySet();
    }

    public int getCustomColor(String str) {
        if (this.s.containsKey(str)) {
            return this.s.get(str).getColorValue();
        }
        return -21880;
    }

    public float getCustomFloat(String str) {
        if (this.s.containsKey(str)) {
            return this.s.get(str).getFloatValue();
        }
        return Float.NaN;
    }

    public String getId() {
        iu2 iu2Var = this.a;
        return iu2Var == null ? "unknown" : iu2Var.o;
    }

    public int height() {
        return Math.max(0, this.e - this.c);
    }

    public boolean isDefaultTransform() {
        return Float.isNaN(this.h) && Float.isNaN(this.i) && Float.isNaN(this.j) && Float.isNaN(this.k) && Float.isNaN(this.l) && Float.isNaN(this.m) && Float.isNaN(this.n) && Float.isNaN(this.o) && Float.isNaN(this.p);
    }

    public StringBuilder serialize(StringBuilder sb) {
        return serialize(sb, false);
    }

    public void setCustomAttribute(String str, int i, float f) {
        if (this.s.containsKey(str)) {
            this.s.get(str).setFloatValue(f);
        } else {
            this.s.put(str, new qd3(str, i, f));
        }
    }

    public void setCustomValue(qa3 qa3Var, float[] fArr) {
    }

    public boolean setValue(String str, pj1 pj1Var) throws uj1 {
        str.hashCode();
        switch (str) {
            case "phone_orientation":
                v = pj1Var.getFloat();
                return true;
            case "bottom":
                this.e = pj1Var.getInt();
                return true;
            case "custom":
                b(pj1Var);
                return true;
            case "rotationX":
                this.h = pj1Var.getFloat();
                return true;
            case "rotationY":
                this.i = pj1Var.getFloat();
                return true;
            case "rotationZ":
                this.j = pj1Var.getFloat();
                return true;
            case "translationX":
                this.k = pj1Var.getFloat();
                return true;
            case "translationY":
                this.l = pj1Var.getFloat();
                return true;
            case "translationZ":
                this.m = pj1Var.getFloat();
                return true;
            case "pivotX":
                this.f = pj1Var.getFloat();
                return true;
            case "pivotY":
                this.g = pj1Var.getFloat();
                return true;
            case "scaleX":
                this.n = pj1Var.getFloat();
                return true;
            case "scaleY":
                this.o = pj1Var.getFloat();
                return true;
            case "top":
                this.c = pj1Var.getInt();
                return true;
            case "left":
                this.b = pj1Var.getInt();
                return true;
            case "alpha":
                this.p = pj1Var.getFloat();
                return true;
            case "right":
                this.d = pj1Var.getInt();
                return true;
            case "interpolatedPos":
                this.q = pj1Var.getFloat();
                return true;
            default:
                return false;
        }
    }

    public lrh update() {
        iu2 iu2Var = this.a;
        if (iu2Var != null) {
            this.b = iu2Var.getLeft();
            this.c = this.a.getTop();
            this.d = this.a.getRight();
            this.e = this.a.getBottom();
            updateAttributes(this.a.n);
        }
        return this;
    }

    public void updateAttributes(lrh lrhVar) {
        this.f = lrhVar.f;
        this.g = lrhVar.g;
        this.h = lrhVar.h;
        this.i = lrhVar.i;
        this.j = lrhVar.j;
        this.k = lrhVar.k;
        this.l = lrhVar.l;
        this.m = lrhVar.m;
        this.n = lrhVar.n;
        this.o = lrhVar.o;
        this.p = lrhVar.p;
        this.r = lrhVar.r;
        this.s.clear();
        for (qd3 qd3Var : lrhVar.s.values()) {
            this.s.put(qd3Var.getName(), qd3Var.copy());
        }
    }

    public int width() {
        return Math.max(0, this.d - this.b);
    }

    public StringBuilder serialize(StringBuilder sb, boolean z) {
        sb.append("{\n");
        add(sb, itg.m0, this.b);
        add(sb, "top", this.c);
        add(sb, itg.o0, this.d);
        add(sb, "bottom", this.e);
        add(sb, "pivotX", this.f);
        add(sb, "pivotY", this.g);
        add(sb, "rotationX", this.h);
        add(sb, "rotationY", this.i);
        add(sb, "rotationZ", this.j);
        add(sb, "translationX", this.k);
        add(sb, "translationY", this.l);
        add(sb, "translationZ", this.m);
        add(sb, "scaleX", this.n);
        add(sb, "scaleY", this.o);
        add(sb, "alpha", this.p);
        add(sb, "visibility", this.r);
        add(sb, "interpolatedPos", this.q);
        if (this.a != null) {
            for (cu2.b bVar : cu2.b.values()) {
                serializeAnchor(sb, bVar);
            }
        }
        if (z) {
            add(sb, "phone_orientation", v);
        }
        if (z) {
            add(sb, "phone_orientation", v);
        }
        if (this.s.size() != 0) {
            sb.append("custom : {\n");
            for (String str : this.s.keySet()) {
                qd3 qd3Var = this.s.get(str);
                sb.append(str);
                sb.append(": ");
                switch (qd3Var.getType()) {
                    case 900:
                        sb.append(qd3Var.getIntegerValue());
                        sb.append(",\n");
                        break;
                    case 901:
                    case svg.b.o /* 905 */:
                        sb.append(qd3Var.getFloatValue());
                        sb.append(",\n");
                        break;
                    case 902:
                        sb.append("'");
                        sb.append(qd3.colorString(qd3Var.getIntegerValue()));
                        sb.append("',\n");
                        break;
                    case svg.b.m /* 903 */:
                        sb.append("'");
                        sb.append(qd3Var.getStringValue());
                        sb.append("',\n");
                        break;
                    case svg.b.n /* 904 */:
                        sb.append("'");
                        sb.append(qd3Var.getBooleanValue());
                        sb.append("',\n");
                        break;
                }
            }
            sb.append("}\n");
        }
        sb.append("}\n");
        return sb;
    }

    public void setCustomAttribute(String str, int i, int i2) {
        if (this.s.containsKey(str)) {
            this.s.get(str).setIntValue(i2);
        } else {
            this.s.put(str, new qd3(str, i, i2));
        }
    }

    private static void add(StringBuilder sb, String str, float f) {
        if (Float.isNaN(f)) {
            return;
        }
        sb.append(str);
        sb.append(": ");
        sb.append(f);
        sb.append(",\n");
    }

    public void setCustomAttribute(String str, int i, boolean z) {
        if (this.s.containsKey(str)) {
            this.s.get(str).setBooleanValue(z);
        } else {
            this.s.put(str, new qd3(str, i, z));
        }
    }

    public lrh update(iu2 iu2Var) {
        if (iu2Var == null) {
            return this;
        }
        this.a = iu2Var;
        update();
        return this;
    }

    public void setCustomAttribute(String str, int i, String str2) {
        if (this.s.containsKey(str)) {
            this.s.get(str).setStringValue(str2);
        } else {
            this.s.put(str, new qd3(str, i, str2));
        }
    }

    public lrh(iu2 iu2Var) {
        this.a = null;
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.f = Float.NaN;
        this.g = Float.NaN;
        this.h = Float.NaN;
        this.i = Float.NaN;
        this.j = Float.NaN;
        this.k = Float.NaN;
        this.l = Float.NaN;
        this.m = Float.NaN;
        this.n = Float.NaN;
        this.o = Float.NaN;
        this.p = Float.NaN;
        this.q = Float.NaN;
        this.r = 0;
        this.s = new HashMap<>();
        this.t = null;
        this.a = iu2Var;
    }

    public lrh(lrh lrhVar) {
        this.a = null;
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.f = Float.NaN;
        this.g = Float.NaN;
        this.h = Float.NaN;
        this.i = Float.NaN;
        this.j = Float.NaN;
        this.k = Float.NaN;
        this.l = Float.NaN;
        this.m = Float.NaN;
        this.n = Float.NaN;
        this.o = Float.NaN;
        this.p = Float.NaN;
        this.q = Float.NaN;
        this.r = 0;
        this.s = new HashMap<>();
        this.t = null;
        this.a = lrhVar.a;
        this.b = lrhVar.b;
        this.c = lrhVar.c;
        this.d = lrhVar.d;
        this.e = lrhVar.e;
        updateAttributes(lrhVar);
    }

    private static float interpolate(float f, float f2, float f3, float f4) {
        boolean zIsNaN = Float.isNaN(f);
        boolean zIsNaN2 = Float.isNaN(f2);
        if (zIsNaN && zIsNaN2) {
            return Float.NaN;
        }
        if (zIsNaN) {
            f = f3;
        }
        if (zIsNaN2) {
            f2 = f3;
        }
        return f + (f4 * (f2 - f));
    }
}
