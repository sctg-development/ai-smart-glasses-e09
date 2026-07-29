package com.eyevue.glassapp.view.photo;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.f0;
import androidx.recyclerview.widget.GridLayoutManager;
import com.blankj.utilcode.util.ToastUtils;
import com.eyevue.common.R;
import com.eyevue.glassapp.EyevueApplication;
import com.eyevue.glassapp.bluetooth.manager.ModBleResponse;
import com.eyevue.glassapp.bluetooth.manager.ModUtils;
import com.eyevue.glassapp.bluetooth.protocol.Command;
import com.eyevue.glassapp.location.LocationManager;
import com.eyevue.glassapp.utils.PermissionUtil;
import com.eyevue.glassapp.utils.photo.BatchOperationUtil;
import com.eyevue.glassapp.utils.photo.FileOperationCallback;
import com.eyevue.glassapp.utils.photo.FileUtils;
import com.eyevue.glassapp.utils.photo.ImageUpScaleUtil;
import com.eyevue.glassapp.utils.photo.KtImageUtils;
import com.eyevue.glassapp.utils.photo.PermissionUtils;
import com.eyevue.glassapp.utils.photo.StyleFilterUtil;
import com.eyevue.glassapp.utils.photo.VideoStabilizerUtil;
import com.eyevue.glassapp.view.photo.PhotoListFragment;
import com.watchfun.base.BaseFragment;
import defpackage.bj7;
import defpackage.d1a;
import defpackage.doh;
import defpackage.e0b;
import defpackage.f97;
import defpackage.fcc;
import defpackage.gm6;
import defpackage.gx2;
import defpackage.id9;
import defpackage.iec;
import defpackage.im;
import defpackage.iv6;
import defpackage.jm;
import defpackage.km;
import defpackage.kxd;
import defpackage.kya;
import defpackage.lcc;
import defpackage.lm;
import defpackage.m09;
import defpackage.mcc;
import defpackage.nof;
import defpackage.oy8;
import defpackage.qi6;
import defpackage.r71;
import defpackage.rc4;
import defpackage.sv6;
import defpackage.u1h;
import defpackage.wdg;
import defpackage.xgb;
import defpackage.y6c;
import defpackage.zvb;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes4.dex */
public class PhotoListFragment extends BaseFragment<qi6> {
    public static final String m1 = "PhotoListFragment";
    public int C;
    public ImageUpScaleUtil H;
    public VideoStabilizerUtil L;
    public fcc b;
    public iec c;
    public long d;
    public m09 e;
    public WifiManager f;
    public doh g1;
    public StyleFilterUtil h1;
    public sv6 m;
    public final Handler a = new Handler(Looper.getMainLooper());
    public int F = 0;
    public CopyOnWriteArrayList<Uri> M = new CopyOnWriteArrayList<>();
    public boolean N = false;
    public CopyOnWriteArrayList<Uri> Q = new CopyOnWriteArrayList<>();
    public boolean X = false;
    public boolean Y = false;
    public boolean Z = false;
    public final nof<jm> i1 = new nof() { // from class: pcc
        @Override // defpackage.nof
        public final void onEvent(Object obj) {
            this.a.lambda$new$10((jm) obj);
        }
    };
    public final nof<lm> j1 = new nof() { // from class: qcc
        @Override // defpackage.nof
        public final void onEvent(Object obj) {
            this.a.lambda$new$11((lm) obj);
        }
    };
    public final nof<d1a> k1 = new nof() { // from class: rcc
        @Override // defpackage.nof
        public final void onEvent(Object obj) {
            this.a.lambda$new$12((d1a) obj);
        }
    };
    public final nof<r71> l1 = new nof() { // from class: scc
        @Override // defpackage.nof
        public final void onEvent(Object obj) {
            this.a.lambda$new$13((r71) obj);
        }
    };

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            PhotoListFragment.this.showTypeView(0);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            PhotoListFragment.this.showTypeView(1);
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            PhotoListFragment.this.showTypeView(2);
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            PhotoListFragment.this.showTypeView(3);
        }
    }

    public class e implements FileOperationCallback {
        public final /* synthetic */ boolean a;

        public e(final boolean val$deleteAfterSave) {
            this.a = val$deleteAfterSave;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onOperationComplete$0(int i, List list, boolean z) {
            if (i > 0) {
                ToastUtils.showShort(PhotoListFragment.this.getString(R.string.string_download_success));
            }
            showMessages(PhotoListFragment.m1, list);
            PhotoListFragment.this.c.exitEditMode();
            if (z) {
                PhotoListFragment photoListFragment = PhotoListFragment.this;
                photoListFragment.reloadMedia(photoListFragment.F);
            }
        }

        @Override // com.eyevue.glassapp.utils.photo.FileOperationCallback
        public void onOperationComplete(final int successCount, int totalCount, final List<String> messages) {
            Handler handler = PhotoListFragment.this.a;
            final boolean z = this.a;
            handler.post(new Runnable() { // from class: hdc
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onOperationComplete$0(successCount, messages, z);
                }
            });
        }
    }

    public class f implements PermissionUtils.PermissionCallback {
        public f() {
        }

        @Override // com.eyevue.glassapp.utils.photo.PermissionUtils.PermissionCallback
        public void onPermissionDenied() {
        }

        @Override // com.eyevue.glassapp.utils.photo.PermissionUtils.PermissionCallback
        public void onPermissionGranted() {
            PhotoListFragment.this.saveSelectedMedia(false);
        }
    }

    public class g implements m09.a {
        public g() {
        }

        @Override // m09.a
        public void onOk() {
        }
    }

    public class h implements com.blankj.utilcode.util.h.f {
        public h() {
        }

        @Override // com.blankj.utilcode.util.h.f
        public void onDenied() {
            com.blankj.utilcode.util.f.e(PhotoListFragment.m1, "有权限去:::onDeniedonDeniedonDenied");
            PhotoListFragment.this.dismissLocationDialog();
        }

        @Override // com.blankj.utilcode.util.h.f
        public void onGranted() {
            com.blankj.utilcode.util.f.e(PhotoListFragment.m1, "有权限去:::onGranted");
            LocationManager.getInstance().startLocation();
            PhotoListFragment.this.dismissLocationDialog();
        }
    }

    public class i implements gm6<Float, u1h> {
        public final /* synthetic */ Uri a;

        public i(final Uri val$uri) {
            this.a = val$uri;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$invoke$0(Uri uri, Float f) {
            PhotoListFragment.this.b.updatePhotoFilterProgress(uri.toString(), f);
        }

        @Override // defpackage.gm6
        public u1h invoke(final Float aFloat) {
            Log.e("xtest", "图片降噪处理进度：" + aFloat + bj7.a);
            Handler handler = PhotoListFragment.this.a;
            final Uri uri = this.a;
            handler.post(new Runnable() { // from class: gdc
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$invoke$0(uri, aFloat);
                }
            });
            return null;
        }
    }

    public class j implements gm6<ImageUpScaleUtil.ImageUpScaleResult, u1h> {
        public final /* synthetic */ Uri a;

        public class a implements gm6<zvb<String, String>, u1h> {
            public a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$invoke$0(Uri uri, zvb zvbVar) {
                PhotoListFragment photoListFragment = PhotoListFragment.this;
                photoListFragment.reloadMedia(photoListFragment.F);
                mcc.a.removeFilterPhotoListLiveData(uri);
                oy8.get("PHOTO_REFRESH").post(new Pair(uri.getPath(), (String) zvbVar.getFirst()));
                PhotoListFragment.this.resetEditEnable();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$invoke$1() {
                wdg.showToastShort("已暂停处理,正在删除已被处理的文件并重新开始");
                FileUtils.deleteAllFilterFiles(PhotoListFragment.this.getContext());
                PhotoListFragment photoListFragment = PhotoListFragment.this;
                photoListFragment.reloadMedia(photoListFragment.F);
                if (PhotoListFragment.this.g1 != null) {
                    PhotoListFragment.this.g1.dismiss();
                }
                PhotoListFragment.this.applyPhotoAndVideoFilter();
            }

            @Override // defpackage.gm6
            public u1h invoke(final zvb<String, String> stringStringPair) {
                Log.e("xtest", "图片降噪处理完成，当前地址：" + j.this.a.getPath() + ",用tostring是：" + j.this.a.toString());
                StringBuilder sb = new StringBuilder();
                sb.append("降噪处理完成之后的地址是：");
                sb.append(stringStringPair.getFirst());
                Log.e("xtest", sb.toString());
                PhotoListFragment.this.b.removePhotoFilterProgressMap(j.this.a.toString());
                id9.a.putBoolean(stringStringPair.getSecond(), true);
                Handler handler = PhotoListFragment.this.a;
                final Uri uri = j.this.a;
                handler.post(new Runnable() { // from class: kdc
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$invoke$0(uri, stringStringPair);
                    }
                });
                if (!PhotoListFragment.this.Y) {
                    PhotoListFragment.this.M.remove(0);
                    PhotoListFragment.this.applyPhotoFilter();
                    return null;
                }
                PhotoListFragment.this.Y = false;
                if (PhotoListFragment.this.H != null) {
                    PhotoListFragment.this.H.cancelRun();
                }
                if (PhotoListFragment.this.Y || PhotoListFragment.this.Z) {
                    return null;
                }
                PhotoListFragment.this.a.post(new Runnable() { // from class: ldc
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$invoke$1();
                    }
                });
                return null;
            }
        }

        public j(final Uri val$uri) {
            this.a = val$uri;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$invoke$0(Uri uri) {
            mcc.a.removeFilterPhotoListLiveData(uri);
            PhotoListFragment.this.resetEditEnable();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$invoke$1(Uri uri) {
            mcc.a.removeFilterPhotoListLiveData(uri);
            PhotoListFragment.this.resetEditEnable();
        }

        @Override // defpackage.gm6
        public u1h invoke(ImageUpScaleUtil.ImageUpScaleResult imageUpScaleResult) {
            if (imageUpScaleResult.getErrorCode() != 0) {
                Log.e("xtest", "图片降噪处理失败：" + imageUpScaleResult.getErrorMsg());
                Handler handler = PhotoListFragment.this.a;
                final Uri uri = this.a;
                handler.post(new Runnable() { // from class: jdc
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$invoke$1(uri);
                    }
                });
            } else {
                if (!new File(this.a.getPath()).exists()) {
                    Handler handler2 = PhotoListFragment.this.a;
                    final Uri uri2 = this.a;
                    handler2.post(new Runnable() { // from class: idc
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.lambda$invoke$0(uri2);
                        }
                    });
                    PhotoListFragment.this.M.remove(0);
                    PhotoListFragment.this.applyPhotoFilter();
                    return null;
                }
                KtImageUtils.INSTANCE.saveImageToMedia(PhotoListFragment.this.requireActivity(), this.a, imageUpScaleResult.getBitmap(), new a());
            }
            return null;
        }
    }

    public class k implements gm6<VideoStabilizerUtil.VideoStabilizerProgress, u1h> {
        public final /* synthetic */ Uri a;

        public k(final Uri val$uri) {
            this.a = val$uri;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$invoke$0(VideoStabilizerUtil.VideoStabilizerProgress videoStabilizerProgress, Uri uri) {
            PhotoListFragment.this.b.updatePhotoFilterProgress(uri.toString(), Float.valueOf((videoStabilizerProgress.getStage() * 25) + (videoStabilizerProgress.getProgress() / 4.0f)));
        }

        @Override // defpackage.gm6
        public u1h invoke(final VideoStabilizerUtil.VideoStabilizerProgress videoStabilizerProgress) {
            Log.e("xtest", "视频防抖处理当前步骤：" + videoStabilizerProgress.getStage() + ",进度：" + videoStabilizerProgress.getProgress() + bj7.a);
            Handler handler = PhotoListFragment.this.a;
            final Uri uri = this.a;
            handler.post(new Runnable() { // from class: mdc
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$invoke$0(videoStabilizerProgress, uri);
                }
            });
            return null;
        }
    }

    public class l implements gm6<VideoStabilizerUtil.VideoStabilizerResult, u1h> {
        public final /* synthetic */ Uri a;

        public l(final Uri val$uri) {
            this.a = val$uri;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$invoke$0(Uri uri) {
            mcc.a.removeFilterPhotoListLiveData(uri);
            PhotoListFragment.this.resetEditEnable();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$invoke$1(Uri uri, VideoStabilizerUtil.VideoStabilizerResult videoStabilizerResult) {
            PhotoListFragment photoListFragment = PhotoListFragment.this;
            photoListFragment.reloadMedia(photoListFragment.F);
            mcc.a.removeFilterPhotoListLiveData(uri);
            oy8.get("PHOTO_REFRESH").post(new Pair(uri.toString(), videoStabilizerResult.getStabilizerVideoPath()));
            PhotoListFragment.this.resetEditEnable();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$invoke$2() {
            wdg.showToastShort("已暂停处理,正在删除已被处理的文件");
            FileUtils.deleteAllFilterFiles(PhotoListFragment.this.getContext());
            PhotoListFragment photoListFragment = PhotoListFragment.this;
            photoListFragment.reloadMedia(photoListFragment.F);
            if (PhotoListFragment.this.g1 != null) {
                PhotoListFragment.this.g1.dismiss();
            }
            PhotoListFragment.this.applyPhotoAndVideoFilter();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$invoke$3(Uri uri) {
            mcc.a.removeFilterPhotoListLiveData(uri);
            PhotoListFragment.this.resetEditEnable();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$invoke$4() {
            wdg.showToastShort("已暂停处理,正在删除已被处理的文件");
            FileUtils.deleteAllFilterFiles(PhotoListFragment.this.getContext());
            PhotoListFragment photoListFragment = PhotoListFragment.this;
            photoListFragment.reloadMedia(photoListFragment.F);
            if (PhotoListFragment.this.g1 != null) {
                PhotoListFragment.this.g1.dismiss();
            }
            PhotoListFragment.this.applyPhotoAndVideoFilter();
        }

        @Override // defpackage.gm6
        public u1h invoke(final VideoStabilizerUtil.VideoStabilizerResult videoStabilizerResult) {
            PhotoListFragment.this.resetEditEnable();
            if (videoStabilizerResult.getErrorCode() == 0) {
                Log.e("xtest", "视频防抖处理完成，当前地址：" + this.a.getPath() + ",用tostring是：" + this.a.toString());
                StringBuilder sb = new StringBuilder();
                sb.append("视频防抖处理完成之后的地址是：");
                sb.append(videoStabilizerResult.getStabilizerVideoPath());
                Log.e("xtest", sb.toString());
                File file = new File(videoStabilizerResult.getStabilizerVideoPath());
                if (!new File(this.a.getPath()).exists()) {
                    file.delete();
                    Handler handler = PhotoListFragment.this.a;
                    final Uri uri = this.a;
                    handler.post(new Runnable() { // from class: ndc
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.lambda$invoke$0(uri);
                        }
                    });
                    PhotoListFragment.this.Q.remove(0);
                    PhotoListFragment.this.applyVideoFilter();
                    return null;
                }
                id9.a.putBoolean(file.getName(), true);
                Handler handler2 = PhotoListFragment.this.a;
                final Uri uri2 = this.a;
                handler2.post(new Runnable() { // from class: odc
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$invoke$1(uri2, videoStabilizerResult);
                    }
                });
                if (PhotoListFragment.this.Z) {
                    PhotoListFragment.this.Z = false;
                    if (PhotoListFragment.this.L != null) {
                        PhotoListFragment.this.L.cancelRun();
                    }
                    if (!PhotoListFragment.this.Y && !PhotoListFragment.this.Z) {
                        PhotoListFragment.this.a.post(new Runnable() { // from class: pdc
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.lambda$invoke$2();
                            }
                        });
                    }
                } else {
                    PhotoListFragment.this.Q.remove(0);
                    PhotoListFragment.this.applyVideoFilter();
                }
            } else {
                Log.e("xtest", "视频防抖处理失败：" + videoStabilizerResult.getErrorMsg() + "，本次处理后的路径：" + videoStabilizerResult.getStabilizerVideoPath());
                File file2 = new File(videoStabilizerResult.getStabilizerVideoPath());
                if (!new File(this.a.getPath()).exists()) {
                    file2.delete();
                    Handler handler3 = PhotoListFragment.this.a;
                    final Uri uri3 = this.a;
                    handler3.post(new Runnable() { // from class: qdc
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.lambda$invoke$3(uri3);
                        }
                    });
                }
                if (PhotoListFragment.this.Z) {
                    PhotoListFragment.this.Z = false;
                    if (PhotoListFragment.this.L != null) {
                        PhotoListFragment.this.L.cancelRun();
                    }
                    if (!PhotoListFragment.this.Y && !PhotoListFragment.this.Z) {
                        PhotoListFragment.this.a.post(new Runnable() { // from class: rdc
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.lambda$invoke$4();
                            }
                        });
                    }
                } else {
                    PhotoListFragment.this.Q.remove(0);
                    PhotoListFragment.this.applyVideoFilter();
                }
            }
            return null;
        }
    }

    public class m implements lcc {
        public m() {
        }

        @Override // defpackage.lcc
        public void onPhotoClick(Uri uri) {
            ArrayList<String> arrayList = new ArrayList<>();
            for (int i = 0; i < PhotoListFragment.this.c.getMediaUrisLiveData().getValue().size(); i++) {
                arrayList.add(PhotoListFragment.this.c.getMediaUrisLiveData().getValue().get(i).toString());
            }
            if (arrayList.isEmpty()) {
                return;
            }
            EyevueApplication.getEyevueApplication().setMediaUris(arrayList);
            Intent intent = new Intent(PhotoListFragment.this.getContext(), (Class<?>) EyevuePreviewActivity.class);
            intent.putExtra(EyevuePreviewActivity.e, arrayList.contains(uri.toString()) ? arrayList.indexOf(uri.toString()) : 0);
            PhotoListFragment.this.startActivity(intent);
        }
    }

    public class n extends GridLayoutManager.SpanSizeLookup {
        public n() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int position) {
            return PhotoListFragment.this.b.getItemViewType(position) == 0 ? 3 : 1;
        }
    }

    public class o implements ModBleResponse.OnIspWorkStateListenr {
        public o() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onIspWorkState$0(int i) {
            if (i == Command.Param.ISP_IMPORTING) {
                ToastUtils.showShort(PhotoListFragment.this.getString(R.string.string_isp_importing));
                return;
            }
            if (PhotoListFragment.this.c != null) {
                PhotoListFragment.this.c.cancelReceivePhoto();
            }
            if (i == Command.Param.ISP_TAKE_PHOTO) {
                ToastUtils.showShort(PhotoListFragment.this.getString(R.string.string_isp_take_photo));
            } else if (i == Command.Param.ISP_TAKE_VIDEO) {
                ToastUtils.showShort(PhotoListFragment.this.getString(R.string.string_isp_take_video));
            } else if (i == Command.Param.ISP_TAKE_AUDIO) {
                ToastUtils.showShort(PhotoListFragment.this.getString(R.string.string_isp_take_audio));
            }
        }

        @Override // com.eyevue.glassapp.bluetooth.manager.ModBleResponse.OnIspWorkStateListenr
        public void onIspWorkState(final int state) {
            com.blankj.utilcode.util.k.runOnUiThread(new Runnable() { // from class: sdc
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onIspWorkState$0(state);
                }
            });
        }
    }

    public class p implements FileOperationCallback {
        public p() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onOperationComplete$0(int i, List list) {
            if (i > 0) {
                ToastUtils.showShort(PhotoListFragment.this.getString(R.string.string_delete_success));
            }
            showMessages(PhotoListFragment.m1, list);
            PhotoListFragment.this.c.exitEditMode();
            PhotoListFragment photoListFragment = PhotoListFragment.this;
            photoListFragment.reloadMedia(photoListFragment.F);
        }

        @Override // com.eyevue.glassapp.utils.photo.FileOperationCallback
        public void onOperationComplete(final int successCount, int totalCount, final List<String> messages) {
            PhotoListFragment.this.a.post(new Runnable() { // from class: tdc
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onOperationComplete$0(successCount, messages);
                }
            });
        }
    }

    public class q implements View.OnClickListener {

        public class a implements com.blankj.utilcode.util.h.f {
            public a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$onGranted$0() {
                ((qi6) ((BaseFragment) PhotoListFragment.this).binding).Y.setText(PhotoListFragment.this.getString(R.string.string_wifi_connecting));
            }

            @Override // com.blankj.utilcode.util.h.f
            public void onDenied() {
            }

            @Override // com.blankj.utilcode.util.h.f
            public void onGranted() {
                if (Boolean.TRUE.equals(PhotoListFragment.this.c.getIsImportingLiveData().getValue())) {
                    PhotoListFragment.this.c.cancelReceivePhoto();
                    return;
                }
                PhotoListFragment.this.c.exitEditMode();
                com.blankj.utilcode.util.k.runOnUiThreadDelayed(new Runnable() { // from class: vdc
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onGranted$0();
                    }
                }, 500L);
                if (PhotoListFragment.this.b != null) {
                    PhotoListFragment.this.b.clearDownloadMap();
                }
                PhotoListFragment.this.c.connectP2pWifitoReceivePhoto();
            }
        }

        public q() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onClick$0() {
            ((qi6) ((BaseFragment) PhotoListFragment.this).binding).Y.setText(PhotoListFragment.this.getString(R.string.string_wifi_connecting));
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (System.currentTimeMillis() - PhotoListFragment.this.d < 1000) {
                return;
            }
            PhotoListFragment.this.d = System.currentTimeMillis();
            Boolean bool = Boolean.TRUE;
            if (bool.equals(PhotoListFragment.this.c.getIsImportingLiveData().getValue())) {
                PhotoListFragment.this.c.cancelReceivePhoto();
                return;
            }
            if (PhotoListFragment.this.C == 0) {
                ToastUtils.showShort(PhotoListFragment.this.getString(R.string.string_sync_photo_none_tip));
                return;
            }
            if (iv6.H) {
                wdg.showToastShort(PhotoListFragment.this.getString(R.string.string_recording_tip));
                return;
            }
            if (iv6.G) {
                wdg.showToastShort(PhotoListFragment.this.getString(R.string.string_recording_tip));
                return;
            }
            if (iv6.h < 20) {
                ToastUtils.showShort(PhotoListFragment.this.getString(R.string.string_eyevue_import_media_low_battery_tip));
                return;
            }
            if (f97.isApWifiEnabled(PhotoListFragment.this.getContext())) {
                ToastUtils.showShort(PhotoListFragment.this.getString(R.string.string_eyevue_import_media_hotspot_tip));
                return;
            }
            if (PhotoListFragment.this.f != null && !PhotoListFragment.this.f.isWifiEnabled()) {
                PhotoListFragment.this.showOpenWifiDialog();
                return;
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 33) {
                if (gx2.checkSelfPermission(PhotoListFragment.this.getContext(), y6c.p) != 0) {
                    com.blankj.utilcode.util.h.permission(y6c.p).callback(new a()).request();
                    return;
                }
            } else if (i >= 29 && (!PermissionUtil.isHasLocationPermission(PhotoListFragment.this.getContext()) || !PermissionUtil.checkGpsProviderEnable(PhotoListFragment.this.getContext()))) {
                PhotoListFragment.this.showGPSLocationDialog();
                return;
            }
            if (bool.equals(PhotoListFragment.this.c.getIsImportingLiveData().getValue())) {
                PhotoListFragment.this.c.cancelReceivePhoto();
                return;
            }
            if (!ModUtils.bleCore.isConnected()) {
                ToastUtils.showShort(PhotoListFragment.this.getString(R.string.eyevue_add_device_dialog_tip));
                return;
            }
            PhotoListFragment.this.c.exitEditMode();
            com.blankj.utilcode.util.k.runOnUiThreadDelayed(new Runnable() { // from class: udc
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onClick$0();
                }
            }, 500L);
            if (PhotoListFragment.this.b != null) {
                PhotoListFragment.this.b.clearDownloadMap();
            }
            PhotoListFragment.this.c.connectP2pWifitoReceivePhoto();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void applyPhotoAndVideoFilter() {
        try {
            HashMap<String, Float> map = new HashMap<>();
            ArrayList<Uri> arrayList = new ArrayList<>();
            if (id9.a.getBoolean(id9.a.c, false)) {
                if (this.H == null) {
                    this.H = ImageUpScaleUtil.Companion.init(requireActivity());
                }
                List<Uri> listFindDifferentUris = findDifferentUris(this.M, FileUtils.loadPhotoFromDirectory(getContext()));
                arrayList.addAll(listFindDifferentUris);
                this.M.addAll(listFindDifferentUris);
                if (!this.N) {
                    applyPhotoFilter();
                }
                Iterator<Uri> it = listFindDifferentUris.iterator();
                while (it.hasNext()) {
                    map.put(it.next().toString(), Float.valueOf(0.0f));
                }
            }
            if (id9.a.getBoolean(id9.a.b, false)) {
                if (this.L == null) {
                    this.L = VideoStabilizerUtil.Companion.init(requireActivity());
                }
                List<Uri> listFindDifferentUris2 = findDifferentUris(this.Q, FileUtils.loadVideoFromDirectory(getContext()));
                arrayList.addAll(listFindDifferentUris2);
                this.Q.addAll(listFindDifferentUris2);
                if (!this.X) {
                    applyVideoFilter();
                }
                Iterator<Uri> it2 = listFindDifferentUris2.iterator();
                while (it2.hasNext()) {
                    map.put(it2.next().toString(), Float.valueOf(0.0f));
                }
            }
            mcc.a.addFilterPhotoListLiveData(arrayList);
            this.b.setPhotoFilterProgressMap(map);
            resetEditEnable();
        } catch (Exception e2) {
            e2.printStackTrace();
            Log.e("xtest", "处理图片降噪或视频防抖出现崩溃");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void applyPhotoFilter() {
        if (this.M.isEmpty()) {
            this.N = false;
            return;
        }
        this.N = true;
        Uri uri = this.M.get(0);
        Log.e("xtest", "图片进度调试，开始执行图片降噪处理，路径：" + uri);
        Bitmap bitmapFromUri = getBitmapFromUri(getContext(), uri);
        if (bitmapFromUri == null) {
            this.M.remove(0);
            applyPhotoFilter();
            return;
        }
        Log.e("xtest", "开始处理图片降噪，当前地址：" + uri.getPath() + ",用tostring是：" + uri.toString());
        this.H.applyImageUpScale(bitmapFromUri, new i(uri), new j(uri));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void applyVideoFilter() {
        if (this.Q.isEmpty()) {
            this.X = false;
            return;
        }
        this.X = true;
        Uri uri = this.Q.get(0);
        File file = new File(uri.getPath());
        if (!file.exists()) {
            this.Q.remove(0);
            applyVideoFilter();
            return;
        }
        Log.e("xtest", "开始处理视频防抖，当前地址：" + uri.getPath() + ",用tostring是：" + uri.toString());
        this.L.applyVideoStabilizer(file, new k(uri), new l(uri));
    }

    private void cancelImport() {
        if (this.c != null) {
            if (this.C > 0) {
                ((qi6) this.binding).Y.setText(String.format(getString(R.string.string_no_sync_num), String.valueOf(this.C)));
            } else {
                ((qi6) this.binding).Y.setText(getString(R.string.string_sync_photo));
            }
            if (Boolean.TRUE.equals(this.c.getIsImportingLiveData().getValue())) {
                this.c.cancelReceivePhoto();
            }
        }
        ((qi6) this.binding).b.setBackgroundResource(R.drawable.bg_card_base_blue_shape);
        ((qi6) this.binding).b.setText(R.string.string_import);
        ((qi6) this.binding).b.setTextColor(getContext().getColor(R.color.black));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissLocationDialog() {
        m09 m09Var = this.e;
        if (m09Var != null) {
            if (m09Var.isShowing()) {
                this.e.dismiss();
            }
            this.e = null;
        }
    }

    private List<Uri> findDifferentUris(List<Uri> list1, List<Uri> list2) {
        final HashSet hashSet = new HashSet(list1);
        final HashSet hashSet2 = new HashSet(list2);
        return (List) Stream.concat(list1.stream().filter(new Predicate() { // from class: cdc
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return PhotoListFragment.lambda$findDifferentUris$0(hashSet2, (Uri) obj);
            }
        }), list2.stream().filter(new Predicate() { // from class: ddc
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return PhotoListFragment.lambda$findDifferentUris$1(hashSet, (Uri) obj);
            }
        })).collect(Collectors.toList());
    }

    private Bitmap getBitmapFromUri(Context context, Uri uri) {
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                return null;
            }
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream);
            inputStreamOpenInputStream.close();
            return bitmapDecodeStream;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private void initRecyclerView() {
        this.c.setMediaUris(FileUtils.loadMediaFromDirectory(getContext(), this.F));
        this.b = new fcc(getContext(), this.c, new m());
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 3);
        ((qi6) this.binding).N.setItemAnimator(null);
        ((qi6) this.binding).N.setHasFixedSize(true);
        ((qi6) this.binding).N.setLayoutManager(gridLayoutManager);
        ((qi6) this.binding).N.setAdapter(this.b);
        gridLayoutManager.setSpanSizeLookup(new n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$findDifferentUris$0(Set set, Uri uri) {
        return !set.contains(uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$findDifferentUris$1(Set set, Uri uri) {
        return !set.contains(uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$10(jm jmVar) {
        if (jmVar.a) {
            if (PermissionUtils.checkStoragePermission(getContext())) {
                saveSelectedMedia(false);
                return;
            } else {
                PermissionUtils.requestStoragePermission(getActivity());
                return;
            }
        }
        if (jmVar.b) {
            Set<Uri> selectedUris = this.c.getSelectedUris();
            StringBuilder sb = new StringBuilder();
            sb.append("Deleting ");
            sb.append(selectedUris.size());
            sb.append(" selected media files...");
            this.c.deleteSelectPhotos();
            BatchOperationUtil.deleteSelectedMedia(getContext(), selectedUris, this.c.getMediaUrisLiveData().getValue(), new p());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$11(lm lmVar) {
        if (this.c.isAllSelected()) {
            this.c.deselectAll();
        } else {
            this.c.selectAll();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$12(d1a d1aVar) {
        fcc fccVar = this.b;
        if (fccVar != null) {
            fccVar.updateDownloadProgress(d1aVar.a, d1aVar.b);
        }
        if (d1aVar.a == 100) {
            Uri mediaNoFilterUriByName = FileUtils.getMediaNoFilterUriByName(requireContext(), d1aVar.b, 1);
            if (mediaNoFilterUriByName != null) {
                Log.e("xtest", "文件进度下载完成，当前文件：" + d1aVar.b);
                if (id9.a.getBoolean(id9.a.c, false)) {
                    this.M.add(mediaNoFilterUriByName);
                    if (this.H == null) {
                        this.H = ImageUpScaleUtil.Companion.init(requireActivity());
                    }
                    HashMap<String, Float> map = new HashMap<>();
                    map.put(mediaNoFilterUriByName.toString(), Float.valueOf(0.0f));
                    if (!this.N) {
                        applyPhotoFilter();
                    }
                    ArrayList<Uri> arrayList = new ArrayList<>();
                    arrayList.add(mediaNoFilterUriByName);
                    mcc.a.addFilterPhotoListLiveData(arrayList);
                    this.b.setPhotoFilterProgressMap(map);
                    resetEditEnable();
                }
            }
            Uri mediaNoFilterUriByName2 = FileUtils.getMediaNoFilterUriByName(requireContext(), d1aVar.b, 2);
            if (mediaNoFilterUriByName2 != null) {
                Log.e("xtest", "文件进度下载完成，当前文件：" + d1aVar.b);
                if (id9.a.getBoolean(id9.a.b, false)) {
                    if (this.L == null) {
                        this.L = VideoStabilizerUtil.Companion.init(requireActivity());
                    }
                    ArrayList<Uri> arrayList2 = new ArrayList<>();
                    arrayList2.add(FileUtils.getMediaNoFilterUriByName(getContext(), d1aVar.b, 2));
                    this.Q.addAll(arrayList2);
                    HashMap<String, Float> map2 = new HashMap<>();
                    map2.put(mediaNoFilterUriByName2.toString(), Float.valueOf(0.0f));
                    if (!this.X) {
                        applyVideoFilter();
                    }
                    mcc.a.addFilterPhotoListLiveData(arrayList2);
                    this.b.setPhotoFilterProgressMap(map2);
                    resetEditEnable();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$13(r71 r71Var) {
        iec iecVar;
        String str = r71Var.a;
        str.hashCode();
        if (str.equals(r71.f) && (iecVar = this.c) != null) {
            iecVar.cancelReceivePhoto();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$observeData$5(Boolean bool) {
        ((qi6) this.binding).C.setVisibility(bool.booleanValue() ? 8 : 0);
        ((qi6) this.binding).m.setVisibility(bool.booleanValue() ? 0 : 8);
        km kmVar = new km();
        kmVar.a = bool.booleanValue();
        e0b.defaultCenter().publish(kmVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$observeData$6(Boolean bool) {
        im imVar = new im();
        imVar.a = bool.booleanValue();
        e0b.defaultCenter().publish(imVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$observeData$7(Integer num) {
        if (num.intValue() == 0) {
            ToastUtils.showShort(getString(R.string.string_sync_photo_none_tip));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$observeData$8(Boolean bool) {
        Log.e("xtest", "监听导入状态：" + bool);
        if (bool.booleanValue()) {
            if (this.c.M != 0) {
                ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(getContext().getColor(R.color.base_blue));
                String str = this.c.N + rc4.b + this.c.M;
                String string = getString(R.string.string_importing, str);
                SpannableString spannableString = new SpannableString(string);
                int iIndexOf = string.indexOf(str);
                spannableString.setSpan(foregroundColorSpan, iIndexOf, str.length() + iIndexOf, 34);
                ((qi6) this.binding).Y.setText(spannableString);
            } else if (this.C > 0) {
                ((qi6) this.binding).Y.setText(String.format(getString(R.string.string_no_sync_num), String.valueOf(this.C)));
            } else {
                ((qi6) this.binding).Y.setText(getString(R.string.string_sync_photo));
            }
            ((qi6) this.binding).b.setBackgroundResource(R.drawable.bg_card_base_red_shape);
            ((qi6) this.binding).b.setText(R.string.cancel);
            ((qi6) this.binding).b.setTextColor(getContext().getColor(R.color.color_main_text));
        } else {
            if (this.C > 0) {
                ((qi6) this.binding).Y.setText(String.format(getString(R.string.string_no_sync_num), String.valueOf(this.C)));
            } else {
                ((qi6) this.binding).Y.setText(getString(R.string.string_sync_photo));
            }
            ((qi6) this.binding).b.setBackgroundResource(R.drawable.bg_card_base_blue_shape);
            ((qi6) this.binding).b.setText(R.string.string_import);
            ((qi6) this.binding).b.setTextColor(getContext().getColor(R.color.black));
        }
        reloadMedia(this.F);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$observeData$9(Boolean bool) {
        if (bool.booleanValue()) {
            return;
        }
        if (this.C > 0) {
            ((qi6) this.binding).Y.setText(String.format(getString(R.string.string_no_sync_num), String.valueOf(this.C)));
        } else {
            ((qi6) this.binding).Y.setText(getString(R.string.string_sync_photo));
        }
        ((qi6) this.binding).b.setBackgroundResource(R.drawable.bg_card_base_blue_shape);
        ((qi6) this.binding).b.setText(R.string.string_import);
        ((qi6) this.binding).b.setTextColor(getContext().getColor(R.color.black));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onFragmentResume$2() {
        ModUtils.sendViaBle().getDevicePower();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onFragmentResume$3() {
        T t;
        if (Boolean.TRUE.equals(this.c.getIsImportingLiveData().getValue()) || (t = this.binding) == 0) {
            return;
        }
        if (this.C > 0) {
            ((qi6) t).Y.setText(String.format(getString(R.string.string_no_sync_num), String.valueOf(this.C)));
            ((qi6) this.binding).F.setVisibility(0);
        } else {
            ((qi6) t).Y.setText(getString(R.string.string_sync_photo));
            ((qi6) this.binding).F.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onFragmentResume$4(int i2) {
        this.C = i2;
        com.blankj.utilcode.util.k.runOnUiThread(new Runnable() { // from class: wcc
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onFragmentResume$3();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$saveSelectedMedia$16(Uri uri) {
        return !FileUtils.isAudioFile(uri.getLastPathSegment());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setOnClickListener$14(View view) {
        if (Boolean.TRUE.equals(this.c.getIsImportingLiveData().getValue())) {
            ToastUtils.showShort(getString(R.string.string_sync_photo_ing_tip));
        } else {
            this.c.enterEditMode();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setOnClickListener$15(View view) {
        this.c.exitEditMode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showOpenWifiDialog$17() {
        startActivity(new Intent("android.settings.WIFI_SETTINGS"));
        dismissOpenWifiDialog();
    }

    public static PhotoListFragment newInstance() {
        return new PhotoListFragment();
    }

    private void observeData() {
        this.c.getEditModeLiveData().observe(this, new xgb() { // from class: occ
            @Override // defpackage.xgb
            public final void onChanged(Object obj) {
                this.a.lambda$observeData$5((Boolean) obj);
            }
        });
        this.c.getIsAllSelectedLiveData().observe(this, new xgb() { // from class: xcc
            @Override // defpackage.xgb
            public final void onChanged(Object obj) {
                PhotoListFragment.lambda$observeData$6((Boolean) obj);
            }
        });
        this.c.getUnImportNumLiveData().observe(this, new xgb() { // from class: ycc
            @Override // defpackage.xgb
            public final void onChanged(Object obj) {
                this.a.lambda$observeData$7((Integer) obj);
            }
        });
        this.c.getIsImportingLiveData().observe(this, new xgb() { // from class: zcc
            @Override // defpackage.xgb
            public final void onChanged(Object obj) {
                this.a.lambda$observeData$8((Boolean) obj);
            }
        });
        this.c.getIsWifiConnectStateLiveData().observe(this, new xgb() { // from class: adc
            @Override // defpackage.xgb
            public final void onChanged(Object obj) {
                this.a.lambda$observeData$9((Boolean) obj);
            }
        });
        ModUtils.modBleResponse().setOnIspWorkStateListenr(new o());
        e0b.defaultCenter().subscriber(jm.class, this.i1);
        e0b.defaultCenter().subscriber(lm.class, this.j1);
        e0b.defaultCenter().subscribeStrongly(d1a.class, this.k1);
        e0b.defaultCenter().subscribeStrongly(r71.class, this.l1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reloadMedia(int type) {
        ArrayList<Uri> arrayListLoadMediaFromDirectory = FileUtils.loadMediaFromDirectory(getContext(), type);
        this.c.setMediaUris(arrayListLoadMediaFromDirectory);
        if (arrayListLoadMediaFromDirectory.isEmpty()) {
            ((qi6) this.binding).M.setVisibility(0);
        } else {
            ((qi6) this.binding).M.setVisibility(8);
        }
    }

    private void requestLocationPermission() {
        com.blankj.utilcode.util.h.permission(y6c.H, y6c.I).callback(new h()).request();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetEditEnable() {
        mcc mccVar = mcc.a;
        if (mccVar.getFilterPhotoListLiveData() == null || mccVar.getFilterPhotoListLiveData().isEmpty()) {
            ((qi6) this.binding).C.setEnabled(true);
        } else {
            ((qi6) this.binding).C.setEnabled(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveSelectedMedia(boolean deleteAfterSave) {
        Set<Uri> selectedUris = this.c.getSelectedUris();
        if (this.F == 0) {
            selectedUris = (Set) selectedUris.stream().filter(new Predicate() { // from class: bdc
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return PhotoListFragment.lambda$saveSelectedMedia$16((Uri) obj);
                }
            }).collect(Collectors.toSet());
        }
        Set<Uri> set = selectedUris;
        StringBuilder sb = new StringBuilder();
        sb.append("保存 ");
        sb.append(set.size());
        sb.append("选中媒体文件");
        sb.append(deleteAfterSave ? " with deletion" : "");
        if (this.h1 == null) {
            this.h1 = StyleFilterUtil.Companion.init(getActivity());
        }
        BatchOperationUtil.saveSelectedMediaWithWaterMaskToAlbum(getContext(), set, this.c.getMediaUrisLiveData().getValue(), deleteAfterSave, this.h1, kxd.getInstance().getBoolean(iv6.q, false), new e(deleteAfterSave));
    }

    private void setOnClickListener() {
        ((qi6) this.binding).C.setOnClickListener(new View.OnClickListener() { // from class: ucc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$setOnClickListener$14(view);
            }
        });
        ((qi6) this.binding).m.setOnClickListener(new View.OnClickListener() { // from class: vcc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$setOnClickListener$15(view);
            }
        });
        ((qi6) this.binding).b.setOnClickListener(new q());
        ((qi6) this.binding).c.setOnClickListener(new a());
        ((qi6) this.binding).e.setOnClickListener(new b());
        ((qi6) this.binding).f.setOnClickListener(new c());
        ((qi6) this.binding).d.setOnClickListener(new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showGPSLocationDialog() {
        if (isAdded()) {
            requestLocationPermission();
            m09 m09Var = new m09(getActivity(), new g());
            this.e = m09Var;
            m09Var.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showOpenWifiDialog() {
        if (isAdded()) {
            if (this.m == null) {
                this.m = new sv6(getActivity(), new sv6.a() { // from class: tcc
                    @Override // sv6.a
                    public final void onOk() {
                        this.a.lambda$showOpenWifiDialog$17();
                    }
                });
            }
            if (this.m.isShowing()) {
                return;
            }
            this.m.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showTypeView(int type) {
        this.F = type;
        if (type == 1) {
            ((qi6) this.binding).e.setBackgroundResource(R.drawable.bg_btn_main_base_purple999);
            ((qi6) this.binding).e.setTextColor(getContext().getColor(R.color.color_main_function));
            ((qi6) this.binding).d.setBackgroundColor(0);
            ((qi6) this.binding).f.setBackgroundColor(0);
            ((qi6) this.binding).c.setBackgroundColor(0);
            ((qi6) this.binding).c.setTextColor(getContext().getColor(R.color.white));
            ((qi6) this.binding).d.setTextColor(getContext().getColor(R.color.white));
            ((qi6) this.binding).f.setTextColor(getContext().getColor(R.color.white));
        } else if (type == 2) {
            ((qi6) this.binding).c.setBackgroundColor(0);
            ((qi6) this.binding).c.setTextColor(getContext().getColor(R.color.white));
            ((qi6) this.binding).e.setBackgroundColor(0);
            ((qi6) this.binding).d.setBackgroundColor(0);
            ((qi6) this.binding).e.setTextColor(getContext().getColor(R.color.white));
            ((qi6) this.binding).d.setTextColor(getContext().getColor(R.color.white));
            ((qi6) this.binding).f.setBackgroundResource(R.drawable.bg_btn_main_base_purple999);
            ((qi6) this.binding).f.setTextColor(getContext().getColor(R.color.color_main_function));
        } else if (type == 3) {
            ((qi6) this.binding).c.setBackgroundColor(0);
            ((qi6) this.binding).c.setTextColor(getContext().getColor(R.color.white));
            ((qi6) this.binding).e.setBackgroundColor(0);
            ((qi6) this.binding).e.setTextColor(getContext().getColor(R.color.white));
            ((qi6) this.binding).d.setBackgroundResource(R.drawable.bg_btn_main_base_purple999);
            ((qi6) this.binding).d.setTextColor(getContext().getColor(R.color.color_main_function));
            ((qi6) this.binding).f.setBackgroundColor(0);
            ((qi6) this.binding).f.setTextColor(getContext().getColor(R.color.white));
        } else {
            ((qi6) this.binding).c.setBackgroundResource(R.drawable.bg_btn_main_base_purple999);
            ((qi6) this.binding).c.setTextColor(getContext().getColor(R.color.color_main_function));
            ((qi6) this.binding).e.setBackgroundColor(0);
            ((qi6) this.binding).e.setTextColor(getContext().getColor(R.color.white));
            ((qi6) this.binding).d.setBackgroundColor(0);
            ((qi6) this.binding).d.setTextColor(getContext().getColor(R.color.white));
            ((qi6) this.binding).f.setBackgroundColor(0);
            ((qi6) this.binding).f.setTextColor(getContext().getColor(R.color.white));
        }
        if (this.c.isAllSelected()) {
            this.c.deselectAll();
        }
        reloadMedia(type);
    }

    @Override // com.watchfun.base.BaseFragment
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public qi6 provideViewBinding(ViewGroup viewGroup) {
        return qi6.inflate(getLayoutInflater(), viewGroup, false);
    }

    public void dismissOpenWifiDialog() {
        sv6 sv6Var = this.m;
        if (sv6Var != null) {
            if (sv6Var.isShowing()) {
                this.m.dismiss();
            }
            this.m = null;
        }
    }

    @Override // com.watchfun.base.BaseFragment
    public void initView() {
        super.initView();
        FileUtils.ensureMediaDirectoryExists(getContext());
        iec iecVar = (iec) new f0(this).get(iec.class);
        this.c = iecVar;
        if (Boolean.FALSE.equals(iecVar.getIsImportingLiveData().getValue())) {
            this.c.deleteAllThumbnail();
        }
        this.f = (WifiManager) getContext().getSystemService("wifi");
        setOnClickListener();
        initRecyclerView();
        observeData();
    }

    @Override // com.watchfun.base.BaseFragment
    public void loadData() {
    }

    @Override // com.watchfun.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        e0b.defaultCenter().unsubscribe(jm.class, this.i1);
        e0b.defaultCenter().unsubscribe(lm.class, this.j1);
        e0b.defaultCenter().unsubscribe(d1a.class, this.k1);
        e0b.defaultCenter().unsubscribe(r71.class, this.l1);
    }

    @Override // com.watchfun.base.LazyLoadFragment
    public void onFragmentPause() {
        super.onFragmentPause();
    }

    @Override // com.watchfun.base.BaseFragment, com.watchfun.base.LazyLoadFragment
    public void onFragmentResume() {
        super.onFragmentResume();
        if (!ModUtils.bleCore.isConnected()) {
            this.C = 0;
            ((qi6) this.binding).F.setVisibility(8);
        }
        this.c.observeWifiConnectState();
        ModUtils.sendViaBle().appGetThumbnailImageCount();
        com.blankj.utilcode.util.k.runOnUiThreadDelayed(new Runnable() { // from class: edc
            @Override // java.lang.Runnable
            public final void run() {
                PhotoListFragment.lambda$onFragmentResume$2();
            }
        }, 500L);
        reloadMedia(this.F);
        ModUtils.modBleResponse().setOnThumbnailCountListener(new ModBleResponse.OnThumbnailCountListener() { // from class: fdc
            @Override // com.eyevue.glassapp.bluetooth.manager.ModBleResponse.OnThumbnailCountListener
            public final void onThumbnailCount(int i2) {
                this.a.lambda$onFragmentResume$4(i2);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int requestCode, @kya String[] permissions2, @kya int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions2, grantResults);
        PermissionUtils.handlePermissionResult(requestCode, grantResults, new f());
    }
}
