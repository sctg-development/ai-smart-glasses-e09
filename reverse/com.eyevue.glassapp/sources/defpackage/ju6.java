package defpackage;

import android.content.Context;
import android.opengl.GLES20;
import java.io.IOException;
import java.nio.Buffer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class ju6 {
    public static final int g = 35815;
    public final int a;
    public final a[] b;
    public final b[] c;
    public final Map<String, a> d;
    public final Map<String, b> e;
    public boolean f;

    public static final class a {
        public final String a;
        public final int b;

        @l1b
        public Buffer c;
        public int d;

        private a(String str, int i) {
            this.a = str;
            this.b = i;
        }

        public static a create(int i, int i2) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i, 35722, iArr, 0);
            int i3 = iArr[0];
            byte[] bArr = new byte[i3];
            GLES20.glGetActiveAttrib(i, i2, i3, new int[1], 0, new int[1], 0, new int[1], 0, bArr, 0);
            String str = new String(bArr, 0, ju6.getCStringLength(bArr));
            return new a(str, ju6.getAttributeLocation(i, str));
        }

        public void bind() throws mu6.a {
            Buffer buffer = (Buffer) r80.checkNotNull(this.c, "call setBuffer before bind");
            GLES20.glBindBuffer(34962, 0);
            GLES20.glVertexAttribPointer(this.b, this.d, 5126, false, 0, buffer);
            GLES20.glEnableVertexAttribArray(this.b);
            mu6.checkGlError();
        }

        public void setBuffer(float[] fArr, int i) {
            this.c = mu6.createBuffer(fArr);
            this.d = i;
        }
    }

    public static final class b {
        public final String a;
        public final int b;
        public final int c;
        public int f;
        public int g;
        public final float[] d = new float[16];
        public final int[] e = new int[4];
        public int h = ij1.I3;

        private b(String str, int i, int i2) {
            this.a = str;
            this.b = i;
            this.c = i2;
        }

        public static b create(int i, int i2) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i, 35719, iArr, 0);
            int[] iArr2 = new int[1];
            int i3 = iArr[0];
            byte[] bArr = new byte[i3];
            GLES20.glGetActiveUniform(i, i2, i3, new int[1], 0, new int[1], 0, iArr2, 0, bArr, 0);
            String str = new String(bArr, 0, ju6.getCStringLength(bArr));
            return new b(str, ju6.getUniformLocation(i, str), iArr2[0]);
        }

        public void bind(boolean z) throws mu6.a {
            int i = this.c;
            if (i == 5124) {
                GLES20.glUniform1iv(this.b, 1, this.e, 0);
                mu6.checkGlError();
                return;
            }
            if (i == 5126) {
                GLES20.glUniform1fv(this.b, 1, this.d, 0);
                mu6.checkGlError();
                return;
            }
            if (i == 35678 || i == 35815 || i == 36198) {
                if (this.f == 0) {
                    throw new IllegalStateException("No call to setSamplerTexId() before bind.");
                }
                GLES20.glActiveTexture(this.g + 33984);
                mu6.checkGlError();
                int i2 = this.c;
                mu6.bindTexture(i2 == 35678 ? 3553 : 36197, this.f, (i2 == 35678 || !z) ? ij1.I3 : 9728);
                if (this.c == 35678) {
                    if (this.h == 9987) {
                        GLES20.glGenerateMipmap(3553);
                        mu6.checkGlError();
                    }
                    GLES20.glTexParameteri(3553, 10241, this.h);
                    mu6.checkGlError();
                }
                GLES20.glUniform1i(this.b, this.g);
                mu6.checkGlError();
                return;
            }
            switch (i) {
                case 35664:
                    GLES20.glUniform2fv(this.b, 1, this.d, 0);
                    mu6.checkGlError();
                    return;
                case 35665:
                    GLES20.glUniform3fv(this.b, 1, this.d, 0);
                    mu6.checkGlError();
                    return;
                case 35666:
                    GLES20.glUniform4fv(this.b, 1, this.d, 0);
                    mu6.checkGlError();
                    return;
                case 35667:
                    GLES20.glUniform2iv(this.b, 1, this.e, 0);
                    mu6.checkGlError();
                    return;
                case 35668:
                    GLES20.glUniform3iv(this.b, 1, this.e, 0);
                    mu6.checkGlError();
                    return;
                case 35669:
                    GLES20.glUniform4iv(this.b, 1, this.e, 0);
                    mu6.checkGlError();
                    return;
                default:
                    switch (i) {
                        case 35675:
                            GLES20.glUniformMatrix3fv(this.b, 1, false, this.d, 0);
                            mu6.checkGlError();
                            return;
                        case 35676:
                            GLES20.glUniformMatrix4fv(this.b, 1, false, this.d, 0);
                            mu6.checkGlError();
                            return;
                        default:
                            throw new IllegalStateException("Unexpected uniform type: " + this.c);
                    }
            }
        }

        public void setFloat(float f) {
            this.d[0] = f;
        }

        public void setFloats(float[] fArr) {
            System.arraycopy(fArr, 0, this.d, 0, fArr.length);
        }

        public void setInt(int i) {
            this.e[0] = i;
        }

        public void setInts(int[] iArr) {
            System.arraycopy(iArr, 0, this.e, 0, iArr.length);
        }

        public void setSamplerTexId(int i, int i2) {
            this.f = i;
            this.g = i2;
        }

        public void setTexMinFilter(int i) {
            this.h = i;
        }
    }

    public ju6(Context context, String str, String str2) throws IOException, mu6.a {
        this(x8h.loadAsset(context, str), x8h.loadAsset(context, str2));
    }

    private static void addShader(int i, int i2, String str) throws mu6.a {
        int iGlCreateShader = GLES20.glCreateShader(i2);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        mu6.checkGlException(iArr[0] == 1, GLES20.glGetShaderInfoLog(iGlCreateShader) + ", source: \n" + str);
        GLES20.glAttachShader(i, iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        mu6.checkGlError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getAttributeLocation(int i, String str) {
        return GLES20.glGetAttribLocation(i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getCStringLength(byte[] bArr) {
        for (int i = 0; i < bArr.length; i++) {
            if (bArr[i] == 0) {
                return i;
            }
        }
        return bArr.length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getUniformLocation(int i, String str) {
        return GLES20.glGetUniformLocation(i, str);
    }

    public void bindAttributesAndUniforms() throws mu6.a {
        for (a aVar : this.b) {
            aVar.bind();
        }
        for (b bVar : this.c) {
            bVar.bind(this.f);
        }
    }

    public void delete() throws mu6.a {
        GLES20.glDeleteProgram(this.a);
        mu6.checkGlError();
    }

    public int getAttributeArrayLocationAndEnable(String str) throws mu6.a {
        int attributeLocation = getAttributeLocation(str);
        GLES20.glEnableVertexAttribArray(attributeLocation);
        mu6.checkGlError();
        return attributeLocation;
    }

    public void setBufferAttribute(String str, float[] fArr, int i) {
        ((a) r80.checkNotNull(this.d.get(str))).setBuffer(fArr, i);
    }

    public void setExternalTexturesRequireNearestSampling(boolean z) {
        this.f = z;
    }

    public void setFloatUniform(String str, float f) {
        ((b) r80.checkNotNull(this.e.get(str))).setFloat(f);
    }

    public void setFloatsUniform(String str, float[] fArr) {
        ((b) r80.checkNotNull(this.e.get(str))).setFloats(fArr);
    }

    public void setFloatsUniformIfPresent(String str, float[] fArr) {
        b bVar = this.e.get(str);
        if (bVar == null) {
            return;
        }
        bVar.setFloats(fArr);
    }

    public void setIntUniform(String str, int i) {
        ((b) r80.checkNotNull(this.e.get(str))).setInt(i);
    }

    public void setIntsUniform(String str, int[] iArr) {
        ((b) r80.checkNotNull(this.e.get(str))).setInts(iArr);
    }

    public void setSamplerTexIdUniform(String str, int i, int i2) {
        ((b) r80.checkNotNull(this.e.get(str))).setSamplerTexId(i, i2);
    }

    public void use() throws mu6.a {
        GLES20.glUseProgram(this.a);
        mu6.checkGlError();
    }

    private int getAttributeLocation(String str) {
        return getAttributeLocation(this.a, str);
    }

    public int getUniformLocation(String str) {
        return getUniformLocation(this.a, str);
    }

    public void setSamplerTexIdUniform(String str, int i, int i2, int i3) {
        b bVar = (b) r80.checkNotNull(this.e.get(str));
        bVar.setSamplerTexId(i, i2);
        bVar.setTexMinFilter(i3);
    }

    public ju6(String str, String str2) throws mu6.a {
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.a = iGlCreateProgram;
        mu6.checkGlError();
        addShader(iGlCreateProgram, 35633, str);
        addShader(iGlCreateProgram, 35632, str2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        mu6.checkGlException(iArr[0] == 1, "Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(iGlCreateProgram));
        GLES20.glUseProgram(iGlCreateProgram);
        this.d = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35721, iArr2, 0);
        this.b = new a[iArr2[0]];
        for (int i = 0; i < iArr2[0]; i++) {
            a aVarCreate = a.create(this.a, i);
            this.b[i] = aVarCreate;
            this.d.put(aVarCreate.a, aVarCreate);
        }
        this.e = new HashMap();
        int[] iArr3 = new int[1];
        GLES20.glGetProgramiv(this.a, 35718, iArr3, 0);
        this.c = new b[iArr3[0]];
        for (int i2 = 0; i2 < iArr3[0]; i2++) {
            b bVarCreate = b.create(this.a, i2);
            this.c[i2] = bVarCreate;
            this.e.put(bVarCreate.a, bVarCreate);
        }
        mu6.checkGlError();
    }
}
