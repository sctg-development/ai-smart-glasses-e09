package defpackage;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

/* JADX INFO: loaded from: classes7.dex */
@t65
public final class v9h implements Externalizable {

    @dza
    public static final a c = new a(null);
    private static final long serialVersionUID = 0;
    public long a;
    public long b;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public v9h(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    private final Object readResolve() {
        return p9h.c.fromLongs(this.a, this.b);
    }

    public final long getLeastSignificantBits() {
        return this.b;
    }

    public final long getMostSignificantBits() {
        return this.a;
    }

    @Override // java.io.Externalizable
    public void readExternal(@dza ObjectInput objectInput) {
        t08.checkNotNullParameter(objectInput, "input");
        this.a = objectInput.readLong();
        this.b = objectInput.readLong();
    }

    public final void setLeastSignificantBits(long j) {
        this.b = j;
    }

    public final void setMostSignificantBits(long j) {
        this.a = j;
    }

    @Override // java.io.Externalizable
    public void writeExternal(@dza ObjectOutput objectOutput) throws IOException {
        t08.checkNotNullParameter(objectOutput, "output");
        objectOutput.writeLong(this.a);
        objectOutput.writeLong(this.b);
    }

    public v9h() {
        this(0L, 0L);
    }
}
