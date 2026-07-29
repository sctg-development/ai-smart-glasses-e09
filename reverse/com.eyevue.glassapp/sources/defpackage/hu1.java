package defpackage;

import android.util.Pair;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class hu1 extends ju1 {
    public final byte[] a;

    public hu1(UUID uuid, Integer num, byte[] bArr) {
        super(uuid, num);
        this.a = bArr;
    }

    @Override // android.util.Pair
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hu1)) {
            return (obj instanceof ju1) && super.equals(obj);
        }
        if (super.equals(obj)) {
            return Arrays.equals(this.a, ((hu1) obj).a);
        }
        return false;
    }

    @Override // android.util.Pair
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(this.a);
    }

    @Override // defpackage.ju1, android.util.Pair
    public String toString() {
        return "CharacteristicChangedEvent{UUID=" + ((UUID) ((Pair) this).first).toString() + ", instanceId=" + ((Integer) ((Pair) this).second).toString() + ", data=" + Arrays.toString(this.a) + '}';
    }
}
