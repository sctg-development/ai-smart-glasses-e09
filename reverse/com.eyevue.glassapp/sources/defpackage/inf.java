package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@bw1
public final class inf implements hca {
    public final bzc a;
    public final boolean b;
    public final int[] c;
    public final lg5[] d;
    public final lca e;

    public inf(bzc syntax, boolean messageSetWireFormat, int[] checkInitialized, lg5[] fields, Object defaultInstance) {
        this.a = syntax;
        this.b = messageSetWireFormat;
        this.c = checkInitialized;
        this.d = fields;
        this.e = (lca) bx7.b(defaultInstance, "defaultInstance");
    }

    public static a newBuilder() {
        return new a();
    }

    public int[] getCheckInitialized() {
        return this.c;
    }

    @Override // defpackage.hca
    public lca getDefaultInstance() {
        return this.e;
    }

    public lg5[] getFields() {
        return this.d;
    }

    @Override // defpackage.hca
    public bzc getSyntax() {
        return this.a;
    }

    @Override // defpackage.hca
    public boolean isMessageSetWireFormat() {
        return this.b;
    }

    public static a newBuilder(int numFields) {
        return new a(numFields);
    }

    public static final class a {
        public final List<lg5> a;
        public bzc b;
        public boolean c;
        public boolean d;
        public int[] e;
        public Object f;

        public a() {
            this.e = null;
            this.a = new ArrayList();
        }

        public inf build() {
            if (this.c) {
                throw new IllegalStateException("Builder can only build once");
            }
            if (this.b == null) {
                throw new IllegalStateException("Must specify a proto syntax");
            }
            this.c = true;
            Collections.sort(this.a);
            return new inf(this.b, this.d, this.e, (lg5[]) this.a.toArray(new lg5[0]), this.f);
        }

        public void withCheckInitialized(int[] checkInitialized) {
            this.e = checkInitialized;
        }

        public void withDefaultInstance(Object defaultInstance) {
            this.f = defaultInstance;
        }

        public void withField(lg5 field) {
            if (this.c) {
                throw new IllegalStateException("Builder can only build once");
            }
            this.a.add(field);
        }

        public void withMessageSetWireFormat(boolean messageSetWireFormat) {
            this.d = messageSetWireFormat;
        }

        public void withSyntax(bzc syntax) {
            this.b = (bzc) bx7.b(syntax, "syntax");
        }

        public a(int numFields) {
            this.e = null;
            this.a = new ArrayList(numFields);
        }
    }
}
