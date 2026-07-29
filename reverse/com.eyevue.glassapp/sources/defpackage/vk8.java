package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class vk8 {
    public vi1 a;
    public q75 b;
    public volatile lca c;
    public volatile vi1 d;

    public vk8(q75 extensionRegistry, vi1 bytes) {
        checkArguments(extensionRegistry, bytes);
        this.b = extensionRegistry;
        this.a = bytes;
    }

    private static void checkArguments(q75 extensionRegistry, vi1 bytes) {
        if (extensionRegistry == null) {
            throw new NullPointerException("found null ExtensionRegistry");
        }
        if (bytes == null) {
            throw new NullPointerException("found null ByteString");
        }
    }

    public static vk8 fromValue(lca value) {
        vk8 vk8Var = new vk8();
        vk8Var.setValue(value);
        return vk8Var;
    }

    private static lca mergeValueAndBytes(lca value, vi1 otherBytes, q75 extensionRegistry) {
        try {
            return value.toBuilder().mergeFrom(otherBytes, extensionRegistry).build();
        } catch (i18 unused) {
            return value;
        }
    }

    public void a(lca defaultInstance) {
        if (this.c != null) {
            return;
        }
        synchronized (this) {
            if (this.c != null) {
                return;
            }
            try {
                if (this.a != null) {
                    this.c = defaultInstance.getParserForType().parseFrom(this.a, this.b);
                    this.d = this.a;
                } else {
                    this.c = defaultInstance;
                    this.d = vi1.e;
                }
            } catch (i18 unused) {
                this.c = defaultInstance;
                this.d = vi1.e;
            }
        }
    }

    public void b(rzh writer, int fieldNumber) throws IOException {
        if (this.d != null) {
            writer.writeBytes(fieldNumber, this.d);
            return;
        }
        vi1 vi1Var = this.a;
        if (vi1Var != null) {
            writer.writeBytes(fieldNumber, vi1Var);
        } else if (this.c != null) {
            writer.writeMessage(fieldNumber, this.c);
        } else {
            writer.writeBytes(fieldNumber, vi1.e);
        }
    }

    public void clear() {
        this.a = null;
        this.c = null;
        this.d = null;
    }

    public boolean containsDefaultInstance() {
        vi1 vi1Var;
        vi1 vi1Var2 = this.d;
        vi1 vi1Var3 = vi1.e;
        return vi1Var2 == vi1Var3 || (this.c == null && ((vi1Var = this.a) == null || vi1Var == vi1Var3));
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof vk8)) {
            return false;
        }
        vk8 vk8Var = (vk8) o;
        lca lcaVar = this.c;
        lca lcaVar2 = vk8Var.c;
        if (lcaVar == null && lcaVar2 == null) {
            return toByteString().equals(vk8Var.toByteString());
        }
        if (lcaVar == null || lcaVar2 == null) {
            return lcaVar != null ? lcaVar.equals(vk8Var.getValue(lcaVar.getDefaultInstanceForType())) : getValue(lcaVar2.getDefaultInstanceForType()).equals(lcaVar2);
        }
        return lcaVar.equals(lcaVar2);
    }

    public int getSerializedSize() {
        if (this.d != null) {
            return this.d.size();
        }
        vi1 vi1Var = this.a;
        if (vi1Var != null) {
            return vi1Var.size();
        }
        if (this.c != null) {
            return this.c.getSerializedSize();
        }
        return 0;
    }

    public lca getValue(lca defaultInstance) {
        a(defaultInstance);
        return this.c;
    }

    public int hashCode() {
        return 1;
    }

    public void merge(vk8 other) {
        vi1 vi1Var;
        if (other.containsDefaultInstance()) {
            return;
        }
        if (containsDefaultInstance()) {
            set(other);
            return;
        }
        if (this.b == null) {
            this.b = other.b;
        }
        vi1 vi1Var2 = this.a;
        if (vi1Var2 != null && (vi1Var = other.a) != null) {
            this.a = vi1Var2.concat(vi1Var);
            return;
        }
        if (this.c == null && other.c != null) {
            setValue(mergeValueAndBytes(other.c, this.a, this.b));
        } else if (this.c == null || other.c != null) {
            setValue(this.c.toBuilder().mergeFrom(other.c).build());
        } else {
            setValue(mergeValueAndBytes(this.c, other.a, other.b));
        }
    }

    public void mergeFrom(n42 input, q75 extensionRegistry) throws IOException {
        if (containsDefaultInstance()) {
            setByteString(input.readBytes(), extensionRegistry);
            return;
        }
        if (this.b == null) {
            this.b = extensionRegistry;
        }
        vi1 vi1Var = this.a;
        if (vi1Var != null) {
            setByteString(vi1Var.concat(input.readBytes()), this.b);
        } else {
            try {
                setValue(this.c.toBuilder().mergeFrom(input, extensionRegistry).build());
            } catch (i18 unused) {
            }
        }
    }

    public void set(vk8 other) {
        this.a = other.a;
        this.c = other.c;
        this.d = other.d;
        q75 q75Var = other.b;
        if (q75Var != null) {
            this.b = q75Var;
        }
    }

    public void setByteString(vi1 bytes, q75 extensionRegistry) {
        checkArguments(extensionRegistry, bytes);
        this.a = bytes;
        this.b = extensionRegistry;
        this.c = null;
        this.d = null;
    }

    public lca setValue(lca value) {
        lca lcaVar = this.c;
        this.a = null;
        this.d = null;
        this.c = value;
        return lcaVar;
    }

    public vi1 toByteString() {
        if (this.d != null) {
            return this.d;
        }
        vi1 vi1Var = this.a;
        if (vi1Var != null) {
            return vi1Var;
        }
        synchronized (this) {
            try {
                if (this.d != null) {
                    return this.d;
                }
                if (this.c == null) {
                    this.d = vi1.e;
                } else {
                    this.d = this.c.toByteString();
                }
                return this.d;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public vk8() {
    }
}
