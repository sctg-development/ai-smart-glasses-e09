package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@xv1
public final class jnf implements gca {
    public final azc a;
    public final boolean b;
    public final int[] c;
    public final ng5[] d;
    public final mca e;

    public jnf(azc syntax, boolean messageSetWireFormat, int[] checkInitialized, ng5[] fields, Object defaultInstance) {
        this.a = syntax;
        this.b = messageSetWireFormat;
        this.c = checkInitialized;
        this.d = fields;
        this.e = (mca) cx7.b(defaultInstance, "defaultInstance");
    }

    public static a newBuilder() {
        return new a();
    }

    public int[] getCheckInitialized() {
        return this.c;
    }

    @Override // defpackage.gca
    public mca getDefaultInstance() {
        return this.e;
    }

    public ng5[] getFields() {
        return this.d;
    }

    @Override // defpackage.gca
    public azc getSyntax() {
        return this.a;
    }

    @Override // defpackage.gca
    public boolean isMessageSetWireFormat() {
        return this.b;
    }

    public static a newBuilder(int numFields) {
        return new a(numFields);
    }

    public static final class a {
        public final List<ng5> a;
        public azc b;
        public boolean c;
        public boolean d;
        public int[] e;
        public Object f;

        public a() {
            this.e = null;
            this.a = new ArrayList();
        }

        public jnf build() {
            if (this.c) {
                throw new IllegalStateException("Builder can only build once");
            }
            if (this.b == null) {
                throw new IllegalStateException("Must specify a proto syntax");
            }
            this.c = true;
            Collections.sort(this.a);
            return new jnf(this.b, this.d, this.e, (ng5[]) this.a.toArray(new ng5[0]), this.f);
        }

        public void withCheckInitialized(int[] checkInitialized) {
            this.e = checkInitialized;
        }

        public void withDefaultInstance(Object defaultInstance) {
            this.f = defaultInstance;
        }

        public void withField(ng5 field) {
            if (this.c) {
                throw new IllegalStateException("Builder can only build once");
            }
            this.a.add(field);
        }

        public void withMessageSetWireFormat(boolean messageSetWireFormat) {
            this.d = messageSetWireFormat;
        }

        public void withSyntax(azc syntax) {
            this.b = (azc) cx7.b(syntax, "syntax");
        }

        public a(int numFields) {
            this.e = null;
            this.a = new ArrayList(numFields);
        }
    }
}
