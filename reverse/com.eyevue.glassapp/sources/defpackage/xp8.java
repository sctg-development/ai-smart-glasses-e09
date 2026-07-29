package defpackage;

/* JADX INFO: loaded from: classes.dex */
@yp8
public interface xp8 {

    public static final class a extends ah8 implements gm6 {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }

        @k1b
        public final Void invoke(int i) {
            return null;
        }
    }

    static /* synthetic */ void item$default(xp8 xp8Var, Object obj, Object obj2, pdf pdfVar, an6 an6Var, int i, Object obj3) {
        if (obj3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: item");
        }
        if ((i & 1) != 0) {
            obj = null;
        }
        if ((i & 2) != 0) {
            obj2 = null;
        }
        if ((i & 4) != 0) {
            pdfVar = null;
        }
        xp8Var.item(obj, obj2, pdfVar, an6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void items$default(xp8 xp8Var, int i, gm6 gm6Var, gm6 gm6Var2, gm6 gm6Var3, en6 en6Var, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: items");
        }
        gm6 gm6Var4 = (i2 & 2) != 0 ? null : gm6Var;
        if ((i2 & 4) != 0) {
            gm6Var2 = a.a;
        }
        xp8Var.items(i, gm6Var4, gm6Var2, (i2 & 8) != 0 ? null : gm6Var3, en6Var);
    }

    void item(@k1b Object obj, @k1b Object obj2, @k1b pdf pdfVar, @dza an6<? super lp8, ? super jm2, ? super Integer, u1h> an6Var);

    void items(int i, @k1b gm6<? super Integer, ? extends Object> gm6Var, @dza gm6<? super Integer, ? extends Object> gm6Var2, @k1b gm6<? super Integer, pdf> gm6Var3, @dza en6<? super lp8, ? super Integer, ? super jm2, ? super Integer, u1h> en6Var);
}
