package com.watchfun.transphoto;

import android.content.Intent;
import android.graphics.BitmapFactory;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.hardware.Camera;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Base64;
import android.view.SurfaceView;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.NetworkUtils;
import com.bumptech.glide.request.RequestOptions;
import com.watchfun.base.BaseActivity;
import com.watchfun.transcommon.bean.TransLanguageData;
import com.watchfun.transcommon.bean.ai.LangLau;
import com.watchfun.transcommon.bean.photo.PhotoTransBean;
import com.watchfun.transcommon.dialog.PermissionExplanationDialog;
import com.watchfun.transcommon.utils.AiLangUtil;
import com.watchfun.transcommon.utils.AppUtils;
import com.watchfun.transphoto.widget.TouchImageView;
import defpackage.aec;
import defpackage.b15;
import defpackage.bec;
import defpackage.cs0;
import defpackage.d07;
import defpackage.dpg;
import defpackage.gx2;
import defpackage.kxd;
import defpackage.kya;
import defpackage.l1b;
import defpackage.ncc;
import defpackage.p84;
import defpackage.pi5;
import defpackage.sq5;
import defpackage.tn1;
import defpackage.ub;
import defpackage.vdg;
import defpackage.xf7;
import defpackage.y6c;
import defpackage.yi5;
import defpackage.zn0;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.List;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes6.dex */
public class PhotoTransActivity extends BaseActivity<ub> implements aec.b {
    public static final /* synthetic */ boolean o1 = false;
    public long C;
    public boolean F;
    public AnimationDrawable H;
    public p84 L;
    public bec M;
    public TransLanguageData N;
    public TransLanguageData Q;
    public String Y;
    public File Z;
    public SurfaceView a;
    public tn1 b;
    public List<TransLanguageData> d;
    public List<TransLanguageData> e;
    public ncc f;
    public File g1;
    public String h1;
    public boolean i1;
    public boolean k1;
    public PermissionExplanationDialog l1;
    public ncc m;
    public boolean m1;
    public final int c = BuiltinOperator.RANK;
    public boolean X = false;
    public boolean j1 = false;
    public boolean n1 = false;

    public class a implements TouchImageView.c {
        public a() {
        }

        @Override // com.watchfun.transphoto.widget.TouchImageView.c
        public void onClick() {
            if (PhotoTransActivity.this.isFinishing()) {
                return;
            }
            if ((PhotoTransActivity.this.H == null || !PhotoTransActivity.this.H.isRunning()) && yi5.isFileExists(PhotoTransActivity.this.Z) && yi5.isFileExists(PhotoTransActivity.this.g1)) {
                if (PhotoTransActivity.this.i1) {
                    PhotoTransActivity photoTransActivity = PhotoTransActivity.this;
                    photoTransActivity.loadImage(photoTransActivity.Z, ((ub) ((BaseActivity) PhotoTransActivity.this).binding).Q.getDrawable());
                    PhotoTransActivity photoTransActivity2 = PhotoTransActivity.this;
                    photoTransActivity2.showCustomToast(photoTransActivity2.getString(com.watchfun.transcommon.R.string.string_switch_translate), true);
                    PhotoTransActivity.this.i1 = false;
                    return;
                }
                PhotoTransActivity photoTransActivity3 = PhotoTransActivity.this;
                photoTransActivity3.loadImage(photoTransActivity3.g1, ((ub) ((BaseActivity) PhotoTransActivity.this).binding).Q.getDrawable());
                PhotoTransActivity photoTransActivity4 = PhotoTransActivity.this;
                photoTransActivity4.showCustomToast(photoTransActivity4.getString(com.watchfun.transcommon.R.string.string_switch_origin), true);
                PhotoTransActivity.this.i1 = true;
            }
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PhotoTransActivity.this.showTakePhotoView();
        }
    }

    public class c implements com.blankj.utilcode.util.h.b {
        public c() {
        }

