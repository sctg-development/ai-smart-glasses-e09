package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class uk8 {
    public static final r75 e = r75.getEmptyRegistry();
    public ui1 a;
    public r75 b;
    public volatile mca c;
    public volatile ui1 d;

    public uk8(r75 extensionRegistry, ui1 bytes) {
        checkArguments(extensionRegistry, bytes);
        this.b = extensionRegistry;
        this.a = bytes;
    }

    private static void checkArguments(r75 extensionRegistry, ui1 bytes) {
        if (extensionRegistry == null) {
            throw new NullPointerException("found null ExtensionRegistry");
        }
        if (bytes == null) {
            throw new NullPointerException("found null ByteString");
        }
    }

    public static uk8 fromValue(mca value) {
        uk8 uk8Var = new uk8();
        uk8Var.setValue(value);
        return uk8Var;
    }

    private static mca mergeValueAndBytes(mca value, ui1 otherBytes, r75 extensionRegistry) {
        try {
            return value.toBuilder().mergeFrom(otherBytes, extensionRegistry).build();
        } catch (j18 unused) {
            return value;
        }
    }

    public void a(mca defaultInstance) {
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
                    this.d = ui1.e;
                }
            } catch (j18 unused) {
                this.c = defaultInstance;
                this.d = ui1.e;
            }
        }
    }

    public void b(szh writer, int fieldNumber) throws IOException {
        if (this.d != null) {
            writer.writeBytes(fieldNumber, this.d);
            return;
        }
        ui1 ui1Var = this.a;
        if (ui1Var != null) {
            writer.writeBytes(fieldNumber, ui1Var);
        } else if (this.c != null) {
            writer.writeMessage(fieldNumber, this.c);
        } else {
            writer.writeBytes(fieldNumber, ui1.e);
        }
    }

    public void clear() {
        this.a = null;
        this.c = null;
        this.d = null;
    }

    public boolean containsDefaultInstance() {
        ui1 ui1Var;
        ui1 ui1Var2 = this.d;
        ui1 ui1Var3 = ui1.e;
        return ui1Var2 == ui1Var3 || (this.c == null && ((ui1Var = this.a) == null || ui1Var == ui1Var3));
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof uk8)) {
            return false;
        }
        uk8 uk8Var = (uk8) o;
        mca mcaVar = this.c;
        mca mcaVar2 = uk8Var.c;
        if (mcaVar == null && mcaVar2 == null) {
            return toByteString().equals(uk8Var.toByteString());
        }
        if (mcaVar == null || mcaVar2 == null) {
            return mcaVar != null ? mcaVar.equals(uk8Var.getValue(mcaVar.getDefaultInstanceForType())) : getValue(mcaVar2.getDefaultInstanceForType()).equals(mcaVar2);
        }
        return mcaVar.equals(mcaVar2);
    }

    public int getSerializedSize() {
        if (this.d != null) {
            return this.d.size();
        }
        ui1 ui1Var = this.a;
        if (ui1Var != null) {
            return ui1Var.size();
        }
        if (this.c != null) {
            return this.c.getSerializedSize();
        }
        return 0;
    }

    public mca getValue(mca defaultInstance) {
        a(defaultInstance);
        return this.c;
    }

    public int hashCode() {
        return 1;
    }

    public void merge(uk8 other) {
        ui1 ui1Var;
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
        ui1 ui1Var2 = this.a;
        if (ui1Var2 != null && (ui1Var = other.a) != null) {
            this.a = ui1Var2.concat(ui1Var);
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

    public void mergeFrom(o42 input, r75 extensionRegistry) throws IOException {
        if (containsDefaultInstance()) {
            setByteString(input.readBytes(), extensionRegistry);
            return;
        }
        if (this.b == null) {
            this.b = extensionRegistry;
        }
        ui1 ui1Var = this.a;
        if (ui1Var != null) {
            setByteString(ui1Var.concat(input.readBytes()), this.b);
        } else {
            try {
                setValue(this.c.toBuilder().mergeFrom(input, extensionRegistry).build());
            } catch (j18 unused) {
            }
        }
    }

    public void set(uk8 other) {
        this.a = other.a;
        this.c = other.c;
        this.d = other.d;
        r75 r75Var = other.b;
        if (r75Var != null) {
            this.b = r75Var;
        }
    }

    public void setByteString(ui1 bytes, r75 extensionRegistry) {
        checkArguments(extensionRegistry, bytes);
        this.a = bytes;
        this.b = extensionRegistry;
        this.c = null;
        this.d = null;
    }

    public mca setValue(mca value) {
        mca mcaVar = this.c;
        this.a = null;
        this.d = null;
        this.c = value;
        return mcaVar;
    }

    public ui1 toByteString() {
        if (this.d != null) {
            return this.d;
        }
        ui1 ui1Var = this.a;
        if (ui1Var != null) {
            return ui1Var;
        }
        synchronized (this) {
            try {
                if (this.d != null) {
                    return this.d;
                }
                if (this.c == null) {
                    this.d = ui1.e;
                } else {
                    this.d = this.c.toByteString();
                }
                return this.d;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public uk8() {
    }
}
