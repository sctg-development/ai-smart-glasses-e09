package defpackage;

import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
public final class rc1 {

    public static final class a extends zoe {
        public final /* synthetic */ Shader e;

        public a(Shader shader) {
            this.e = shader;
        }

        @Override // defpackage.zoe
        @dza
        /* JADX INFO: renamed from: createShader-uvyYCjk */
        public Shader mo1090createShaderuvyYCjk(long j) {
            return this.e;
        }
    }

    @dza
    public static final zoe ShaderBrush(@dza Shader shader) {
        return new a(shader);
    }
}
