package defpackage;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class usb {
    public static usb create(int i, wqa wqaVar) {
        return new uj0(i, wqaVar);
    }

    public fb4 getKey() {
        return getMutation().getKey();
    }

    public abstract int getLargestBatchId();

    public abstract wqa getMutation();
}
