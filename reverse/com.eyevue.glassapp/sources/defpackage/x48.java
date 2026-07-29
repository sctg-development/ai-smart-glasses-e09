package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class x48 implements Closeable {
    public final rq3 a;
    public b58 b;
    public Reader c;

    public x48(Reader reader) {
        this(new v48(a(reader)));
        this.c = reader;
    }

    public static String a(Reader reader) {
        StringBuilder sb = new StringBuilder();
        try {
            char[] cArr = new char[2048];
            while (true) {
                int i = reader.read(cArr, 0, 2048);
                if (i < 0) {
                    return sb.toString();
                }
                sb.append(cArr, 0, i);
            }
        } catch (Exception e) {
            throw new t48("read string from reader error", e);
        }
    }

    private void endStructure() {
        int i;
        b58 b58Var = this.b.a;
        this.b = b58Var;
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

    private void readAfter() {
        b58 b58Var = this.b;
        int i = b58Var.b;
        int i2 = 1002;
        switch (i) {
            case 1001:
            case 1003:
                break;
            case 1002:
                i2 = 1003;
                break;
            case 1004:
                i2 = 1005;
                break;
            case 1005:
                i2 = -1;
                break;
            default:
                throw new t48("illegal state : " + i);
        }
        if (i2 != -1) {
            b58Var.b = i2;
        }
    }

    private void readBefore() {
        int i = this.b.b;
        switch (i) {
            case 1001:
            case 1004:
                return;
            case 1002:
                this.a.accept(17);
                return;
            case 1003:
            case 1005:
                this.a.accept(16);
                return;
            default:
                throw new t48("illegal state : " + i);
        }
    }

    private void startStructure() {
        switch (this.b.b) {
            case 1001:
            case 1004:
                return;
            case 1002:
                this.a.accept(17);
                return;
            case 1003:
            case 1005:
                this.a.accept(16);
                return;
            default:
                throw new t48("illegal state : " + this.b.b);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.e.close();
        Reader reader = this.c;
        if (reader != null) {
            try {
                reader.close();
            } catch (IOException e) {
                throw new t48("closed reader error", e);
            }
        }
    }

    public void config(te5 te5Var, boolean z) {
        this.a.config(te5Var, z);
    }

    public void endArray() {
        this.a.accept(15);
        endStructure();
    }

    public void endObject() {
        this.a.accept(13);
        endStructure();
    }

    public boolean hasNext() {
        if (this.b == null) {
            throw new t48("context is null");
        }
        int i = this.a.e.token();
        int i2 = this.b.b;
        switch (i2) {
            case 1001:
            case 1003:
                return i != 13;
            case 1002:
            default:
                throw new t48("illegal state : " + i2);
            case 1004:
            case 1005:
                return i != 15;
        }
    }

    public int peek() {
        return this.a.e.token();
    }

    public Integer readInteger() {
        Object obj;
        if (this.b == null) {
            obj = this.a.parse();
        } else {
            readBefore();
            obj = this.a.parse();
            readAfter();
        }
        return kvg.castToInt(obj);
    }

    public Long readLong() {
        Object obj;
        if (this.b == null) {
            obj = this.a.parse();
        } else {
            readBefore();
            obj = this.a.parse();
            readAfter();
        }
        return kvg.castToLong(obj);
    }

    public <T> T readObject(bvg<T> bvgVar) {
        return (T) readObject(bvgVar.a);
    }

    public String readString() {
        Object obj;
        if (this.b == null) {
            obj = this.a.parse();
        } else {
            readBefore();
            obj = this.a.parse();
            readAfter();
        }
        return kvg.castToString(obj);
    }

    public void startArray() {
        if (this.b == null) {
            this.b = new b58(null, 1004);
        } else {
            startStructure();
            this.b = new b58(this.b, 1004);
        }
        this.a.accept(14);
    }

    public void startObject() {
        if (this.b == null) {
            this.b = new b58(null, 1001);
        } else {
            startStructure();
            this.b = new b58(this.b, 1001);
        }
        this.a.accept(12);
    }

    public <T> T readObject(Type type) {
        if (this.b == null) {
            return (T) this.a.parseObject(type);
        }
        readBefore();
        T t = (T) this.a.parseObject(type);
        readAfter();
        return t;
    }

    public x48(v48 v48Var) {
        this(new rq3(v48Var));
    }

    public x48(rq3 rq3Var) {
        this.a = rq3Var;
    }

    public <T> T readObject(Class<T> cls) {
        if (this.b == null) {
            return (T) this.a.parseObject((Class) cls);
        }
        readBefore();
        T t = (T) this.a.parseObject((Class) cls);
        readAfter();
        return t;
    }

    public void readObject(Object obj) {
        if (this.b == null) {
            this.a.parseObject(obj);
            return;
        }
        readBefore();
        this.a.parseObject(obj);
        readAfter();
    }

    public Object readObject() {
        if (this.b == null) {
            return this.a.parse();
        }
        readBefore();
        Object obj = this.a.parse();
        readAfter();
        return obj;
    }

    public Object readObject(Map map) {
        if (this.b == null) {
            return this.a.parseObject(map);
        }
        readBefore();
        Object object = this.a.parseObject(map);
        readAfter();
        return object;
    }
}
