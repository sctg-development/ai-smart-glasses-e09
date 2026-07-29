package com.eyevue.glassapp.view.photo;

import android.net.Uri;
import android.util.Log;
import cn.watchfun.stylefilter.WQStyleFilter;
import com.blankj.utilcode.util.ToastUtils;
import com.eyevue.common.R;
import com.eyevue.glassapp.utils.photo.BatchOperationUtil;
import com.eyevue.glassapp.utils.photo.FileOperationCallback;
import com.eyevue.glassapp.utils.photo.KtImageUtils;
import com.eyevue.glassapp.utils.photo.PermissionUtils;
import com.eyevue.glassapp.utils.photo.StyleFilterUtil;
import com.watchfun.base.BaseFragment;
import defpackage.d1a;
import defpackage.e0b;
import defpackage.gm6;
import defpackage.iv6;
import defpackage.kxd;
import defpackage.kya;
import defpackage.nof;
import defpackage.o5f;
import defpackage.qfh;
import defpackage.u1h;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseMediaFragment<T extends qfh> extends BaseFragment<T> {
    public String b;
    public Uri c;
    public int d;
    public StyleFilterUtil e;
    public e m;
    public final String a = "BaseMediaFragment";
    public final nof<d1a> f = new nof() { // from class: cq0
        @Override // defpackage.nof
        public final void onEvent(Object obj) {
            this.a.lambda$new$0((d1a) obj);
        }
    };

    public class a implements gm6<StyleFilterUtil.StyleFilterResult, u1h> {
        public a() {
        }

        @Override // defpackage.gm6
        public u1h invoke(StyleFilterUtil.StyleFilterResult styleFilterResult) {
            Log.e("xtest", "图片水印处理结果：" + styleFilterResult.getErrorCode() + ",errorMsg:" + styleFilterResult.getErrorMsg());
            if (styleFilterResult.getErrorCode() == 0) {
                BaseMediaFragment.this.saveMedia(Uri.fromFile(new File(styleFilterResult.getOutputPath())));
                return null;
            }
            BaseMediaFragment baseMediaFragment = BaseMediaFragment.this;
            baseMediaFragment.saveMedia(baseMediaFragment.c);
            return null;
        }
    }

    public class b implements FileOperationCallback {
        public b() {
        }

        @Override // com.eyevue.glassapp.utils.photo.FileOperationCallback
        public void onOperationComplete(int successCount, int totalCount, List<String> messages) {
            if (successCount > 0) {
                ToastUtils.showShort(BaseMediaFragment.this.getString(R.string.string_download_success));
            }
        }
    }

    public class c implements FileOperationCallback {
        public c() {
        }

        @Override // com.eyevue.glassapp.utils.photo.FileOperationCallback
        public void onOperationComplete(int successCount, int totalCount, List<String> messages) {
            if (successCount > 0) {
                ToastUtils.showShort(BaseMediaFragment.this.getString(R.string.string_delete_success));
                if (BaseMediaFragment.this.m != null) {
                    BaseMediaFragment.this.m.onDelete(BaseMediaFragment.this.d);
                }
            }
        }
    }

    public class d implements PermissionUtils.PermissionCallback {
        public d() {
        }

        @Override // com.eyevue.glassapp.utils.photo.PermissionUtils.PermissionCallback
        public void onPermissionDenied() {
        }

        @Override // com.eyevue.glassapp.utils.photo.PermissionUtils.PermissionCallback
        public void onPermissionGranted() {
            BaseMediaFragment.this.g();
        }
    }

    public interface e {
        void onDelete(int position);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(d1a d1aVar) {
        if (this.b.contains(d1aVar.b)) {
            f(d1aVar.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveMedia(Uri uri) {
        BatchOperationUtil.saveSelectedMediaToAlbum(getContext(), uri, false, new b());
    }

    public void e() {
        BatchOperationUtil.deleteSelectedMedia(this.c, new c());
    }

    public void f(int progress) {
    }

    public void g() {
        if (!kxd.getInstance().getBoolean(iv6.q, false)) {
            saveMedia(this.c);
            return;
        }
        float fCalculateImageValue = KtImageUtils.INSTANCE.calculateImageValue(getContext(), this.c);
        if (this.e == null) {
            this.e = StyleFilterUtil.Companion.init(getActivity());
        }
        this.e.applyWaterMask(this.c.getPath(), "ic_watermask.png", WQStyleFilter.WatermarkPosition.BOTTOM_CENTER, o5f.dp2px(4.0f), fCalculateImageValue, new a());
    }

    @Override // com.watchfun.base.BaseFragment
    public void initView() {
        super.initView();
        this.b = getArguments().getString("url");
        this.d = getArguments().getInt(com.eyevue.glassapp.view.photo.a.r);
        e0b.defaultCenter().subscribeStrongly(d1a.class, this.f);
    }

    @Override // com.watchfun.base.BaseFragment, com.watchfun.base.LazyLoadFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        e0b.defaultCenter().unsubscribe(d1a.class, this.f);
    }

    @Override // com.watchfun.base.LazyLoadFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int requestCode, @kya String[] permissions2, @kya int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions2, grantResults);
        PermissionUtils.handlePermissionResult(requestCode, grantResults, new d());
    }

    @Override // com.watchfun.base.BaseFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    public void setCurrentPosition(int currentPosition) {
        this.d = currentPosition;
    }

    public void setOnDeleteListener(e listener) {
        this.m = listener;
    }

    public void updateMedia(String filePath) {
    }
}
