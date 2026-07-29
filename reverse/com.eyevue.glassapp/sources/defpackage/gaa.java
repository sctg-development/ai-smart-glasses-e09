package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public enum gaa {
    LOW(0.5f),
    NORMAL(1.0f),
    HIGH(1.5f);

    public final float a;

    gaa(float f) {
        this.a = f;
    }

    public float getMultiplier() {
        return this.a;
    }
}
