package defpackage;

import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class o21 {
    public static final int g = 2;

    @kya
    public final UUID a;

    @kya
    public final UUID b;
    public final int c;
    public final int d;
    public boolean e;
    public int f;

    public o21(@kya UUID uuid, @kya UUID uuid2, int i) {
        this(uuid, uuid2, i, 2);
    }

    public boolean equals(@l1b Object obj) {
        if (!(obj instanceof o21)) {
            return false;
        }
        o21 o21Var = (o21) obj;
        return this.a.equals(o21Var.getServiceUUID()) && this.b.equals(o21Var.getCharacteristicUUID());
    }

    @kya
    public UUID getCharacteristicUUID() {
        return this.b;
    }

    public int getRequiredProperty() {
        return this.c;
    }

    public int getRetryCount() {
        return this.f;
    }

    public int getRetryLimit() {
        return this.d;
    }

    @kya
    public UUID getServiceUUID() {
        return this.a;
    }

    public boolean hasProperty(int i) {
        return (this.c & i) == i;
    }

    public int hashCode() {
        return this.a.hashCode() + this.b.hashCode();
    }

    public boolean isEnable() {
        return this.e;
    }

    public boolean isOverLimit() {
        int i = this.f + 1;
        this.f = i;
        return i > this.d;
    }

    public o21 setEnable(boolean z) {
        this.e = z;
        return this;
    }

    public o21 setRetryCount(int i) {
        this.f = i;
        return this;
    }

    public String toString() {
        return "BleCharacteristic{serviceUUID=" + x9h.read16BitUUID(this.a) + ", characteristicUUID=" + x9h.read16BitUUID(this.b) + ", requiredProperty=" + this.c + ", retryLimit=" + this.d + ", retryCount=" + this.f + ", enable=" + this.e + '}';
    }

    public o21(@kya UUID uuid, @kya UUID uuid2, int i, int i2) {
        this.e = true;
        this.a = uuid;
        this.b = uuid2;
        this.c = i;
        this.d = i2;
    }
}
