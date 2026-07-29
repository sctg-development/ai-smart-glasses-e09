package defpackage;

import android.opengl.GLES20;
import android.util.Log;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class pxc {
    public static final String j = "ProjectionRenderer";
    public static final String k = "uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n";
    public static final String l = "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n";
    public static final float[] m = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};
    public static final float[] n = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};
    public static final float[] o = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 1.0f, 1.0f};
    public static final float[] p = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};
    public static final float[] q = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.5f, 1.0f, 1.0f};
    public int a;

    @l1b
    public a b;

    @l1b
    public a c;
    public ju6 d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;

    public static class a {
        public final int a;
        public final FloatBuffer b;
        public final FloatBuffer c;
        public final int d;

        public a(nxc.c cVar) {
            this.a = cVar.getVertexCount();
            this.b = mu6.createBuffer(cVar.c);
            this.c = mu6.createBuffer(cVar.d);
            int i = cVar.b;
            if (i == 1) {
                this.d = 5;
            } else if (i != 2) {
                this.d = 4;
            } else {
                this.d = 6;
            }
        }
    }

    public static boolean isSupported(nxc nxcVar) {
        nxc.b bVar = nxcVar.a;
        nxc.b bVar2 = nxcVar.b;
        return bVar.getSubMeshCount() == 1 && bVar.getSubMesh(0).a == 0 && bVar2.getSubMeshCount() == 1 && bVar2.getSubMesh(0).a == 0;
    }

    public void draw(int i, float[] fArr, boolean z) {
        float[] fArr2;
        a aVar = z ? this.c : this.b;
        if (aVar == null) {
            return;
        }
        int i2 = this.a;
        if (i2 == 1) {
            fArr2 = z ? o : n;
        } else if (i2 == 2) {
            fArr2 = z ? q : p;
        } else {
            fArr2 = m;
        }
        GLES20.glUniformMatrix3fv(this.f, 1, false, fArr2, 0);
        GLES20.glUniformMatrix4fv(this.e, 1, false, fArr, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i);
        GLES20.glUniform1i(this.i, 0);
        try {
            mu6.checkGlError();
        } catch (mu6.a e) {
            Log.e(j, "Failed to bind uniforms", e);
        }
        GLES20.glVertexAttribPointer(this.g, 3, 5126, false, 12, (Buffer) aVar.b);
        try {
            mu6.checkGlError();
        } catch (mu6.a e2) {
            Log.e(j, "Failed to load position data", e2);
        }
        GLES20.glVertexAttribPointer(this.h, 2, 5126, false, 8, (Buffer) aVar.c);
        try {
            mu6.checkGlError();
        } catch (mu6.a e3) {
            Log.e(j, "Failed to load texture data", e3);
        }
        GLES20.glDrawArrays(aVar.d, 0, aVar.a);
        try {
            mu6.checkGlError();
        } catch (mu6.a e4) {
            Log.e(j, "Failed to render", e4);
        }
    }

    public void init() {
        try {
            ju6 ju6Var = new ju6(k, l);
            this.d = ju6Var;
            this.e = ju6Var.getUniformLocation("uMvpMatrix");
            this.f = this.d.getUniformLocation("uTexMatrix");
            this.g = this.d.getAttributeArrayLocationAndEnable("aPosition");
            this.h = this.d.getAttributeArrayLocationAndEnable("aTexCoords");
            this.i = this.d.getUniformLocation("uTexture");
        } catch (mu6.a e) {
            Log.e(j, "Failed to initialize the program", e);
        }
    }

    public void setProjection(nxc nxcVar) {
        if (isSupported(nxcVar)) {
            this.a = nxcVar.c;
            a aVar = new a(nxcVar.a.getSubMesh(0));
            this.b = aVar;
            if (!nxcVar.d) {
                aVar = new a(nxcVar.b.getSubMesh(0));
            }
            this.c = aVar;
        }
    }

    public void shutdown() {
        ju6 ju6Var = this.d;
        if (ju6Var != null) {
            try {
                ju6Var.delete();
            } catch (mu6.a e) {
                Log.e(j, "Failed to delete the shader program", e);
            }
        }
    }
}
