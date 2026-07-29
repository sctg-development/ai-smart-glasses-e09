package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ukb {

    public static final class a extends rkb {
        public final /* synthetic */ gm6<rkb, u1h> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(boolean z, gm6<? super rkb, u1h> gm6Var) {
            super(z);
            this.a = gm6Var;
        }

        @Override // defpackage.rkb
        public void handleOnBackPressed() {
            this.a.invoke(this);
        }
    }

    @dza
    public static final rkb addCallback(@dza skb skbVar, @k1b js8 js8Var, boolean z, @dza gm6<? super rkb, u1h> gm6Var) {
        t08.checkNotNullParameter(skbVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "onBackPressed");
        a aVar = new a(z, gm6Var);
        if (js8Var != null) {
            skbVar.addCallback(js8Var, aVar);
        } else {
            skbVar.addCallback(aVar);
        }
        return aVar;
    }

    public static /* synthetic */ rkb addCallback$default(skb skbVar, js8 js8Var, boolean z, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            js8Var = null;
        }
        if ((i & 2) != 0) {
            z = true;
        }
        return addCallback(skbVar, js8Var, z, gm6Var);
    }
}
