package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class z98 extends j2 {

    @dza
    public final Map<String, a88> g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z98(@dza j78 j78Var, @dza gm6<? super a88, u1h> gm6Var) {
        super(j78Var, gm6Var, null);
        t08.checkNotNullParameter(j78Var, "json");
        t08.checkNotNullParameter(gm6Var, "nodeConsumer");
        this.g = new LinkedHashMap();
    }

    @Override // defpackage.ywf, defpackage.ym2
    public <T> void encodeNullableSerializableElement(@dza hhe hheVar, int i, @dza gie<? super T> gieVar, @k1b T t) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        t08.checkNotNullParameter(gieVar, "serializer");
        if (t != null || this.d.getExplicitNulls()) {
            super.encodeNullableSerializableElement(hheVar, i, gieVar, t);
        }
    }

    @Override // defpackage.j2
    @dza
    public a88 getCurrent() {
        return new i98(this.g);
    }

    @Override // defpackage.j2
    public void putElement(@dza String str, @dza a88 a88Var) {
        t08.checkNotNullParameter(str, "key");
        t08.checkNotNullParameter(a88Var, "element");
        this.g.put(str, a88Var);
    }

    @dza
    public final Map<String, a88> z() {
        return this.g;
    }
}
