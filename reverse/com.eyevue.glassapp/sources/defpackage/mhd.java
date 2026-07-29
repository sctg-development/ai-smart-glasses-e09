package defpackage;

import android.graphics.RenderEffect;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
@bk7
@p9f({"SMAP\nAndroidRenderEffect.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidRenderEffect.android.kt\nandroidx/compose/ui/graphics/RenderEffect\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,169:1\n1#2:170\n*E\n"})
public abstract class mhd {

    @k1b
    public RenderEffect a;

    public /* synthetic */ mhd(oo3 oo3Var) {
        this();
    }

    @smd(31)
    @dza
    public abstract RenderEffect a();

    @smd(31)
    @dza
    public final RenderEffect asAndroidRenderEffect() {
        RenderEffect renderEffect = this.a;
        if (renderEffect != null) {
            return renderEffect;
        }
        RenderEffect renderEffectA = a();
        this.a = renderEffectA;
        return renderEffectA;
    }

    public boolean isSupported() {
        return Build.VERSION.SDK_INT >= 31;
    }

    private mhd() {
    }
}
