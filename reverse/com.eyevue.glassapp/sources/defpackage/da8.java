package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class da8 extends z98 {
    public String h;
    public boolean i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da8(@dza j78 j78Var, @dza gm6<? super a88, u1h> gm6Var) {
        super(j78Var, gm6Var);
        t08.checkNotNullParameter(j78Var, "json");
        t08.checkNotNullParameter(gm6Var, "nodeConsumer");
        this.i = true;
    }

    @Override // defpackage.z98, defpackage.j2
    @dza
    public a88 getCurrent() {
        return new i98(z());
    }

    @Override // defpackage.z98, defpackage.j2
    public void putElement(@dza String str, @dza a88 a88Var) {
        t08.checkNotNullParameter(str, "key");
        t08.checkNotNullParameter(a88Var, "element");
        if (!this.i) {
            Map<String, a88> mapZ = z();
            String str2 = this.h;
            if (str2 == null) {
                t08.throwUninitializedPropertyAccessException("tag");
                str2 = null;
            }
            mapZ.put(str2, a88Var);
            this.i = true;
            return;
        }
        if (a88Var instanceof n98) {
            this.h = ((n98) a88Var).getContent();
            this.i = false;
        } else {
            if (a88Var instanceof i98) {
                throw q88.InvalidKeyKindException(k98.a.getDescriptor());
            }
            if (!(a88Var instanceof k78)) {
                throw new ixa();
            }
            throw q88.InvalidKeyKindException(m78.a.getDescriptor());
        }
    }
}
