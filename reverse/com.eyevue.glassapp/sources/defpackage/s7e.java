package defpackage;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class s7e extends xm4 {
    public s7e(t57 t57Var, boolean z, double d) {
        super(t57Var, abh.CONTENT, z, d, jeg.fromHueAndChroma(t57Var.getHue(), t57Var.getChroma()), jeg.fromHueAndChroma(t57Var.getHue(), Math.max(t57Var.getChroma() - 32.0d, t57Var.getChroma() * 0.5d)), jeg.fromHct(v74.fixIfDisliked(new jzf(t57Var).getAnalogousColors(3, 6).get(2))), jeg.fromHueAndChroma(t57Var.getHue(), t57Var.getChroma() / 8.0d), jeg.fromHueAndChroma(t57Var.getHue(), (t57Var.getChroma() / 8.0d) + 4.0d));
    }
}
