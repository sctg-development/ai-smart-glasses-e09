package defpackage;

import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class h78 implements p85 {
    public static final int e = 1;
    public static final int f = 65496;
    public static final int g = 2;
    public final p85 d;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public h78() {
        this(0);
    }

    @Override // defpackage.p85
    public void init(r85 r85Var) {
        this.d.init(r85Var);
    }

    @Override // defpackage.p85
    public int read(q85 q85Var, jnc jncVar) throws IOException {
        return this.d.read(q85Var, jncVar);
    }

    @Override // defpackage.p85
    public void release() {
        this.d.release();
    }

    @Override // defpackage.p85
    public void seek(long j, long j2) {
        this.d.seek(j, j2);
    }

    @Override // defpackage.p85
    public boolean sniff(q85 q85Var) throws IOException {
        return this.d.sniff(q85Var);
    }

    public h78(int i) {
        if ((i & 1) != 0) {
            this.d = new d2f(65496, 2, hfa.V0);
        } else {
            this.d = new i78();
        }
    }
}
