package com.zego.ve;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.Face;
import android.hardware.camera2.params.MeteringRectangle;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import com.blankj.utilcode.util.f;
import defpackage.if7;
import defpackage.ij1;
import defpackage.pxf;
import defpackage.ri3;
import defpackage.te9;
import defpackage.y6c;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class VCam implements Handler.Callback {
    private static final int EXPOSURE_MODE_AUTO = 0;
    private static final int EXPOSURE_MODE_AUTO_EXPOSURE = 4;
    private static final int EXPOSURE_MODE_CONTINUOUS_AUTO_EXPOSURE = 5;
    private static final int EXPOSURE_MODE_CUSTOM = 1;
    private static final int FACE_DISAPPEAR_THRESHOLD = 10;
    private static final int FOCUS_MODE_AUTO = 0;
    private static final int FOCUS_MODE_AUTO_FOCUS = 8;
    private static final int FOCUS_MODE_CONTINUOUS_AUTO_FOCUS = 9;
    private static final int FOCUS_MODE_CONTINUOUS_PICTURE = 6;
    private static final int FOCUS_MODE_CONTINUOUS_VIDEO = 5;
    private static final int FOCUS_MODE_EDOF = 4;
    private static final int FOCUS_MODE_FIXED = 3;
    private static final int FOCUS_MODE_INFINITY = 1;
    private static final int FOCUS_MODE_MACRO = 2;
    private static final int MESSAGE_EXPOSURE_LOCK = 0;
    private static final int NUMBER_OF_CAPTURE_BUFFERS = 3;
    private static final int SCENE_MODE_ACTION = 3;
    private static final int SCENE_MODE_LOW_LIGHT = 1;
    private static final int SCENE_MODE_NIGHT = 2;
    private static final int SCENE_MODE_NONE = 0;
    private static final int SCENE_MODE_PORTRAIT = 4;
    private static final int STABILIZATION_MODE_AUTO = -1;
    private static final int STABILIZATION_MODE_OFF = 0;
    private static final int STATE_DOING = 1;
    private static final int STATE_DONE = 2;
    private static final int STATE_TO_DO = 0;
    private static final String TAG = "vcap";
    private static int mEnumerateCamState;
    private long mThis = 0;
    private Context mContext = null;
    private CameraAvailabilityCallback mCameraAvailabilityCallback = null;
    int mWidth = 640;
    int mHeight = 480;
    int mFrameRate = 15;
    boolean mNeedHack = false;
    int mFocusMode = -1;
    int mExposureMode = -1;
    float mExposureCompensation = 0.0f;
    float mFocusPointX = 0.0f;
    float mFocusPointY = 0.0f;
    float mExposurePointX = 0.0f;
    float mExposurePointY = 0.0f;
    int mStabilizationMode = 0;
    int mFrontCameraId = -1;
    int mBackCameraId = -1;
    int mUseCameraId = -1;
    private List<Integer> mFrontCamIds = new ArrayList();
    private List<Integer> mBackCamIds = new ArrayList();
    int mFPSMode = 0;
    boolean mUseFaceDetection = false;
    boolean mIsFocusing = false;
    int mAreaSize = 0;
    private Matrix matrix = new Matrix();
    int mSceneMode = 0;
    int mHighFpsMode = 0;
    private boolean mTryDefault = true;
    private boolean mCamera2Error = false;
    boolean mLowLightBoost = false;
    private Handler mHandler = null;
    private int mExposureGeneration = 0;
    int mFpsMin = -1000;
    int mFpsMax = -1000;
    private int mPreferAutoFocus = 0;
    private final Set<byte[]> queuedBuffers = new HashSet();
    private int mFrameSize = 0;
    private CameraDev mCamDevice = null;
    private String[] mCameraIDList = null;
    private boolean mIsFaceDetect = false;
    private long mFaceDisappearCnt = 0;
    private Long mThreadId = 0L;

    @pxf(21)
    public class Cam2Device extends CameraDev {
        private Handler mCam2Handler;
        private HandlerThread mCam2Thread;
        private CameraCaptureSession mCamCapSession;
        private CameraCharacteristics mCamCharacteristics;
        public CameraDevice mCamDevice;
        private CaptureRequest.Builder mCapRequestBuilder;
        private DevStateCallback mDevStateCallback;
        private int mFaceDetectMode;
        private ImageReader mImageReader;
        private int mIsEISSupport;
        private int mIsOISSupport;
        private Semaphore mOpenSem;
        private boolean mOpened;
        private SessionCaptureCallback mSessionCaptureCallback;
        private SessionStateCallback mSessionStateCallback;
        private ImageReader mSnapshotImage;
        private SurfaceTexture mSurfaceTexture;

        public class DevStateCallback extends CameraDevice.StateCallback {
            public DevStateCallback() {
            }

            @Override // android.hardware.camera2.CameraDevice.StateCallback
            public void onClosed(CameraDevice cameraDevice) {
                Log.i(VCam.TAG, "vcap: camera onClosed");
                Cam2Device.this.mOpened = false;
            }

            @Override // android.hardware.camera2.CameraDevice.StateCallback
            public void onDisconnected(CameraDevice cameraDevice) {
                Log.i(VCam.TAG, "vcap: camera onDisconnected");
                Cam2Device.this.mOpened = false;
            }

            @Override // android.hardware.camera2.CameraDevice.StateCallback
            public void onError(CameraDevice cameraDevice, int i) {
                Log.i(VCam.TAG, "vcap: camera onError " + i);
                if (i == 4 || i == 5) {
                    VCam.this.mCamera2Error = true;
                }
            }

            @Override // android.hardware.camera2.CameraDevice.StateCallback
            public void onOpened(CameraDevice cameraDevice) {
                Cam2Device.this.mOpened = true;
                Cam2Device cam2Device = Cam2Device.this;
                cam2Device.mCamDevice = cameraDevice;
                cam2Device.mOpenSem.release();
            }
        }

        public class OnSnapshotCallback implements ImageReader.OnImageAvailableListener {
            public OnSnapshotCallback() {
            }

            @Override // android.media.ImageReader.OnImageAvailableListener
            public void onImageAvailable(ImageReader imageReader) {
                Image imageAcquireLatestImage = imageReader.acquireLatestImage();
                int format = imageAcquireLatestImage.getFormat();
                Image.Plane[] planes = imageAcquireLatestImage.getPlanes();
                if (256 == format) {
                    VCam.onSnapshotTaken(VCam.this.mThis, planes[0].getBuffer(), 0);
                }
                imageAcquireLatestImage.close();
            }
        }

        public class SessionCaptureCallback extends CameraCaptureSession.CaptureCallback {
            public SessionCaptureCallback() {
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
                Cam2Device cam2Device = Cam2Device.this;
                if (!VCam.this.mUseFaceDetection || cam2Device.mFaceDetectMode == 0) {
                    return;
                }
                Face[] faceArr = (Face[]) totalCaptureResult.get(TotalCaptureResult.STATISTICS_FACES);
                if (faceArr != null && faceArr.length > 0) {
                    if (!VCam.this.mIsFaceDetect) {
                        VCam.onFaceDetect(VCam.this.mThis, true);
                    }
                    VCam.this.mIsFaceDetect = true;
                    VCam.this.mFaceDisappearCnt = 0L;
                    return;
                }
                VCam.access$914(VCam.this, 1L);
                if (VCam.this.mFaceDisappearCnt <= 10 || !VCam.this.mIsFaceDetect) {
                    return;
                }
                VCam.onFaceDetect(VCam.this.mThis, false);
                VCam.this.mIsFaceDetect = false;
            }
        }

        public class SessionStateCallback extends CameraCaptureSession.StateCallback {
            public SessionStateCallback() {
            }

            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
            public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
                VCam.this.mCamera2Error = true;
                Log.i(VCam.TAG, "vcap: onConfigured failed");
            }

            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
            public void onConfigured(CameraCaptureSession cameraCaptureSession) {
                try {
                    Cam2Device.this.mCapRequestBuilder.set(CaptureRequest.CONTROL_AF_MODE, 4);
                    Cam2Device.this.mCamCapSession = cameraCaptureSession;
                    Cam2Device.this.mCamCapSession.setRepeatingRequest(Cam2Device.this.mCapRequestBuilder.build(), Cam2Device.this.mSessionCaptureCallback, null);
                } catch (Exception e) {
                    VCam.this.mCamera2Error = true;
                    Log.i(VCam.TAG, "vcap: cap session failed");
                    e.printStackTrace();
                }
            }
        }

        public Cam2Device() {
            super();
            this.mCamDevice = null;
            this.mCamCharacteristics = null;
            this.mCamCapSession = null;
            this.mCapRequestBuilder = null;
            this.mOpenSem = new Semaphore(0);
            this.mOpened = false;
            this.mSurfaceTexture = null;
            this.mSnapshotImage = null;
            this.mCam2Thread = null;
            this.mCam2Handler = null;
            this.mImageReader = null;
            this.mIsEISSupport = -1;
            this.mIsOISSupport = -1;
            this.mFaceDetectMode = 0;
            this.mDevStateCallback = new DevStateCallback();
            this.mSessionStateCallback = new SessionStateCallback();
            this.mSessionCaptureCallback = new SessionCaptureCallback();
        }

        private Rect calculateArea2(float f, float f2) {
            Rect rect = (Rect) this.mCamCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
            int iWidth = (int) (((f + 1.0f) / 2.0f) * rect.width());
            int iHeight = (int) (((f2 + 1.0f) / 2.0f) * rect.height());
            int iWidth2 = rect.width() / 10;
            VCam vCam = VCam.this;
            int i = (vCam.mWidth * iWidth2) / vCam.mHeight;
            int i2 = iWidth2 / 2;
            int i3 = i / 2;
            return new Rect(VCam.clamp(iWidth - i2, 0, rect.width() - iWidth2), VCam.clamp(iHeight - i3, 0, rect.height() - i), VCam.clamp(iWidth + i2, 0, rect.width()), VCam.clamp(iHeight + i3, 0, rect.height()));
        }

        @Override // com.zego.ve.VCam.CameraDev
        public int closeTorch() {
            if (this.mCapRequestBuilder == null || !((Boolean) this.mCamCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE)).booleanValue()) {
                return -1;
            }
            try {
                this.mCapRequestBuilder.set(CaptureRequest.FLASH_MODE, 0);
                this.mCamCapSession.setRepeatingRequest(this.mCapRequestBuilder.build(), this.mSessionCaptureCallback, null);
            } catch (Exception e) {
                Log.e(VCam.TAG, "vcap: set flash mode failed");
                e.printStackTrace();
                Log.i(VCam.TAG, "vcap: vcap: flash mode left unset");
            }
            return 0;
        }

        @Override // com.zego.ve.VCam.CameraDev
        public int createCam(int i) {
            if (this.mCamDevice != null) {
                return 0;
            }
            if (this.mCam2Thread == null) {
                HandlerThread handlerThread = new HandlerThread("cam2_thread");
                this.mCam2Thread = handlerThread;
                handlerThread.start();
                this.mCam2Handler = new Handler(this.mCam2Thread.getLooper(), null);
            }
            if (!VCam.this.checkPermission()) {
                return -1;
            }
            CameraManager cameraManager = (CameraManager) VCam.this.mContext.getSystemService("camera");
            this.mOpened = false;
            try {
                cameraManager.openCamera(VCam.this.mCameraIDList[i], this.mDevStateCallback, this.mCam2Handler);
                CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(VCam.this.mCameraIDList[i]);
                this.mCamCharacteristics = cameraCharacteristics;
                if (-1 == this.mIsEISSupport) {
                    this.mIsEISSupport = 0;
                    int[] iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES);
                    if (iArr != null && iArr.length != 0) {
                        for (int i2 : iArr) {
                            if (i2 == 1) {
                                this.mIsEISSupport = 1;
                                Log.i(VCam.TAG, "vcap: support EIS");
                                break;
                            }
                        }
                    }
                }
                if (-1 == this.mIsOISSupport) {
                    this.mIsOISSupport = 0;
                    int[] iArr2 = (int[]) this.mCamCharacteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION);
                    if (iArr2 != null && iArr2.length != 0) {
                        for (int i3 : iArr2) {
                            if (i3 == 1) {
                                this.mIsOISSupport = 1;
                                Log.i(VCam.TAG, "vcap: support OIS");
                                break;
                            }
                        }
                    }
                }
                VCam.this.mUseCameraId = i;
                return 0;
            } catch (CameraAccessException e) {
                e = e;
                Log.e(VCam.TAG, "trace interruption open " + VCam.this.GetCameraString(i) + " failed, " + e);
                VCam.this.mCamera2Error = true;
                return -1;
            } catch (RuntimeException e2) {
                e = e2;
                Log.e(VCam.TAG, "trace interruption open " + VCam.this.GetCameraString(i) + " failed, " + e);
                VCam.this.mCamera2Error = true;
                return -1;
            }
        }

        public int doSetExposureCompensation(float f) {
            Range range = (Range) this.mCamCharacteristics.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE);
            int iIntValue = ((Integer) range.getLower()).intValue();
            int iIntValue2 = ((Integer) range.getUpper()).intValue();
            if (iIntValue == 0 && iIntValue2 == 0) {
                return -1;
            }
            if (f < 0.0f) {
                iIntValue2 = -iIntValue;
            }
            int i = (int) (iIntValue2 * f);
            try {
                this.mCapRequestBuilder.set(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(i));
                Log.i(VCam.TAG, "vcap: set exposure compensation " + i);
                return 0;
            } catch (Exception e) {
                Log.e(VCam.TAG, "vcap: set exposure compensation failed");
                e.printStackTrace();
                return -1;
            }
        }

        public int doSetExposureMode(int i) {
            if (i == -1) {
                return 0;
            }
            VCam.access$1408(VCam.this);
            try {
                if (i == 0 || i == 5 || i == 4) {
                    this.mCapRequestBuilder.set(CaptureRequest.CONTROL_AE_LOCK, Boolean.FALSE);
                } else if (i == 1) {
                    this.mCapRequestBuilder.set(CaptureRequest.CONTROL_AE_LOCK, Boolean.TRUE);
                }
                Log.i(VCam.TAG, "vcap: set exposure mode " + i);
                if (i == 4) {
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 0;
                    messageObtain.obj = Integer.valueOf(VCam.this.mExposureGeneration);
                    VCam.this.mHandler.sendMessageDelayed(messageObtain, 200L);
                }
            } catch (Exception e) {
                Log.e(VCam.TAG, "vcap: set exposure mode failed");
                e.printStackTrace();
            }
            doSetExposureCompensation(VCam.this.mExposureCompensation);
            return 0;
        }

        public int doSetExposurePoint(float f, float f2) {
            CameraCharacteristics cameraCharacteristics = this.mCamCharacteristics;
            if (cameraCharacteristics == null || ((Integer) cameraCharacteristics.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AE)).intValue() == 0) {
                Log.i(VCam.TAG, "vcap: set exposure areas not supported");
                return -1;
            }
            Rect rectCalculateArea2 = calculateArea2(f, f2);
            try {
                this.mCapRequestBuilder.set(CaptureRequest.CONTROL_AE_REGIONS, new MeteringRectangle[]{new MeteringRectangle(rectCalculateArea2, 800)});
                Log.i(VCam.TAG, "vcap: set exposure area " + rectCalculateArea2.toString());
                return 0;
            } catch (Exception e) {
                Log.e(VCam.TAG, "vcap: set exposure areas failed");
                e.printStackTrace();
                return -1;
            }
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0016  */
        public int doSetFocusMode(int i) {
            int i2;
            boolean z;
            if (i == 0) {
                i2 = 1;
            } else if (i == 2) {
                i2 = 2;
            } else if (i != 8) {
                i2 = 5;
                if (i != 4) {
                    i2 = i != 5 ? 4 : 3;
                }
            } else {
                i2 = 1;
            }
            int[] iArr = (int[]) this.mCamCharacteristics.get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
            if (iArr.length != 0) {
                z = false;
                for (int i3 : iArr) {
                    if (i3 == i2) {
                        try {
                            this.mCapRequestBuilder.set(CaptureRequest.CONTROL_AF_MODE, Integer.valueOf(i3));
                            Log.i(VCam.TAG, "vcap: set focus mode " + i3);
                        } catch (Exception e) {
                            Log.e(VCam.TAG, "vcap: set focus mode failed");
                            e.printStackTrace();
                        }
                        z = true;
                    }
                }
                if (!z) {
                    i2 = iArr[0];
                    try {
                        this.mCapRequestBuilder.set(CaptureRequest.CONTROL_AF_MODE, Integer.valueOf(i2));
                        Log.i(VCam.TAG, "vcap: fallback focus mode " + i2);
                    } catch (Exception e2) {
                        Log.e(VCam.TAG, "vcap: fallback focus mode failed");
                        e2.printStackTrace();
                    }
                    z = true;
                }
            } else {
                z = false;
            }
            if (z) {
                return (i2 == 1 || i2 == 2) ? 1 : 0;
            }
            Log.i(VCam.TAG, "vcap: focus mode left unset");
            return -1;
        }

        public int doSetFocusPoint(float f, float f2) {
            CameraCharacteristics cameraCharacteristics = this.mCamCharacteristics;
            if (cameraCharacteristics == null || ((Integer) cameraCharacteristics.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AF)).intValue() == 0) {
                Log.i(VCam.TAG, "vcap: set focus areas not supported");
                return -1;
            }
            Rect rectCalculateArea2 = calculateArea2(f, f2);
            try {
                this.mCapRequestBuilder.set(CaptureRequest.CONTROL_AF_REGIONS, new MeteringRectangle[]{new MeteringRectangle(rectCalculateArea2, 800)});
                Log.i(VCam.TAG, "vcap: set focus area " + rectCalculateArea2.toString());
                return 0;
            } catch (Exception e) {
                Log.e(VCam.TAG, "vcap: set focus areas failed");
                e.printStackTrace();
                return -1;
            }
        }

        public int getFrontCam() {
            CameraCharacteristics cameraCharacteristics = this.mCamCharacteristics;
            return (cameraCharacteristics == null || ((Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING)).intValue() != 0) ? 0 : 1;
        }

        @Override // com.zego.ve.VCam.CameraDev
        public int getMaxZoomRatio() {
            if (this.mCamDevice == null) {
                return 100;
            }
            return (int) (((Float) this.mCamCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM)).floatValue() * 100.0f);
        }

        @Override // com.zego.ve.VCam.CameraDev
        public int getOrientation() {
            CameraCharacteristics cameraCharacteristics = this.mCamCharacteristics;
            if (cameraCharacteristics != null) {
                return ((Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION)).intValue();
            }
            return 0;
        }

        @Override // com.zego.ve.VCam.CameraDev
        public int handleExposureMode(int i) {
            return doSetExposureMode(i);
        }

        @Override // com.zego.ve.VCam.CameraDev
        public boolean isFocusSupported() {
            boolean z;
            CameraCharacteristics cameraCharacteristics = this.mCamCharacteristics;
            if (cameraCharacteristics == null) {
                return false;
            }
            int[] iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
            int length = iArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = false;
                    break;
                }
                int i2 = iArr[i];
                if (i2 == 1 || i2 == 3 || i2 == 4) {
                    z = true;
                    break;
                }
                i++;
            }
            if (z) {
                return ((Integer) this.mCamCharacteristics.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AF)).intValue() > 0;
            }
            return z;
        }

        @Override // com.zego.ve.VCam.CameraDev
        public int openTorch() {
            if (this.mCapRequestBuilder == null || !((Boolean) this.mCamCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE)).booleanValue()) {
                return -1;
            }
            try {
                this.mCapRequestBuilder.set(CaptureRequest.FLASH_MODE, 2);
                this.mCamCapSession.setRepeatingRequest(this.mCapRequestBuilder.build(), this.mSessionCaptureCallback, null);
                return 0;
            } catch (Exception e) {
                Log.e(VCam.TAG, "vcap: set flash mode failed");
                e.printStackTrace();
                Log.i(VCam.TAG, "vcap: vcap: flash mode left unset");
                return 0;
            }
        }

        @Override // com.zego.ve.VCam.CameraDev
        public int releaseCam() {
            if (this.mCamDevice != null) {
                try {
                    CameraCaptureSession cameraCaptureSession = this.mCamCapSession;
                    if (cameraCaptureSession != null) {
                        cameraCaptureSession.close();
                    }
                    this.mCamDevice.close();
                    this.mCamDevice = null;
                    this.mCamCapSession = null;
                    this.mCapRequestBuilder = null;
                    this.mCamCharacteristics = null;
                    this.mSurfaceTexture = null;
                    HandlerThread handlerThread = this.mCam2Thread;
                    if (handlerThread != null) {
                        handlerThread.quit();
                        this.mCam2Thread = null;
                    }
                    this.mCam2Handler = null;
                    this.mImageReader = null;
                    this.mFaceDetectMode = 0;
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            return 0;
        }

        @Override // com.zego.ve.VCam.CameraDev
        public int setExposureCompensation(float f) {
            if (this.mCapRequestBuilder == null || doSetExposureCompensation(f) != 0) {
                return -1;
            }
            try {
                this.mCamCapSession.setRepeatingRequest(this.mCapRequestBuilder.build(), this.mSessionCaptureCallback, null);
                return 0;
            } catch (Exception e) {
                Log.e(VCam.TAG, "vcap: set exposure compensation -- set camera parameters error with exception");
                e.printStackTrace();
                return -1;
            }
        }

        @Override // com.zego.ve.VCam.CameraDev
        public int setExposureMode(int i) {
            if (this.mCapRequestBuilder == null || doSetExposureMode(VCam.this.mExposureMode) != 0) {
                return -1;
            }
            try {
                this.mCamCapSession.setRepeatingRequest(this.mCapRequestBuilder.build(), this.mSessionCaptureCallback, null);
                return 0;
            } catch (Exception e) {
                Log.e(VCam.TAG, "vcap: set exposure mode -- set camera parameters error with exception");
                e.printStackTrace();
                return -1;
            }
        }

        @Override // com.zego.ve.VCam.CameraDev
        public int setExposurePoint(float f, float f2) {
            if (this.mCapRequestBuilder == null || VCam.this.mUseFaceDetection) {
                Log.e(VCam.TAG, "vcap: set exposure point -- skip");
                return -1;
            }
            doSetExposurePoint(f, f2);
            try {
                this.mCamCapSession.setRepeatingRequest(this.mCapRequestBuilder.build(), this.mSessionCaptureCallback, null);
                return 0;
            } catch (Exception e) {
                Log.e(VCam.TAG, "vcap: set exposure point -- set camera parameters error with exception");
                e.printStackTrace();
                return -1;
            }
        }

        @Override // com.zego.ve.VCam.CameraDev
        public int setFocusMode(int i) {
            CaptureRequest.Builder builder = this.mCapRequestBuilder;
            if (builder == null) {
                return -1;
            }
            builder.set(CaptureRequest.CONTROL_AF_TRIGGER, 2);
            if (doSetFocusMode(VCam.this.mFocusMode) >= 0) {
                VCam vCam = VCam.this;
                if (!vCam.mUseFaceDetection) {
                    doSetFocusPoint(vCam.mFocusPointX, vCam.mFocusPointY);
                }
            } else if (((Integer) this.mCamCharacteristics.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AF)).intValue() > 0) {
                this.mCapRequestBuilder.set(CaptureRequest.CONTROL_AF_REGIONS, null);
            }
            try {
                this.mCamCapSession.setRepeatingRequest(this.mCapRequestBuilder.build(), this.mSessionCaptureCallback, null);
                return 0;
            } catch (Exception e) {
                Log.e(VCam.TAG, "vcap: set focus mode -- set camera parameters error with exception");
                e.printStackTrace();
                return -1;
            }
        }

        @Override // com.zego.ve.VCam.CameraDev
        public int setFocusPoint(float f, float f2) {
            if (this.mCapRequestBuilder == null) {
                return -1;
            }
            VCam vCam = VCam.this;
            if (vCam.mUseFaceDetection || vCam.mIsFocusing) {
                return -1;
            }
            setFocusMode(vCam.mFocusMode);
            return 0;
        }

        @Override // com.zego.ve.VCam.CameraDev
        public int setImageReader(ImageReader imageReader) {
            this.mImageReader = imageReader;
            return 0;
        }

        @Override // com.zego.ve.VCam.CameraDev
        public int setRate(int i) {
            if (this.mCapRequestBuilder == null) {
                return 0;
            }
            updateRate(i);
            try {
                this.mCamCapSession.setRepeatingRequest(this.mCapRequestBuilder.build(), this.mSessionCaptureCallback, null);
            } catch (Exception e) {
                Log.e(VCam.TAG, "vcap: update fps -- set camera parameters error with exception");
                e.printStackTrace();
            }
            return 0;
        }

        @Override // com.zego.ve.VCam.CameraDev
        public int setStabilizationMode(int i) {
            CaptureRequest.Builder builder;
            if (this.mCamCharacteristics != null && (builder = this.mCapRequestBuilder) != null) {
                if (i == 0) {
                    if (this.mIsOISSupport == 1) {
                        builder.set(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, 0);
                    } else if (this.mIsEISSupport == 1) {
                        builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 0);
                    }
                } else if (-1 == i) {
                    if (this.mIsOISSupport == 1) {
                        builder.set(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, 1);
                        Log.i(VCam.TAG, "vcap: enable OIS");
                    } else if (this.mIsEISSupport == 1) {
                        builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 1);
                        Log.i(VCam.TAG, "vcap: enable EIS");
                    }
                }
            }
            return 0;
        }

        @Override // com.zego.ve.VCam.CameraDev
        public int setSurfaceTexture(SurfaceTexture surfaceTexture) {
            this.mSurfaceTexture = surfaceTexture;
            return 0;
        }

        @Override // com.zego.ve.VCam.CameraDev
        public void setZoomFactor(float f) {
            if (this.mCapRequestBuilder == null) {
                return;
            }
            Float f2 = (Float) this.mCamCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
            if (f > f2.floatValue()) {
                f = f2.floatValue();
            }
            if (f < 1.0f) {
                f = 1.0f;
            }
            Rect rect = (Rect) this.mCamCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
            int iWidth = rect.width() / 2;
            int iHeight = rect.height() / 2;
            int iWidth2 = (int) ((rect.width() * 0.5f) / f);
            int iHeight2 = (int) ((rect.height() * 0.5f) / f);
            Rect rect2 = new Rect();
            rect2.set(iWidth - iWidth2, iHeight - iHeight2, iWidth + iWidth2, iHeight + iHeight2);
            try {
                this.mCapRequestBuilder.set(CaptureRequest.SCALER_CROP_REGION, rect2);
                this.mCamCapSession.setRepeatingRequest(this.mCapRequestBuilder.build(), this.mSessionCaptureCallback, null);
            } catch (Exception e) {
                Log.e(VCam.TAG, "vcap: set zoom failed");
                e.printStackTrace();
            }
        }

        /* JADX WARN: Code duplicated, block: B:169:0x01aa A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:52:0x011d  */
        /* JADX WARN: Code duplicated, block: B:54:0x0127  */
        /* JADX WARN: Code duplicated, block: B:58:0x012f A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:59:0x0131  */
        /* JADX WARN: Code duplicated, block: B:62:0x013f A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:63:0x0141  */
        /* JADX WARN: Code duplicated, block: B:66:0x0150  */
        /* JADX WARN: Code duplicated, block: B:68:0x015d  */
        /* JADX WARN: Code duplicated, block: B:69:0x0166  */
        @Override // com.zego.ve.VCam.CameraDev
        public int startCam(boolean z) {
            int width;
            int height;
            int width2;
            int height2;
            List<Surface> listAsList;
            int width3;
            int i;
            int height3;
            int i2;
            int i3;
            try {
                if (!this.mOpenSem.tryAcquire(1000L, TimeUnit.MILLISECONDS)) {
                    return -1;
                }
            } catch (Exception unused) {
                Log.i(VCam.TAG, "vcap: OpenSem failed");
            }
            if (!this.mOpened) {
                VCam.this.mCamera2Error = true;
                Log.i(VCam.TAG, "vcap: Open Camera failed");
                return -1;
            }
            VCam.this.mUseFaceDetection = (VCam.this.getFront() > 0) && z && ((Integer) this.mCamCharacteristics.get(CameraCharacteristics.STATISTICS_INFO_MAX_FACE_COUNT)).intValue() > 0;
            Size[] outputSizes = ((StreamConfigurationMap) this.mCamCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getOutputSizes(35);
            if (outputSizes != null) {
                width = 0;
                height = 0;
                for (Size size : outputSizes) {
                    Log.i(VCam.TAG, "vcap: support size -- " + size.getWidth() + "x" + size.getHeight());
                    if (size.getWidth() * size.getHeight() > width * height && (size.getWidth() * 3 == size.getHeight() * 4 || size.getWidth() * 9 == size.getHeight() * 16)) {
                        width = size.getWidth();
                        height = size.getHeight();
                    }
                }
                width2 = 0;
                height2 = 0;
                for (Size size2 : outputSizes) {
                    if (size2.getWidth() % 16 == 0) {
                        if (size2.getWidth() >= VCam.this.mWidth) {
                            int height4 = size2.getHeight();
                            VCam vCam = VCam.this;
                            int i4 = vCam.mHeight;
                            if (height4 < i4) {
                                width3 = size2.getWidth();
                                VCam vCam2 = VCam.this;
                                i = vCam2.mWidth;
                                if (width3 >= i) {
                                    height3 = size2.getHeight();
                                    VCam vCam3 = VCam.this;
                                    i2 = vCam3.mHeight;
                                    if (height3 < i2 && (width2 < (i3 = vCam3.mWidth) || height2 < i2)) {
                                        if (width2 < i3 && height2 < i2) {
                                            width2 = size2.getWidth();
                                            height2 = size2.getHeight();
                                        } else if (height2 >= i2 && size2.getWidth() > width2) {
                                            width2 = size2.getWidth();
                                            height2 = size2.getHeight();
                                        } else if (size2.getWidth() * size2.getHeight() > width2 * height2) {
                                            width2 = size2.getWidth();
                                            height2 = size2.getHeight();
                                        }
                                    }
                                } else if (width2 >= i || height2 < vCam2.mHeight) {
                                    if (width2 >= i && height2 < vCam2.mHeight) {
                                        width2 = size2.getWidth();
                                        height2 = size2.getHeight();
                                    } else if (width2 < i && size2.getHeight() > height2) {
                                        width2 = size2.getWidth();
                                        height2 = size2.getHeight();
                                    } else if (size2.getWidth() * size2.getHeight() > width2 * height2) {
                                        width2 = size2.getWidth();
                                        height2 = size2.getHeight();
                                    }
                                }
                            } else if (width2 < vCam.mWidth || height2 < i4) {
                                width2 = size2.getWidth();
                                height2 = size2.getHeight();
                            } else if (size2.getWidth() * size2.getHeight() < width2 * height2) {
                                width2 = size2.getWidth();
                                height2 = size2.getHeight();
                            }
                        } else {
                            width3 = size2.getWidth();
                            VCam vCam4 = VCam.this;
                            i = vCam4.mWidth;
                            if (width3 >= i) {
                                height3 = size2.getHeight();
                                VCam vCam5 = VCam.this;
                                i2 = vCam5.mHeight;
                                if (height3 < i2) {
                                }
                            } else if (width2 >= i) {
                                if (width2 >= i) {
                                    if (width2 < i) {
                                        if (size2.getWidth() * size2.getHeight() > width2 * height2) {
                                            width2 = size2.getWidth();
                                            height2 = size2.getHeight();
                                        }
                                    } else if (size2.getWidth() * size2.getHeight() > width2 * height2) {
                                        width2 = size2.getWidth();
                                        height2 = size2.getHeight();
                                    }
                                } else if (width2 < i) {
                                    if (size2.getWidth() * size2.getHeight() > width2 * height2) {
                                        width2 = size2.getWidth();
                                        height2 = size2.getHeight();
                                    }
                                } else if (size2.getWidth() * size2.getHeight() > width2 * height2) {
                                    width2 = size2.getWidth();
                                    height2 = size2.getHeight();
                                }
                            } else if (width2 >= i) {
                                if (width2 < i) {
                                    if (size2.getWidth() * size2.getHeight() > width2 * height2) {
                                        width2 = size2.getWidth();
                                        height2 = size2.getHeight();
                                    }
                                } else if (size2.getWidth() * size2.getHeight() > width2 * height2) {
                                    width2 = size2.getWidth();
                                    height2 = size2.getHeight();
                                }
                            } else if (width2 < i) {
                                if (size2.getWidth() * size2.getHeight() > width2 * height2) {
                                    width2 = size2.getWidth();
                                    height2 = size2.getHeight();
                                }
                            } else if (size2.getWidth() * size2.getHeight() > width2 * height2) {
                                width2 = size2.getWidth();
                                height2 = size2.getHeight();
                            }
                        }
                    }
                }
            } else {
                width = 0;
                height = 0;
                width2 = 0;
                height2 = 0;
            }
            if (width2 * height2 != 0) {
                VCam vCam6 = VCam.this;
                vCam6.mWidth = width2;
                vCam6.mHeight = height2;
            } else if (width * height != 0) {
                VCam vCam7 = VCam.this;
                vCam7.mWidth = width;
                vCam7.mHeight = height;
            } else {
                VCam vCam8 = VCam.this;
                vCam8.mWidth = 320;
                vCam8.mHeight = 240;
            }
            if (Build.MANUFACTURER.equals("PTAC") && Build.MODEL.equals("FIO-BD00")) {
                VCam vCam9 = VCam.this;
                if (vCam9.mWidth * vCam9.mHeight < 921600) {
                    vCam9.mWidth = 1280;
                    vCam9.mHeight = 720;
                }
            }
            Log.i(VCam.TAG, "vcap: preview size -- , candidate:" + width2 + "x" + height2 + ", largest:" + width + "x" + height + ", preview:" + VCam.this.mWidth + "x" + VCam.this.mHeight);
            VCam vCam10 = VCam.this;
            vCam10.mIsFocusing = false;
            try {
                if (vCam10.mStabilizationMode == 0 || !(this.mIsOISSupport == 1 || this.mIsEISSupport == 1)) {
                    this.mCapRequestBuilder = this.mCamDevice.createCaptureRequest(1);
                } else {
                    this.mCapRequestBuilder = this.mCamDevice.createCaptureRequest(3);
                }
                setStabilizationMode(VCam.this.mStabilizationMode);
                this.mCapRequestBuilder.set(CaptureRequest.CONTROL_AF_TRIGGER, 2);
                if (VCam.this.mUseFaceDetection) {
                    for (int i5 : (int[]) this.mCamCharacteristics.get(CameraCharacteristics.STATISTICS_INFO_AVAILABLE_FACE_DETECT_MODES)) {
                        if (i5 > this.mFaceDetectMode) {
                            this.mFaceDetectMode = i5;
                        }
                    }
                    int i6 = this.mFaceDetectMode;
                    if (i6 > 0) {
                        this.mCapRequestBuilder.set(CaptureRequest.STATISTICS_FACE_DETECT_MODE, Integer.valueOf(i6));
                    }
                    Log.i(VCam.TAG, "vcap: face detect mode " + this.mFaceDetectMode);
                }
                if (doSetFocusMode(VCam.this.mFocusMode) >= 0) {
                    VCam vCam11 = VCam.this;
                    if (!vCam11.mUseFaceDetection) {
                        doSetFocusPoint(vCam11.mFocusPointX, vCam11.mFocusPointY);
                    }
                } else if (((Integer) this.mCamCharacteristics.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AF)).intValue() > 0) {
                    this.mCapRequestBuilder.set(CaptureRequest.CONTROL_AF_REGIONS, null);
                }
                if (doSetExposureMode(VCam.this.mExposureMode) == 0) {
                    VCam vCam12 = VCam.this;
                    if (!vCam12.mUseFaceDetection) {
                        doSetExposurePoint(vCam12.mExposurePointX, vCam12.mExposurePointY);
                    }
                }
                try {
                    VCam vCam13 = VCam.this;
                    ImageReader imageReaderNewInstance = ImageReader.newInstance(vCam13.mWidth, vCam13.mHeight, 256, 1);
                    this.mSnapshotImage = imageReaderNewInstance;
                    imageReaderNewInstance.setOnImageAvailableListener(new OnSnapshotCallback(), null);
                    SurfaceTexture surfaceTexture = this.mSurfaceTexture;
                    VCam vCam14 = VCam.this;
                    surfaceTexture.setDefaultBufferSize(vCam14.mWidth, vCam14.mHeight);
                    Surface surface = new Surface(this.mSurfaceTexture);
                    this.mCapRequestBuilder.addTarget(surface);
                    ImageReader imageReader = this.mImageReader;
                    if (imageReader != null) {
                        this.mCapRequestBuilder.addTarget(imageReader.getSurface());
                        listAsList = Arrays.asList(surface, this.mImageReader.getSurface(), this.mSnapshotImage.getSurface());
                    } else {
                        listAsList = Arrays.asList(surface, this.mSnapshotImage.getSurface());
                    }
                    VCam vCam15 = VCam.this;
                    if (vCam15.mFPSMode != 0) {
                        updateRate(vCam15.mFrameRate);
                    }
                    this.mCamDevice.createCaptureSession(listAsList, this.mSessionStateCallback, this.mCam2Handler);
                    return 0;
                } catch (Exception e) {
                    VCam.this.mCamera2Error = true;
                    Log.e(VCam.TAG, "vcap: createCaptureSession failed");
                    e.printStackTrace();
                    return -1;
                }
            } catch (Exception e2) {
                VCam.this.mCamera2Error = true;
                Log.i(VCam.TAG, "vcap: createCaptureRequest failed");
                e2.printStackTrace();
                return -1;
            }
        }

        @Override // com.zego.ve.VCam.CameraDev
        public int stopCam() {
            if (this.mCamDevice == null) {
                return 0;
            }
            try {
                CameraCaptureSession cameraCaptureSession = this.mCamCapSession;
                if (cameraCaptureSession == null) {
                    return 0;
                }
                cameraCaptureSession.stopRepeating();
                return 0;
            } catch (Exception e) {
                e.printStackTrace();
                return 0;
            }
        }

        @Override // com.zego.ve.VCam.CameraDev
        public int takeSnapshot(int i) {
            CameraDevice cameraDevice = this.mCamDevice;
            if (cameraDevice == null || this.mCapRequestBuilder == null) {
                return -1;
            }
            try {
                CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(2);
                CaptureRequest.Key key = CaptureRequest.CONTROL_AF_MODE;
                builderCreateCaptureRequest.set(key, this.mCapRequestBuilder.get(key));
                CaptureRequest.Key key2 = CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE;
                builderCreateCaptureRequest.set(key2, this.mCapRequestBuilder.get(key2));
                CaptureRequest.Key key3 = CaptureRequest.CONTROL_AF_TRIGGER;
                builderCreateCaptureRequest.set(key3, this.mCapRequestBuilder.get(key3));
                CaptureRequest.Key key4 = CaptureRequest.CONTROL_AF_REGIONS;
                builderCreateCaptureRequest.set(key4, this.mCapRequestBuilder.get(key4));
                CaptureRequest.Key key5 = CaptureRequest.STATISTICS_FACE_DETECT_MODE;
                builderCreateCaptureRequest.set(key5, this.mCapRequestBuilder.get(key5));
                CaptureRequest.Key key6 = CaptureRequest.SCALER_CROP_REGION;
                builderCreateCaptureRequest.set(key6, this.mCapRequestBuilder.get(key6));
                CaptureRequest.Key key7 = CaptureRequest.FLASH_MODE;
                builderCreateCaptureRequest.set(key7, this.mCapRequestBuilder.get(key7));
                CaptureRequest.Key key8 = CaptureRequest.CONTROL_AE_LOCK;
                builderCreateCaptureRequest.set(key8, this.mCapRequestBuilder.get(key8));
                CaptureRequest.Key key9 = CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION;
                builderCreateCaptureRequest.set(key9, this.mCapRequestBuilder.get(key9));
                CaptureRequest.Key key10 = CaptureRequest.CONTROL_AE_REGIONS;
                builderCreateCaptureRequest.set(key10, this.mCapRequestBuilder.get(key10));
                try {
                    builderCreateCaptureRequest.addTarget(this.mSnapshotImage.getSurface());
                    this.mCamCapSession.capture(builderCreateCaptureRequest.build(), null, null);
                    return 0;
                } catch (CameraAccessException e) {
                    Log.i(VCam.TAG, "vcap: capture failed");
                    e.printStackTrace();
                    return -3;
                }
            } catch (CameraAccessException e2) {
                Log.e(VCam.TAG, "vcap: createCaptureRequest failed");
                e2.printStackTrace();
                return -2;
            }
        }

        /* JADX WARN: Code duplicated, block: B:104:0x02bd  */
        /* JADX WARN: Code duplicated, block: B:105:0x02cc  */
        /* JADX WARN: Code duplicated, block: B:91:0x026c  */
        /* JADX WARN: Code duplicated, block: B:93:0x0275  */
        /* JADX WARN: Code duplicated, block: B:96:0x027b  */
        public int updateRate(int i) {
            int i2;
            int i3;
            int iIntValue;
            long outputMinFrameDuration;
            Range range;
            Range range2;
            long j;
            int iIntValue2;
            int iIntValue3;
            int iIntValue4;
            int i4 = VCam.this.mFrameRate;
            Range[] rangeArr = (Range[]) this.mCamCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
            if (rangeArr != null && rangeArr.length != 0) {
                VCam vCam = VCam.this;
                int i5 = vCam.mFpsMin / 1000;
                int i6 = vCam.mFpsMax / 1000;
                if (i5 == -1 || i6 == -1) {
                    i2 = i4;
                    int i7 = vCam.mFrameRate;
                    if (vCam.mLowLightBoost) {
                        iIntValue = 0;
                        iIntValue2 = 0;
                        iIntValue3 = 0;
                        iIntValue4 = 0;
                        for (Range range3 : rangeArr) {
                            if (((Integer) range3.getUpper()).intValue() >= i7) {
                                if (iIntValue == 0 || ((Integer) range3.getUpper()).intValue() < iIntValue || (((Integer) range3.getUpper()).intValue() == iIntValue && ((Integer) range3.getLower()).intValue() < iIntValue3)) {
                                    iIntValue3 = ((Integer) range3.getLower()).intValue();
                                    iIntValue = ((Integer) range3.getUpper()).intValue();
                                }
                            } else if (iIntValue2 == 0 || ((Integer) range3.getUpper()).intValue() > iIntValue2 || (((Integer) range3.getUpper()).intValue() == iIntValue2 && ((Integer) range3.getLower()).intValue() < iIntValue4)) {
                                iIntValue4 = ((Integer) range3.getLower()).intValue();
                                iIntValue2 = ((Integer) range3.getUpper()).intValue();
                            }
                        }
                    } else {
                        iIntValue = 0;
                        iIntValue2 = 0;
                        iIntValue3 = 0;
                        iIntValue4 = 0;
                        for (Range range4 : rangeArr) {
                            if (((Integer) range4.getUpper()).intValue() >= i7) {
                                if (iIntValue == 0 || ((Integer) range4.getUpper()).intValue() < iIntValue || (((Integer) range4.getUpper()).intValue() == iIntValue && ((Integer) range4.getLower()).intValue() > iIntValue3)) {
                                    iIntValue3 = ((Integer) range4.getLower()).intValue();
                                    iIntValue = ((Integer) range4.getUpper()).intValue();
                                }
                            } else if (iIntValue2 == 0 || ((Integer) range4.getUpper()).intValue() > iIntValue2 || (((Integer) range4.getUpper()).intValue() == iIntValue2 && ((Integer) range4.getLower()).intValue() > iIntValue4)) {
                                iIntValue4 = ((Integer) range4.getLower()).intValue();
                                iIntValue2 = ((Integer) range4.getUpper()).intValue();
                            }
                        }
                    }
                } else {
                    int length = rangeArr.length;
                    int i8 = 0;
                    iIntValue = 0;
                    iIntValue2 = 0;
                    iIntValue3 = 0;
                    iIntValue4 = 0;
                    int i9 = 0;
                    int i10 = 0;
                    while (i8 < length) {
                        Range range5 = rangeArr[i8];
                        StringBuilder sb = new StringBuilder();
                        int i11 = i4;
                        sb.append("cam fps:|");
                        sb.append(range5.getLower());
                        sb.append(if7.g);
                        sb.append(range5.getUpper());
                        sb.append(if7.g);
                        Log.i(VCam.TAG, sb.toString());
                        int iAbs = Math.abs(((Integer) range5.getLower()).intValue() - i5);
                        if (((Integer) range5.getUpper()).intValue() >= i6) {
                            if (iIntValue == 0 || ((Integer) range5.getUpper()).intValue() < iIntValue || ((((Integer) range5.getUpper()).intValue() == iIntValue && iAbs < i10) || (((Integer) range5.getUpper()).intValue() == iIntValue && iAbs == i10 && ((Integer) range5.getLower()).intValue() > iIntValue3))) {
                                iIntValue3 = ((Integer) range5.getLower()).intValue();
                                iIntValue = ((Integer) range5.getUpper()).intValue();
                                i10 = iAbs;
                            }
                        } else if (iIntValue2 == 0 || ((Integer) range5.getUpper()).intValue() > iIntValue2 || ((((Integer) range5.getUpper()).intValue() == iIntValue2 && iAbs < i9) || (((Integer) range5.getUpper()).intValue() == iIntValue2 && iAbs == i9 && ((Integer) range5.getLower()).intValue() > iIntValue4))) {
                            iIntValue4 = ((Integer) range5.getLower()).intValue();
                            iIntValue2 = ((Integer) range5.getUpper()).intValue();
                            i9 = iAbs;
                        }
                        i8++;
                        i4 = i11;
                    }
                    i2 = i4;
                }
                if (iIntValue != 0) {
                    i3 = iIntValue3;
                } else if (iIntValue2 != 0) {
                    iIntValue = iIntValue2;
                    i3 = iIntValue4;
                }
                VCam vCam2 = VCam.this;
                outputMinFrameDuration = ((StreamConfigurationMap) this.mCamCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getOutputMinFrameDuration(35, new Size(vCam2.mWidth, vCam2.mHeight));
                if (outputMinFrameDuration != 0) {
                    j = ij1.k / outputMinFrameDuration;
                    if (i3 > j) {
                        i3 = (int) j;
                    }
                    if (iIntValue > j) {
                        iIntValue = (int) j;
                    }
                }
                range = new Range(Integer.valueOf(i3), Integer.valueOf(iIntValue));
                if ((VCam.this.mHighFpsMode & 1) == 1 && i > 30) {
                    range = new Range(Integer.valueOf(i), Integer.valueOf(i));
                }
                CaptureRequest.Builder builder = this.mCapRequestBuilder;
                CaptureRequest.Key key = CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE;
                builder.set(key, range);
                range2 = (Range) this.mCapRequestBuilder.get(key);
                if (range2.getLower() == range2.getUpper()) {
                    VCam.this.mFrameRate = ((Integer) range2.getLower()).intValue();
                } else {
                    VCam.this.mFrameRate = ((Integer) range2.getUpper()).intValue() / 2;
                }
                Log.i(VCam.TAG, "real fps:| " + range2.getLower() + if7.g + range2.getUpper() + if7.g);
                return 0;
            }
            i2 = i4;
            i3 = i2;
            iIntValue = i3;
            VCam vCam3 = VCam.this;
            outputMinFrameDuration = ((StreamConfigurationMap) this.mCamCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getOutputMinFrameDuration(35, new Size(vCam3.mWidth, vCam3.mHeight));
            if (outputMinFrameDuration != 0) {
                j = ij1.k / outputMinFrameDuration;
                if (i3 > j) {
                    i3 = (int) j;
                }
                if (iIntValue > j) {
                    iIntValue = (int) j;
                }
            }
            range = new Range(Integer.valueOf(i3), Integer.valueOf(iIntValue));
            if ((VCam.this.mHighFpsMode & 1) == 1) {
                range = new Range(Integer.valueOf(i), Integer.valueOf(i));
            }
            CaptureRequest.Builder builder2 = this.mCapRequestBuilder;
            CaptureRequest.Key key2 = CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE;
            builder2.set(key2, range);
            range2 = (Range) this.mCapRequestBuilder.get(key2);
            if (range2.getLower() == range2.getUpper()) {
                VCam.this.mFrameRate = ((Integer) range2.getLower()).intValue();
            } else {
                VCam.this.mFrameRate = ((Integer) range2.getUpper()).intValue() / 2;
            }
            Log.i(VCam.TAG, "real fps:| " + range2.getLower() + if7.g + range2.getUpper() + if7.g);
            return 0;
        }
    }

    public class CamDevice extends CameraDev {
        private boolean close_shutter_sound_;
        private int curr_volume_;
        private Camera mCam;
        private Camera.CameraInfo mCamInfo;
        private CameraFaceDetectCallback mCameraFaceDetectCallback;
        private CameraPreviewCallback mCameraPreviewCallback;
        private Camera.Parameters mParams;
        private int volume_mode_;

        public class CameraFaceDetectCallback implements Camera.FaceDetectionListener {
            public CameraFaceDetectCallback() {
            }

            @Override // android.hardware.Camera.FaceDetectionListener
            public void onFaceDetection(Camera.Face[] faceArr, Camera camera) {
                if (!VCam.this.mIsFaceDetect) {
                    VCam.onFaceDetect(VCam.this.mThis, true);
                }
                VCam.this.mIsFaceDetect = true;
                VCam.this.mFaceDisappearCnt = 0L;
            }
        }

        public class CameraPreviewCallback implements Camera.PreviewCallback {
            public CameraPreviewCallback() {
            }

            @Override // android.hardware.Camera.PreviewCallback
            public void onPreviewFrame(byte[] bArr, Camera camera) {
                if (VCam.this.queuedBuffers.contains(bArr)) {
                    VCam.onBufferAvailable(VCam.this.mThis, bArr, VCam.this.mFrameRate);
                    camera.addCallbackBuffer(bArr);
                    VCam vCam = VCam.this;
                    if (vCam.mUseFaceDetection) {
                        VCam.access$914(vCam, 1L);
                        if (VCam.this.mFaceDisappearCnt <= 10 || !VCam.this.mIsFaceDetect) {
                            return;
                        }
                        VCam.this.mIsFaceDetect = false;
                        VCam.onFaceDetect(VCam.this.mThis, false);
                    }
                }
            }
        }

        public CamDevice() {
            super();
            this.mCam = null;
            this.mCamInfo = null;
            this.mParams = null;
            this.close_shutter_sound_ = false;
            this.volume_mode_ = -1;
            this.curr_volume_ = -1;
            this.mCameraPreviewCallback = new CameraPreviewCallback();
            this.mCameraFaceDetectCallback = new CameraFaceDetectCallback();
        }

        private Rect calculateArea(float f, float f2) {
            VCam vCam = VCam.this;
            int i = vCam.mAreaSize;
            float f3 = (i / vCam.mWidth) * 2.0f;
            float f4 = (i / vCam.mHeight) * 2.0f;
            float fClamp2 = VCam.clamp2(f - (f3 / 2.0f), -1.0f, 1.0f - f3);
            float fClamp3 = VCam.clamp2(f2 - (f4 / 2.0f), -1.0f, 1.0f - f4);
            return new Rect(VCam.clamp((int) (fClamp2 * 1000.0f), -1000, 1000), VCam.clamp((int) (fClamp3 * 1000.0f), -1000, 1000), VCam.clamp((int) ((fClamp2 + f3) * 1000.0f), -1000, 1000), VCam.clamp((int) ((fClamp3 + f4) * 1000.0f), -1000, 1000));
        }

        private void createPool() {
            VCam.this.queuedBuffers.clear();
            VCam vCam = VCam.this;
            vCam.mFrameSize = ((vCam.mWidth * vCam.mHeight) * 3) / 2;
            for (int i = 0; i < 3; i++) {
                byte[] bArrArray = ByteBuffer.allocateDirect(VCam.this.mFrameSize).array();
                VCam.this.queuedBuffers.add(bArrArray);
                this.mCam.addCallbackBuffer(bArrArray);
            }
        }

        @Override // com.zego.ve.VCam.CameraDev
        public int closeTorch() {
            if (this.mCam == null) {
                return -1;
            }
            String flashMode = this.mParams.getFlashMode();
            if (!this.mParams.getSupportedFlashModes().contains(ri3.e) || flashMode.equals(ri3.e)) {
                Log.i(VCam.TAG, "vcap: flash mode left unset");
                return 0;
            }
            try {
                this.mParams.setFlashMode(ri3.e);
            } catch (Exception e) {
                Log.e(VCam.TAG, "vcap: set flash mode failed");
                e.printStackTrace();
            }
            try {
                this.mCam.setParameters(this.mParams);
            } catch (Exception e2) {
                Log.e(VCam.TAG, "vcap: set flash mode -- set camera parameters error with exception");
                e2.printStackTrace();
            }
            return 0;
        }

        @Override // com.zego.ve.VCam.CameraDev
        public int createCam(int i) {
            int i2;
            int i3;
            int i4;
            int i5;
            boolean z;
            int i6;
            int i7;
            int i8;
            if (this.mCam != null) {
                return 0;
            }
            this.mCamInfo = new Camera.CameraInfo();
            try {
                this.mCam = Camera.open(i);
                Camera.getCameraInfo(i, this.mCamInfo);
            } catch (RuntimeException e) {
                Log.e(VCam.TAG, "trace interruption open " + VCam.this.GetCameraString(i) + " failed, " + e);
                this.mCam = null;
            }
            VCam vCam = VCam.this;
            vCam.mUseCameraId = i;
            if (this.mCam == null) {
                if (!vCam.mTryDefault) {
                    Log.e(VCam.TAG, "vcap: no camera found");
                    return -1;
                }
                Log.w(VCam.TAG, "vcap: no camera found, try default");
                try {
                    this.mCam = Camera.open();
                } catch (RuntimeException e2) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("trace interruption open ");
                    VCam vCam2 = VCam.this;
                    sb.append(vCam2.GetCameraString(vCam2.mBackCameraId));
                    sb.append(" failed, ");
                    sb.append(e2);
                    Log.e(VCam.TAG, sb.toString());
                    this.mCam = null;
                }
                if (this.mCam == null) {
                    Log.e(VCam.TAG, "vcap: no camera found");
                    return -1;
                }
                try {
                    Camera.getCameraInfo(VCam.this.mBackCameraId, this.mCamInfo);
                    VCam vCam3 = VCam.this;
                    vCam3.mUseCameraId = vCam3.mBackCameraId;
                } catch (RuntimeException e3) {
                    Log.e(VCam.TAG, "vcap: get back camera info failed: " + e3);
                    this.mCam = null;
                    this.mCamInfo = null;
                    return -1;
                }
            }
            Camera.Parameters parameters = this.mCam.getParameters();
            this.mParams = parameters;
            Camera.Size preferredPreviewSizeForVideo = parameters.getPreferredPreviewSizeForVideo();
            VCam vCam4 = VCam.this;
            boolean z2 = vCam4.mWidth >= 720 && vCam4.mSceneMode != 0;
            List<Camera.Size> supportedVideoSizes = this.mParams.getSupportedVideoSizes();
            if (supportedVideoSizes == null) {
                supportedVideoSizes = this.mParams.getSupportedPreviewSizes();
            }
            if (supportedVideoSizes != null) {
                i4 = 0;
                i5 = 0;
                for (Camera.Size size : supportedVideoSizes) {
                    Log.i(VCam.TAG, "vcap: support size -- " + size.width + "x" + size.height);
                    int i9 = size.width;
                    int i10 = size.height;
                    if (i9 * i10 > i4 * i5 && (i9 * 3 == i10 * 4 || i9 * 9 == i10 * 16)) {
                        i4 = i9;
                        i5 = i10;
                    }
                }
                i2 = 0;
                i3 = 0;
                for (Camera.Size size2 : supportedVideoSizes) {
                    int i11 = size2.width;
                    if (i11 % 16 == 0 && (!z2 || preferredPreviewSizeForVideo.height * i11 == size2.height * preferredPreviewSizeForVideo.width)) {
                        VCam vCam5 = VCam.this;
                        int i12 = vCam5.mWidth;
                        if (i11 < i12 || (i7 = size2.height) < (i8 = vCam5.mHeight)) {
                            if (i11 < i12) {
                                i6 = size2.height;
                                int i13 = vCam5.mHeight;
                                if (i6 >= i13 && ((i2 < i12 || i3 < i13) && ((i2 < i12 && i3 < i13) || ((i3 >= i13 && i11 > i2) || i11 * i6 > i2 * i3)))) {
                                    i3 = i6;
                                    i2 = i11;
                                }
                            } else if (i2 < i12 || i3 < vCam5.mHeight) {
                                if (i2 < i12 && i3 < vCam5.mHeight) {
                                    i6 = size2.height;
                                } else if (i2 < i12 || (i6 = size2.height) <= i3) {
                                    i6 = size2.height;
                                    if (i11 * i6 > i2 * i3) {
                                    }
                                }
                                i3 = i6;
                                i2 = i11;
                            }
                        } else if (i2 < i12 || i3 < i8 || i11 * i7 < i2 * i3) {
                            i2 = i11;
                            i3 = i7;
                        }
                    }
                }
            } else {
                i2 = 0;
                i3 = 0;
                i4 = 0;
                i5 = 0;
            }
            if (i2 * i3 != 0) {
                this.mParams.setPreviewSize(i2, i3);
                VCam vCam6 = VCam.this;
                vCam6.mWidth = i2;
                vCam6.mHeight = i3;
            } else if (i4 * i5 != 0) {
                this.mParams.setPreviewSize(i4, i5);
                VCam vCam7 = VCam.this;
                vCam7.mWidth = i4;
                vCam7.mHeight = i5;
            } else {
                this.mParams.setPreviewSize(320, 240);
                VCam vCam8 = VCam.this;
                vCam8.mWidth = 320;
                vCam8.mHeight = 240;
            }
            String str = Build.MANUFACTURER;
            if (str.equals("Xiaomi")) {
                Build.MODEL.equals("MI 4LTE");
            }
            if (VCam.this.mNeedHack) {
                Log.i(VCam.TAG, "vcap: use prefer preview size");
                z = false;
            } else {
                z = true;
            }
            if (str.equals("PTAC") && Build.MODEL.equals("FIO-BD00")) {
                VCam vCam9 = VCam.this;
                if (vCam9.mWidth * vCam9.mHeight < 921600) {
                    this.mParams.setPreviewSize(1280, 720);
                    VCam vCam10 = VCam.this;
                    vCam10.mWidth = 1280;
                    vCam10.mHeight = 720;
                    z = true;
                }
            }
            if (!z && preferredPreviewSizeForVideo != null) {
                this.mParams.setPreviewSize(preferredPreviewSizeForVideo.width, preferredPreviewSizeForVideo.height);
                VCam vCam11 = VCam.this;
                vCam11.mWidth = preferredPreviewSizeForVideo.width;
                vCam11.mHeight = preferredPreviewSizeForVideo.height;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("vcap: preview size -- perferred:");
            sb2.append(preferredPreviewSizeForVideo == null ? 0 : preferredPreviewSizeForVideo.width);
            sb2.append("x");
            sb2.append(preferredPreviewSizeForVideo == null ? 0 : preferredPreviewSizeForVideo.height);
            sb2.append(", candidate:");
            sb2.append(i2);
            sb2.append("x");
            sb2.append(i3);
            sb2.append(", preview:");
            sb2.append(VCam.this.mWidth);
            sb2.append("x");
            sb2.append(VCam.this.mHeight);
            Log.i(VCam.TAG, sb2.toString());
            VCam vCam12 = VCam.this;
            if (vCam12.mFPSMode != 0) {
                updateRate(vCam12.mFrameRate, this.mParams);
            }
            this.mParams.setRecordingHint(z2);
            try {
                this.mCam.setParameters(this.mParams);
                Camera.Parameters parameters2 = this.mCam.getParameters();
                this.mParams = parameters2;
                VCam.this.mWidth = parameters2.getPreviewSize().width;
                VCam.this.mHeight = this.mParams.getPreviewSize().height;
                VCam vCam13 = VCam.this;
                vCam13.mAreaSize = vCam13.mWidth / 10;
                createPool();
                return 0;
            } catch (Exception e4) {
                Log.e(VCam.TAG, "vcap: set camera parameters error with exception width:" + this.mParams.getPreviewSize().width + " height:" + this.mParams.getPreviewSize().height + ".");
                e4.printStackTrace();
                this.mCam.release();
                this.mCam = null;
                VCam vCam14 = VCam.this;
                if (vCam14.mNeedHack) {
                    return -1;
                }
                vCam14.mNeedHack = true;
                return createCam(i);
            }
        }

        public int doSetExposureCompensation(float f, Camera.Parameters parameters) {
            int minExposureCompensation = (int) ((f < 0.0f ? parameters.getMinExposureCompensation() * (-1) : parameters.getMaxExposureCompensation()) * f);
            try {
                parameters.setExposureCompensation(minExposureCompensation);
                Log.i(VCam.TAG, "vcap: set exposure compensation " + minExposureCompensation);
                return 0;
            } catch (Exception e) {
                Log.e(VCam.TAG, "vcap: set exposure compensation failed");
                e.printStackTrace();
                return -1;
            }
        }

        public int doSetExposureMode(int i, Camera.Parameters parameters) {
            if (i == -1) {
                return 0;
            }
            if (!parameters.isAutoExposureLockSupported()) {
                Log.e(VCam.TAG, "vcap: auto exposure lock not supported");
                return -1;
            }
            VCam.access$1408(VCam.this);
            try {
                if (i == 0 || i == 5 || i == 4) {
                    parameters.setAutoExposureLock(false);
                } else if (i == 1) {
                    parameters.setAutoExposureLock(true);
                }
                Log.e(VCam.TAG, "vcap: set exposure mode " + i);
                if (i == 4) {
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 0;
                    messageObtain.obj = Integer.valueOf(VCam.this.mExposureGeneration);
                    VCam.this.mHandler.sendMessageDelayed(messageObtain, 200L);
                }
            } catch (Exception e) {
                Log.e(VCam.TAG, "vcap: set exposure mode failed");
                e.printStackTrace();
            }
            doSetExposureCompensation(VCam.this.mExposureCompensation, parameters);
            return 0;
        }

        public int doSetExposurePoint(float f, float f2, Camera.Parameters parameters) {
            if (parameters.getMaxNumMeteringAreas() == 0) {
                Log.i(VCam.TAG, "vcap: set exposure areas not supported");
                return -1;
            }
            Rect rectCalculateArea = calculateArea(f, f2);
            ArrayList arrayList = new ArrayList();
            arrayList.add(new Camera.Area(rectCalculateArea, 800));
            try {
                parameters.setMeteringAreas(arrayList);
                Log.i(VCam.TAG, "vcap: set exposure area " + rectCalculateArea.toString());
                return 0;
            } catch (Exception e) {
                Log.e(VCam.TAG, "vcap: set exposure areas failed");
                e.printStackTrace();
                return -1;
            }
        }

        /* JADX WARN: Code duplicated, block: B:21:0x002a  */
        public int doSetFocusMode(int i, Camera.Parameters parameters) {
            String str;
            boolean z;
            if (i == 0) {
                str = "auto";
            } else if (i == 1) {
                str = "infinity";
            } else if (i == 2) {
                str = "macro";
            } else if (i == 3) {
                str = "fixed";
            } else if (i == 4) {
                str = "edof";
            } else if (i == 5) {
                str = "continuous-video";
            } else if (i != 8) {
                str = "continuous-picture";
            } else {
                str = "auto";
            }
            List<String> supportedFocusModes = parameters.getSupportedFocusModes();
            if (supportedFocusModes != null) {
                if (supportedFocusModes.contains(str)) {
                    try {
                        parameters.setFocusMode(str);
                        Log.i(VCam.TAG, "vcap: set focus mode " + str);
                    } catch (Exception e) {
                        Log.e(VCam.TAG, "vcap: set focus mode failed");
                        e.printStackTrace();
                    }
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    str = supportedFocusModes.get(0);
                    try {
                        parameters.setFocusMode(str);
                        Log.i(VCam.TAG, "vcap: fallback focus mode " + str);
                    } catch (Exception e2) {
                        Log.e(VCam.TAG, "vcap: fallback focus mode failed");
                        e2.printStackTrace();
                    }
                    z = true;
                }
            } else {
                z = false;
            }
            if (z) {
                return (str == "auto" || str == "macro") ? 1 : 0;
            }
            Log.i(VCam.TAG, "vcap: focus mode left unset");
            return -1;
        }

        public int doSetFocusPoint(float f, float f2, Camera.Parameters parameters) {
            if (parameters.getMaxNumFocusAreas() == 0) {
                Log.i(VCam.TAG, "vcap: set focus areas not supported");
                return -1;
            }
            Rect rectCalculateArea = calculateArea(f, f2);
            ArrayList arrayList = new ArrayList();
            arrayList.add(new Camera.Area(rectCalculateArea, 800));
            try {
                parameters.setFocusAreas(arrayList);
                Log.i(VCam.TAG, "vcap: set focus area " + rectCalculateArea.toString());
                return 0;
            } catch (Exception e) {
                Log.e(VCam.TAG, "vcap: set focus areas failed");
                e.printStackTrace();
                return -1;
            }
        }

        @Override // com.zego.ve.VCam.CameraDev
        public int getMaxZoomRatio() {
            if (this.mCam == null || !this.mParams.isZoomSupported()) {
                return 100;
            }
            List<Integer> zoomRatios = this.mParams.getZoomRatios();
            if (zoomRatios.size() == 0) {
                return 100;
            }
            return zoomRatios.get(this.mParams.getMaxZoom()).intValue();
        }

        @Override // com.zego.ve.VCam.CameraDev
        public int getOrientation() {
            Camera.CameraInfo cameraInfo = this.mCamInfo;
            if (cameraInfo != null) {
                return cameraInfo.orientation;
            }
            return 0;
        }

        @Override // com.zego.ve.VCam.CameraDev
        public int handleExposureMode(int i) {
            return doSetExposureMode(VCam.this.mExposureMode, this.mParams);
        }

        @Override // com.zego.ve.VCam.CameraDev
        public boolean isFocusSupported() {
            Camera.Parameters parameters = this.mParams;
            if (parameters == null) {
                return false;
            }
            List<String> supportedFocusModes = parameters.getSupportedFocusModes();
            boolean z = supportedFocusModes != null && (supportedFocusModes.contains("auto") || supportedFocusModes.contains("continuous-video") || supportedFocusModes.contains("continuous-picture"));
            if (z) {
                return this.mParams.getMaxNumFocusAreas() > 0;
            }
            return z;
        }

        @Override // com.zego.ve.VCam.CameraDev
        public int openTorch() {
            if (this.mCam == null) {
                return -1;
            }
            String flashMode = this.mParams.getFlashMode();
            if (!this.mParams.getSupportedFlashModes().contains("torch") || flashMode.equals("torch")) {
                Log.i(VCam.TAG, "vcap: vcap: flash mode left unset");
                return 0;
            }
            try {
                this.mParams.setFlashMode("torch");
            } catch (Exception e) {
                Log.e(VCam.TAG, "vcap: set flash mode failed");
                e.printStackTrace();
            }
            try {
                this.mCam.setParameters(this.mParams);
            } catch (Exception e2) {
                Log.e(VCam.TAG, "vcap: set flash mode -- set camera parameters error with exception");
                e2.printStackTrace();
            }
            return 0;
        }

        @Override // com.zego.ve.VCam.CameraDev
        public int releaseCam() {
            Camera camera = this.mCam;
            if (camera != null) {
                camera.release();
                this.mCam = null;
            }
            this.mCamInfo = null;
            this.mParams = null;
            return 0;
        }

        @Override // com.zego.ve.VCam.CameraDev
        public int setExposureCompensation(float f) {
            if (this.mCam == null || doSetExposureCompensation(f, this.mParams) != 0) {
                return -1;
            }
            try {
                this.mCam.setParameters(this.mParams);
                return 0;
            } catch (Exception e) {
                Log.e(VCam.TAG, "vcap: set exposure compensation -- set camera parameters error with exception");
                e.printStackTrace();
                return -1;
            }
        }

        @Override // com.zego.ve.VCam.CameraDev
        public int setExposureMode(int i) {
            if (this.mCam == null || doSetExposureMode(VCam.this.mExposureMode, this.mParams) != 0) {
                return -1;
            }
            try {
                this.mCam.setParameters(this.mParams);
                return 0;
            } catch (Exception e) {
                Log.e(VCam.TAG, "vcap: set exposure mode -- set camera parameters error with exception");
                e.printStackTrace();
                return -1;
            }
        }

        @Override // com.zego.ve.VCam.CameraDev
        public int setExposurePoint(float f, float f2) {
            if (this.mCam == null || VCam.this.mUseFaceDetection) {
                Log.e(VCam.TAG, "vcap: set exposure point -- skip");
                return -1;
            }
            doSetExposurePoint(f, f2, this.mParams);
            try {
                this.mCam.setParameters(this.mParams);
                return 0;
            } catch (Exception e) {
                Log.e(VCam.TAG, "vcap: set exposure point -- set camera parameters error with exception");
                e.printStackTrace();
                return -1;
            }
        }

        @Override // com.zego.ve.VCam.CameraDev
        public int setFocusMode(int i) {
            Camera camera = this.mCam;
            if (camera == null) {
                return -1;
            }
            camera.cancelAutoFocus();
            int iDoSetFocusMode = doSetFocusMode(VCam.this.mFocusMode, this.mParams);
            if (iDoSetFocusMode >= 0) {
                VCam vCam = VCam.this;
                if (!vCam.mUseFaceDetection) {
                    doSetFocusPoint(vCam.mFocusPointX, vCam.mFocusPointY, this.mParams);
                }
            } else if (this.mParams.getMaxNumFocusAreas() > 0) {
                this.mParams.setFocusAreas(null);
            }
            try {
                this.mCam.setParameters(this.mParams);
                if (iDoSetFocusMode <= 0) {
                    return 0;
                }
                VCam.this.mIsFocusing = true;
                this.mCam.autoFocus(new Camera.AutoFocusCallback() { // from class: com.zego.ve.VCam.CamDevice.3
                    @Override // android.hardware.Camera.AutoFocusCallback
                    public void onAutoFocus(boolean z, Camera camera2) {
                        Log.e(VCam.TAG, "vcap: set focus success:" + z);
                        VCam.this.mIsFocusing = false;
                    }
                });
                return 0;
            } catch (Exception e) {
                Log.e(VCam.TAG, "vcap: set focus mode -- set camera parameters error with exception");
                e.printStackTrace();
                return -1;
            }
        }

        @Override // com.zego.ve.VCam.CameraDev
        public int setFocusPoint(float f, float f2) {
            if (this.mCam == null) {
                return -1;
            }
            VCam vCam = VCam.this;
            if (vCam.mUseFaceDetection || vCam.mIsFocusing) {
                return -1;
            }
            setFocusMode(vCam.mFocusMode);
            return 0;
        }

        @Override // com.zego.ve.VCam.CameraDev
        public int setImageReader(ImageReader imageReader) {
            return 0;
        }

        @Override // com.zego.ve.VCam.CameraDev
        public int setRate(int i) {
            if (this.mCam == null) {
                return 0;
            }
            updateRate(i, this.mParams);
            try {
                this.mCam.setParameters(this.mParams);
                return 0;
            } catch (Exception e) {
                Log.i(VCam.TAG, "vcap: update fps -- set camera parameters error with exception");
                e.printStackTrace();
                return 0;
            }
        }

        @Override // com.zego.ve.VCam.CameraDev
        public int setStabilizationMode(int i) {
            return -1;
        }

        @Override // com.zego.ve.VCam.CameraDev
        public int setSurfaceTexture(SurfaceTexture surfaceTexture) {
            Camera camera = this.mCam;
            if (camera == null) {
                return -1;
            }
            try {
                camera.setPreviewTexture(surfaceTexture);
                return 0;
            } catch (Exception e) {
                e.printStackTrace();
                return -1;
            }
        }

        @Override // com.zego.ve.VCam.CameraDev
        public void setZoomFactor(float f) {
            int i;
            if (this.mCam != null && this.mParams.isZoomSupported()) {
                List<Integer> zoomRatios = this.mParams.getZoomRatios();
                if (zoomRatios.size() == 0) {
                    return;
                }
                int i2 = (int) (f * 100.0f);
                if (i2 == 100) {
                    i = 0;
                    break;
                }
                i = 1;
                while (true) {
                    if (i >= zoomRatios.size()) {
                        i = 0;
                        break;
                    } else if (zoomRatios.get(i).intValue() >= i2) {
                        break;
                    } else {
                        i++;
                    }
                }
                this.mParams.setZoom(i);
                try {
                    this.mCam.setParameters(this.mParams);
                } catch (Exception e) {
                    Log.e(VCam.TAG, "vcap: set zoom failed");
                    e.printStackTrace();
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:45:0x007e  */
        @Override // com.zego.ve.VCam.CameraDev
        public int startCam(boolean z) {
            List<String> supportedSceneModes;
            boolean z2;
            boolean z3 = VCam.this.getFront() > 0;
            VCam.this.mUseFaceDetection = z3 && z && this.mParams.getMaxNumDetectedFaces() > 0;
            if (VCam.this.mSceneMode != 0 && (supportedSceneModes = this.mParams.getSupportedSceneModes()) != null) {
                int i = VCam.this.mSceneMode;
                String str = "auto";
                String str2 = "night";
                if (1 == i) {
                    if (supportedSceneModes.contains("party")) {
                        str2 = "party";
                    } else if (!supportedSceneModes.contains("night")) {
                        str2 = "auto";
                    }
                } else if (2 == i) {
                    if (!supportedSceneModes.contains("night")) {
                        str2 = "auto";
                    }
                } else if (z3 && 4 == i) {
                    str2 = "portrait";
                    if (!supportedSceneModes.contains("portrait")) {
                        str2 = "auto";
                    }
                } else if (z3 || 3 != i) {
                    str2 = "auto";
                } else {
                    str2 = "action";
                    if (!supportedSceneModes.contains("action")) {
                        str2 = "sports";
                        if (!supportedSceneModes.contains("sports")) {
                            str2 = "auto";
                        }
                    }
                }
                try {
                    this.mParams.setSceneMode(str2);
                    Log.i(VCam.TAG, "vcap: set scene mode " + str2);
                    z2 = true;
                    str = str2;
                } catch (Exception e) {
                    Log.e(VCam.TAG, "vcap: set scene mode failed");
                    e.printStackTrace();
                    z2 = false;
                }
                if (!z2 && supportedSceneModes.contains(str)) {
                    try {
                        this.mParams.setSceneMode(str);
                        Log.i(VCam.TAG, "vcap: set scene mode " + str);
                    } catch (Exception e2) {
                        Log.e(VCam.TAG, "vcap: set scene mode failed");
                        e2.printStackTrace();
                    }
                }
            }
            VCam.this.mIsFocusing = false;
            this.mCam.setPreviewCallbackWithBuffer(this.mCameraPreviewCallback);
            try {
                this.mCam.startPreview();
                this.mCam.cancelAutoFocus();
                if (VCam.this.mUseFaceDetection) {
                    this.mCam.setFaceDetectionListener(this.mCameraFaceDetectCallback);
                    this.mCam.startFaceDetection();
                }
                int iDoSetFocusMode = doSetFocusMode(VCam.this.mFocusMode, this.mParams);
                if (iDoSetFocusMode >= 0) {
                    VCam vCam = VCam.this;
                    if (!vCam.mUseFaceDetection) {
                        doSetFocusPoint(vCam.mFocusPointX, vCam.mFocusPointY, this.mParams);
                    }
                } else if (this.mParams.getMaxNumFocusAreas() > 0) {
                    this.mParams.setFocusAreas(null);
                }
                if (doSetExposureMode(VCam.this.mExposureMode, this.mParams) == 0) {
                    VCam vCam2 = VCam.this;
                    if (!vCam2.mUseFaceDetection) {
                        doSetExposurePoint(vCam2.mExposurePointX, vCam2.mExposurePointY, this.mParams);
                    }
                }
                try {
                    this.mCam.setParameters(this.mParams);
                } catch (Exception e3) {
                    Log.e(VCam.TAG, "vcap: set focus & exposure failed");
                    e3.printStackTrace();
                }
                if (iDoSetFocusMode > 0) {
                    VCam.this.mIsFocusing = true;
                    this.mCam.autoFocus(new Camera.AutoFocusCallback() { // from class: com.zego.ve.VCam.CamDevice.1
                        @Override // android.hardware.Camera.AutoFocusCallback
                        public void onAutoFocus(boolean z4, Camera camera) {
                            Log.e(VCam.TAG, "vcap: set focus success:" + z4);
                            VCam.this.mIsFocusing = false;
                        }
                    });
                }
                return 0;
            } catch (Throwable unused) {
                return -1;
            }
        }

        @Override // com.zego.ve.VCam.CameraDev
        public int stopCam() {
            VCam.access$1408(VCam.this);
            Camera camera = this.mCam;
            int i = 0;
            if (camera != null) {
                if (VCam.this.mUseFaceDetection) {
                    camera.stopFaceDetection();
                }
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                new Thread(new Runnable() { // from class: com.zego.ve.VCam.CamDevice.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Log.i(VCam.TAG, "vcap: stopPreview on release thread");
                            CamDevice.this.mCam.stopPreview();
                            Log.i(VCam.TAG, "vcap: stopPreview on release thread done");
                        } catch (Exception unused) {
                            Log.i(VCam.TAG, "vcap: stopPreview failed");
                        }
                        countDownLatch.countDown();
                    }
                }).start();
                if (!ThreadUtils.awaitUninterruptibly(countDownLatch, 500L)) {
                    Log.i(VCam.TAG, "vcap: stopPreview release timeout");
                    i = -1;
                }
                try {
                    this.mCam.setPreviewCallbackWithBuffer(null);
                    this.mCam.setPreviewTexture(null);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            return i;
        }

        @Override // com.zego.ve.VCam.CameraDev
        public int takeSnapshot(int i) {
            boolean z;
            if (this.mCam == null || 0 == VCam.this.mThis) {
                Log.e(VCam.TAG, "vcap: camera or pthis is null" + this.mCam + f.z + VCam.this.mThis);
                return -1;
            }
            int i2 = this.mParams.getPreviewSize().width;
            int i3 = this.mParams.getPreviewSize().height;
            List<Camera.Size> supportedPictureSizes = this.mParams.getSupportedPictureSizes();
            Log.i(VCam.TAG, "vcap: preview picture size -- " + i2 + "x" + i3);
            if (supportedPictureSizes != null) {
                Collections.sort(supportedPictureSizes, new Comparator<Camera.Size>() { // from class: com.zego.ve.VCam.CamDevice.4
                    @Override // java.util.Comparator
                    public int compare(Camera.Size size, Camera.Size size2) {
                        int i4;
                        int i5 = size.width - size2.width;
                        if (i5 > 0) {
                            return -1;
                        }
                        if (i5 >= 0 && (i4 = size.height - size2.height) >= 0) {
                            return i4 > 0 ? -1 : 0;
                        }
                        return 1;
                    }
                });
                int i4 = i2;
                int i5 = i3;
                z = false;
                for (Camera.Size size : supportedPictureSizes) {
                    Log.i(VCam.TAG, "vcap: support picture size -- " + size.width + "x" + size.height);
                    int i6 = size.width;
                    int i7 = size.height;
                    if (i6 * i7 >= i2 * i3 || !z) {
                        z = true;
                        i5 = i7;
                        i4 = i6;
                    }
                }
                i2 = i4;
                i3 = i5;
            } else {
                z = false;
            }
            if (z) {
                Log.i(VCam.TAG, "vcap: set picture size -- " + i2 + "x" + i3);
                if (i2 != 0 && i3 != 0) {
                    try {
                        this.mParams.setPictureSize(i2, i3);
                        this.mCam.setParameters(this.mParams);
                    } catch (Exception e) {
                        Log.e(VCam.TAG, "vcap: failed to set picture size:" + e.toString());
                        return -2;
                    }
                }
            } else {
                Log.i(VCam.TAG, "vcap: not found suitable picture size. using default size");
            }
            if (!this.mCamInfo.canDisableShutterSound) {
                Log.i(VCam.TAG, "vcap: not allow to close shutter sound");
            } else if (this.mCam.enableShutterSound(false)) {
                this.close_shutter_sound_ = true;
            } else {
                Log.i(VCam.TAG, "vcap: failed to close shutter sound");
            }
            this.mCam.takePicture(new Camera.ShutterCallback() { // from class: com.zego.ve.VCam.CamDevice.5
                @Override // android.hardware.Camera.ShutterCallback
                public void onShutter() {
                    Log.i(VCam.TAG, "vcap: ready take picture. stop preview");
                }
            }, null, new Camera.PictureCallback() { // from class: com.zego.ve.VCam.CamDevice.6
                @Override // android.hardware.Camera.PictureCallback
                public void onPictureTaken(byte[] bArr, Camera camera) {
                    CamDevice.this.mCam.startPreview();
                    ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArr.length);
                    byteBufferAllocateDirect.put(bArr);
                    VCam.onSnapshotTaken(VCam.this.mThis, byteBufferAllocateDirect, 0);
                }
            });
            return 0;
        }

        public int updateRate(int i, Camera.Parameters parameters) {
            int i2;
            int i3;
            int i4;
            int i5;
            List<int[]> supportedPreviewFpsRange = parameters.getSupportedPreviewFpsRange();
            char c = 1;
            if (supportedPreviewFpsRange != null) {
                VCam vCam = VCam.this;
                if (vCam.mFpsMin == -1000 || vCam.mFpsMax == -1000) {
                    int i6 = vCam.mFrameRate * 1000;
                    if (vCam.mLowLightBoost) {
                        i2 = 0;
                        i3 = 0;
                        i4 = 0;
                        i5 = 0;
                        for (int[] iArr : supportedPreviewFpsRange) {
                            int i7 = iArr[1];
                            if (i7 >= i6) {
                                if (i2 == 0 || i7 < i2 || (i7 == i2 && iArr[0] < i4)) {
                                    i4 = iArr[0];
                                    i2 = i7;
                                }
                            } else if (i3 == 0 || i7 > i3 || (i7 == i3 && iArr[0] < i5)) {
                                i5 = iArr[0];
                                i3 = i7;
                            }
                        }
                    } else {
                        i2 = 0;
                        i3 = 0;
                        i4 = 0;
                        i5 = 0;
                        for (int[] iArr2 : supportedPreviewFpsRange) {
                            int i8 = iArr2[1];
                            if (i8 >= i6) {
                                if (i2 == 0 || i8 < i2 || (i8 == i2 && iArr2[0] > i4)) {
                                    i4 = iArr2[0];
                                    i2 = i8;
                                }
                            } else if (i3 == 0 || i8 > i3 || (i8 == i3 && iArr2[0] > i5)) {
                                i5 = iArr2[0];
                                i3 = i8;
                            }
                        }
                    }
                } else {
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    i5 = 0;
                    int i9 = 0;
                    int i10 = 0;
                    for (int[] iArr3 : supportedPreviewFpsRange) {
                        Log.i(VCam.TAG, "cam fps:|" + (iArr3[0] / 1000) + if7.g + (iArr3[c] / 1000) + if7.g);
                        int iAbs = Math.abs(iArr3[0] - VCam.this.mFpsMin);
                        int i11 = iArr3[c];
                        if (i11 >= VCam.this.mFpsMax) {
                            if (i2 == 0 || i11 < i2 || ((i11 == i2 && iAbs < i10) || (i11 == i2 && iAbs == i10 && iArr3[0] > i4))) {
                                i4 = iArr3[0];
                                i10 = iAbs;
                                i2 = i11;
                            }
                        } else if (i3 == 0 || i11 > i3 || ((i11 == i3 && iAbs < i9) || (i11 == i3 && iAbs == i9 && iArr3[0] > i5))) {
                            i5 = iArr3[0];
                            i9 = iAbs;
                            i3 = i11;
                        }
                        c = 1;
                    }
                }
                if (i2 != 0) {
                    parameters.setPreviewFpsRange(i4, i2);
                } else if (i3 != 0) {
                    parameters.setPreviewFpsRange(i5, i3);
                }
            }
            int[] iArr4 = new int[2];
            parameters.getPreviewFpsRange(iArr4);
            int i12 = iArr4[0];
            int i13 = iArr4[1];
            if (i12 == i13) {
                VCam.this.mFrameRate = i12 / 1000;
            } else {
                VCam.this.mFrameRate = (i13 / 2) / 1000;
            }
            Log.i(VCam.TAG, "real fps:|" + (iArr4[0] / 1000) + if7.g + (iArr4[1] / 1000) + if7.g);
            return 0;
        }
    }

    public abstract class CameraDev {
        public CameraDev() {
        }

        public abstract int closeTorch();

        public abstract int createCam(int i);

        public abstract int getMaxZoomRatio();

        public abstract int getOrientation();

        public abstract int handleExposureMode(int i);

        public abstract boolean isFocusSupported();

        public abstract int openTorch();

        public abstract int releaseCam();

        public abstract int setExposureCompensation(float f);

        public abstract int setExposureMode(int i);

        public abstract int setExposurePoint(float f, float f2);

        public abstract int setFocusMode(int i);

        public abstract int setFocusPoint(float f, float f2);

        public abstract int setImageReader(ImageReader imageReader);

        public abstract int setRate(int i);

        public abstract int setStabilizationMode(int i);

        public abstract int setSurfaceTexture(SurfaceTexture surfaceTexture);

        public abstract void setZoomFactor(float f);

        public abstract int startCam(boolean z);

        public abstract int stopCam();

        public abstract int takeSnapshot(int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String GetCameraString(int i) {
        return i == this.mFrontCameraId ? "front camera" : "back camera";
    }

    public static /* synthetic */ int access$1408(VCam vCam) {
        int i = vCam.mExposureGeneration;
        vCam.mExposureGeneration = i + 1;
        return i;
    }

    public static /* synthetic */ long access$914(VCam vCam, long j) {
        long j2 = vCam.mFaceDisappearCnt + j;
        vCam.mFaceDisappearCnt = j2;
        return j2;
    }

    public static int clamp(int i, int i2, int i3) {
        if (i > i3) {
            return i3;
        }
        return i < i2 ? i2 : i;
    }

    public static float clamp2(float f, float f2, float f3) {
        if (f > f3) {
            return f3;
        }
        return f < f2 ? f2 : f;
    }

    private boolean isSupportCamera2() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void onBufferAvailable(long j, byte[] bArr, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void onCameraAvailable(long j, int i, boolean z);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void onCameraUnavailable(long j, int i, boolean z);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void onFaceDetect(long j, boolean z);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void onSnapshotTaken(long j, ByteBuffer byteBuffer, int i);

    @pxf(21)
    private void registerCameraAvailabilityCallback() {
        Context context = this.mContext;
        if (context != null) {
            if (this.mFrontCameraId == -1 && this.mBackCameraId == -1) {
                return;
            }
            try {
                CameraManager cameraManager = (CameraManager) context.getSystemService("camera");
                CameraAvailabilityCallback cameraAvailabilityCallback = new CameraAvailabilityCallback(this.mThis, this.mFrontCameraId, this.mBackCameraId, new CameraAvailabilityCallback.Listener() { // from class: com.zego.ve.VCam.1
                    @Override // com.zego.ve.CameraAvailabilityCallback.Listener
                    public void onCameraAvailable(long j, String str) {
                        Log.i(VCam.TAG, "trace interruption this: " + VCam.this + ", cameraId: " + str + " available, mUseCameraId: " + VCam.this.mUseCameraId);
                        VCam.onCameraAvailable(j, Integer.parseInt(str), VCam.this.mThreadId.equals(Long.valueOf(Thread.currentThread().getId())));
                    }

                    @Override // com.zego.ve.CameraAvailabilityCallback.Listener
                    public void onCameraUnavailable(long j, String str) {
                        Log.i(VCam.TAG, "trace interruption this: " + VCam.this + ", cameraId: " + str + " unavailable, mUseCameraId: " + VCam.this.mUseCameraId);
                        VCam.onCameraUnavailable(j, Integer.parseInt(str), VCam.this.mThreadId.equals(Long.valueOf(Thread.currentThread().getId())));
                    }
                });
                this.mCameraAvailabilityCallback = cameraAvailabilityCallback;
                cameraManager.registerAvailabilityCallback(cameraAvailabilityCallback, (Handler) null);
            } catch (Throwable th) {
                Log.e(TAG, "registerCameraAvailabilityCallback failed, " + th);
            }
        }
    }

    @pxf(21)
    private void unregisterCameraAvailabilityCallback() {
        if (this.mContext != null) {
            try {
                CameraAvailabilityCallback cameraAvailabilityCallback = this.mCameraAvailabilityCallback;
                if (cameraAvailabilityCallback != null) {
                    cameraAvailabilityCallback.uninit();
                    ((CameraManager) this.mContext.getSystemService("camera")).unregisterAvailabilityCallback(this.mCameraAvailabilityCallback);
                    this.mCameraAvailabilityCallback = null;
                }
            } catch (Throwable th) {
                Log.e(TAG, "unregisterCameraAvailabilityCallback failed, " + th);
            }
        }
    }

    public boolean canUseCamera2() {
        return isSupportCamera2() && !this.mCamera2Error;
    }

    public boolean checkPermission() {
        return PermissionChecker.checkSelfPermission(this.mContext, y6c.F);
    }

    public int closeTorch() {
        CameraDev cameraDev = this.mCamDevice;
        if (cameraDev != null) {
            return cameraDev.closeTorch();
        }
        return 0;
    }

    public int createCam(int i, int i2, boolean z, boolean z2, int i3) {
        int i4;
        if (i == -1) {
            Log.e(TAG, "vcap: invalid camera id");
            return -1;
        }
        this.mSceneMode = i2;
        this.mLowLightBoost = z;
        this.mHighFpsMode = i3;
        if (z2 && isSupportCamera2() && !this.mCamera2Error) {
            this.mCamDevice = new Cam2Device();
            i4 = 1;
        } else {
            this.mCamDevice = new CamDevice();
            i4 = 0;
        }
        Log.i(TAG, "create cameraid:" + i + " camera2:" + i4);
        Log.i(TAG, "vcap -- board: " + Build.BOARD + " device: " + Build.DEVICE + " manufacturer: " + Build.MANUFACTURER + " brand: " + Build.BRAND + " model: " + Build.MODEL + " product: " + Build.PRODUCT + " sdk: " + Build.VERSION.SDK_INT + " cameraid:" + i + " camera2:" + i4);
        return this.mCamDevice.createCam(i);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001b  */
    /* JADX WARN: Code duplicated, block: B:12:0x001f  */
    /* JADX WARN: Code duplicated, block: B:14:0x0025  */
    /* JADX WARN: Code duplicated, block: B:16:0x0042  */
    public void enumerateCamera(boolean z) {
        final CountDownLatch countDownLatch;
        this.mFrontCameraId = -1;
        this.mBackCameraId = -1;
        if (z && isSupportCamera2() && !this.mCamera2Error) {
            enumerateCamera2();
            if (this.mCamera2Error) {
                if (1 == mEnumerateCamState) {
                    Log.w(TAG, "The process of enumerating camera is still running");
                    return;
                }
                mEnumerateCamState = 0;
                countDownLatch = new CountDownLatch(1);
                new Thread(new Runnable() { // from class: com.zego.ve.VCam.2
                    @Override // java.lang.Runnable
                    public void run() {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        int unused = VCam.mEnumerateCamState = 1;
                        VCam.this.mBackCamIds.clear();
                        VCam.this.mFrontCamIds.clear();
                        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                        int numberOfCameras = Camera.getNumberOfCameras();
                        for (int i = 0; i < numberOfCameras; i++) {
                            try {
                                Camera.getCameraInfo(i, cameraInfo);
                                int i2 = cameraInfo.facing;
                                if (i2 == 0) {
                                    VCam.this.mBackCamIds.add(Integer.valueOf(i));
                                } else if (i2 == 1) {
                                    VCam.this.mFrontCamIds.add(Integer.valueOf(i));
                                }
                                int i3 = cameraInfo.facing;
                                if (i3 == 0) {
                                    VCam vCam = VCam.this;
                                    if (vCam.mBackCameraId == -1) {
                                        vCam.mBackCameraId = i;
                                    }
                                }
                                if (i3 == 1) {
                                    VCam vCam2 = VCam.this;
                                    if (vCam2.mFrontCameraId == -1) {
                                        vCam2.mFrontCameraId = i;
                                    }
                                }
                            } catch (RuntimeException e) {
                                Log.e(VCam.TAG, "get camera " + i + " info failed: " + e);
                            }
                        }
                        int unused2 = VCam.mEnumerateCamState = 2;
                        Log.i(VCam.TAG, "Enumerating camera takes " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                        countDownLatch.countDown();
                    }
                }).start();
                if (!ThreadUtils.awaitUninterruptibly(countDownLatch, 500L)) {
                    Log.w(TAG, "Enumerating camera timeout");
                    return;
                }
            }
        } else {
            if (1 == mEnumerateCamState) {
                Log.w(TAG, "The process of enumerating camera is still running");
                return;
            }
            mEnumerateCamState = 0;
            countDownLatch = new CountDownLatch(1);
            new Thread(new Runnable() { // from class: com.zego.ve.VCam.2
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    int unused = VCam.mEnumerateCamState = 1;
                    VCam.this.mBackCamIds.clear();
                    VCam.this.mFrontCamIds.clear();
                    Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                    int numberOfCameras = Camera.getNumberOfCameras();
                    for (int i = 0; i < numberOfCameras; i++) {
                        try {
                            Camera.getCameraInfo(i, cameraInfo);
                            int i2 = cameraInfo.facing;
                            if (i2 == 0) {
                                VCam.this.mBackCamIds.add(Integer.valueOf(i));
                            } else if (i2 == 1) {
                                VCam.this.mFrontCamIds.add(Integer.valueOf(i));
                            }
                            int i3 = cameraInfo.facing;
                            if (i3 == 0) {
                                VCam vCam = VCam.this;
                                if (vCam.mBackCameraId == -1) {
                                    vCam.mBackCameraId = i;
                                }
                            }
                            if (i3 == 1) {
                                VCam vCam2 = VCam.this;
                                if (vCam2.mFrontCameraId == -1) {
                                    vCam2.mFrontCameraId = i;
                                }
                            }
                        } catch (RuntimeException e) {
                            Log.e(VCam.TAG, "get camera " + i + " info failed: " + e);
                        }
                    }
                    int unused2 = VCam.mEnumerateCamState = 2;
                    Log.i(VCam.TAG, "Enumerating camera takes " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                    countDownLatch.countDown();
                }
            }).start();
            if (!ThreadUtils.awaitUninterruptibly(countDownLatch, 500L)) {
                Log.w(TAG, "Enumerating camera timeout");
                return;
            }
        }
        int i = this.mPreferAutoFocus;
        if (i == 0) {
            if (isSamsung() && z && !canUseCamera2()) {
                this.mFocusMode = 8;
            }
        } else if (1 == i) {
            this.mFocusMode = 1;
        }
        Log.i(TAG, "trace interruption enumerateCamera this: " + this + ", mFrontCameraId: " + this.mFrontCameraId + ", mBackCameraId: " + this.mBackCameraId);
    }

    @pxf(21)
    public void enumerateCamera2() {
        int i;
        this.mCameraIDList = new String[2];
        CameraManager cameraManager = (CameraManager) this.mContext.getSystemService("camera");
        try {
            this.mFrontCamIds.clear();
            this.mBackCamIds.clear();
            int i2 = 0;
            int i3 = 0;
            for (String str : cameraManager.getCameraIdList()) {
                CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
                CameraCharacteristics.Key key = CameraCharacteristics.LENS_FACING;
                if (((Integer) cameraCharacteristics.get(key)).intValue() == 1) {
                    this.mBackCamIds.add(Integer.valueOf(i2));
                } else if (((Integer) cameraCharacteristics.get(key)).intValue() == 0) {
                    this.mFrontCamIds.add(Integer.valueOf(i2));
                }
                i2++;
                if (((Integer) cameraCharacteristics.get(key)).intValue() == 0 && this.mFrontCameraId == -1) {
                    this.mFrontCameraId = i3;
                    this.mCameraIDList[i3] = str;
                    i3++;
                }
                if (((Integer) cameraCharacteristics.get(key)).intValue() == 1 && this.mBackCameraId == -1) {
                    this.mBackCameraId = i3;
                    this.mCameraIDList[i3] = str;
                    i3++;
                }
            }
            if ((this.mFrontCameraId == -1 || this.mBackCameraId == -1) && this.mContext.getPackageManager().hasSystemFeature("android.hardware.camera.external")) {
                for (String str2 : cameraManager.getCameraIdList()) {
                    CameraCharacteristics cameraCharacteristics2 = cameraManager.getCameraCharacteristics(str2);
                    CameraCharacteristics.Key key2 = CameraCharacteristics.LENS_FACING;
                    if (((Integer) cameraCharacteristics2.get(key2)).intValue() == 2 && this.mFrontCameraId == -1) {
                        i = i3 + 1;
                        this.mFrontCameraId = i3;
                        this.mCameraIDList[i3] = str2;
                        Log.i(TAG, "cam external front:" + str2);
                    } else {
                        if (((Integer) cameraCharacteristics2.get(key2)).intValue() == 2 && this.mBackCameraId == -1) {
                            i = i3 + 1;
                            this.mBackCameraId = i3;
                            this.mCameraIDList[i3] = str2;
                            Log.i(TAG, "cam external back" + str2);
                        }
                    }
                    i3 = i;
                }
            }
        } catch (Exception e) {
            Log.e(TAG, "vcap: enumerate camera2 failed");
            this.mCamera2Error = true;
            e.printStackTrace();
        }
    }

    public int getBackCameraId() {
        return this.mBackCameraId;
    }

    public int getFramerate() {
        return this.mFrameRate;
    }

    public int getFront() {
        if (this.mCamDevice != null) {
            return this.mFrontCamIds.contains(Integer.valueOf(this.mUseCameraId)) ? 1 : 0;
        }
        return 0;
    }

    public int getFrontCameraId() {
        return this.mFrontCameraId;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public int getMaxZoomRatio() {
        CameraDev cameraDev = this.mCamDevice;
        if (cameraDev != null) {
            return cameraDev.getMaxZoomRatio();
        }
        return 100;
    }

    public int getOrientation() {
        CameraDev cameraDev = this.mCamDevice;
        if (cameraDev != null) {
            return cameraDev.getOrientation();
        }
        return 0;
    }

    public int getWidth() {
        return this.mWidth;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 0 && ((Integer) message.obj).intValue() == this.mExposureGeneration) {
            this.mCamDevice.handleExposureMode(1);
        }
        return true;
    }

    public void init() {
        if (this.mHandler == null) {
            this.mHandler = new Handler(Looper.myLooper(), this);
        }
        if (isSupportCamera2()) {
            registerCameraAvailabilityCallback();
        }
        this.mThreadId = Long.valueOf(Thread.currentThread().getId());
    }

    public boolean isFocusSupported() {
        CameraDev cameraDev = this.mCamDevice;
        if (cameraDev != null) {
            return cameraDev.isFocusSupported();
        }
        return false;
    }

    public boolean isSamsung() {
        return te9.b.equals(Build.MANUFACTURER.toLowerCase());
    }

    public int openTorch() {
        CameraDev cameraDev = this.mCamDevice;
        if (cameraDev != null) {
            return cameraDev.openTorch();
        }
        return 0;
    }

    public int releaseCam() {
        CameraDev cameraDev = this.mCamDevice;
        if (cameraDev != null) {
            cameraDev.releaseCam();
            this.mCamDevice = null;
        }
        this.mUseCameraId = -1;
        return 0;
    }

    public int setContext(long j, Context context, boolean z, int i) {
        this.mThis = j;
        this.mContext = context;
        this.mTryDefault = z;
        this.mPreferAutoFocus = i;
        return 0;
    }

    public int setExposureCompensation(float f) {
        this.mExposureCompensation = f;
        CameraDev cameraDev = this.mCamDevice;
        if (cameraDev != null) {
            return cameraDev.setExposureCompensation(f);
        }
        return 0;
    }

    public int setExposureMode(int i) {
        this.mExposureMode = i == -1 ? 0 : i;
        CameraDev cameraDev = this.mCamDevice;
        if (cameraDev != null) {
            return cameraDev.setExposureMode(i);
        }
        return 0;
    }

    public int setExposurePoint(float f, float f2) {
        this.mExposurePointX = f;
        this.mExposurePointY = f2;
        CameraDev cameraDev = this.mCamDevice;
        if (cameraDev != null) {
            return cameraDev.setExposurePoint(f, f2);
        }
        return 0;
    }

    public int setFPSRange(int i, int i2) {
        this.mFpsMin = i * 1000;
        this.mFpsMax = i2 * 1000;
        return 0;
    }

    public int setFocusMode(int i) {
        this.mFocusMode = i;
        CameraDev cameraDev = this.mCamDevice;
        if (cameraDev != null) {
            return cameraDev.setFocusMode(i);
        }
        return 0;
    }

    public int setFocusPoint(float f, float f2) {
        this.mFocusPointX = f;
        this.mFocusPointY = f2;
        CameraDev cameraDev = this.mCamDevice;
        if (cameraDev != null) {
            return cameraDev.setFocusPoint(f, f2);
        }
        return 0;
    }

    public int setImageReader(ImageReader imageReader) {
        CameraDev cameraDev = this.mCamDevice;
        if (cameraDev != null) {
            return cameraDev.setImageReader(imageReader);
        }
        return 0;
    }

    public int setRate(int i, int i2) {
        this.mFPSMode = i2;
        if (i2 == 0) {
            return 0;
        }
        if (i2 == 1) {
            i = 30;
        }
        this.mFrameRate = i;
        CameraDev cameraDev = this.mCamDevice;
        if (cameraDev != null) {
            return cameraDev.setRate(i);
        }
        return 0;
    }

    public int setSize(int i, int i2) {
        if (i < i2) {
            this.mWidth = i2;
            this.mHeight = i;
        } else {
            this.mWidth = i;
            this.mHeight = i2;
        }
        this.mNeedHack = false;
        return 0;
    }

    public int setStabilizationMode(int i) {
        this.mStabilizationMode = i;
        CameraDev cameraDev = this.mCamDevice;
        if (cameraDev != null) {
            return cameraDev.setStabilizationMode(i);
        }
        return 0;
    }

    public int setSurfaceTexture(SurfaceTexture surfaceTexture) {
        CameraDev cameraDev = this.mCamDevice;
        if (cameraDev != null) {
            return cameraDev.setSurfaceTexture(surfaceTexture);
        }
        return 0;
    }

    public void setZoomFactor(float f) {
        CameraDev cameraDev = this.mCamDevice;
        if (cameraDev != null) {
            cameraDev.setZoomFactor(f);
        }
    }

    public int startCam(boolean z) {
        CameraDev cameraDev = this.mCamDevice;
        int iStartCam = cameraDev != null ? cameraDev.startCam(z) : 0;
        if (iStartCam == 0) {
            this.mIsFaceDetect = false;
            this.mFaceDisappearCnt = 0L;
        }
        return iStartCam;
    }

    public int stopCam() {
        CameraDev cameraDev = this.mCamDevice;
        if (cameraDev != null) {
            return cameraDev.stopCam();
        }
        return 0;
    }

    public int takeSnapshot(int i) {
        CameraDev cameraDev = this.mCamDevice;
        if (cameraDev != null) {
            return cameraDev.takeSnapshot(i);
        }
        return 0;
    }

    public void uninit() {
        if (isSupportCamera2()) {
            unregisterCameraAvailabilityCallback();
        }
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(this);
            this.mHandler = null;
        }
        this.mThreadId = 0L;
    }
}
