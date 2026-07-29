package defpackage;

import java.util.Collection;

/* JADX INFO: loaded from: classes5.dex */
@d17(serializable = true)
@np4
public class yr4 extends pl7<Object, Object> {
    public static final yr4 L = new yr4();
    private static final long serialVersionUID = 0;

    private yr4() {
        super(uk7.of(), 0, null);
    }

    private Object readResolve() {
        return L;
    }

    @Override // defpackage.al7, defpackage.f3, defpackage.ena
    public uk7<Object, Collection<Object>> asMap() {
        return super.asMap();
    }
}
