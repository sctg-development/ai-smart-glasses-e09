package defpackage;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes3.dex */
public class e58 implements Closeable, Flushable {
    public kie a;
    public z48 b;
    public b58 c;

    public e58(Writer writer) {
        kie kieVar = new kie(writer);
        this.a = kieVar;
        this.b = new z48(kieVar);
    }

    private void afterWriter() {
        int i;
        b58 b58Var = this.c;
        if (b58Var == null) {
            return;
        }
        switch (b58Var.b) {
            case 1001:
            case 1003:
                i = 1002;
                break;
            case 1002:
                i = 1003;
                break;
            case 1004:
                i = 1005;
                break;
            default:
                i = -1;
                break;
        }
        if (i != -1) {
            b58Var.b = i;
        }
    }

    private void beforeWrite() {
        b58 b58Var = this.c;
        if (b58Var == null) {
            return;
        }
        int i = b58Var.b;
        if (i == 1002) {
            this.a.write(58);
        } else if (i == 1003) {
            this.a.write(44);
        } else {
            if (i != 1005) {
                return;
            }
            this.a.write(44);
        }
    }

    private void beginStructure() {
        int i = this.c.b;
        switch (i) {
            case 1001:
            case 1004:
                return;
            case 1002:
                this.a.write(58);
                return;
            case 1003:
            default:
                throw new t48("illegal state : " + i);
            case 1005:
                this.a.write(44);
                return;
        }
    }

    private void endStructure() {
        b58 b58Var = this.c.a;
        this.c = b58Var;
        if (b58Var == null) {
            return;
        }
        int i = b58Var.b;
        int i2 = 1002;
        if (i != 1001) {
            if (i != 1002) {
                i2 = i != 1004 ? -1 : 1005;
            } else {
                i2 = 1003;
            }
        }
        if (i2 != -1) {
            b58Var.b = i2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    public void config(cje cjeVar, boolean z) {
        this.a.config(cjeVar, z);
    }

    public void endArray() {
        this.a.write(93);
        endStructure();
    }

    public void endObject() {
        this.a.write(125);
        endStructure();
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.a.flush();
    }

    public void startArray() {
        if (this.c != null) {
            beginStructure();
        }
        this.c = new b58(this.c, 1004);
        this.a.write(91);
    }

    public void startObject() {
        if (this.c != null) {
            beginStructure();
        }
        this.c = new b58(this.c, 1001);
        this.a.write(123);
    }

    public void writeKey(String str) {
        writeObject(str);
    }

    public void writeObject(String str) {
        beforeWrite();
        this.b.write(str);
        afterWriter();
    }

    public void writeValue(Object obj) {
        writeObject(obj);
    }

    public void writeObject(Object obj) {
        beforeWrite();
        this.b.write(obj);
        afterWriter();
    }
}
