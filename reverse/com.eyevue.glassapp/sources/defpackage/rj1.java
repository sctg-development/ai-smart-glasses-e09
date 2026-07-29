package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class rj1 extends pj1 {
    public float C;

    public rj1(char[] cArr) {
        super(cArr);
        this.C = Float.NaN;
    }

    public static pj1 allocate(char[] cArr) {
        return new rj1(cArr);
    }

    @Override // defpackage.pj1
    public float getFloat() {
        if (Float.isNaN(this.C)) {
            this.C = Float.parseFloat(content());
        }
        return this.C;
    }

    @Override // defpackage.pj1
    public int getInt() {
        if (Float.isNaN(this.C)) {
            this.C = Integer.parseInt(content());
        }
        return (int) this.C;
    }

    public boolean isInt() {
        float f = getFloat();
        return ((float) ((int) f)) == f;
    }

    public void putValue(float f) {
        this.C = f;
    }

    @Override // defpackage.pj1
    public String toFormattedJSON(int i, int i2) {
        StringBuilder sb = new StringBuilder();
        a(sb, i);
        float f = getFloat();
        int i3 = (int) f;
        if (i3 == f) {
            sb.append(i3);
        } else {
            sb.append(f);
        }
        return sb.toString();
    }

    @Override // defpackage.pj1
    public String toJSON() {
        float f = getFloat();
        int i = (int) f;
        if (i == f) {
            return "" + i;
        }
        return "" + f;
    }

    public rj1(float f) {
        super(null);
        this.C = f;
    }
}
