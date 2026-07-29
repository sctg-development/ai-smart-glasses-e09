package defpackage;

/* JADX INFO: loaded from: classes.dex */
@wl8
public interface vl8 {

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

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void item$default(vl8 vl8Var, Object obj, gm6 gm6Var, Object obj2, an6 an6Var, int i, Object obj3) {
        if (obj3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: item");
        }
        if ((i & 1) != 0) {
            obj = null;
        }
        if ((i & 2) != 0) {
            gm6Var = null;
        }
        if ((i & 4) != 0) {
            obj2 = null;
        }
        vl8Var.item(obj, gm6Var, obj2, an6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void items$default(vl8 vl8Var, int i, gm6 gm6Var, wm6 wm6Var, gm6 gm6Var2, en6 en6Var, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: items");
        }
        gm6 gm6Var3 = (i2 & 2) != 0 ? null : gm6Var;
        wm6 wm6Var2 = (i2 & 4) != 0 ? null : wm6Var;
        if ((i2 & 8) != 0) {
            gm6Var2 = a.a;
        }
        vl8Var.items(i, gm6Var3, wm6Var2, gm6Var2, en6Var);
    }

    void item(@k1b Object obj, @k1b gm6<? super il8, vy6> gm6Var, @k1b Object obj2, @dza an6<? super gl8, ? super jm2, ? super Integer, u1h> an6Var);

    void items(int i, @k1b gm6<? super Integer, ? extends Object> gm6Var, @k1b wm6<? super il8, ? super Integer, vy6> wm6Var, @dza gm6<? super Integer, ? extends Object> gm6Var2, @dza en6<? super gl8, ? super Integer, ? super jm2, ? super Integer, u1h> en6Var);
}
