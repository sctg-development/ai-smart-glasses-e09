package defpackage;

import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nShaderBrushSpan.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShaderBrushSpan.android.kt\nandroidx/compose/ui/text/platform/style/ShaderBrushSpan\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,56:1\n81#2:57\n107#2,2:58\n*S KotlinDebug\n*F\n+ 1 ShaderBrushSpan.android.kt\nandroidx/compose/ui/text/platform/style/ShaderBrushSpan\n*L\n41#1:57\n41#1:58,2\n*E\n"})
public final class ape extends CharacterStyle implements UpdateAppearance {
    public static final int e = 0;

    @dza
    public final zoe a;
    public final float b;

    @dza
    public final jqa c = o7f.mutableStateOf$default(v3f.m4806boximpl(v3f.b.m4826getUnspecifiedNHjbRc()), null, 2, null);

    @dza
    public final bff<Shader> d = j7f.derivedStateOf(new a());

    @p9f({"SMAP\nShaderBrushSpan.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShaderBrushSpan.android.kt\nandroidx/compose/ui/text/platform/style/ShaderBrushSpan$shaderState$1\n+ 2 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,56:1\n205#2:57\n*S KotlinDebug\n*F\n+ 1 ShaderBrushSpan.android.kt\nandroidx/compose/ui/text/platform/style/ShaderBrushSpan$shaderState$1\n*L\n44#1:57\n*E\n"})
    public static final class a extends ah8 implements dm6<Shader> {
        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @k1b
        public final Shader invoke() {
            if (ape.this.m749getSizeNHjbRc() == rp7.d || v3f.m4820isEmptyimpl(ape.this.m749getSizeNHjbRc())) {
                return null;
            }
            return ape.this.getShaderBrush().mo1090createShaderuvyYCjk(ape.this.m749getSizeNHjbRc());
        }
    }

    public ape(@dza zoe zoeVar, float f) {
        this.a = zoeVar;
        this.b = f;
    }

    public final float getAlpha() {
        return this.b;
    }

    @dza
    public final zoe getShaderBrush() {
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getSize-NH-jbRc, reason: not valid java name */
    public final long m749getSizeNHjbRc() {
        return ((v3f) this.c.getValue()).m4823unboximpl();
    }

    /* JADX INFO: renamed from: setSize-uvyYCjk, reason: not valid java name */
    public final void m750setSizeuvyYCjk(long j) {
        this.c.setValue(v3f.m4806boximpl(j));
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(@dza TextPaint textPaint) {
        lv.setAlpha(textPaint, this.b);
        textPaint.setShader(this.d.getValue());
    }
}
