package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class bva {
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;

    public bva(boolean isConnected, boolean isValidated, boolean isMetered, boolean isNotRoaming) {
        this.a = isConnected;
        this.b = isValidated;
        this.c = isMetered;
        this.d = isNotRoaming;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof bva)) {
            return false;
        }
        bva bvaVar = (bva) o;
        return this.a == bvaVar.a && this.b == bvaVar.b && this.c == bvaVar.c && this.d == bvaVar.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public int hashCode() {
        ?? r0 = this.a;
        int i = r0;
        if (this.b) {
            i = r0 + 16;
        }
        int i2 = i;
        if (this.c) {
            i2 = i + 256;
        }
        return this.d ? i2 + 4096 : i2;
    }

    public boolean isConnected() {
        return this.a;
    }

    public boolean isMetered() {
        return this.c;
    }

    public boolean isNotRoaming() {
        return this.d;
    }

    public boolean isValidated() {
        return this.b;
    }

    @kya
    public String toString() {
        return String.format("[ Connected=%b Validated=%b Metered=%b NotRoaming=%b ]", Boolean.valueOf(this.a), Boolean.valueOf(this.b), Boolean.valueOf(this.c), Boolean.valueOf(this.d));
    }
}
