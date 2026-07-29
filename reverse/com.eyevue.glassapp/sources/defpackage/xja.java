package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class xja implements svg {
    public static final int A = 0;
    public static final int B = 0;
    public static final int C = -1;
    public static final int D = -1;
    public static final int E = -2;
    public static final int F = Integer.MIN_VALUE;
    public static final int G = 1;
    public static final int m = 0;
    public static final int n = 1;
    public static final int o = -1;
    public static final int p = -2;
    public static final int q = 0;
    public static final int r = 4;
    public static final int s = -3;
    public static final int t = -4;
    public static final int u = 0;
    public static final int v = 1;
    public static final int w = 2;
    public static final int x = 3;
    public static final int y = 4;
    public static final int z = -1;
    public lrh h;
    public a i;
    public b j;
    public float k;
    public float l;

    public static class a {
        public static final int n = -2;
        public static final int o = -1;
        public static final int p = -3;
        public int a = -1;
        public int b = 0;
        public String c = null;
        public int d = -1;
        public int e = 0;
        public float f = Float.NaN;
        public int g = -1;
        public float h = Float.NaN;
        public float i = Float.NaN;
        public int j = -1;
        public String k = null;
        public int l = -3;
        public int m = -1;
    }

    public static class b {
        public int a = 4;
        public int b = 0;
        public float c = 1.0f;
        public float d = Float.NaN;
    }

    public xja() {
        this.h = new lrh();
        this.i = new a();
        this.j = new b();
    }

    public xja findViewById(int i) {
        return null;
    }

    public float getAlpha() {
        return this.j.c;
    }

    public int getBottom() {
        return this.h.e;
    }

    public qd3 getCustomAttribute(String str) {
        return this.h.getCustomAttribute(str);
    }

    public Set<String> getCustomAttributeNames() {
        return this.h.getCustomAttributeNames();
    }

    public int getHeight() {
        lrh lrhVar = this.h;
        return lrhVar.e - lrhVar.c;
    }

    @Override // defpackage.svg
    public int getId(String str) {
        int id = svg.a.getId(str);
        return id != -1 ? id : svg.e.getId(str);
    }

    public int getLeft() {
        return this.h.b;
    }

    public String getName() {
        return this.h.getId();
    }

    public xja getParent() {
        return null;
    }

    public float getPivotX() {
        return this.h.f;
    }

    public float getPivotY() {
        return this.h.g;
    }

    public int getRight() {
        return this.h.d;
    }

    public float getRotationX() {
        return this.h.h;
    }

    public float getRotationY() {
        return this.h.i;
    }

    public float getRotationZ() {
        return this.h.j;
    }

    public float getScaleX() {
        return this.h.n;
    }

    public float getScaleY() {
        return this.h.o;
    }

    public int getTop() {
        return this.h.c;
    }

    public float getTranslationX() {
        return this.h.k;
    }

    public float getTranslationY() {
        return this.h.l;
    }

    public float getTranslationZ() {
        return this.h.m;
    }

    public float getValueAttributes(int i) {
        switch (i) {
            case 303:
                return this.h.p;
            case 304:
                return this.h.k;
            case 305:
                return this.h.l;
            case 306:
                return this.h.m;
            case 307:
            default:
                return Float.NaN;
            case 308:
                return this.h.h;
            case 309:
                return this.h.i;
            case 310:
                return this.h.j;
            case 311:
                return this.h.n;
            case 312:
                return this.h.o;
            case 313:
                return this.h.f;
            case 314:
                return this.h.g;
            case 315:
                return this.k;
            case svg.a.q /* 316 */:
                return this.l;
        }
    }

    public int getVisibility() {
        return this.j.a;
    }

    public lrh getWidgetFrame() {
        return this.h;
    }

    public int getWidth() {
        lrh lrhVar = this.h;
        return lrhVar.d - lrhVar.b;
    }

    public int getX() {
        return this.h.b;
    }

    public int getY() {
        return this.h.c;
    }

    public void layout(int i, int i2, int i3, int i4) {
        setBounds(i, i2, i3, i4);
    }

    public void setBounds(int i, int i2, int i3, int i4) {
        if (this.h == null) {
            this.h = new lrh((iu2) null);
        }
        lrh lrhVar = this.h;
        lrhVar.c = i2;
        lrhVar.b = i;
        lrhVar.d = i3;
        lrhVar.e = i4;
    }

    public void setCustomAttribute(String str, int i, float f) {
        this.h.setCustomAttribute(str, i, f);
    }

    public void setInterpolatedValue(qa3 qa3Var, float[] fArr) {
        this.h.setCustomAttribute(qa3Var.b, 901, fArr[0]);
    }

    public void setPivotX(float f) {
        this.h.f = f;
    }

    public void setPivotY(float f) {
        this.h.g = f;
    }

    public void setRotationX(float f) {
        this.h.h = f;
    }

    public void setRotationY(float f) {
        this.h.i = f;
    }

    public void setRotationZ(float f) {
        this.h.j = f;
    }

    public void setScaleX(float f) {
        this.h.n = f;
    }

    public void setScaleY(float f) {
        this.h.o = f;
    }

    public void setTranslationX(float f) {
        this.h.k = f;
    }

    public void setTranslationY(float f) {
        this.h.l = f;
    }

    public void setTranslationZ(float f) {
        this.h.m = f;
    }

    @Override // defpackage.svg
    public boolean setValue(int i, int i2) {
        return setValueAttributes(i, i2);
    }

    public boolean setValueAttributes(int i, float f) {
        switch (i) {
            case 303:
                this.h.p = f;
                return true;
            case 304:
                this.h.k = f;
                return true;
            case 305:
                this.h.l = f;
                return true;
            case 306:
                this.h.m = f;
                return true;
            case 307:
            default:
                return false;
            case 308:
                this.h.h = f;
                return true;
            case 309:
                this.h.i = f;
                return true;
            case 310:
                this.h.j = f;
                return true;
            case 311:
                this.h.n = f;
                return true;
            case 312:
                this.h.o = f;
                return true;
            case 313:
                this.h.f = f;
                return true;
            case 314:
                this.h.g = f;
                return true;
            case 315:
                this.k = f;
                return true;
            case svg.a.q /* 316 */:
                this.l = f;
                return true;
        }
    }

    public boolean setValueMotion(int i, int i2) {
        switch (i) {
            case svg.e.u /* 605 */:
                this.i.a = i2;
                return true;
            case svg.e.v /* 606 */:
                this.i.b = i2;
                return true;
            case svg.e.w /* 607 */:
                this.i.d = i2;
                return true;
            case svg.e.x /* 608 */:
                this.i.e = i2;
                return true;
            case svg.e.y /* 609 */:
                this.i.g = i2;
                return true;
            case svg.e.z /* 610 */:
                this.i.j = i2;
                return true;
            case svg.e.A /* 611 */:
                this.i.l = i2;
                return true;
            case svg.e.B /* 612 */:
                this.i.m = i2;
                return true;
            default:
                return false;
        }
    }

    public void setVisibility(int i) {
        this.j.a = i;
    }

    public String toString() {
        return this.h.b + ", " + this.h.c + ", " + this.h.d + ", " + this.h.e;
    }

    public void setCustomAttribute(String str, int i, int i2) {
        this.h.setCustomAttribute(str, i, i2);
    }

    @Override // defpackage.svg
    public boolean setValue(int i, float f) {
        if (setValueAttributes(i, f)) {
            return true;
        }
        return setValueMotion(i, f);
    }

    public void setCustomAttribute(String str, int i, boolean z2) {
        this.h.setCustomAttribute(str, i, z2);
    }

    public void setCustomAttribute(String str, int i, String str2) {
        this.h.setCustomAttribute(str, i, str2);
    }

    @Override // defpackage.svg
    public boolean setValue(int i, String str) {
        return setValueMotion(i, str);
    }

    public xja(lrh lrhVar) {
        this.h = new lrh();
        this.i = new a();
        this.j = new b();
        this.h = lrhVar;
    }

    @Override // defpackage.svg
    public boolean setValue(int i, boolean z2) {
        return false;
    }

    public boolean setValueMotion(int i, String str) {
        if (i == 603) {
            this.i.c = str;
            return true;
        }
        if (i != 604) {
            return false;
        }
        this.i.k = str;
        return true;
    }

    public boolean setValueMotion(int i, float f) {
        switch (i) {
            case 600:
                this.i.f = f;
                return true;
            case 601:
                this.i.h = f;
                return true;
            case svg.e.r /* 602 */:
                this.i.i = f;
                return true;
            default:
                return false;
        }
    }
}
