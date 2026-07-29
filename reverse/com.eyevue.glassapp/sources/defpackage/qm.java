package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qm {

    @dza
    public static final u87 a = new u87(a.a);

    @dza
    public static final u87 b = new u87(b.a);

    public /* synthetic */ class a extends eo6 implements wm6<Integer, Integer, Integer> {
        public static final a a = new a();

        public a() {
            super(2, dq9.class, "min", "min(II)I", 1);
        }

        @dza
        public final Integer invoke(int i, int i2) {
            return Integer.valueOf(Math.min(i, i2));
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ Integer invoke(Integer num, Integer num2) {
            return invoke(num.intValue(), num2.intValue());
        }
    }

    public /* synthetic */ class b extends eo6 implements wm6<Integer, Integer, Integer> {
        public static final b a = new b();

        public b() {
            super(2, dq9.class, "max", "max(II)I", 1);
        }

        @dza
        public final Integer invoke(int i, int i2) {
            return Integer.valueOf(Math.max(i, i2));
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ Integer invoke(Integer num, Integer num2) {
            return invoke(num.intValue(), num2.intValue());
        }
    }

    @dza
    public static final u87 getFirstBaseline() {
        return a;
    }

    @dza
    public static final u87 getLastBaseline() {
        return b;
    }

    public static final int merge(@dza pm pmVar, int i, int i2) {
        return pmVar.getMerger$ui_release().invoke(Integer.valueOf(i), Integer.valueOf(i2)).intValue();
    }
}
