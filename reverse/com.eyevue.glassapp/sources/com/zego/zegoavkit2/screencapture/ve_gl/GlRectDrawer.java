package com.zego.zegoavkit2.screencapture.ve_gl;

import android.opengl.GLES20;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class GlRectDrawer {
    private static final String OES_FRAGMENT_SHADER_STRING = "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 interp_tc;\n\nuniform samplerExternalOES oes_tex;\n\nvoid main() {\n  gl_FragColor = texture2D(oes_tex, interp_tc);\n}\n";
    private static final String RGB_FRAGMENT_SHADER_STRING = "precision mediump float;\nvarying vec2 interp_tc;\n\nuniform sampler2D rgb_tex;\n\nvoid main() {\n  gl_FragColor = texture2D(rgb_tex, interp_tc);\n}\n";
    private static final String VERTEX_SHADER_STRING = "varying vec2 interp_tc;\nattribute vec4 in_pos;\nattribute vec4 in_tc;\n\nuniform mat4 texMatrix;\n\nvoid main() {\n    gl_Position = in_pos;\n    interp_tc = (texMatrix * in_tc).xy;\n}\n";
    private static final String YUV_FRAGMENT_SHADER_STRING = "precision mediump float;\nvarying vec2 interp_tc;\n\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\n\nvoid main() {\n  float y = texture2D(y_tex, interp_tc).r * 1.16438;\n  float u = texture2D(u_tex, interp_tc).r;\n  float v = texture2D(v_tex, interp_tc).r;\n  gl_FragColor = vec4(y + 1.59603 * v - 0.874202,                       y - 0.391762 * u - 0.812968 * v + 0.531668,                       y + 2.01723 * u - 1.08563, 1);\n}\n";
    private static FloatBuffer mVertices = GlUtil.createFloatBuffer(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
    private static final FloatBuffer mTexcoords = GlUtil.createFloatBuffer(new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f});
    private int mFrameWidth = 0;
    private int mFrameHeight = 0;
    private final Map<String, Shader> shaders = new IdentityHashMap();

    public static class Shader {
        public final GlShader glShader;
        public final int posLocation;
        public final int tcLocation;
        public int tex0Location;
        public int tex1Location;
        public int tex2Location;
        public final int texMatrixLocation;

        public Shader(String fragmentShader) {
            GlShader glShader = new GlShader(GlRectDrawer.VERTEX_SHADER_STRING, fragmentShader);
            this.glShader = glShader;
            this.texMatrixLocation = glShader.getUniformLocation("texMatrix");
            int attribLocation = glShader.getAttribLocation("in_pos");
            this.posLocation = attribLocation;
            int attribLocation2 = glShader.getAttribLocation("in_tc");
            this.tcLocation = attribLocation2;
            GLES20.glEnableVertexAttribArray(attribLocation);
            GLES20.glEnableVertexAttribArray(attribLocation2);
            this.tex2Location = -1;
            this.tex1Location = -1;
            this.tex0Location = -1;
        }
    }

    private void configCanvas(int srcWidth, int srcHeight, int viewWidth, int viewHeight) {
        float f;
        float f2 = srcWidth / srcHeight;
        float f3 = viewWidth / viewHeight;
        float f4 = 1.0f;
        if (f2 > f3) {
            f = f3 / f2;
        } else {
            float f5 = f2 / f3;
            f = 1.0f;
            f4 = f5;
        }
        float f6 = -f4;
        mVertices.put(0, f6);
        float f7 = -f;
        mVertices.put(1, f7);
        mVertices.put(2, f4);
        mVertices.put(3, f7);
        mVertices.put(4, f6);
        mVertices.put(5, f);
        mVertices.put(6, f4);
        mVertices.put(7, f);
    }

    private void drawRectangle(int x, int y, int width, int height) {
        GLES20.glViewport(x, y, width, height);
        GLES20.glDrawArrays(5, 0, 4);
    }

    private void prepareShader(String fragmentShader, float[] texMatrix) {
        Shader shader;
        if (this.shaders.containsKey(fragmentShader)) {
            shader = this.shaders.get(fragmentShader);
        } else {
            Shader shader2 = new Shader(fragmentShader);
            this.shaders.put(fragmentShader, shader2);
            shader2.glShader.useProgram();
            if (fragmentShader == YUV_FRAGMENT_SHADER_STRING) {
                shader2.tex0Location = shader2.glShader.getUniformLocation("y_tex");
                shader2.tex1Location = shader2.glShader.getUniformLocation("u_tex");
                shader2.tex2Location = shader2.glShader.getUniformLocation("v_tex");
            } else if (fragmentShader == RGB_FRAGMENT_SHADER_STRING) {
                shader2.tex0Location = shader2.glShader.getUniformLocation("rgb_tex");
            } else {
                if (fragmentShader != OES_FRAGMENT_SHADER_STRING) {
                    throw new IllegalStateException("Unknown fragment shader: " + fragmentShader);
                }
                shader2.tex0Location = shader2.glShader.getUniformLocation("oes_tex");
            }
            GlUtil.checkNoGLES2Error("Initialize fragment shader uniform values.");
            shader = shader2;
        }
        shader.glShader.useProgram();
        int i = shader.tex0Location;
        if (i != -1) {
            GLES20.glUniform1i(i, 0);
        }
        int i2 = shader.tex1Location;
        if (i2 != -1) {
            GLES20.glUniform1i(i2, 1);
        }
        int i3 = shader.tex2Location;
        if (i3 != -1) {
            GLES20.glUniform1i(i3, 2);
        }
        GLES20.glEnableVertexAttribArray(shader.posLocation);
        GLES20.glEnableVertexAttribArray(shader.tcLocation);
        GLES20.glVertexAttribPointer(shader.posLocation, 2, 5126, false, 0, (Buffer) mVertices);
        GLES20.glVertexAttribPointer(shader.tcLocation, 2, 5126, false, 0, (Buffer) mTexcoords);
        GLES20.glUniformMatrix4fv(shader.texMatrixLocation, 1, false, texMatrix, 0);
    }

    public void drawOes(int oesTextureId, float[] texMatrix, int frameWidth, int frameHeight, int viewportX, int viewportY, int viewportWidth, int viewportHeight) {
        prepareShader(OES_FRAGMENT_SHADER_STRING, texMatrix);
        GLES20.glActiveTexture(33984);
        if (this.mFrameWidth != frameWidth || this.mFrameHeight != frameHeight) {
            configCanvas(frameWidth, frameHeight, viewportWidth, viewportHeight);
            this.mFrameWidth = frameWidth;
            this.mFrameHeight = frameHeight;
        }
        GLES20.glBindTexture(36197, oesTextureId);
        drawRectangle(viewportX, viewportY, viewportWidth, viewportHeight);
        GLES20.glBindTexture(36197, 0);
    }

    public void drawRgb(int textureId, float[] texMatrix, int frameWidth, int frameHeight, int viewportX, int viewportY, int viewportWidth, int viewportHeight) {
        prepareShader(RGB_FRAGMENT_SHADER_STRING, texMatrix);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, textureId);
        drawRectangle(viewportX, viewportY, viewportWidth, viewportHeight);
        GLES20.glBindTexture(3553, 0);
    }

    public void drawYuv(int[] yuvTextures, float[] texMatrix, int frameWidth, int frameHeight, int viewportX, int viewportY, int viewportWidth, int viewportHeight) {
        prepareShader(YUV_FRAGMENT_SHADER_STRING, texMatrix);
        for (int i = 0; i < 3; i++) {
            GLES20.glActiveTexture(33984 + i);
            GLES20.glBindTexture(3553, yuvTextures[i]);
        }
        drawRectangle(viewportX, viewportY, viewportWidth, viewportHeight);
        for (int i2 = 0; i2 < 3; i2++) {
            GLES20.glActiveTexture(i2 + 33984);
            GLES20.glBindTexture(3553, 0);
        }
    }

    public void release() {
        Iterator<Shader> it = this.shaders.values().iterator();
        while (it.hasNext()) {
            it.next().glShader.release();
        }
        this.shaders.clear();
    }
}
