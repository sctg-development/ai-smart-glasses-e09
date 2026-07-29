package im.zego.zegoexpress;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.TextureView;
import defpackage.pxf;
import im.zego.zegoexpress.ve_gl.EglBase;
import im.zego.zegoexpress.ve_gl.GlRectDrawer;
import java.nio.ByteBuffer;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes6.dex */
@pxf(19)
public class ZegoUnityAndroidRenderer implements TextureView.SurfaceTextureListener, SurfaceTexture.OnFrameAvailableListener {
    private static final int MAX_POOL_SIZE = 3;
    private static final String TAG = "ZegoUnityAndroidRenderer";
    private GlRectDrawer drawer;
    private EglBase eglBase;
    private ZegoUnityFBO mFBO;
    private volatile int mFrameWidth = 640;
    private volatile int mFrameHeight = 360;
    private volatile int mViewWidth = 640;
    private volatile int mViewHeight = 360;
    private HandlerThread mThread = null;
    private Handler mHandler = null;
    private TextureView mTextureView = null;
    private SurfaceTexture mSurfaceTexture = null;
    private float[] mTransMatrix = new float[16];
    private int esVersion = -1;
    private volatile int viewMode = 2;
    private int channel = -1;
    private ConcurrentLinkedQueue<SideInfo> mSideInfoQueue = null;
    private int mDataLen = 10;
    private Object q_lock_ = new Object();
    private Object q_lock_params = new Object();
    volatile int is_frame_available_ = 0;
    private ZegoUnityTexture2D mUnityTexture = null;
    private ZegoUnityTextureOES mTextureOES = null;
    volatile boolean recreate_texture_ = false;
    volatile int unityTextureId = 0;
    volatile boolean is_init_ = false;
    private int seq_ = -1;

    public static class SideInfo {
        public ByteBuffer buffer;
        int srcHeight;
        int srcWidth;
        public long timeStampNs;
    }

    private void releaseSurfaceSafe() {
        ZegoUnityTexture2D zegoUnityTexture2D = this.mUnityTexture;
        if (zegoUnityTexture2D != null) {
            zegoUnityTexture2D.destory();
            this.mUnityTexture = null;
        }
        ZegoUnityFBO zegoUnityFBO = this.mFBO;
        if (zegoUnityFBO != null) {
            zegoUnityFBO.destroy();
            this.mFBO = null;
        }
    }

    private void releaseTexture() {
        SurfaceTexture surfaceTexture = this.mSurfaceTexture;
        if (surfaceTexture != null) {
            String.format("mSurfaceTexture release, id:%s, thread:%s", surfaceTexture.toString(), Thread.currentThread().getName());
            this.mSurfaceTexture.setOnFrameAvailableListener(null);
            this.mSurfaceTexture.release();
            this.mSurfaceTexture = null;
        }
        ZegoUnityTextureOES zegoUnityTextureOES = this.mTextureOES;
        if (zegoUnityTextureOES != null) {
            zegoUnityTextureOES.destory();
            this.mTextureOES = null;
        }
        ZegoUnityFBO zegoUnityFBO = this.mFBO;
        if (zegoUnityFBO != null) {
            zegoUnityFBO.destroy();
            this.mFBO = null;
        }
        ZegoUnityTexture2D zegoUnityTexture2D = this.mUnityTexture;
        if (zegoUnityTexture2D != null) {
            zegoUnityTexture2D.destory();
            this.mUnityTexture = null;
        }
    }

    public int getSeq() {
        return this.seq_;
    }

    public SurfaceTexture getSurfaceTexture() {
        if (!this.is_init_) {
            return null;
        }
        SurfaceTexture surfaceTexture = this.mSurfaceTexture;
        if (surfaceTexture != null) {
            return surfaceTexture;
        }
        if (this.esVersion == -1) {
            return null;
        }
        this.mTextureOES = new ZegoUnityTextureOES(null, 0, 0, this.esVersion);
        SurfaceTexture surfaceTexture2 = new SurfaceTexture(this.mTextureOES.getTextureID());
        this.mSurfaceTexture = surfaceTexture2;
        surfaceTexture2.setOnFrameAvailableListener(this);
        String.format("getSurfaceTexture, id:%s, thread:%s", this.mSurfaceTexture.toString(), Thread.currentThread().getName());
        return this.mSurfaceTexture;
    }

    public int getTextureID() {
        return this.unityTextureId;
    }

    public void init(int channel) {
        this.is_init_ = true;
        this.channel = channel;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.is_frame_available_ = 1;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int width, int height) {
        String.format("onSurfaceTextureAvailable, w:%d, h:%d", Integer.valueOf(width), Integer.valueOf(height));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        String.format("onSurfaceTextureSizeChanged", new Object[0]);
        releaseSurfaceSafe();
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int width, int height) {
        String.format("onSurfaceTextureSizeChanged, w:%d, h:%d", Integer.valueOf(width), Integer.valueOf(height));
        releaseSurfaceSafe();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        String.format("onSurfaceTextureUpdated", new Object[0]);
    }

    public void setESVer(int ver) {
        this.esVersion = ver;
    }

    public void setSeq(int seq) {
        this.seq_ = seq;
    }

