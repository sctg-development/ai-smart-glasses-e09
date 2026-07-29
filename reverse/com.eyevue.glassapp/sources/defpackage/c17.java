package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class c17 implements gd5, idd {
    public final yef a;
    public int b;
    public a17 c;
    public int d = -1;
    public int e = -1;
    public float f = 0.0f;
    public Object g;

    public c17(yef yefVar) {
        this.a = yefVar;
    }

    @Override // defpackage.gd5
    public void apply() {
        this.c.setOrientation(this.b);
        int i = this.d;
        if (i != -1) {
            this.c.setGuideBegin(i);
            return;
        }
        int i2 = this.e;
        if (i2 != -1) {
            this.c.setGuideEnd(i2);
        } else {
            this.c.setGuidePercent(this.f);
        }
    }

    public c17 end(Object obj) {
        this.d = -1;
        this.e = this.a.convertDimension(obj);
        this.f = 0.0f;
        return this;
    }

    @Override // defpackage.gd5, defpackage.idd
    public iu2 getConstraintWidget() {
        if (this.c == null) {
            this.c = new a17();
        }
        return this.c;
    }

    @Override // defpackage.idd
    public gd5 getFacade() {
        return null;
    }

    @Override // defpackage.idd
    public Object getKey() {
        return this.g;
    }

    public int getOrientation() {
        return this.b;
    }

    public c17 percent(float f) {
        this.d = -1;
        this.e = -1;
        this.f = f;
        return this;
    }

    @Override // defpackage.idd
    public void setConstraintWidget(iu2 iu2Var) {
        if (iu2Var instanceof a17) {
            this.c = (a17) iu2Var;
        } else {
            this.c = null;
        }
    }

    @Override // defpackage.idd
    public void setKey(Object obj) {
        this.g = obj;
    }

    public void setOrientation(int i) {
        this.b = i;
    }

    public c17 start(Object obj) {
        this.d = this.a.convertDimension(obj);
        this.e = -1;
        this.f = 0.0f;
        return this;
    }
}
