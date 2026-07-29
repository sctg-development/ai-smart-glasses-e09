package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class iog implements svg {
    public static final int A = -1;
    public static final int B = -2;
    public static final int q = 0;
    public static final int r = 1;
    public static final int s = 2;
    public static final int t = 0;
    public static final int u = 1;
    public static final int v = 2;
    public static final int w = 3;
    public static final int x = 4;
    public static final int y = 5;
    public static final int z = 6;
    public HashMap<Integer, HashMap<String, a>> h = new HashMap<>();
    public HashMap<String, b> i = new HashMap<>();
    public qvg j = new qvg();
    public int k = 0;
    public String l = null;
    public dn4 m = null;
    public int n = 0;
    public int o = 400;
    public float p = 0.0f;

    public static class a {
        public int a;
        public String b;
        public int c;
        public float d;
        public float e;

        public a(String str, int i, int i2, float f, float f2) {
            this.b = str;
            this.a = i;
            this.c = i2;
            this.d = f;
            this.e = f2;
        }
    }

    public static class b {
        public uia d;
        public od8 h = new od8();
        public int i = -1;
        public int j = -1;
        public lrh a = new lrh();
        public lrh b = new lrh();
        public lrh c = new lrh();
        public xja e = new xja(this.a);
        public xja f = new xja(this.b);
        public xja g = new xja(this.c);

        public b() {
            uia uiaVar = new uia(this.e);
            this.d = uiaVar;
            uiaVar.setStart(this.e);
            this.d.setEnd(this.f);
        }

        public lrh getFrame(int i) {
            if (i == 0) {
                return this.a;
            }
            return i == 1 ? this.b : this.c;
        }

        public void interpolate(int i, int i2, float f, iog iogVar) {
            this.i = i2;
            this.j = i;
            this.d.setup(i, i2, 1.0f, System.nanoTime());
            lrh.interpolate(i, i2, this.c, this.a, this.b, iogVar, f);
            this.c.q = f;
            this.d.interpolate(this.g, f, System.nanoTime(), this.h);
        }

        public void setKeyAttribute(qvg qvgVar) {
            kja kjaVar = new kja();
            qvgVar.applyDelta(kjaVar);
            this.d.addKey(kjaVar);
        }

        public void setKeyCycle(qvg qvgVar) {
            lja ljaVar = new lja();
            qvgVar.applyDelta(ljaVar);
            this.d.addKey(ljaVar);
        }

        public void setKeyPosition(qvg qvgVar) {
            mja mjaVar = new mja();
            qvgVar.applyDelta(mjaVar);
            this.d.addKey(mjaVar);
        }

        public void update(iu2 iu2Var, int i) {
            if (i == 0) {
                this.a.update(iu2Var);
                this.d.setStart(this.e);
            } else if (i == 1) {
                this.b.update(iu2Var);
                this.d.setEnd(this.f);
            }
            this.j = -1;
        }
    }

    public static sz7 getInterpolator(int i, final String str) {
        switch (i) {
            case -1:
                return new sz7() { // from class: zng
                    @Override // defpackage.sz7
                    public final float getInterpolation(float f) {
                        return iog.lambda$getInterpolator$0(str, f);
                    }
                };
            case 0:
                return new sz7() { // from class: aog
                    @Override // defpackage.sz7
                    public final float getInterpolation(float f) {
                        return iog.lambda$getInterpolator$1(f);
                    }
                };
            case 1:
                return new sz7() { // from class: bog
                    @Override // defpackage.sz7
                    public final float getInterpolation(float f) {
                        return iog.lambda$getInterpolator$2(f);
                    }
                };
            case 2:
                return new sz7() { // from class: cog
                    @Override // defpackage.sz7
                    public final float getInterpolation(float f) {
                        return iog.lambda$getInterpolator$3(f);
                    }
                };
            case 3:
                return new sz7() { // from class: dog
                    @Override // defpackage.sz7
                    public final float getInterpolation(float f) {
                        return iog.lambda$getInterpolator$4(f);
                    }
                };
            case 4:
                return new sz7() { // from class: gog
                    @Override // defpackage.sz7
                    public final float getInterpolation(float f) {
                        return iog.lambda$getInterpolator$7(f);
                    }
                };
            case 5:
                return new sz7() { // from class: fog
                    @Override // defpackage.sz7
                    public final float getInterpolation(float f) {
                        return iog.lambda$getInterpolator$6(f);
                    }
                };
            case 6:
                return new sz7() { // from class: eog
                    @Override // defpackage.sz7
                    public final float getInterpolation(float f) {
                        return iog.lambda$getInterpolator$5(f);
                    }
                };
            default:
                return null;
        }
    }

    private b getWidgetState(String str) {
        return this.i.get(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ float lambda$getInterpolator$0(String str, float f) {
        return (float) dn4.getInterpolator(str).get(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ float lambda$getInterpolator$1(float f) {
        return (float) dn4.getInterpolator(dn4.k).get(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ float lambda$getInterpolator$2(float f) {
        return (float) dn4.getInterpolator(dn4.j).get(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ float lambda$getInterpolator$3(float f) {
        return (float) dn4.getInterpolator(dn4.i).get(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ float lambda$getInterpolator$4(float f) {
        return (float) dn4.getInterpolator(dn4.l).get(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ float lambda$getInterpolator$5(float f) {
        return (float) dn4.getInterpolator(dn4.m).get(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ float lambda$getInterpolator$6(float f) {
        return (float) dn4.getInterpolator(dn4.n).get(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ float lambda$getInterpolator$7(float f) {
        return (float) dn4.getInterpolator("spline(0.0, 0.2, 0.4, 0.6, 0.8 ,1.0, 0.8, 1.0, 0.9, 1.0)").get(f);
    }

    public void addCustomColor(int i, String str, String str2, int i2) {
        getWidgetState(str, null, i).getFrame(i).addCustomColor(str2, i2);
    }

    public void addCustomFloat(int i, String str, String str2, float f) {
        getWidgetState(str, null, i).getFrame(i).addCustomFloat(str2, f);
    }

    public void addKeyAttribute(String str, qvg qvgVar) {
        getWidgetState(str, null, 0).setKeyAttribute(qvgVar);
    }

    public void addKeyCycle(String str, qvg qvgVar) {
        getWidgetState(str, null, 0).setKeyCycle(qvgVar);
    }

    public void addKeyPosition(String str, qvg qvgVar) {
        getWidgetState(str, null, 0).setKeyPosition(qvgVar);
    }

    public void clear() {
        this.i.clear();
    }

    public boolean contains(String str) {
        return this.i.containsKey(str);
    }

    public void fillKeyPositions(lrh lrhVar, float[] fArr, float[] fArr2, float[] fArr3) {
        a aVar;
        int i = 0;
        for (int i2 = 0; i2 <= 100; i2++) {
            HashMap<String, a> map = this.h.get(Integer.valueOf(i2));
            if (map != null && (aVar = map.get(lrhVar.a.o)) != null) {
                fArr[i] = aVar.d;
                fArr2[i] = aVar.e;
                fArr3[i] = aVar.a;
                i++;
            }
        }
    }

    public a findNextPosition(String str, int i) {
        a aVar;
        while (i <= 100) {
            HashMap<String, a> map = this.h.get(Integer.valueOf(i));
            if (map != null && (aVar = map.get(str)) != null) {
                return aVar;
            }
            i++;
        }
        return null;
    }

    public a findPreviousPosition(String str, int i) {
        a aVar;
        while (i >= 0) {
            HashMap<String, a> map = this.h.get(Integer.valueOf(i));
            if (map != null && (aVar = map.get(str)) != null) {
                return aVar;
            }
            i--;
        }
        return null;
    }

    public int getAutoTransition() {
        return this.n;
    }

    public lrh getEnd(String str) {
        b bVar = this.i.get(str);
        if (bVar == null) {
            return null;
        }
        return bVar.b;
    }

    @Override // defpackage.svg
    public int getId(String str) {
        return 0;
    }

    public lrh getInterpolated(String str) {
        b bVar = this.i.get(str);
        if (bVar == null) {
            return null;
        }
        return bVar.c;
    }

    public int getKeyFrames(String str, float[] fArr, int[] iArr, int[] iArr2) {
        return this.i.get(str).d.buildKeyFrames(fArr, iArr, iArr2);
    }

    public uia getMotion(String str) {
        return getWidgetState(str, null, 0).d;
    }

    public int getNumberKeyPositions(lrh lrhVar) {
        int i = 0;
        for (int i2 = 0; i2 <= 100; i2++) {
            HashMap<String, a> map = this.h.get(Integer.valueOf(i2));
            if (map != null && map.get(lrhVar.a.o) != null) {
                i++;
            }
        }
        return i;
    }

    public float[] getPath(String str) {
        float[] fArr = new float[124];
        this.i.get(str).d.buildPath(fArr, 62);
        return fArr;
    }

    public lrh getStart(String str) {
        b bVar = this.i.get(str);
        if (bVar == null) {
            return null;
        }
        return bVar.a;
    }

    public boolean hasPositionKeyframes() {
        return this.h.size() > 0;
    }

    public void interpolate(int i, int i2, float f) {
        dn4 dn4Var = this.m;
        if (dn4Var != null) {
            f = (float) dn4Var.get(f);
        }
        Iterator<String> it = this.i.keySet().iterator();
        while (it.hasNext()) {
            this.i.get(it.next()).interpolate(i, i2, f, this);
        }
    }

    public boolean isEmpty() {
        return this.i.isEmpty();
    }

    public void setTransitionProperties(qvg qvgVar) {
        qvgVar.applyDelta(this.j);
        qvgVar.applyDelta(this);
    }

    @Override // defpackage.svg
    public boolean setValue(int i, int i2) {
        return false;
    }

    public void updateFrom(ju2 ju2Var, int i) {
        ArrayList<iu2> children = ju2Var.getChildren();
        int size = children.size();
        for (int i2 = 0; i2 < size; i2++) {
            iu2 iu2Var = children.get(i2);
            getWidgetState(iu2Var.o, null, i).update(iu2Var, i);
        }
    }

    private b getWidgetState(String str, iu2 iu2Var, int i) {
        b bVar = this.i.get(str);
        if (bVar == null) {
            bVar = new b();
            this.j.applyDelta(bVar.d);
            this.i.put(str, bVar);
            if (iu2Var != null) {
                bVar.update(iu2Var, i);
            }
        }
        return bVar;
    }

    public void addKeyPosition(String str, int i, int i2, float f, float f2) {
        qvg qvgVar = new qvg();
        qvgVar.add(svg.g.r, 2);
        qvgVar.add(100, i);
        qvgVar.add(svg.g.n, f);
        qvgVar.add(svg.g.o, f2);
        getWidgetState(str, null, 0).setKeyPosition(qvgVar);
        a aVar = new a(str, i, i2, f, f2);
        HashMap<String, a> map = this.h.get(Integer.valueOf(i));
        if (map == null) {
            map = new HashMap<>();
            this.h.put(Integer.valueOf(i), map);
        }
        map.put(str, aVar);
    }

    @Override // defpackage.svg
    public boolean setValue(int i, float f) {
        if (i != 706) {
            return false;
        }
        this.p = f;
        return false;
    }

    public lrh getEnd(iu2 iu2Var) {
        return getWidgetState(iu2Var.o, null, 1).b;
    }

    public lrh getInterpolated(iu2 iu2Var) {
        return getWidgetState(iu2Var.o, null, 2).c;
    }

    public lrh getStart(iu2 iu2Var) {
        return getWidgetState(iu2Var.o, null, 0).a;
    }

    @Override // defpackage.svg
    public boolean setValue(int i, String str) {
        if (i != 705) {
            return false;
        }
        this.l = str;
        this.m = dn4.getInterpolator(str);
        return false;
    }

    @Override // defpackage.svg
    public boolean setValue(int i, boolean z2) {
        return false;
    }

    public sz7 getInterpolator() {
        return getInterpolator(this.k, this.l);
    }
}
