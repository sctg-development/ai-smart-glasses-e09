package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class vp1 {

    @p9f({"SMAP\nCanvasDrawScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CanvasDrawScope.kt\nandroidx/compose/ui/graphics/drawscope/CanvasDrawScopeKt$asDrawTransform$1\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/graphics/InlineClassHelperKt\n*L\n1#1,791:1\n33#2,7:792\n*S KotlinDebug\n*F\n+ 1 CanvasDrawScope.kt\nandroidx/compose/ui/graphics/drawscope/CanvasDrawScopeKt$asDrawTransform$1\n*L\n745#1:792,7\n*E\n"})
    public static final class a implements hi4 {
        public final /* synthetic */ ph4 a;

        public a(ph4 ph4Var) {
            this.a = ph4Var;
        }

        @Override // defpackage.hi4
        /* JADX INFO: renamed from: clipPath-mtrdD-E */
        public void mo2188clipPathmtrdDE(@dza w1c w1cVar, int i) {
            this.a.getCanvas().mo751clipPathmtrdDE(w1cVar, i);
        }

        @Override // defpackage.hi4
        /* JADX INFO: renamed from: clipRect-N_I0leg */
        public void mo2189clipRectN_I0leg(float f, float f2, float f3, float f4, int i) {
            this.a.getCanvas().mo752clipRectN_I0leg(f, f2, f3, f4, i);
        }

        @Override // defpackage.hi4
        /* JADX INFO: renamed from: getCenter-F1C5BW0 */
        public long mo2190getCenterF1C5BW0() {
            return c4f.m983getCenteruvyYCjk(mo2191getSizeNHjbRc());
        }

        @Override // defpackage.hi4
        /* JADX INFO: renamed from: getSize-NH-jbRc */
        public long mo2191getSizeNHjbRc() {
            return this.a.mo3854getSizeNHjbRc();
        }

        @Override // defpackage.hi4
        public void inset(float f, float f2, float f3, float f4) {
            cp1 canvas = this.a.getCanvas();
            ph4 ph4Var = this.a;
            long jSize = c4f.Size(v3f.m4818getWidthimpl(mo2191getSizeNHjbRc()) - (f3 + f), v3f.m4815getHeightimpl(mo2191getSizeNHjbRc()) - (f4 + f2));
            if (!(v3f.m4818getWidthimpl(jSize) >= 0.0f && v3f.m4815getHeightimpl(jSize) >= 0.0f)) {
                np7.throwIllegalArgumentException("Width and height must be greater than or equal to zero");
            }
            ph4Var.mo3855setSizeuvyYCjk(jSize);
            canvas.translate(f, f2);
        }

        @Override // defpackage.hi4
        /* JADX INFO: renamed from: rotate-Uv8p0NA */
        public void mo2192rotateUv8p0NA(float f, long j) {
            cp1 canvas = this.a.getCanvas();
            canvas.translate(kib.m2899getXimpl(j), kib.m2900getYimpl(j));
            canvas.rotate(f);
            canvas.translate(-kib.m2899getXimpl(j), -kib.m2900getYimpl(j));
        }

        @Override // defpackage.hi4
        /* JADX INFO: renamed from: scale-0AR0LA0 */
        public void mo2193scale0AR0LA0(float f, float f2, long j) {
            cp1 canvas = this.a.getCanvas();
            canvas.translate(kib.m2899getXimpl(j), kib.m2900getYimpl(j));
            canvas.scale(f, f2);
            canvas.translate(-kib.m2899getXimpl(j), -kib.m2900getYimpl(j));
        }

        @Override // defpackage.hi4
        /* JADX INFO: renamed from: transform-58bKbWc */
        public void mo2194transform58bKbWc(@dza float[] fArr) {
            this.a.getCanvas().mo753concat58bKbWc(fArr);
        }

        @Override // defpackage.hi4
        public void translate(float f, float f2) {
            this.a.getCanvas().translate(f, f2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final hi4 asDrawTransform(ph4 ph4Var) {
        return new a(ph4Var);
    }
}