        @Override // com.blankj.utilcode.util.h.b
        public void onDenied(@kya List<String> list, @kya List<String> list2) {
            if (list.size() > 0) {
                vdg.showToastShort(PhotoTransActivity.this.getString(com.watchfun.transcommon.R.string.permission_system_set));
            }
        }

        @Override // com.blankj.utilcode.util.h.b
        public void onGranted(@kya List<String> list) {
            PhotoTransActivity.this.setCamera();
        }
    }

    public class d implements tn1.i {
        public d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onError$0() {
            PhotoTransActivity.this.showTakePhotoView();
        }

        @Override // tn1.i
        public void getPhotoFile(String str) {
            PhotoTransActivity.this.m1 = false;
            PhotoTransActivity.this.translatePhotoByPath(str);
        }

        @Override // tn1.i
        public void getVideoFile(String str) {
        }

        @Override // tn1.i
        public void onError() {
            PhotoTransActivity.this.runOnUiThread(new Runnable() { // from class: zdc
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onError$0();
                }
            });
        }

        @Override // tn1.i
        public void onPreviewFrame(byte[] bArr, Camera camera) {
        }

        @Override // tn1.i
        public void onTakePicture(byte[] bArr, Camera camera) {
        }
    }

    public class e implements PermissionExplanationDialog.OnClickListListener {
        public e() {
        }

        @Override // com.watchfun.transcommon.dialog.PermissionExplanationDialog.OnClickListListener
        public void onOk() {
            PhotoTransActivity.this.initCamera();
        }

        @Override // com.watchfun.transcommon.dialog.PermissionExplanationDialog.OnClickListListener
        public void onRefuse() {
            PhotoTransActivity photoTransActivity = PhotoTransActivity.this;
            photoTransActivity.showCustomToast(photoTransActivity.getString(com.watchfun.transcommon.R.string.permission_tip5), false);
        }
    }

    public class f extends RecyclerView.OnScrollListener {
        public final /* synthetic */ LinearSnapHelper a;

        public f(LinearSnapHelper linearSnapHelper) {
            this.a = linearSnapHelper;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@kya RecyclerView recyclerView, int i) {
            View viewFindSnapView;
            super.onScrollStateChanged(recyclerView, i);
            if (i != 0 || recyclerView.getChildCount() <= 0 || (viewFindSnapView = this.a.findSnapView(((ub) ((BaseActivity) PhotoTransActivity.this).binding).i1.getLayoutManager())) == null) {
                return;
            }
            int childAdapterPosition = recyclerView.getChildAdapterPosition(viewFindSnapView);
            PhotoTransActivity.this.f.setSelectPos(childAdapterPosition);
            PhotoTransActivity photoTransActivity = PhotoTransActivity.this;
            photoTransActivity.Q = photoTransActivity.f.getLanguages().get(childAdapterPosition);
            TextView textView = ((ub) ((BaseActivity) PhotoTransActivity.this).binding).m1;
            PhotoTransActivity photoTransActivity2 = PhotoTransActivity.this;
            textView.setText(AiLangUtil.getValue(photoTransActivity2, photoTransActivity2.Q.getKeyName()));
        }
    }

    public class g extends RecyclerView.OnScrollListener {
        public final /* synthetic */ LinearSnapHelper a;

        public g(LinearSnapHelper linearSnapHelper) {
            this.a = linearSnapHelper;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@kya RecyclerView recyclerView, int i) {
            View viewFindSnapView;
            super.onScrollStateChanged(recyclerView, i);
            if (i != 0 || recyclerView.getChildCount() <= 0 || (viewFindSnapView = this.a.findSnapView(((ub) ((BaseActivity) PhotoTransActivity.this).binding).j1.getLayoutManager())) == null) {
                return;
            }
            int childAdapterPosition = recyclerView.getChildAdapterPosition(viewFindSnapView);
            PhotoTransActivity.this.m.setSelectPos(childAdapterPosition);
            PhotoTransActivity photoTransActivity = PhotoTransActivity.this;
            photoTransActivity.N = photoTransActivity.m.getLanguages().get(childAdapterPosition);
            StringBuilder sb = new StringBuilder();
            sb.append("onScrollStateChanged: fromLanguageData ");
            sb.append(d07.toJson(PhotoTransActivity.this.N));
            TextView textView = ((ub) ((BaseActivity) PhotoTransActivity.this).binding).l1;
            PhotoTransActivity photoTransActivity2 = PhotoTransActivity.this;
            textView.setText(AiLangUtil.getValue(photoTransActivity2, photoTransActivity2.N.getKeyName()));
        }
    }

    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PhotoTransActivity.this.finish();
        }
    }

    public class i implements View.OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (System.currentTimeMillis() - PhotoTransActivity.this.C < 1000) {
                return;
            }
            PhotoTransActivity.this.C = System.currentTimeMillis();
            if (PhotoTransActivity.this.checkPermissionToInit()) {
                PhotoTransActivity.this.showTranslateView();
                PhotoTransActivity.this.b.takePicture(90, false);
                PhotoTransActivity.this.F = true;
            }
        }
    }

    public class j implements View.OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PhotoTransActivity.this.controlSelectLanguageView();
        }
    }

    public class k implements View.OnClickListener {
        public k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PhotoTransActivity.this.controlSelectLanguageView();
            if (PhotoTransActivity.this.X) {
                if (!TextUtils.isEmpty(PhotoTransActivity.this.h1)) {
                    PhotoTransActivity photoTransActivity = PhotoTransActivity.this;
                    photoTransActivity.translatePhotoByPath(photoTransActivity.h1);
                }
                if (yi5.isFileExists(PhotoTransActivity.this.Z)) {
                    PhotoTransActivity photoTransActivity2 = PhotoTransActivity.this;
                    photoTransActivity2.loadImage(photoTransActivity2.Z, null);
                }
                PhotoTransActivity.this.showTranslateView();
            }
        }
    }

    public class l implements View.OnClickListener {
        public l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PhotoTransActivity.this.controlSelectLanguageView();
            if (PhotoTransActivity.this.X) {
                if (!TextUtils.isEmpty(PhotoTransActivity.this.h1)) {
                    PhotoTransActivity photoTransActivity = PhotoTransActivity.this;
                    photoTransActivity.translatePhotoByPath(photoTransActivity.h1);
                }
                if (yi5.isFileExists(PhotoTransActivity.this.Z)) {
                    PhotoTransActivity photoTransActivity2 = PhotoTransActivity.this;
                    photoTransActivity2.loadImage(photoTransActivity2.Z, null);
                }
                PhotoTransActivity.this.showTranslateView();
            }
        }
    }

    public class m implements View.OnClickListener {
        public m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (System.currentTimeMillis() - PhotoTransActivity.this.C < 1000) {
                return;
            }
            PhotoTransActivity.this.C = System.currentTimeMillis();
            PhotoTransActivity.this.showTakePhotoView();
        }
    }

    public class n implements View.OnClickListener {
        public n() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PhotoTransActivity.this.openGallery();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkPermissionToInit() {
        boolean zIsGranted = com.blankj.utilcode.util.h.isGranted(y6c.F);
        if (zIsGranted) {
            initCamera();
        } else {
            showPermissionExplanationDialog();
        }
        return zIsGranted;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void controlSelectLanguageView() {
        boolean z = this.j1;
        this.j1 = !z;
        if (z) {
            hideSelectLanguageView();
        } else {
            showSelectLanguageView();
        }
    }

    private void dismissPermissionExplanationDialog() {
        PermissionExplanationDialog permissionExplanationDialog = this.l1;
        if (permissionExplanationDialog != null) {
            if (permissionExplanationDialog.isShowing()) {
                this.l1.dismiss();
            }
            this.l1 = null;
        }
    }

    private int findPosition(List<TransLanguageData> list, String str) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (list.get(i2).getIatLanguage().equals(str)) {
                return i2;
            }
        }
        return 0;
    }

    private int getRotate(InputStream inputStream) {
        try {
            int attributeInt = new ExifInterface(inputStream).getAttributeInt(b15.C, 1);
            com.blankj.utilcode.util.f.e("ltttt", "只::::" + attributeInt);
            if (attributeInt == 3) {
                return 180;
            }
            if (attributeInt != 6) {
                return attributeInt != 8 ? 0 : 270;
            }
            return 90;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    private File getoutputPath() {
        return new File(getExternalFilesDir(Environment.DIRECTORY_PICTURES), System.currentTimeMillis() + pi5.c0);
    }

    private void hideSelectLanguageView() {
        ((ub) this.binding).H.setVisibility(8);
        ((ub) this.binding).X.setVisibility(8);
        ((ub) this.binding).Z.setVisibility(0);
        ((ub) this.binding).C.setVisibility(0);
        ((ub) this.binding).c.setVisibility(0);
        ((ub) this.binding).f.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initCamera() {
        com.blankj.utilcode.util.h.permission(y6c.F).callback(new c()).request();
    }

    private void initLanguage() {
        if (this.n1) {
            return;
        }
        ((ub) this.binding).l1.setText(com.watchfun.transcommon.R.string.string_auto);
        TransLanguageData transLanguageData = AppUtils.getTransLanguageData(kxd.getInstance().getString("language_photo_from"));
        this.N = transLanguageData;
        if (transLanguageData != null) {
            ((ub) this.binding).l1.setText(AiLangUtil.getValue(this, transLanguageData.getKeyName()));
        } else {
            this.N = new TransLanguageData();
            LangLau langLau = new LangLau();
            langLau.setEn("Auto");
            langLau.setZh("自动检测");
            this.N.setTransId(33);
            this.N.setDefaultName("Auto");
            this.N.setSelect(true);
            this.N.setVoiceName("catherine");
            this.N.setIatLanguage("auto");
            this.N.setLangKey("auto");
            this.N.setKeyName("string_auto");
            this.N.setUseMicTTS(true);
            ((ub) this.binding).l1.setText(com.watchfun.transcommon.R.string.string_auto);
            kxd.getInstance().putString("language_photo_from", TransLanguageData.toJson(this.N));
        }
        ((ub) this.binding).l1.setText(AiLangUtil.getValue(this, this.N.getKeyName()));
        this.m.setData(this.e);
        int iFindPosition = findPosition(this.e, this.N.getIatLanguage());
        this.m.setSelectPos(iFindPosition);
        ((ub) this.binding).j1.smoothScrollToPosition(iFindPosition);
        TransLanguageData transLanguageData2 = AppUtils.getTransLanguageData(kxd.getInstance().getString("language_photo"));
        this.Q = transLanguageData2;
        if (transLanguageData2 != null) {
            ((ub) this.binding).m1.setText(AiLangUtil.getValue(this, transLanguageData2.getKeyName()));
        } else {
            this.Q = new TransLanguageData();
            LangLau langLau2 = new LangLau();
            langLau2.setEn("English");
            langLau2.setZh("英语");
            this.Q.setTransId(2);
            this.Q.setDefaultName("English");
            this.Q.setSelect(true);
            this.Q.setVoiceName("catherine");
            this.Q.setIatLanguage(dpg.c);
            this.Q.setLangKey(dpg.c);
            this.Q.setKeyName("en_name");
            this.Q.setUseMicTTS(true);
            ((ub) this.binding).m1.setText(com.watchfun.transcommon.R.string.ai_trans_en);
            kxd.getInstance().putString("language_photo", TransLanguageData.toJson(this.Q));
        }
        this.f.setData(this.d);
        int iFindPosition2 = findPosition(this.d, this.Q.getIatLanguage());
        this.f.setSelectPos(iFindPosition2);
        ((ub) this.binding).i1.scrollToPosition(iFindPosition2 - 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onPause$0() {
        yi5.deleteAllInDir(getExternalFilesDir(Environment.DIRECTORY_PICTURES));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$translatePhotoByInputStream$2() {
        File fileCompressImage = xf7.compressImage(this.Z);
        this.h1 = fileCompressImage.getAbsolutePath();
        this.M.loadData(fileCompressImage.getAbsolutePath(), this.N.getIatLanguage(), this.Q.getIatLanguage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$translatePhotoByPath$1(String str) {
        File fileCompressImage = xf7.compressImage(new File(str));
        this.h1 = fileCompressImage.getAbsolutePath();
        this.M.loadData(fileCompressImage.getAbsolutePath(), this.N.getIatLanguage(), this.Q.getIatLanguage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadImage(File file, Drawable drawable) {
        if (this.m1) {
            if (drawable != null) {
                com.bumptech.glide.a.with((FragmentActivity) this).load(file).placeholder(drawable).into(((ub) this.binding).Q);
                return;
            } else {
                com.bumptech.glide.a.with((FragmentActivity) this).load(file).into(((ub) this.binding).Q);
                return;
            }
        }
        if (drawable != null) {
            com.bumptech.glide.a.with((FragmentActivity) this).load(file).placeholder(drawable).apply((cs0<?>) new RequestOptions().transform(new sq5())).into(((ub) this.binding).Q);
        } else {
            com.bumptech.glide.a.with((FragmentActivity) this).load(file).apply((cs0<?>) new RequestOptions().transform(new sq5())).into(((ub) this.binding).Q);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openGallery() {
        this.n1 = true;
        Intent intent = new Intent("android.intent.action.PICK", (Uri) null);
        intent.setDataAndType(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "image/*");
        startActivityForResult(intent, BuiltinOperator.RANK);
    }

    private void releaseCamera() {
        tn1 tn1Var = this.b;
        if (tn1Var != null) {
            tn1Var.releaseCamera();
        }
        SurfaceView surfaceView = this.a;
        if (surfaceView != null) {
            ((ub) this.binding).d.removeView(surfaceView);
            this.a = null;
        }
        this.k1 = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCamera() {
        if (gx2.checkSelfPermission(this, y6c.F) == 0 && !this.k1) {
            this.a = new SurfaceView(this);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            this.k1 = true;
            ((ub) this.binding).d.addView(this.a, 0, layoutParams);
            tn1 tn1Var = new tn1(this, this.a);
            this.b = tn1Var;
            tn1Var.setCameraCallBack(new d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showCustomToast(String str, boolean z) {
        vdg.showToastShort(str);
    }

    private void showPermissionExplanationDialog() {
        dismissPermissionExplanationDialog();
        if (this.l1 == null) {
            this.l1 = new PermissionExplanationDialog(this, new e());
        }
        this.l1.setTipContent(getString(com.watchfun.transcommon.R.string.string_camera_permission));
        if (this.l1.isShowing()) {
            return;
        }
        this.l1.show();
    }

    private void showSelectLanguageView() {
        ((ub) this.binding).H.setVisibility(0);
        ((ub) this.binding).X.setVisibility(8);
        ((ub) this.binding).Z.setVisibility(8);
        ((ub) this.binding).C.setVisibility(8);
        ((ub) this.binding).c.setVisibility(8);
        ((ub) this.binding).f.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showTakePhotoView() {
        ((ub) this.binding).Z.setVisibility(0);
        ((ub) this.binding).C.setVisibility(0);
        ((ub) this.binding).H.setVisibility(8);
        ((ub) this.binding).F.setVisibility(8);
        ((ub) this.binding).X.setVisibility(8);
        ((ub) this.binding).Q.setVisibility(8);
        ((ub) this.binding).c.setVisibility(0);
        ((ub) this.binding).f.setVisibility(8);
        ((ub) this.binding).Y.setVisibility(8);
        ((ub) this.binding).e.setVisibility(0);
        ((ub) this.binding).Q.setImageBitmap(null);
        ((ub) this.binding).Q.setBackgroundColor(0);
        ((ub) this.binding).Q.resetToDefault();
        this.X = false;
        yi5.delete(this.Y);
        tn1 tn1Var = this.b;
        if (tn1Var != null && this.F) {
            tn1Var.startPreview();
            this.F = false;
        }
        AnimationDrawable animationDrawable = this.H;
        if (animationDrawable != null && animationDrawable.isRunning()) {
            this.H.stop();
        }
        p84 p84Var = this.L;
        if (p84Var != null) {
            p84Var.dispose();
        }
    }

    private void showTransalteFail() {
        ((ub) this.binding).c.setVisibility(0);
        ((ub) this.binding).X.setVisibility(0);
        ((ub) this.binding).F.setVisibility(8);
        ((ub) this.binding).Y.setVisibility(8);
        AnimationDrawable animationDrawable = this.H;
        if (animationDrawable != null && animationDrawable.isRunning()) {
            this.H.stop();
        }
        this.g1 = null;
        this.X = true;
        if (NetworkUtils.isConnected()) {
            showCustomToast(getString(com.watchfun.transcommon.R.string.string_translate_fail), false);
        } else {
            showCustomToast(getString(com.watchfun.transcommon.R.string.string_translate_fail_net), false);
        }
    }

    private void showTranslateSuccess() {
        ((ub) this.binding).C.setVisibility(8);
        ((ub) this.binding).H.setVisibility(8);
        ((ub) this.binding).F.setVisibility(8);
        ((ub) this.binding).Q.setVisibility(0);
        ((ub) this.binding).Y.setVisibility(8);
        ((ub) this.binding).X.setVisibility(0);
        ((ub) this.binding).Z.setVisibility(8);
        ((ub) this.binding).c.setVisibility(0);
        ((ub) this.binding).f.setVisibility(8);
        ((ub) this.binding).e.setVisibility(8);
        showCustomToast(getString(com.watchfun.transcommon.R.string.string_switch_origin), true);
        AnimationDrawable animationDrawable = this.H;
        if (animationDrawable != null && animationDrawable.isRunning()) {
            this.H.stop();
        }
        this.i1 = true;
        this.X = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showTranslateView() {
        ((ub) this.binding).F.setVisibility(0);
        ((ub) this.binding).Y.setVisibility(0);
        ((ub) this.binding).Q.setVisibility(0);
        ((ub) this.binding).C.setVisibility(8);
        ((ub) this.binding).Z.setVisibility(8);
        ((ub) this.binding).c.setVisibility(8);
        ((ub) this.binding).f.setVisibility(8);
        ((ub) this.binding).e.setVisibility(8);
        ((ub) this.binding).Q.resetToDefault();
        if (this.H == null) {
            this.H = (AnimationDrawable) ((ub) this.binding).Y.getDrawable();
        }
        this.H.start();
        this.F = true;
    }

    private void translatePhotoByInputStream(InputStream inputStream, int i2) {
        this.m1 = true;
        byte[] bArrInputStream2ByteArr = xf7.inputStream2ByteArr(inputStream);
        try {
            this.Z = xf7.saveImage(xf7.rotateBitmap(BitmapFactory.decodeByteArray(bArrInputStream2ByteArr, 0, bArrInputStream2ByteArr.length), i2), getoutputPath());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        com.blankj.utilcode.util.k.getCachedPool().execute(new Runnable() { // from class: ydc
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$translatePhotoByInputStream$2();
            }
        });
        ((ub) this.binding).Q.setBackgroundColor(-16777216);
        loadImage(this.Z, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void translatePhotoByPath(final String str) {
        this.Z = yi5.getFileByPath(str);
        this.Y = str;
        com.blankj.utilcode.util.k.getCachedPool().execute(new Runnable() { // from class: wdc
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$translatePhotoByPath$1(str);
            }
        });
        loadImage(yi5.getFileByPath(str), null);
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public ub getViewBinding() {
        return ub.inflate(getLayoutInflater());
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        zn0.setNavBarColor(this, -16777216);
        checkPermissionToInit();
        this.M = new bec(this);
        ncc nccVar = new ncc(this);
        this.f = nccVar;
        ((ub) this.binding).i1.setAdapter(nccVar);
        ((ub) this.binding).i1.setLayoutManager(new LinearLayoutManager(this, 1, false));
        LinearSnapHelper linearSnapHelper = new LinearSnapHelper();
        linearSnapHelper.attachToRecyclerView(((ub) this.binding).i1);
        List<TransLanguageData> languagePhotoData = AiLangUtil.parseLanguagePhotoData(this);
        this.d = languagePhotoData;
        this.f.setData(languagePhotoData);
        ((ub) this.binding).i1.addOnScrollListener(new f(linearSnapHelper));
        ncc nccVar2 = new ncc(this);
        this.m = nccVar2;
        ((ub) this.binding).j1.setAdapter(nccVar2);
        ((ub) this.binding).j1.setLayoutManager(new LinearLayoutManager(this, 1, false));
        LinearSnapHelper linearSnapHelper2 = new LinearSnapHelper();
        linearSnapHelper2.attachToRecyclerView(((ub) this.binding).j1);
        this.e = AiLangUtil.parseLanguagePhotoLeftData(this);
        StringBuilder sb = new StringBuilder();
        sb.append("onScrollStateChanged: leftLanguageDatas ");
        sb.append(d07.toJson(this.e));
        this.m.setData(this.e);
        ((ub) this.binding).j1.addOnScrollListener(new g(linearSnapHelper2));
        ((ub) this.binding).m.setOnClickListener(new h());
        ((ub) this.binding).Z.setOnClickListener(new i());
        ((ub) this.binding).c.setOnClickListener(new j());
        ((ub) this.binding).f.setOnClickListener(new k());
        ((ub) this.binding).H.setOnClickListener(new l());
        ((ub) this.binding).F.setOnClickListener(new m());
        ((ub) this.binding).C.setOnClickListener(new n());
        ((ub) this.binding).Q.setOnClickListener(new a());
        ((ub) this.binding).X.setOnClickListener(new b());
    }

    @Override // aec.b
    public void loadFail() {
        showTransalteFail();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i2, int i3, @l1b Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 == 110 && i3 == -1 && intent != null) {
            try {
                showTranslateView();
                translatePhotoByInputStream(getContentResolver().openInputStream(intent.getData()), getRotate(getContentResolver().openInputStream(intent.getData())));
            } catch (FileNotFoundException e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.n1 = false;
    }

    @Override // aec.b
    public void onDisposable(p84 p84Var) {
        this.L = p84Var;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        releaseCamera();
        if (isFinishing()) {
            com.blankj.utilcode.util.k.getCachedPool().execute(new Runnable() { // from class: xdc
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onPause$0();
                }
            });
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        initLanguage();
        setCamera();
    }

    @Override // aec.b
    public void setDataSuccess(PhotoTransBean photoTransBean, boolean z) {
        if (photoTransBean == null || TextUtils.isEmpty(photoTransBean.translateImg)) {
            showTransalteFail();
            return;
        }
        byte[] bArrDecode = Base64.decode(photoTransBean.translateImg, 0);
        try {
            this.g1 = xf7.saveImage(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length), getoutputPath());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        loadImage(this.g1, null);
        showTranslateSuccess();
    }
}
