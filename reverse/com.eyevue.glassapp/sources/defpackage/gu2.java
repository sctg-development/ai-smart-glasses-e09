package defpackage;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class gu2 implements idd {
    public Object a;
    public float a0;
    public final yef b;
    public float b0;
    public b64 d0;
    public b64 e0;
    public Object f0;
    public iu2 g0;
    public HashMap<String, Integer> h0;
    public HashMap<String, Float> i0;
    public String c = null;
    public gd5 d = null;
    public int e = 0;
    public int f = 0;
    public float g = -1.0f;
    public float h = -1.0f;
    public float i = 0.5f;
    public float j = 0.5f;
    public int k = 0;
    public int l = 0;
    public int m = 0;
    public int n = 0;
    public int o = 0;
    public int p = 0;
    public int q = 0;
    public int r = 0;
    public int s = 0;
    public int t = 0;
    public int u = 0;
    public int v = 0;
    public int w = 0;
    public int x = 0;
    public float y = Float.NaN;
    public float z = Float.NaN;
    public float A = Float.NaN;
    public float B = Float.NaN;
    public float C = Float.NaN;
    public float D = Float.NaN;
    public float E = Float.NaN;
    public float F = Float.NaN;
    public float G = Float.NaN;
    public float H = Float.NaN;
    public float I = Float.NaN;
    public int J = 0;
    public Object K = null;
    public Object L = null;
    public Object M = null;
    public Object N = null;
    public Object O = null;
    public Object P = null;
    public Object Q = null;
    public Object R = null;
    public Object S = null;
    public Object T = null;
    public Object U = null;
    public Object V = null;
    public Object W = null;
    public Object X = null;
    public Object Y = null;
    public Object Z = null;
    public yef.c c0 = null;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[yef.c.values().length];
            a = iArr;
            try {
                iArr[yef.c.LEFT_TO_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[yef.c.LEFT_TO_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[yef.c.RIGHT_TO_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[yef.c.RIGHT_TO_RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[yef.c.START_TO_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[yef.c.START_TO_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[yef.c.END_TO_START.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[yef.c.END_TO_END.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[yef.c.TOP_TO_TOP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[yef.c.TOP_TO_BOTTOM.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[yef.c.BOTTOM_TO_TOP.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[yef.c.BOTTOM_TO_BOTTOM.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[yef.c.BASELINE_TO_BOTTOM.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[yef.c.BASELINE_TO_TOP.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[yef.c.BASELINE_TO_BASELINE.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[yef.c.CIRCULAR_CONSTRAINT.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[yef.c.CENTER_HORIZONTALLY.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                a[yef.c.CENTER_VERTICALLY.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    public interface b {
        gu2 create(yef yefVar);
    }

    public static class c extends Exception {
        public final ArrayList<String> a;

        public c(ArrayList<String> arrayList) {
            this.a = arrayList;
        }

        public ArrayList<String> getErrors() {
            return this.a;
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "IncorrectConstraintException: " + this.a.toString();
        }
    }

    public gu2(yef yefVar) {
        Object obj = b64.j;
        this.d0 = b64.Fixed(obj);
        this.e0 = b64.Fixed(obj);
        this.h0 = new HashMap<>();
        this.i0 = new HashMap<>();
        this.b = yefVar;
    }

    private void applyConnection(iu2 iu2Var, Object obj, yef.c cVar) {
        iu2 target = getTarget(obj);
        if (target == null) {
        }
        int[] iArr = a.a;
        int i = iArr[cVar.ordinal()];
        switch (iArr[cVar.ordinal()]) {
            case 1:
                cu2.b bVar = cu2.b.LEFT;
                iu2Var.getAnchor(bVar).connect(target.getAnchor(bVar), this.k, this.q, false);
                break;
            case 2:
                iu2Var.getAnchor(cu2.b.LEFT).connect(target.getAnchor(cu2.b.RIGHT), this.k, this.q, false);
                break;
            case 3:
                iu2Var.getAnchor(cu2.b.RIGHT).connect(target.getAnchor(cu2.b.LEFT), this.l, this.r, false);
                break;
            case 4:
                cu2.b bVar2 = cu2.b.RIGHT;
                iu2Var.getAnchor(bVar2).connect(target.getAnchor(bVar2), this.l, this.r, false);
                break;
            case 5:
                cu2.b bVar3 = cu2.b.LEFT;
                iu2Var.getAnchor(bVar3).connect(target.getAnchor(bVar3), this.m, this.s, false);
                break;
            case 6:
                iu2Var.getAnchor(cu2.b.LEFT).connect(target.getAnchor(cu2.b.RIGHT), this.m, this.s, false);
                break;
            case 7:
                iu2Var.getAnchor(cu2.b.RIGHT).connect(target.getAnchor(cu2.b.LEFT), this.n, this.t, false);
                break;
            case 8:
                cu2.b bVar4 = cu2.b.RIGHT;
                iu2Var.getAnchor(bVar4).connect(target.getAnchor(bVar4), this.n, this.t, false);
                break;
            case 9:
                cu2.b bVar5 = cu2.b.TOP;
                iu2Var.getAnchor(bVar5).connect(target.getAnchor(bVar5), this.o, this.u, false);
                break;
            case 10:
                iu2Var.getAnchor(cu2.b.TOP).connect(target.getAnchor(cu2.b.BOTTOM), this.o, this.u, false);
                break;
            case 11:
                iu2Var.getAnchor(cu2.b.BOTTOM).connect(target.getAnchor(cu2.b.TOP), this.p, this.v, false);
                break;
            case 12:
                cu2.b bVar6 = cu2.b.BOTTOM;
                iu2Var.getAnchor(bVar6).connect(target.getAnchor(bVar6), this.p, this.v, false);
                break;
            case 13:
                iu2Var.immediateConnect(cu2.b.BASELINE, target, cu2.b.BOTTOM, this.w, this.x);
                break;
            case 14:
                iu2Var.immediateConnect(cu2.b.BASELINE, target, cu2.b.TOP, this.w, this.x);
                break;
            case 15:
                cu2.b bVar7 = cu2.b.BASELINE;
                iu2Var.immediateConnect(bVar7, target, bVar7, this.w, this.x);
                break;
            case 16:
                iu2Var.connectCircularConstraint(target, this.a0, (int) this.b0);
                break;
        }
    }

    private void dereference() {
        this.K = get(this.K);
        this.L = get(this.L);
        this.M = get(this.M);
        this.N = get(this.N);
        this.O = get(this.O);
        this.P = get(this.P);
        this.Q = get(this.Q);
        this.R = get(this.R);
        this.S = get(this.S);
        this.T = get(this.T);
        this.U = get(this.U);
        this.V = get(this.V);
        this.W = get(this.W);
        this.X = get(this.X);
        this.Y = get(this.Y);
    }

    private Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        return !(obj instanceof gu2) ? this.b.a(obj) : obj;
    }

    private iu2 getTarget(Object obj) {
        if (obj instanceof idd) {
            return ((idd) obj).getConstraintWidget();
        }
        return null;
    }

    public void addCustomColor(String str, int i) {
        this.h0.put(str, Integer.valueOf(i));
    }

    public void addCustomFloat(String str, float f) {
        if (this.i0 == null) {
            this.i0 = new HashMap<>();
        }
        this.i0.put(str, Float.valueOf(f));
    }

    public gu2 alpha(float f) {
        this.G = f;
        return this;
    }

    @Override // defpackage.idd, defpackage.gd5
    public void apply() {
        if (this.g0 == null) {
            return;
        }
        gd5 gd5Var = this.d;
        if (gd5Var != null) {
            gd5Var.apply();
        }
        this.d0.apply(this.b, this.g0, 0);
        this.e0.apply(this.b, this.g0, 1);
        dereference();
        applyConnection(this.g0, this.K, yef.c.LEFT_TO_LEFT);
        applyConnection(this.g0, this.L, yef.c.LEFT_TO_RIGHT);
        applyConnection(this.g0, this.M, yef.c.RIGHT_TO_LEFT);
        applyConnection(this.g0, this.N, yef.c.RIGHT_TO_RIGHT);
        applyConnection(this.g0, this.O, yef.c.START_TO_START);
        applyConnection(this.g0, this.P, yef.c.START_TO_END);
        applyConnection(this.g0, this.Q, yef.c.END_TO_START);
        applyConnection(this.g0, this.R, yef.c.END_TO_END);
        applyConnection(this.g0, this.S, yef.c.TOP_TO_TOP);
        applyConnection(this.g0, this.T, yef.c.TOP_TO_BOTTOM);
        applyConnection(this.g0, this.U, yef.c.BOTTOM_TO_TOP);
        applyConnection(this.g0, this.V, yef.c.BOTTOM_TO_BOTTOM);
        applyConnection(this.g0, this.W, yef.c.BASELINE_TO_BASELINE);
        applyConnection(this.g0, this.X, yef.c.BASELINE_TO_TOP);
        applyConnection(this.g0, this.Y, yef.c.BASELINE_TO_BOTTOM);
        applyConnection(this.g0, this.Z, yef.c.CIRCULAR_CONSTRAINT);
        int i = this.e;
        if (i != 0) {
            this.g0.setHorizontalChainStyle(i);
        }
        int i2 = this.f;
        if (i2 != 0) {
            this.g0.setVerticalChainStyle(i2);
        }
        float f = this.g;
        if (f != -1.0f) {
            this.g0.setHorizontalWeight(f);
        }
        float f2 = this.h;
        if (f2 != -1.0f) {
            this.g0.setVerticalWeight(f2);
        }
        this.g0.setHorizontalBiasPercent(this.i);
        this.g0.setVerticalBiasPercent(this.j);
        iu2 iu2Var = this.g0;
        lrh lrhVar = iu2Var.n;
        lrhVar.f = this.y;
        lrhVar.g = this.z;
        lrhVar.h = this.A;
        lrhVar.i = this.B;
        lrhVar.j = this.C;
        lrhVar.k = this.D;
        lrhVar.l = this.E;
        lrhVar.m = this.F;
        lrhVar.n = this.H;
        lrhVar.o = this.I;
        lrhVar.p = this.G;
        int i3 = this.J;
        lrhVar.r = i3;
        iu2Var.setVisibility(i3);
        HashMap<String, Integer> map = this.h0;
        if (map != null) {
            for (String str : map.keySet()) {
                this.g0.n.setCustomAttribute(str, 902, this.h0.get(str).intValue());
            }
        }
        HashMap<String, Float> map2 = this.i0;
        if (map2 != null) {
            for (String str2 : map2.keySet()) {
                this.g0.n.setCustomAttribute(str2, 901, this.i0.get(str2).floatValue());
            }
        }
    }

    public gu2 baseline() {
        this.c0 = yef.c.BASELINE_TO_BASELINE;
        return this;
    }

    public gu2 baselineToBaseline(Object obj) {
        this.c0 = yef.c.BASELINE_TO_BASELINE;
        this.W = obj;
        return this;
    }

    public gu2 baselineToBottom(Object obj) {
        this.c0 = yef.c.BASELINE_TO_BOTTOM;
        this.Y = obj;
        return this;
    }

    public gu2 baselineToTop(Object obj) {
        this.c0 = yef.c.BASELINE_TO_TOP;
        this.X = obj;
        return this;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x0019  */
    /* JADX WARN: Code duplicated, block: B:12:0x001c  */
    public gu2 bias(float f) {
        yef.c cVar = this.c0;
        if (cVar == null) {
            return this;
        }
        int i = a.a[cVar.ordinal()];
        if (i == 17) {
            this.i = f;
        } else if (i != 18) {
            switch (i) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    this.i = f;
                    break;
                case 9:
                case 10:
                case 11:
                case 12:
                    this.j = f;
                    break;
            }
        } else {
            this.j = f;
        }
        return this;
    }

    public gu2 bottom() {
        if (this.U != null) {
            this.c0 = yef.c.BOTTOM_TO_TOP;
        } else {
            this.c0 = yef.c.BOTTOM_TO_BOTTOM;
        }
        return this;
    }

    public gu2 bottomToBottom(Object obj) {
        this.c0 = yef.c.BOTTOM_TO_BOTTOM;
        this.V = obj;
        return this;
    }

    public gu2 bottomToTop(Object obj) {
        this.c0 = yef.c.BOTTOM_TO_TOP;
        this.U = obj;
        return this;
    }

    public gu2 centerHorizontally(Object obj) {
        Object obj2 = get(obj);
        this.O = obj2;
        this.R = obj2;
        this.c0 = yef.c.CENTER_HORIZONTALLY;
        this.i = 0.5f;
        return this;
    }

    public gu2 centerVertically(Object obj) {
        Object obj2 = get(obj);
        this.S = obj2;
        this.V = obj2;
        this.c0 = yef.c.CENTER_VERTICALLY;
        this.j = 0.5f;
        return this;
    }

    public gu2 circularConstraint(Object obj, float f, float f2) {
        this.Z = get(obj);
        this.a0 = f;
        this.b0 = f2;
        this.c0 = yef.c.CIRCULAR_CONSTRAINT;
        return this;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public gu2 clear() {
        yef.c cVar = this.c0;
        if (cVar != null) {
            switch (a.a[cVar.ordinal()]) {
                case 1:
                case 2:
                    this.K = null;
                    this.L = null;
                    this.k = 0;
                    this.q = 0;
                    break;
                case 3:
                case 4:
                    this.M = null;
                    this.N = null;
                    this.l = 0;
                    this.r = 0;
                    break;
                case 5:
                case 6:
                    this.O = null;
                    this.P = null;
                    this.m = 0;
                    this.s = 0;
                    break;
                case 7:
                case 8:
                    this.Q = null;
                    this.R = null;
                    this.n = 0;
                    this.t = 0;
                    break;
                case 9:
                case 10:
                    this.S = null;
                    this.T = null;
                    this.o = 0;
                    this.u = 0;
                    break;
                case 11:
                case 12:
                    this.U = null;
                    this.V = null;
                    this.p = 0;
                    this.v = 0;
                    break;
                case 15:
                    this.W = null;
                    break;
                case 16:
                    this.Z = null;
                    break;
            }
        } else {
            this.K = null;
            this.L = null;
            this.k = 0;
            this.M = null;
            this.N = null;
            this.l = 0;
            this.O = null;
            this.P = null;
            this.m = 0;
            this.Q = null;
            this.R = null;
            this.n = 0;
            this.S = null;
            this.T = null;
            this.o = 0;
            this.U = null;
            this.V = null;
            this.p = 0;
            this.W = null;
            this.Z = null;
            this.i = 0.5f;
            this.j = 0.5f;
            this.q = 0;
            this.r = 0;
            this.s = 0;
            this.t = 0;
            this.u = 0;
            this.v = 0;
        }
        return this;
    }

    public gu2 clearHorizontal() {
        start().clear();
        end().clear();
        left().clear();
        right().clear();
        return this;
    }

    public gu2 clearVertical() {
        top().clear();
        baseline().clear();
        bottom().clear();
        return this;
    }

    public iu2 createConstraintWidget() {
        return new iu2(getWidth().a(), getHeight().a());
    }

    public gu2 end() {
        if (this.Q != null) {
            this.c0 = yef.c.END_TO_START;
        } else {
            this.c0 = yef.c.END_TO_END;
        }
        return this;
    }

    public gu2 endToEnd(Object obj) {
        this.c0 = yef.c.END_TO_END;
        this.R = obj;
        return this;
    }

    public gu2 endToStart(Object obj) {
        this.c0 = yef.c.END_TO_START;
        this.Q = obj;
        return this;
    }

    public float getAlpha() {
        return this.G;
    }

    @Override // defpackage.idd
    public iu2 getConstraintWidget() {
        if (this.g0 == null) {
            iu2 iu2VarCreateConstraintWidget = createConstraintWidget();
            this.g0 = iu2VarCreateConstraintWidget;
            iu2VarCreateConstraintWidget.setCompanionWidget(this.f0);
        }
        return this.g0;
    }

    @Override // defpackage.idd
    public gd5 getFacade() {
        return this.d;
    }

    public b64 getHeight() {
        return this.e0;
    }

    public int getHorizontalChainStyle() {
        return this.e;
    }

    public float getHorizontalChainWeight() {
        return this.g;
    }

    @Override // defpackage.idd
    public Object getKey() {
        return this.a;
    }

    public float getPivotX() {
        return this.y;
    }

    public float getPivotY() {
        return this.z;
    }

    public float getRotationX() {
        return this.A;
    }

    public float getRotationY() {
        return this.B;
    }

    public float getRotationZ() {
        return this.C;
    }

    public float getScaleX() {
        return this.H;
    }

    public float getScaleY() {
        return this.I;
    }

    public String getTag() {
        return this.c;
    }

    public float getTranslationX() {
        return this.D;
    }

    public float getTranslationY() {
        return this.E;
    }

    public float getTranslationZ() {
        return this.F;
    }

    public int getVerticalChainStyle(int i) {
        return this.f;
    }

    public float getVerticalChainWeight() {
        return this.h;
    }

    public Object getView() {
        return this.f0;
    }

    public b64 getWidth() {
        return this.d0;
    }

    public gu2 height(b64 b64Var) {
        return setHeight(b64Var);
    }

    public gu2 horizontalBias(float f) {
        this.i = f;
        return this;
    }

    public gu2 left() {
        if (this.K != null) {
            this.c0 = yef.c.LEFT_TO_LEFT;
        } else {
            this.c0 = yef.c.LEFT_TO_RIGHT;
        }
        return this;
    }

    public gu2 leftToLeft(Object obj) {
        this.c0 = yef.c.LEFT_TO_LEFT;
        this.K = obj;
        return this;
    }

    public gu2 leftToRight(Object obj) {
        this.c0 = yef.c.LEFT_TO_RIGHT;
        this.L = obj;
        return this;
    }

    public gu2 margin(Object obj) {
        return margin(this.b.convertDimension(obj));
    }

    public gu2 marginGone(Object obj) {
        return marginGone(this.b.convertDimension(obj));
    }

    public gu2 pivotX(float f) {
        this.y = f;
        return this;
    }

    public gu2 pivotY(float f) {
        this.z = f;
        return this;
    }

    public gu2 right() {
        if (this.M != null) {
            this.c0 = yef.c.RIGHT_TO_LEFT;
        } else {
            this.c0 = yef.c.RIGHT_TO_RIGHT;
        }
        return this;
    }

    public gu2 rightToLeft(Object obj) {
        this.c0 = yef.c.RIGHT_TO_LEFT;
        this.M = obj;
        return this;
    }

    public gu2 rightToRight(Object obj) {
        this.c0 = yef.c.RIGHT_TO_RIGHT;
        this.N = obj;
        return this;
    }

    public gu2 rotationX(float f) {
        this.A = f;
        return this;
    }

    public gu2 rotationY(float f) {
        this.B = f;
        return this;
    }

    public gu2 rotationZ(float f) {
        this.C = f;
        return this;
    }

    public gu2 scaleX(float f) {
        this.H = f;
        return this;
    }

    public gu2 scaleY(float f) {
        this.I = f;
        return this;
    }

    @Override // defpackage.idd
    public void setConstraintWidget(iu2 iu2Var) {
        if (iu2Var == null) {
            return;
        }
        this.g0 = iu2Var;
        iu2Var.setCompanionWidget(this.f0);
    }

    public void setFacade(gd5 gd5Var) {
        this.d = gd5Var;
        if (gd5Var != null) {
            setConstraintWidget(gd5Var.getConstraintWidget());
        }
    }

    public gu2 setHeight(b64 b64Var) {
        this.e0 = b64Var;
        return this;
    }

    public void setHorizontalChainStyle(int i) {
        this.e = i;
    }

    public void setHorizontalChainWeight(float f) {
        this.g = f;
    }

    @Override // defpackage.idd
    public void setKey(Object obj) {
        this.a = obj;
    }

    public void setTag(String str) {
        this.c = str;
    }

    public void setVerticalChainStyle(int i) {
        this.f = i;
    }

    public void setVerticalChainWeight(float f) {
        this.h = f;
    }

    public void setView(Object obj) {
        this.f0 = obj;
        iu2 iu2Var = this.g0;
        if (iu2Var != null) {
            iu2Var.setCompanionWidget(obj);
        }
    }

    public gu2 setWidth(b64 b64Var) {
        this.d0 = b64Var;
        return this;
    }

    public gu2 start() {
        if (this.O != null) {
            this.c0 = yef.c.START_TO_START;
        } else {
            this.c0 = yef.c.START_TO_END;
        }
        return this;
    }

    public gu2 startToEnd(Object obj) {
        this.c0 = yef.c.START_TO_END;
        this.P = obj;
        return this;
    }

    public gu2 startToStart(Object obj) {
        this.c0 = yef.c.START_TO_START;
        this.O = obj;
        return this;
    }

    public gu2 top() {
        if (this.S != null) {
            this.c0 = yef.c.TOP_TO_TOP;
        } else {
            this.c0 = yef.c.TOP_TO_BOTTOM;
        }
        return this;
    }

    public gu2 topToBottom(Object obj) {
        this.c0 = yef.c.TOP_TO_BOTTOM;
        this.T = obj;
        return this;
    }

    public gu2 topToTop(Object obj) {
        this.c0 = yef.c.TOP_TO_TOP;
        this.S = obj;
        return this;
    }

    public gu2 translationX(float f) {
        this.D = f;
        return this;
    }

    public gu2 translationY(float f) {
        this.E = f;
        return this;
    }

    public gu2 translationZ(float f) {
        this.F = f;
        return this;
    }

    public void validate() throws c {
        ArrayList arrayList = new ArrayList();
        if (this.K != null && this.L != null) {
            arrayList.add("LeftToLeft and LeftToRight both defined");
        }
        if (this.M != null && this.N != null) {
            arrayList.add("RightToLeft and RightToRight both defined");
        }
        if (this.O != null && this.P != null) {
            arrayList.add("StartToStart and StartToEnd both defined");
        }
        if (this.Q != null && this.R != null) {
            arrayList.add("EndToStart and EndToEnd both defined");
        }
        if ((this.K != null || this.L != null || this.M != null || this.N != null) && (this.O != null || this.P != null || this.Q != null || this.R != null)) {
            arrayList.add("Both left/right and start/end constraints defined");
        }
        if (arrayList.size() > 0) {
            throw new c(arrayList);
        }
    }

    public gu2 verticalBias(float f) {
        this.j = f;
        return this;
    }

    public gu2 visibility(int i) {
        this.J = i;
        return this;
    }

    public gu2 width(b64 b64Var) {
        return setWidth(b64Var);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public gu2 margin(int i) {
        yef.c cVar = this.c0;
        if (cVar != null) {
            switch (a.a[cVar.ordinal()]) {
                case 1:
                case 2:
                    this.k = i;
                    break;
                case 3:
                case 4:
                    this.l = i;
                    break;
                case 5:
                case 6:
                    this.m = i;
                    break;
                case 7:
                case 8:
                    this.n = i;
                    break;
                case 9:
                case 10:
                    this.o = i;
                    break;
                case 11:
                case 12:
                    this.p = i;
                    break;
                case 13:
                case 14:
                case 15:
                    this.w = i;
                    break;
                case 16:
                    this.b0 = i;
                    break;
            }
        } else {
            this.k = i;
            this.l = i;
            this.m = i;
            this.n = i;
            this.o = i;
            this.p = i;
        }
        return this;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public gu2 marginGone(int i) {
        yef.c cVar = this.c0;
        if (cVar != null) {
            switch (a.a[cVar.ordinal()]) {
                case 1:
                case 2:
                    this.q = i;
                    break;
                case 3:
                case 4:
                    this.r = i;
                    break;
                case 5:
                case 6:
                    this.s = i;
                    break;
                case 7:
                case 8:
                    this.t = i;
                    break;
                case 9:
                case 10:
                    this.u = i;
                    break;
                case 11:
                case 12:
                    this.v = i;
                    break;
                case 13:
                case 14:
                case 15:
                    this.x = i;
                    break;
            }
        } else {
            this.q = i;
            this.r = i;
            this.s = i;
            this.t = i;
            this.u = i;
            this.v = i;
        }
        return this;
    }
}