    public void setTexturePack(ZegoUnityTexturePack texturePack) {
        String.format("setTexturePack, channel:%d", Integer.valueOf(this.channel));
        if (this.is_init_) {
            if ((this.mSurfaceTexture == null || this.mTextureOES == null) && this.esVersion != -1) {
                this.mTextureOES = texturePack.oesTexture;
                SurfaceTexture surfaceTexture = texturePack.surfaceTexture;
                this.mSurfaceTexture = surfaceTexture;
                if (surfaceTexture != null) {
                    surfaceTexture.setOnFrameAvailableListener(this);
                }
                String.format("setTexturePack, channel:%d, id:%s, thread:%s", Integer.valueOf(this.channel), this.mSurfaceTexture.toString(), Thread.currentThread().getName());
            }
        }
    }

    public void setViewMode(int mode) {
        String.format("setViewMode, mode:%d", Integer.valueOf(mode));
        this.viewMode = mode;
    }

    public int uninit() {
        this.is_init_ = false;
        releaseTexture();
        this.mFrameWidth = 640;
        this.mFrameHeight = 360;
        this.mViewWidth = 640;
        this.mViewHeight = 360;
        this.viewMode = 2;
        return 0;
    }

    public void updateSurfaceTexture() {
        if (this.is_init_ && this.mSurfaceTexture != null) {
            this.is_frame_available_ = 0;
            this.mSurfaceTexture.updateTexImage();
            if (this.recreate_texture_) {
                this.recreate_texture_ = false;
                releaseSurfaceSafe();
            }
            if (this.mUnityTexture == null) {
                ZegoUnityTexture2D zegoUnityTexture2D = new ZegoUnityTexture2D(null, this.mViewWidth, this.mViewHeight, 1);
                this.mUnityTexture = zegoUnityTexture2D;
                this.unityTextureId = zegoUnityTexture2D.getTextureID();
                String.format("new ZegoUnityTexture2D, channel:%d, id:%d, frame width:%d,height:%d", Integer.valueOf(this.channel), Integer.valueOf(this.unityTextureId), Integer.valueOf(this.mViewWidth), Integer.valueOf(this.mViewHeight));
                this.mFBO = new ZegoUnityFBO(this.mUnityTexture, 1);
            }
            this.mSurfaceTexture.getTransformMatrix(this.mTransMatrix);
            this.mFBO.FBOBegin();
            this.mTextureOES.configCanvas(this.mFrameWidth, this.mFrameHeight, this.mViewWidth, this.mViewHeight, this.viewMode);
            GLES20.glViewport(0, 0, this.mViewWidth, this.mViewHeight);
            ZegoUnityUtils.checkGlError("glViewport");
            this.mTextureOES.draw(this.mTransMatrix);
            this.mFBO.FBOEnd();
        }
    }

    public void updateSurfaceTextureES3() {
        if (this.is_init_ && this.mSurfaceTexture != null) {
            this.is_frame_available_ = 0;
            this.mSurfaceTexture.updateTexImage();
            if (this.recreate_texture_) {
                this.recreate_texture_ = false;
                releaseSurfaceSafe();
            }
            if (this.mUnityTexture == null) {
                ZegoUnityTexture2D zegoUnityTexture2D = new ZegoUnityTexture2D(null, this.mViewWidth, this.mViewHeight, 1);
                this.mUnityTexture = zegoUnityTexture2D;
                this.unityTextureId = zegoUnityTexture2D.getTextureID();
                String.format("new ZegoUnityTexture2D, channel:%d, id:%d, frame width:%d,height:%d", Integer.valueOf(this.channel), Integer.valueOf(this.unityTextureId), Integer.valueOf(this.mViewWidth), Integer.valueOf(this.mViewHeight));
                this.mFBO = new ZegoUnityFBO(this.mUnityTexture, 1);
            }
            this.mSurfaceTexture.getTransformMatrix(this.mTransMatrix);
            this.mFBO.FBOBegin();
            this.mTextureOES.configCanvas(this.mFrameWidth, this.mFrameHeight, this.mViewWidth, this.mViewHeight, this.viewMode);
            GLES20.glViewport(0, 0, this.mViewWidth, this.mViewHeight);
            ZegoUnityUtils.checkGlErrorES3("glViewport");
            this.mTextureOES.drawES3(this.mTransMatrix);
            this.mFBO.FBOEnd();
        }
    }

    public void updateVideoSize(int frame_w, int frame_h, int view_w, int view_h) {
        if (frame_w <= 0 || frame_h <= 0 || view_w <= 0 || view_h <= 0) {
            String.format("updateVideoSize, invalid param, ignore.", new Object[0]);
            return;
        }
        if (this.mFrameWidth == frame_w && this.mFrameHeight == frame_h && this.mViewWidth == view_w && this.mViewHeight == view_h) {
            return;
        }
        this.recreate_texture_ = true;
        this.mFrameWidth = frame_w;
        this.mFrameHeight = frame_h;
        this.mViewWidth = view_w;
        this.mViewHeight = view_h;
        String.format("updateVideoSize, frame_w:%d, frame_h:%d, view_w:%d, view_h:%d", Integer.valueOf(frame_w), Integer.valueOf(frame_h), Integer.valueOf(view_w), Integer.valueOf(view_h));
    }
}
