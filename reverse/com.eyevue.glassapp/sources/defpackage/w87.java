package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class w87 {

    @dza
    public final y4g a;
    public int b = -1;
    public float c;

    public w87(@dza y4g y4gVar) {
        this.a = y4gVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    private final float get(int i, boolean z, boolean z2, boolean z3) {
        boolean z4;
        int i2 = 1;
        if (z) {
            int lineForOffset = pi8.getLineForOffset(this.a.getLayout(), i, z);
            int lineStart = this.a.getLineStart(lineForOffset);
            int lineEnd = this.a.getLineEnd(lineForOffset);
            if (i == lineStart || i == lineEnd) {
                z4 = true;
            } else {
                z4 = false;
            }
        } else {
            z4 = false;
        }
        int i3 = i * 4;
        if (!z3) {
            i2 = z4 ? 2 : 3;
        } else if (z4) {
            i2 = 0;
        }
        int i4 = i3 + i2;
        if (this.b == i4) {
            return this.c;
        }
        float primaryHorizontal = z3 ? this.a.getPrimaryHorizontal(i, z) : this.a.getSecondaryHorizontal(i, z);
        if (z2) {
            this.b = i4;
            this.c = primaryHorizontal;
        }
        return primaryHorizontal;
    }

    @dza
    public final y4g getLayout() {
        return this.a;
    }

    public final float getPrimaryDownstream(int i) {
        return get(i, false, false, true);
    }

    public final float getPrimaryUpstream(int i) {
        return get(i, true, true, true);
    }

    public final float getSecondaryDownstream(int i) {
        return get(i, false, false, false);
    }

    public final float getSecondaryUpstream(int i) {
        return get(i, true, true, false);
    }
}
