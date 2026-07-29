package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class bo0 extends e77 {
    public yef.d n0;
    public int o0;
    public ao0 p0;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[yef.d.values().length];
            a = iArr;
            try {
                iArr[yef.d.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[yef.d.START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[yef.d.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[yef.d.END.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[yef.d.TOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[yef.d.BOTTOM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public bo0(yef yefVar) {
        super(yefVar, yef.e.BARRIER);
    }

    @Override // defpackage.e77, defpackage.gu2, defpackage.idd, defpackage.gd5
    public void apply() {
        getHelperWidget();
        int i = a.a[this.n0.ordinal()];
        int i2 = 3;
        if (i == 3 || i == 4) {
            i2 = 1;
        } else if (i == 5) {
            i2 = 2;
        } else if (i != 6) {
            i2 = 0;
        }
        this.p0.setBarrierType(i2);
        this.p0.setMargin(this.o0);
    }

    @Override // defpackage.e77
    public g77 getHelperWidget() {
        if (this.p0 == null) {
            this.p0 = new ao0();
        }
        return this.p0;
    }

    @Override // defpackage.gu2
    public gu2 margin(Object obj) {
        margin(this.j0.convertDimension(obj));
        return this;
    }

    public void setBarrierDirection(yef.d dVar) {
        this.n0 = dVar;
    }

    @Override // defpackage.gu2
    public gu2 margin(int i) {
        this.o0 = i;
        return this;
    }
}
