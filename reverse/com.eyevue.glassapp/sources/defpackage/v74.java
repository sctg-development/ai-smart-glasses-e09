package defpackage;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public final class v74 {
    private v74() {
        throw new UnsupportedOperationException();
    }

    public static t57 fixIfDisliked(t57 t57Var) {
        return isDisliked(t57Var) ? t57.from(t57Var.getHue(), t57Var.getChroma(), 70.0d) : t57Var;
    }

    public static boolean isDisliked(t57 t57Var) {
        return ((((double) Math.round(t57Var.getHue())) > 90.0d ? 1 : (((double) Math.round(t57Var.getHue())) == 90.0d ? 0 : -1)) >= 0 && (((double) Math.round(t57Var.getHue())) > 111.0d ? 1 : (((double) Math.round(t57Var.getHue())) == 111.0d ? 0 : -1)) <= 0) && ((((double) Math.round(t57Var.getChroma())) > 16.0d ? 1 : (((double) Math.round(t57Var.getChroma())) == 16.0d ? 0 : -1)) > 0) && ((((double) Math.round(t57Var.getTone())) > 70.0d ? 1 : (((double) Math.round(t57Var.getTone())) == 70.0d ? 0 : -1)) < 0);
    }
}
