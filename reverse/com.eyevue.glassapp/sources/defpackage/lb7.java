package defpackage;

import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public class lb7 implements jga<yu6, InputStream> {
    public static final ypb<Integer> b = ypb.memory("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);

    @l1b
    public final iga<yu6, yu6> a;

    public static class a implements kga<yu6, InputStream> {
        public final iga<yu6, yu6> a = new iga<>(500);

        @Override // defpackage.kga
        @kya
        public jga<yu6, InputStream> build(dma dmaVar) {
            return new lb7(this.a);
        }

        @Override // defpackage.kga
        public void teardown() {
        }
    }

    public lb7() {
        this(null);
    }

    public lb7(@l1b iga<yu6, yu6> igaVar) {
        this.a = igaVar;
    }

    @Override // defpackage.jga
    public jga.a<InputStream> buildLoadData(@kya yu6 yu6Var, int i, int i2, @kya oqb oqbVar) {
        iga<yu6, yu6> igaVar = this.a;
        if (igaVar != null) {
            yu6 yu6Var2 = igaVar.get(yu6Var, 0, 0);
            if (yu6Var2 == null) {
                this.a.put(yu6Var, 0, 0, yu6Var);
            } else {
                yu6Var = yu6Var2;
            }
        }
        return new jga.a<>(yu6Var, new zb7(yu6Var, ((Integer) oqbVar.get(b)).intValue()));
    }

    @Override // defpackage.jga
    public boolean handles(@kya yu6 yu6Var) {
        return true;
    }
}
