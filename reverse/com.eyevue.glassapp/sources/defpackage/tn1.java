package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.YuvImage;
import android.hardware.Camera;
import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.provider.MediaStore;
import android.util.DisplayMetrics;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import androidx.appcompat.app.AppCompatActivity;
import com.blankj.utilcode.util.k;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class tn1 implements Camera.PreviewCallback {
    public Camera a;
    public Camera.Parameters b;
    public AppCompatActivity c;
    public SurfaceView d;
    public SurfaceHolder e;
    public int g;
    public i h;
    public int i;
    public int j;
    public int m;
    public MediaRecorder n;
    public int o;
    public int p;
    public String q;
    public CamcorderProfile r;
    public boolean t;
    public byte[] u;
    public int f = 0;
    public int k = 0;
    public File l = null;
    public boolean s = false;
    public SurfaceHolder.Callback v = new d();

    @nrf({"HandlerLeak"})
    public Handler w = new g();

    public class a implements Camera.ShutterCallback {
        public a() {
        }

        @Override // android.hardware.Camera.ShutterCallback
        public void onShutter() {
        }
    }

    public class b implements Camera.PictureCallback {
        public b() {
        }

        @Override // android.hardware.Camera.PictureCallback
        public void onPictureTaken(byte[] bArr, Camera camera) {
        }
    }

    public class c implements Camera.PictureCallback {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ int b;

        public c(boolean z, int i) {
            this.a = z;
            this.b = i;
        }

        @Override // android.hardware.Camera.PictureCallback
        public void onPictureTaken(byte[] bArr, Camera camera) {
            if (this.a) {
                tn1.this.a.startPreview();
            }
            tn1.this.h.onTakePicture(bArr, camera);
            tn1.this.getPhotoPath(bArr, this.b);
        }
    }

    public class d implements SurfaceHolder.Callback {
        public d() {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            com.blankj.utilcode.util.f.e("sssd-宽", tn1.this.d.getMeasuredWidth() + "*" + tn1.this.d.getMeasuredHeight());
            if (tn1.this.a == null) {
                tn1 tn1Var = tn1.this;
                tn1Var.openCamera(tn1Var.f);
            }
            tn1.this.startPreview();
            tn1.this.getVideoSize();
            tn1.this.n = new MediaRecorder();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            tn1.this.releaseCamera();
        }
    }

    public class e implements Runnable {
        public final /* synthetic */ byte[] a;
        public final /* synthetic */ int b;

        public e(byte[] bArr, int i) {
            this.a = bArr;
            this.b = i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [java.io.FileOutputStream] */
        /* JADX WARN: Type inference failed for: r0v14, types: [android.os.Message] */
        /* JADX WARN: Type inference failed for: r0v8, types: [java.io.FileOutputStream] */
        /* JADX WARN: Type inference failed for: r1v4, types: [android.os.Handler] */
        @Override // java.lang.Runnable
        public void run() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            dvf.formatTime(jCurrentTimeMillis);
            tn1.k(tn1.this);
            File file = new File(tn1.this.l, dvf.formatTime(jCurrentTimeMillis, dvf.formatRandom(tn1.this.k) + pi5.c0));
            if (!file.exists()) {
                try {
                    file.createNewFile();
                } catch (Exception e) {
                    if (tn1.this.h != null) {
                        tn1.this.h.onError();
                    }
                    e.printStackTrace();
                    return;
                }
            }
            try {
                ?? fileOutputStream = new FileOutputStream(file);
                try {
                    try {
                        fileOutputStream.write(this.a);
                        try {
                            fileOutputStream.close();
                        } catch (IOException e2) {
                            e = e2;
                            e.printStackTrace();
                        }
                    } catch (IOException e3) {
                        e3.printStackTrace();
                        try {
                            fileOutputStream.close();
                        } catch (IOException e4) {
                            e = e4;
                            e.printStackTrace();
                        }
                    }
                    tn1 tn1Var = tn1.this;
                    tn1Var.rotateImageView(tn1Var.f, this.b, file.getAbsolutePath());
                    fileOutputStream = new Message();
                    ((Message) fileOutputStream).what = 1;
                    ((Message) fileOutputStream).obj = file.getAbsolutePath();
                    tn1.this.w.sendMessage(fileOutputStream);
                } catch (Throwable th) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                    throw th;
                }
            } catch (FileNotFoundException e6) {
                e6.printStackTrace();
                if (tn1.this.h != null) {
                    tn1.this.h.onError();
                }
            }
        }
    }

    public class f implements Runnable {
        public final /* synthetic */ byte[] a;
        public final /* synthetic */ int b;

        public f(byte[] bArr, int i) {
            this.a = bArr;
            this.b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            Camera.Size previewSize = tn1.this.a.getParameters().getPreviewSize();
            YuvImage yuvImage = new YuvImage(this.a, 17, previewSize.width, previewSize.height, null);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            yuvImage.compressToJpeg(new Rect(0, 0, previewSize.width, previewSize.height), 100, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
            long jCurrentTimeMillis = System.currentTimeMillis();
            dvf.formatTime(jCurrentTimeMillis);
            tn1.k(tn1.this);
            File file = new File(tn1.this.l, dvf.formatTime(jCurrentTimeMillis, dvf.formatRandom(tn1.this.k) + pi5.c0));
            if (!file.exists()) {
                try {
                    file.createNewFile();
                } catch (Exception e) {
                    if (tn1.this.h != null) {
                        tn1.this.h.onError();
                    }
                    e.printStackTrace();
                    return;
                }
            }
            tn1 tn1Var = tn1.this;
            tn1Var.rotateImageView(tn1Var.f, this.b, bitmapDecodeByteArray, file.getAbsolutePath());
            tn1 tn1Var2 = tn1.this;
            tn1Var2.saveAlbum(tn1Var2.c, file);
            Message message = new Message();
            message.what = 1;
            message.obj = file.getAbsolutePath();
            tn1.this.w.sendMessage(message);
        }
    }

    public class g extends Handler {
        public g() {
        }

        @Override // android.os.Handler
        @nrf({"NewApi"})
        public void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            tn1.this.h.getPhotoFile(message.obj.toString());
        }
    }

    public class h implements Camera.AutoFocusCallback {
        public h() {
        }

        @Override // android.hardware.Camera.AutoFocusCallback
        public void onAutoFocus(boolean z, Camera camera) {
        }
    }

    public interface i {
        void getPhotoFile(String str);

        void getVideoFile(String str);

        void onError();

        void onPreviewFrame(byte[] bArr, Camera camera);

        void onTakePicture(byte[] bArr, Camera camera);
    }

    public tn1(AppCompatActivity appCompatActivity, SurfaceView surfaceView) {
        this.c = appCompatActivity;
        this.d = surfaceView;
        this.e = surfaceView.getHolder();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        appCompatActivity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        this.i = displayMetrics.widthPixels;
        this.j = displayMetrics.heightPixels;
        StringBuilder sb = new StringBuilder();
        sb.append(this.i);
        sb.append("*");
        sb.append(this.j);
        setUpFile();
        init();
    }

    private void fixScreenSize(int i2, int i3) {
        float f2;
        int i4 = this.j;
        float f3 = i2 / i3;
        float f4 = this.i;
        float f5 = i4;
        float f6 = f4 / f5;
        float f7 = 1.0f;
        if (f6 < f3) {
            float f8 = f3 / f6;
            f2 = 1.0f;
            f7 = f8;
        } else {
            f2 = f6 / f3;
        }
        Matrix matrix = new Matrix();
        matrix.postScale(f7, f2);
        matrix.postTranslate((f4 - (f4 * f7)) / 2.0f, (f5 - (f5 * f2)) / 2.0f);
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        this.d.setTranslationX(fArr[2]);
        this.d.setTranslationY(fArr[5]);
        this.d.setScaleX(fArr[0]);
        this.d.setScaleY(fArr[4]);
        this.d.invalidate();
    }

    private Camera.Size getBestPreviewSize(int i2, int i3) {
        Camera.Parameters parameters = this.a.getParameters();
        float fMax = Math.max(i2, i3) / Math.min(i2, i3);
        Camera.Size size = null;
        float f2 = -1.0f;
        for (Camera.Size size2 : parameters.getSupportedPreviewSizes()) {
            float fAbs = Math.abs((Math.max(size2.width, size2.height) / Math.min(size2.width, size2.height)) - fMax);
            if (f2 < 0.0f) {
                size = size2;
                f2 = fAbs;
            }
            if (fAbs < f2) {
                size = size2;
                f2 = fAbs;
            }
        }
        return size;
    }

    private static Camera.Size getOptimalSize(@kya List<Camera.Size> list, int i2, int i3) {
        double d2 = ((double) i3) / ((double) i2);
        Camera.Size size = null;
        double dAbs = Double.MAX_VALUE;
        double dAbs2 = Double.MAX_VALUE;
        for (Camera.Size size2 : list) {
            if (Math.abs((((double) size2.width) / ((double) size2.height)) - d2) <= 0.1d && Math.abs(size2.height - i3) < dAbs2) {
                dAbs2 = Math.abs(size2.height - i3);
                size = size2;
            }
        }
        if (size == null) {
            for (Camera.Size size3 : list) {
                if (Math.abs(size3.height - i3) < dAbs) {
                    size = size3;
                    dAbs = Math.abs(size3.height - i3);
                }
            }
        }
        return size;
    }

    private void getOpyimalPreviewSize() {
        List<Camera.Size> supportedPreviewSizes = this.b.getSupportedPreviewSizes();
        int i2 = this.i;
        int i3 = this.j;
        double d2 = ((double) i2) / ((double) i3);
        if (supportedPreviewSizes == null) {
            return;
        }
        double dAbs = Double.MAX_VALUE;
        Camera.Size size = null;
        double dAbs2 = Double.MAX_VALUE;
        for (Camera.Size size2 : supportedPreviewSizes) {
            if (Math.abs((((double) size2.width) / ((double) size2.height)) - d2) <= 0.1d && Math.abs(size2.height - i3) < dAbs2) {
                dAbs2 = Math.abs(size2.height - i3);
                size = size2;
            }
        }
        if (size == null) {
            for (Camera.Size size3 : supportedPreviewSizes) {
                if (Math.abs(size3.height - i3) < dAbs) {
                    size = size3;
                    dAbs = Math.abs(size3.height - i3);
                }
            }
        }
        this.b.setPreviewSize(size.width, size.height);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getPhotoPath(byte[] bArr, int i2) {
        k.getCachedPool().execute(new e(bArr, i2));
    }

    private void getPhotoPathbyPreviewFrame(byte[] bArr, int i2) {
        k.getCachedPool().execute(new f(bArr, i2));
    }

    private void initParameters(Camera camera) {
        try {
            Camera.Parameters parameters = camera.getParameters();
            this.b = parameters;
            parameters.setPreviewFormat(17);
            Camera.Size bestPreviewSize = getBestPreviewSize(this.d.getMeasuredWidth(), this.d.getMeasuredHeight());
            this.b.setPreviewSize(bestPreviewSize.width, bestPreviewSize.height);
            setPictureSize();
            if (isSupportFocus("continuous-picture")) {
                this.b.setFocusMode("continuous-picture");
            } else if (isSupportFocus("auto")) {
                this.b.setFocusMode("auto");
            }
            this.a.setParameters(this.b);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private boolean isSupport(int i2) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        for (int i3 = 0; i3 < Camera.getNumberOfCameras(); i3++) {
            Camera.getCameraInfo(i3, cameraInfo);
            if (cameraInfo.facing == i2) {
                return true;
            }
        }
        return false;
    }

    private boolean isSupportFocus(String str) {
        Iterator<String> it = this.b.getSupportedFocusModes().iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (it.next().equals(str)) {
                z = true;
            }
        }
        return z;
    }

    public static /* synthetic */ int k(tn1 tn1Var) {
        int i2 = tn1Var.k;
        tn1Var.k = i2 + 1;
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean openCamera(int i2) {
        boolean zIsSupport = isSupport(i2);
        if (zIsSupport) {
            try {
                Camera cameraOpen = Camera.open(i2);
                this.a = cameraOpen;
                initParameters(cameraOpen);
                Camera camera = this.a;
                if (camera != null) {
                    camera.setPreviewCallback(this);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                return false;
            }
        }
        return zIsSupport;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rotateImageView(int i2, int i3, String str) {
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str);
        Matrix matrix = new Matrix();
        matrix.postRotate(i3);
        if (i2 == 1 && i3 == 90) {
            matrix.postRotate(180.0f);
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFile, 0, 0, bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight(), matrix, true);
        if (i2 == 1) {
            Matrix matrix2 = new Matrix();
            matrix2.postScale(-1.0f, 1.0f);
            bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix2, true);
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(str));
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            bitmapCreateBitmap.recycle();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void setCameraDisplayOrientation(AppCompatActivity appCompatActivity, int i2, Camera camera) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(i2, cameraInfo);
        int rotation = appCompatActivity.getWindowManager().getDefaultDisplay().getRotation();
        int i3 = 0;
        if (rotation != 0) {
            if (rotation == 1) {
                i3 = 90;
            } else if (rotation == 2) {
                i3 = 180;
            } else if (rotation == 3) {
                i3 = 270;
            }
        }
        int i4 = cameraInfo.facing == 1 ? (360 - ((cameraInfo.orientation + i3) % 360)) % 360 : ((cameraInfo.orientation - i3) + 360) % 360;
        this.g = i4;
        camera.setDisplayOrientation(i4);
    }

    private void setPictureSize() {
        int i2;
        int i3;
        List<Camera.Size> supportedPictureSizes = this.b.getSupportedPictureSizes();
        Camera.Size previewSize = this.b.getPreviewSize();
        float f2 = previewSize != null ? previewSize.width / previewSize.height : 0.0f;
        if (supportedPictureSizes != null) {
            int size = supportedPictureSizes.size();
            Camera.Size size2 = null;
            Camera.Size size3 = null;
            for (int i4 = 0; i4 < size; i4++) {
                Camera.Size size4 = supportedPictureSizes.get(i4);
                if (size3 == null || (size4.width >= size3.width && size4.height >= size3.height)) {
                    size3 = size4;
                }
                if (f2 > 0.0f && (i2 = size4.width) >= previewSize.width && (i3 = size4.height) >= previewSize.height && i2 / i3 == f2 && (size2 == null || (i2 >= size2.width && i3 >= size2.height))) {
                    size2 = size4;
                }
            }
            if (size2 == null) {
                size2 = size3;
            }
            this.b.setPictureSize(size2.width, size2.height);
        }
    }

    private void setUpFile() {
        File externalFilesDir = this.c.getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        this.l = externalFilesDir;
        if (externalFilesDir.exists() && this.l.isDirectory()) {
            return;
        }
        try {
            try {
                if (this.l.mkdirs()) {
                    return;
                }
                com.blankj.utilcode.util.f.e("lttttt", "创建存放目录失败,请检查磁盘空间~");
                this.c.finish();
            } catch (Exception unused) {
                com.blankj.utilcode.util.f.e("lttttt", "创建存放目录失败,请检查磁盘空间~");
                this.c.finish();
                com.blankj.utilcode.util.f.e("lttttt", "创建存放目录失败,请检查磁盘空间~");
            }
        } catch (Throwable th) {
            com.blankj.utilcode.util.f.e("lttttt", "创建存放目录失败,请检查磁盘空间~");
            this.c.finish();
            throw th;
        }
    }

    private ArrayList<RectF> transForm(Camera.Face[] faceArr) {
        Matrix matrix = new Matrix();
        if (this.f == 1) {
            matrix.setScale(-1.0f, 1.0f);
        } else {
            matrix.setScale(1.0f, 1.0f);
        }
        matrix.postRotate(this.g);
        matrix.postScale(this.d.getWidth() / 2000.0f, this.d.getHeight() / 2000.0f);
        matrix.postTranslate(this.d.getWidth() / 2.0f, this.d.getHeight() / 2.0f);
        ArrayList<RectF> arrayList = new ArrayList<>();
        for (Camera.Face face : faceArr) {
            RectF rectF = new RectF(face.rect);
            RectF rectF2 = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
            matrix.mapRect(rectF2, rectF);
            arrayList.add(rectF2);
        }
        return arrayList;
    }

    public void autoFoucus() {
        Camera camera = this.a;
        if (camera == null) {
            camera.autoFocus(new h());
        }
    }

    public int getMaxZoom() {
        Camera camera = this.a;
        if (camera == null) {
            return -1;
        }
        Camera.Parameters parameters = camera.getParameters();
        if (!parameters.isZoomSupported()) {
            return -1;
        }
        if (parameters.getMaxZoom() > 50) {
            return 50;
        }
        return parameters.getMaxZoom();
    }

    public String getVideoFilePath() {
        return this.q;
    }

    public void getVideoSize() {
        Camera.Parameters parameters = this.a.getParameters();
        Camera.Size optimalVideoSize = jn1.getOptimalVideoSize(parameters.getSupportedVideoSizes(), parameters.getSupportedPreviewSizes(), this.d.getWidth(), this.d.getHeight());
        CamcorderProfile camcorderProfile = CamcorderProfile.get(1);
        this.r = camcorderProfile;
        camcorderProfile.videoFrameWidth = optimalVideoSize.width;
        camcorderProfile.videoFrameHeight = optimalVideoSize.height;
    }

    public int getZoom() {
        return this.m;
    }

    public void init() {
        this.e.addCallback(this.v);
    }

    public boolean isFull() {
        return this.s;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        i iVar = this.h;
        if (iVar != null) {
            iVar.onPreviewFrame(bArr, camera);
        }
        this.u = bArr;
    }

    public void releaseCamera() {
        Camera camera = this.a;
        if (camera != null) {
            camera.stopPreview();
            this.a.setPreviewCallback(null);
            this.a.release();
            this.a = null;
            this.w.removeMessages(1);
        }
        MediaRecorder mediaRecorder = this.n;
        if (mediaRecorder != null) {
            mediaRecorder.release();
            this.n = null;
        }
    }

    public void saveAlbum(Context context, File file) {
        OutputStream outputStreamOpenOutputStream;
        if (Build.VERSION.SDK_INT < 29) {
            dvf.saveAlbum(file.getAbsolutePath(), file.getName(), context);
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", file.getName());
        contentValues.put(androidx.media3.exoplayer.offline.a.i, hfa.V0);
        contentValues.put("relative_path", Environment.DIRECTORY_PICTURES);
        Uri uriInsert = context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            if (uriInsert == null || (outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uriInsert)) == null) {
                return;
            }
            byte[] bArr = new byte[1024];
            while (true) {
                int i2 = bufferedInputStream.read(bArr);
                if (i2 == -1) {
                    outputStreamOpenOutputStream.close();
                    bufferedInputStream.close();
                    return;
                }
                outputStreamOpenOutputStream.write(bArr, 0, i2);
            }
        } catch (IOException e2) {
            i iVar = this.h;
            if (iVar != null) {
                iVar.onError();
            }
            e2.printStackTrace();
        }
    }

    public void setCameraCallBack(i iVar) {
        this.h = iVar;
    }

    public void setFrontOrBack(int i2) {
        this.f = i2;
    }

    public void setFull(boolean z) {
        this.s = z;
    }

    public void setPreviewSize(int i2, int i3) {
        List<Camera.Size> supportedPreviewSizes = this.b.getSupportedPreviewSizes();
        if (supportedPreviewSizes != null) {
            int size = supportedPreviewSizes.size();
            if (i2 / i3 == 0.75f) {
                for (int i4 = 0; i4 < size; i4++) {
                    Camera.Size size2 = supportedPreviewSizes.get(i4);
                    float f2 = size2.width;
                    int i5 = size2.height;
                    if (f2 / i5 == 1.3333334f) {
                        this.b.setPreviewSize(size2.width, i5);
                        return;
                    }
                }
                return;
            }
            Camera.Size size3 = null;
            Camera.Size size4 = null;
            Camera.Size size5 = null;
            Camera.Size size6 = null;
            for (int i6 = 0; i6 < size; i6++) {
                Camera.Size size7 = supportedPreviewSizes.get(i6);
                if (size6 == null || (size7.width >= size6.width && size7.height >= size6.height)) {
                    size6 = size7;
                }
                int i7 = size7.width;
                if (i7 == i3 && size7.height == i2) {
                    size3 = size7;
                } else if (i7 == i3 || size7.height == i2) {
                    if (size4 == null) {
                        size4 = size7;
                    } else if (i7 < i3 || size7.height < i2) {
                        size5 = size7;
                    }
                }
            }
            if (size3 == null) {
                size3 = size4;
            }
            if (size3 != null) {
                size5 = size3;
            }
            if (size5 != null) {
                size6 = size5;
            }
            this.b.setPreviewSize(size6.width, size6.height);
            com.blankj.utilcode.util.f.e("lttttt", "预览界面:::" + size6.width + ":::" + size6.height);
            fixScreenSize(size6.height, size6.width);
        }
    }

    public void setZoom(int i2) {
        Camera camera = this.a;
        if (camera == null) {
            return;
        }
        Camera.Parameters parameters = camera.getParameters();
        if (parameters.isZoomSupported()) {
            parameters.setZoom(i2);
            this.a.setParameters(parameters);
            this.m = i2;
        }
    }

    public void startPreview() {
        try {
            this.a.setPreviewDisplay(this.e);
            setCameraDisplayOrientation(this.c, this.f, this.a);
            this.a.startPreview();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public void startRecord(String str, String str2) {
        this.a.unlock();
        if (this.n == null) {
            this.n = new MediaRecorder();
        }
        this.n.setCamera(this.a);
        this.n.setAudioSource(5);
        this.n.setVideoSource(1);
        this.n.setOutputFormat(this.r.fileFormat);
        this.n.setVideoEncodingBitRate(5242880);
        this.n.setVideoEncoder(2);
        this.n.setAudioEncoder(0);
        MediaRecorder mediaRecorder = this.n;
        CamcorderProfile camcorderProfile = this.r;
        mediaRecorder.setVideoSize(camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight);
        if (this.f == 1) {
            int i2 = this.g;
            if (i2 == 270 || i2 == 90 || i2 == 180) {
                this.n.setOrientationHint(180);
            } else {
                this.n.setOrientationHint(0);
            }
        } else if (this.g == 90) {
            this.n.setOrientationHint(90);
        }
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        MediaRecorder mediaRecorder2 = this.n;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        String str3 = File.separator;
        sb.append(str3);
        sb.append(str2);
        sb.append(".mp4");
        mediaRecorder2.setOutputFile(sb.toString());
        File file2 = new File(str + str3 + str2 + ".mp4");
        if (file2.exists()) {
            file2.delete();
        }
        this.q = str + str3 + str2 + ".mp4";
        this.n.setPreviewDisplay(this.d.getHolder().getSurface());
        try {
            this.n.prepare();
            this.n.start();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public void stopPreview() {
        Camera camera = this.a;
        if (camera != null) {
            camera.stopPreview();
        }
    }

    public void stopRecord() {
        MediaRecorder mediaRecorder = this.n;
        if (mediaRecorder != null) {
            mediaRecorder.release();
            this.n = null;
        }
        this.h.getVideoFile(this.q);
        Camera camera = this.a;
        if (camera != null) {
            camera.release();
        }
        openCamera(this.f);
        startPreview();
    }

    public void switchCamera() {
        releaseCamera();
        int numberOfCameras = (this.f + 1) % Camera.getNumberOfCameras();
        this.f = numberOfCameras;
        openCamera(numberOfCameras);
        startPreview();
    }

    public void takePicture(int i2, boolean z) {
        Camera camera = this.a;
        if (camera != null) {
            camera.takePicture(new a(), new b(), new c(z, i2));
        }
    }

    public void takePictureByPreviewFrame() {
        stopPreview();
        getPhotoPathbyPreviewFrame(this.u, 90);
    }

    public void turnLight(boolean z) {
        Camera.Parameters parameters;
        Camera camera = this.a;
        if (camera == null || (parameters = camera.getParameters()) == null) {
            return;
        }
        parameters.setFlashMode(z ? "torch" : ri3.e);
        this.a.setParameters(parameters);
    }

    public void update(SurfaceView surfaceView) {
        this.e = surfaceView.getHolder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rotateImageView(int i2, int i3, Bitmap bitmap, String str) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i3);
        if (i2 == 1 && i3 == 90) {
            matrix.postRotate(180.0f);
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        if (i2 == 1) {
            Matrix matrix2 = new Matrix();
            matrix2.postScale(-1.0f, 1.0f);
            bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix2, true);
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(str));
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            bitmapCreateBitmap.recycle();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
