package defpackage;

import java.util.Collection;

/* JADX INFO: loaded from: classes5.dex */
@d17(serializable = true)
@np4
public class xr4 extends sk7<Object, Object> {
    public static final xr4 F = new xr4();
    private static final long serialVersionUID = 0;

    private xr4() {
        super(uk7.of(), 0);
    }

    private Object readResolve() {
        return F;
    }

    @Override // defpackage.al7, defpackage.f3, defpackage.ena
    public uk7<Object, Collection<Object>> asMap() {
        return super.asMap();
    }
}
