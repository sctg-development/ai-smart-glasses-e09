package defpackage;

import java.io.ObjectStreamException;
import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class isa implements b69, Serializable {
    private static final long serialVersionUID = 7535258609338176893L;
    public String a;

    @Override // defpackage.b69
    public String getName() {
        return this.a;
    }

    public Object readResolve() throws ObjectStreamException {
        return c69.getLogger(getName());
    }
}
