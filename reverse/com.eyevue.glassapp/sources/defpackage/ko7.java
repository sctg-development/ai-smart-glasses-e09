package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class ko7 extends nd2 {
    public Object a;

    public ko7(double d) {
        this.a = Double.valueOf(d);
    }

    @Override // defpackage.nd2
    public void a(Object obj, Object obj2) {
        if (obj instanceof Double) {
            m80.assertEquals(((Double) obj).doubleValue(), ((Double) obj2).doubleValue(), ((Double) this.a).doubleValue());
        } else {
            m80.assertEquals(((Float) obj).floatValue(), ((Float) obj2).floatValue(), ((Float) this.a).floatValue());
        }
    }

    public ko7(float f) {
        this.a = Float.valueOf(f);
    }
}
