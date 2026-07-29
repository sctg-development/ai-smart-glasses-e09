package defpackage;

import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
@bk7
@p9f({"SMAP\nBrush.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Brush.kt\nandroidx/compose/ui/graphics/ShaderBrush\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,670:1\n1#2:671\n*E\n"})
public abstract class zoe extends qc1 {

    @k1b
    public Shader c;
    public long d;

    public zoe() {
        super(null);
        this.d = v3f.b.m4826getUnspecifiedNHjbRc();
    }

    @Override // defpackage.qc1
    /* JADX INFO: renamed from: applyTo-Pq9zytI */
    public final void mo3827applyToPq9zytI(long j, @dza pvb pvbVar, float f) {
        Shader shaderMo1090createShaderuvyYCjk = this.c;
        if (shaderMo1090createShaderuvyYCjk == null || !v3f.m4814equalsimpl0(this.d, j)) {
            if (v3f.m4820isEmptyimpl(j)) {
                shaderMo1090createShaderuvyYCjk = null;
                this.c = null;
                this.d = v3f.b.m4826getUnspecifiedNHjbRc();
            } else {
                shaderMo1090createShaderuvyYCjk = mo1090createShaderuvyYCjk(j);
                this.c = shaderMo1090createShaderuvyYCjk;
                this.d = j;
            }
        }
        long jMo3882getColor0d7_KjU = pvbVar.mo3882getColor0d7_KjU();
        e92.a aVar = e92.b;
        if (!e92.m1585equalsimpl0(jMo3882getColor0d7_KjU, aVar.m1610getBlack0d7_KjU())) {
            pvbVar.mo3888setColor8_81llA(aVar.m1610getBlack0d7_KjU());
        }
        if (!t08.areEqual(pvbVar.getShader(), shaderMo1090createShaderuvyYCjk)) {
            pvbVar.setShader(shaderMo1090createShaderuvyYCjk);
        }
        if (pvbVar.getAlpha() == f) {
            return;
        }
        pvbVar.setAlpha(f);
    }

    @dza
    /* JADX INFO: renamed from: createShader-uvyYCjk */
    public abstract Shader mo1090createShaderuvyYCjk(long j);
}
