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
import defpackage.tb;
import defpackage.tn1;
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
public class PhotoBilingualTransActivity extends BaseActivity<tb> implements aec.b {
    public static final /* synthetic */ boolean p1 = false;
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
    public PhotoTransBean o1;
    public final int c = BuiltinOperator.RANK;
    public boolean X = false;
    public boolean j1 = false;
    public boolean n1 = false;

    public class a implements TouchImageView.c {
        public a() {
        }

        @Override // com.watchfun.transphoto.widget.TouchImageView.c
        public void onClick() {
            if (PhotoBilingualTransActivity.this.isFinishing()) {
                return;
            }
            if ((PhotoBilingualTransActivity.this.H == null || !PhotoBilingualTransActivity.this.H.isRunning()) && yi5.isFileExists(PhotoBilingualTransActivity.this.Z) && yi5.isFileExists(PhotoBilingualTransActivity.this.g1)) {
                if (PhotoBilingualTransActivity.this.i1) {
                    PhotoBilingualTransActivity photoBilingualTransActivity = PhotoBilingualTransActivity.this;
                    photoBilingualTransActivity.loadImage(photoBilingualTransActivity.Z, ((tb) ((BaseActivity) PhotoBilingualTransActivity.this).binding).X.getDrawable());
                    PhotoBilingualTransActivity photoBilingualTransActivity2 = PhotoBilingualTransActivity.this;
                    photoBilingualTransActivity2.showCustomToast(photoBilingualTransActivity2.getString(com.watchfun.transcommon.R.string.string_switch_translate), true);
                    PhotoBilingualTransActivity.this.i1 = false;
                    return;
                }
                PhotoBilingualTransActivity photoBilingualTransActivity3 = PhotoBilingualTransActivity.this;
                photoBilingualTransActivity3.loadImage(photoBilingualTransActivity3.g1, ((tb) ((BaseActivity) PhotoBilingualTransActivity.this).binding).X.getDrawable());
                PhotoBilingualTransActivity photoBilingualTransActivity4 = PhotoBilingualTransActivity.this;
                photoBilingualTransActivity4.showCustomToast(photoBilingualTransActivity4.getString(com.watchfun.transcommon.R.string.string_switch_origin), true);
                PhotoBilingualTransActivity.this.i1 = true;
            }
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PhotoBilingualTransActivity.this.o1 = null;
            ((tb) ((BaseActivity) PhotoBilingualTransActivity.this).binding).F.setVisibility(8);
            PhotoBilingualTransActivity.this.showTakePhotoView();
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PhotoBilingualTransActivity.this.o1 == null || PhotoBilingualTransActivity.this.o1.getOriginalText().isEmpty() || PhotoBilingualTransActivity.this.o1.getTranslateText().isEmpty()) {
                return;
            }
            Intent intent = new Intent(PhotoBilingualTransActivity.this, (Class<?>) BilingualTransActivity.class);
            intent.putExtra(BilingualTransActivity.d, PhotoBilingualTransActivity.this.o1.getOriginalText());
            intent.putExtra(BilingualTransActivity.e, PhotoBilingualTransActivity.this.o1.getTranslateText());
            PhotoBilingualTransActivity.this.startActivity(intent);
        }
    }

    public class d implements com.blankj.utilcode.util.h.b {
        public d() {
        }

        @Override // com.blankj.utilcode.util.h.b
        public void onDenied(@kya List<String> list, @kya List<String> list2) {
            if (list.size() > 0) {
                vdg.showToastShort(PhotoBilingualTransActivity.this.getString(com.watchfun.transcommon.R.string.permission_system_set));
            }
        }

        @Override // com.blankj.utilcode.util.h.b
        public void onGranted(@kya List<String> list) {
            PhotoBilingualTransActivity.this.setCamera();
        }
    }

    public class e implements tn1.i {
        public e() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onError$0() {
            PhotoBilingualTransActivity.this.showTakePhotoView();
        }

        @Override // tn1.i
        public void getPhotoFile(String str) {
            PhotoBilingualTransActivity.this.m1 = false;
            PhotoBilingualTransActivity.this.translatePhotoByPath(str);
        }

        @Override // tn1.i
        public void getVideoFile(String str) {
        }

        @Override // tn1.i
        public void onError() {
            PhotoBilingualTransActivity.this.runOnUiThread(new Runnable() { // from class: kcc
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

    public class f implements PermissionExplanationDialog.OnClickListListener {
        public f() {
        }

        @Override // com.watchfun.transcommon.dialog.PermissionExplanationDialog.OnClickListListener
        public void onOk() {
            PhotoBilingualTransActivity.this.initCamera();
        }

        @Override // com.watchfun.transcommon.dialog.PermissionExplanationDialog.OnClickListListener
        public void onRefuse() {
            PhotoBilingualTransActivity photoBilingualTransActivity = PhotoBilingualTransActivity.this;
            photoBilingualTransActivity.showCustomToast(photoBilingualTransActivity.getString(com.watchfun.transcommon.R.string.permission_tip5), false);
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
            if (i != 0 || recyclerView.getChildCount() <= 0 || (viewFindSnapView = this.a.findSnapView(((tb) ((BaseActivity) PhotoBilingualTransActivity.this).binding).j1.getLayoutManager())) == null) {
                return;
            }
            int childAdapterPosition = recyclerView.getChildAdapterPosition(viewFindSnapView);
            PhotoBilingualTransActivity.this.f.setSelectPos(childAdapterPosition);
            PhotoBilingualTransActivity photoBilingualTransActivity = PhotoBilingualTransActivity.this;
            photoBilingualTransActivity.Q = photoBilingualTransActivity.f.getLanguages().get(childAdapterPosition);
            TextView textView = ((tb) ((BaseActivity) PhotoBilingualTransActivity.this).binding).n1;
            PhotoBilingualTransActivity photoBilingualTransActivity2 = PhotoBilingualTransActivity.this;
            textView.setText(AiLangUtil.getValue(photoBilingualTransActivity2, photoBilingualTransActivity2.Q.getKeyName()));
        }
    }

    public class h extends RecyclerView.OnScrollListener {
        public final /* synthetic */ LinearSnapHelper a;

        public h(LinearSnapHelper linearSnapHelper) {
            this.a = linearSnapHelper;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@kya RecyclerView recyclerView, int i) {
            View viewFindSnapView;
            super.onScrollStateChanged(recyclerView, i);
            if (i != 0 || recyclerView.getChildCount() <= 0 || (viewFindSnapView = this.a.findSnapView(((tb) ((BaseActivity) PhotoBilingualTransActivity.this).binding).k1.getLayoutManager())) == null) {
                return;
            }
            int childAdapterPosition = recyclerView.getChildAdapterPosition(viewFindSnapView);
            PhotoBilingualTransActivity.this.m.setSelectPos(childAdapterPosition);
            PhotoBilingualTransActivity photoBilingualTransActivity = PhotoBilingualTransActivity.this;
            photoBilingualTransActivity.N = photoBilingualTransActivity.m.getLanguages().get(childAdapterPosition);
            StringBuilder sb = new StringBuilder();
            sb.append("onScrollStateChanged: fromLanguageData ");
            sb.append(d07.toJson(PhotoBilingualTransActivity.this.N));
            TextView textView = ((tb) ((BaseActivity) PhotoBilingualTransActivity.this).binding).m1;
            PhotoBilingualTransActivity photoBilingualTransActivity2 = PhotoBilingualTransActivity.this;
            textView.setText(AiLangUtil.getValue(photoBilingualTransActivity2, photoBilingualTransActivity2.N.getKeyName()));
        }
    }

    public class i implements View.OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PhotoBilingualTransActivity.this.finish();
        }
    }

    public class j implements View.OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (System.currentTimeMillis() - PhotoBilingualTransActivity.this.C < 1000) {
                return;
            }
            PhotoBilingualTransActivity.this.C = System.currentTimeMillis();
            if (PhotoBilingualTransActivity.this.checkPermissionToInit()) {
                PhotoBilingualTransActivity.this.showTranslateView();
                PhotoBilingualTransActivity.this.b.takePicture(90, false);
                PhotoBilingualTransActivity.this.F = true;
            }
        }
    }

    public class k implements View.OnClickListener {
        public k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PhotoBilingualTransActivity.this.controlSelectLanguageView();
        }
    }

    public class l implements View.OnClickListener {
        public l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PhotoBilingualTransActivity.this.controlSelectLanguageView();
            if (PhotoBilingualTransActivity.this.X) {
                if (!TextUtils.isEmpty(PhotoBilingualTransActivity.this.h1)) {
                    PhotoBilingualTransActivity photoBilingualTransActivity = PhotoBilingualTransActivity.this;
                    photoBilingualTransActivity.translatePhotoByPath(photoBilingualTransActivity.h1);
                }
                if (yi5.isFileExists(PhotoBilingualTransActivity.this.Z)) {
                    PhotoBilingualTransActivity photoBilingualTransActivity2 = PhotoBilingualTransActivity.this;
                    photoBilingualTransActivity2.loadImage(photoBilingualTransActivity2.Z, null);
                }
                PhotoBilingualTransActivity.this.showTranslateView();
            }
        }
    }

    public class m implements View.OnClickListener {
        public m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PhotoBilingualTransActivity.this.controlSelectLanguageView();
            if (PhotoBilingualTransActivity.this.X) {
                if (!TextUtils.isEmpty(PhotoBilingualTransActivity.this.h1)) {
                    PhotoBilingualTransActivity photoBilingualTransActivity = PhotoBilingualTransActivity.this;
                    photoBilingualTransActivity.translatePhotoByPath(photoBilingualTransActivity.h1);
                }
                if (yi5.isFileExists(PhotoBilingualTransActivity.this.Z)) {
                    PhotoBilingualTransActivity photoBilingualTransActivity2 = PhotoBilingualTransActivity.this;
                    photoBilingualTransActivity2.loadImage(photoBilingualTransActivity2.Z, null);
                }
                PhotoBilingualTransActivity.this.showTranslateView();
            }
        }
    }

    public class n implements View.OnClickListener {
        public n() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (System.currentTimeMillis() - PhotoBilingualTransActivity.this.C < 1000) {
                return;
            }
            PhotoBilingualTransActivity.this.C = System.currentTimeMillis();
            PhotoBilingualTransActivity.this.showTakePhotoView();
        }
    }

    public class o implements View.OnClickListener {
        public o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PhotoBilingualTransActivity.this.openGallery();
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
        ((tb) this.binding).L.setVisibility(8);
        ((tb) this.binding).Y.setVisibility(8);
        ((tb) this.binding).g1.setVisibility(0);
        ((tb) this.binding).C.setVisibility(0);
        ((tb) this.binding).c.setVisibility(0);
        ((tb) this.binding).f.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initCamera() {
        com.blankj.utilcode.util.h.permission(y6c.F).callback(new d()).request();
    }

    private void initLanguage() {
        if (this.n1) {
            return;
        }
        ((tb) this.binding).m1.setText(com.watchfun.transcommon.R.string.string_auto);
        TransLanguageData transLanguageData = AppUtils.getTransLanguageData(kxd.getInstance().getString("language_photo_from"));
        this.N = transLanguageData;
        if (transLanguageData != null) {
            ((tb) this.binding).m1.setText(AiLangUtil.getValue(this, transLanguageData.getKeyName()));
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
            ((tb) this.binding).m1.setText(com.watchfun.transcommon.R.string.string_auto);
            kxd.getInstance().putString("language_photo_from", TransLanguageData.toJson(this.N));
        }
        ((tb) this.binding).m1.setText(AiLangUtil.getValue(this, this.N.getKeyName()));
        this.m.setData(this.e);
        int iFindPosition = findPosition(this.e, this.N.getIatLanguage());
        this.m.setSelectPos(iFindPosition);
        ((tb) this.binding).k1.smoothScrollToPosition(iFindPosition);
        TransLanguageData transLanguageData2 = AppUtils.getTransLanguageData(kxd.getInstance().getString("language_photo"));
        this.Q = transLanguageData2;
        if (transLanguageData2 != null) {
            ((tb) this.binding).n1.setText(AiLangUtil.getValue(this, transLanguageData2.getKeyName()));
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
            ((tb) this.binding).n1.setText(com.watchfun.transcommon.R.string.ai_trans_en);
            kxd.getInstance().putString("language_photo", TransLanguageData.toJson(this.Q));
        }
        this.f.setData(this.d);
        int iFindPosition2 = findPosition(this.d, this.Q.getIatLanguage());
        this.f.setSelectPos(iFindPosition2);
        ((tb) this.binding).j1.scrollToPosition(iFindPosition2 - 1);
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
                com.bumptech.glide.a.with((FragmentActivity) this).load(file).placeholder(drawable).into(((tb) this.binding).X);
                return;
            } else {
                com.bumptech.glide.a.with((FragmentActivity) this).load(file).into(((tb) this.binding).X);
                return;
            }
        }
        if (drawable != null) {
            com.bumptech.glide.a.with((FragmentActivity) this).load(file).placeholder(drawable).apply((cs0<?>) new RequestOptions().transform(new sq5())).into(((tb) this.binding).X);
        } else {
            com.bumptech.glide.a.with((FragmentActivity) this).load(file).apply((cs0<?>) new RequestOptions().transform(new sq5())).into(((tb) this.binding).X);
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
            ((tb) this.binding).d.removeView(surfaceView);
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
            ((tb) this.binding).d.addView(this.a, 0, layoutParams);
            tn1 tn1Var = new tn1(this, this.a);
            this.b = tn1Var;
            tn1Var.setCameraCallBack(new e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showCustomToast(String str, boolean z) {
        vdg.showToastShort(str);
    }

    private void showPermissionExplanationDialog() {
        dismissPermissionExplanationDialog();
        if (this.l1 == null) {
            this.l1 = new PermissionExplanationDialog(this, new f());
        }
        this.l1.setTipContent(getString(com.watchfun.transcommon.R.string.string_camera_permission));
        if (this.l1.isShowing()) {
            return;
        }
        this.l1.show();
    }

    private void showSelectLanguageView() {
        ((tb) this.binding).L.setVisibility(0);
        ((tb) this.binding).Y.setVisibility(8);
        ((tb) this.binding).g1.setVisibility(8);
        ((tb) this.binding).C.setVisibility(8);
        ((tb) this.binding).c.setVisibility(8);
        ((tb) this.binding).f.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showTakePhotoView() {
        ((tb) this.binding).g1.setVisibility(0);
        ((tb) this.binding).C.setVisibility(0);
        ((tb) this.binding).L.setVisibility(8);
        ((tb) this.binding).H.setVisibility(8);
        ((tb) this.binding).Y.setVisibility(8);
        ((tb) this.binding).X.setVisibility(8);
        ((tb) this.binding).c.setVisibility(0);
        ((tb) this.binding).f.setVisibility(8);
        ((tb) this.binding).Z.setVisibility(8);
        ((tb) this.binding).e.setVisibility(0);
        ((tb) this.binding).X.setImageBitmap(null);
        ((tb) this.binding).X.setBackgroundColor(0);
        ((tb) this.binding).X.resetToDefault();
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
        ((tb) this.binding).c.setVisibility(0);
        ((tb) this.binding).Y.setVisibility(0);
        ((tb) this.binding).H.setVisibility(8);
        ((tb) this.binding).Z.setVisibility(8);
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
        ((tb) this.binding).C.setVisibility(8);
        ((tb) this.binding).L.setVisibility(8);
        ((tb) this.binding).H.setVisibility(8);
        ((tb) this.binding).X.setVisibility(0);
        ((tb) this.binding).Z.setVisibility(8);
        ((tb) this.binding).Y.setVisibility(0);
        ((tb) this.binding).g1.setVisibility(8);
        ((tb) this.binding).c.setVisibility(0);
        ((tb) this.binding).f.setVisibility(8);
        ((tb) this.binding).e.setVisibility(8);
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
        ((tb) this.binding).H.setVisibility(0);
        ((tb) this.binding).Z.setVisibility(0);
        ((tb) this.binding).X.setVisibility(0);
        ((tb) this.binding).C.setVisibility(8);
        ((tb) this.binding).g1.setVisibility(8);
        ((tb) this.binding).c.setVisibility(8);
        ((tb) this.binding).f.setVisibility(8);
        ((tb) this.binding).e.setVisibility(8);
        ((tb) this.binding).X.resetToDefault();
        if (this.H == null) {
            this.H = (AnimationDrawable) ((tb) this.binding).Z.getDrawable();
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
        com.blankj.utilcode.util.k.getCachedPool().execute(new Runnable() { // from class: hcc
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$translatePhotoByInputStream$2();
            }
        });
        ((tb) this.binding).X.setBackgroundColor(-16777216);
        loadImage(this.Z, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void translatePhotoByPath(final String str) {
        this.Z = yi5.getFileByPath(str);
        this.Y = str;
        com.blankj.utilcode.util.k.getCachedPool().execute(new Runnable() { // from class: jcc
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$translatePhotoByPath$1(str);
            }
        });
        loadImage(yi5.getFileByPath(str), null);
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public tb getViewBinding() {
        return tb.inflate(getLayoutInflater());
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        zn0.setNavBarColor(this, -16777216);
        checkPermissionToInit();
        this.M = new bec(this);
        ncc nccVar = new ncc(this);
        this.f = nccVar;
        ((tb) this.binding).j1.setAdapter(nccVar);
        ((tb) this.binding).j1.setLayoutManager(new LinearLayoutManager(this, 1, false));
        LinearSnapHelper linearSnapHelper = new LinearSnapHelper();
        linearSnapHelper.attachToRecyclerView(((tb) this.binding).j1);
        List<TransLanguageData> languagePhotoData = AiLangUtil.parseLanguagePhotoData(this);
        this.d = languagePhotoData;
        this.f.setData(languagePhotoData);
        ((tb) this.binding).j1.addOnScrollListener(new g(linearSnapHelper));
        ncc nccVar2 = new ncc(this);
        this.m = nccVar2;
        ((tb) this.binding).k1.setAdapter(nccVar2);
        ((tb) this.binding).k1.setLayoutManager(new LinearLayoutManager(this, 1, false));
        LinearSnapHelper linearSnapHelper2 = new LinearSnapHelper();
        linearSnapHelper2.attachToRecyclerView(((tb) this.binding).k1);
        this.e = AiLangUtil.parseLanguagePhotoLeftData(this);
        StringBuilder sb = new StringBuilder();
        sb.append("onScrollStateChanged: leftLanguageDatas ");
        sb.append(d07.toJson(this.e));
        this.m.setData(this.e);
        ((tb) this.binding).k1.addOnScrollListener(new h(linearSnapHelper2));
        ((tb) this.binding).m.setOnClickListener(new i());
        ((tb) this.binding).g1.setOnClickListener(new j());
        ((tb) this.binding).c.setOnClickListener(new k());
        ((tb) this.binding).f.setOnClickListener(new l());
        ((tb) this.binding).L.setOnClickListener(new m());
        ((tb) this.binding).H.setOnClickListener(new n());
        ((tb) this.binding).C.setOnClickListener(new o());
        ((tb) this.binding).X.setOnClickListener(new a());
        ((tb) this.binding).Y.setOnClickListener(new b());
        ((tb) this.binding).F.setOnClickListener(new c());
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
            com.blankj.utilcode.util.k.getCachedPool().execute(new Runnable() { // from class: icc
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
            this.o1 = null;
            ((tb) this.binding).F.setVisibility(8);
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
        this.o1 = photoTransBean;
        ((tb) this.binding).F.setVisibility(0);
    }
}
