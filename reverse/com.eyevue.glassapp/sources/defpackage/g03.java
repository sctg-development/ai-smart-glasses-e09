package defpackage;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public final class g03 {
    public jeg a;
    public jeg b;
    public jeg c;
    public jeg d;
    public jeg e;
    public jeg f;

    private g03(int i, boolean z) {
        t57 t57VarFromInt = t57.fromInt(i);
        double hue = t57VarFromInt.getHue();
        double chroma = t57VarFromInt.getChroma();
        if (z) {
            this.a = jeg.fromHueAndChroma(hue, chroma);
            this.b = jeg.fromHueAndChroma(hue, chroma / 3.0d);
            this.c = jeg.fromHueAndChroma(60.0d + hue, chroma / 2.0d);
            this.d = jeg.fromHueAndChroma(hue, Math.min(chroma / 12.0d, 4.0d));
            this.e = jeg.fromHueAndChroma(hue, Math.min(chroma / 6.0d, 8.0d));
        } else {
            this.a = jeg.fromHueAndChroma(hue, Math.max(48.0d, chroma));
            this.b = jeg.fromHueAndChroma(hue, 16.0d);
            this.c = jeg.fromHueAndChroma(60.0d + hue, 24.0d);
            this.d = jeg.fromHueAndChroma(hue, 4.0d);
            this.e = jeg.fromHueAndChroma(hue, 8.0d);
        }
        this.f = jeg.fromHueAndChroma(25.0d, 84.0d);
    }

    public static g03 contentOf(int i) {
        return new g03(i, true);
    }

    public static g03 of(int i) {
        return new g03(i, false);
    }
}
