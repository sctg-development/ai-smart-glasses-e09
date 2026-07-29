package com.draggable.library.core;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Priority;
import com.bumptech.glide.a;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.RequestOptions;
import com.draggable.library.core.photoview.PhotoView;
import com.draggable.library.extension.Utils;
import com.draggable.library.extension.entities.DraggableImageInfo;
import com.draggable.library.extension.glide.GlideHelper;
import com.drawable.library.R;
import defpackage.ah8;
import defpackage.an6;
import defpackage.cs0;
import defpackage.dza;
import defpackage.gug;
import defpackage.jog;
import defpackage.k1b;
import defpackage.kxe;
import defpackage.p84;
import defpackage.t08;
import defpackage.u1h;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class DraggableImageView extends FrameLayout {
    private final String TAG;
    private HashMap _$_findViewCache;

    @k1b
    private ActionListener actionListener;
    private String currentLoadUrl;
    private p84 downloadDisposable;
    private DraggableImageInfo draggableImageInfo;
    private DraggableImageView$draggableZoomActionListener$1 draggableZoomActionListener;
    private DraggableZoomCore draggableZoomCore;
    private final DraggableImageView$exitAnimatorCallback$1 exitAnimatorCallback;
    private boolean needFitCenter;
    private float viewSelfWhRadio;

    public interface ActionListener {
        void onExit();
    }

    /* JADX INFO: renamed from: com.draggable.library.core.DraggableImageView$showImage$1, reason: invalid class name and case insensitive filesystem */
    public static final class C08311 extends ah8 implements an6<Boolean, Float, Boolean, u1h> {
        final /* synthetic */ DraggableImageInfo $paramsInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08311(DraggableImageInfo draggableImageInfo) {
            super(3);
            this.$paramsInfo = draggableImageInfo;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ u1h invoke(Boolean bool, Float f, Boolean bool2) {
            invoke(bool.booleanValue(), f.floatValue(), bool2.booleanValue());
            return u1h.a;
        }

        public final void invoke(final boolean z, final float f, boolean z2) {
            DraggableParamsInfo draggableInfo;
            DraggableImageInfo draggableImageInfo = DraggableImageView.this.draggableImageInfo;
            if (draggableImageInfo != null && (draggableInfo = draggableImageInfo.getDraggableInfo()) != null) {
                draggableInfo.setScaledViewWhRadio(f);
            }
            DraggableImageView.this.post(new Runnable() { // from class: com.draggable.library.core.DraggableImageView.showImage.1.1
                @Override // java.lang.Runnable
                public final void run() {
                    DraggableImageView draggableImageView = DraggableImageView.this;
                    draggableImageView.viewSelfWhRadio = (draggableImageView.getWidth() * 1.0f) / DraggableImageView.this.getHeight();
                    DraggableImageView draggableImageView2 = DraggableImageView.this;
                    draggableImageView2.needFitCenter = f > draggableImageView2.viewSelfWhRadio;
                    C08311 c08311 = C08311.this;
                    DraggableImageView draggableImageView3 = DraggableImageView.this;
                    DraggableParamsInfo draggableInfo2 = c08311.$paramsInfo.getDraggableInfo();
                    PhotoView photoView = (PhotoView) DraggableImageView.this._$_findCachedViewById(R.id.mDraggableImageViewPhotoView);
                    t08.checkExpressionValueIsNotNull(photoView, "mDraggableImageViewPhotoView");
                    draggableImageView3.draggableZoomCore = new DraggableZoomCore(draggableInfo2, photoView, DraggableImageView.this.getWidth(), DraggableImageView.this.getHeight(), DraggableImageView.this.draggableZoomActionListener, DraggableImageView.this.exitAnimatorCallback);
                    DraggableZoomCore draggableZoomCore = DraggableImageView.this.draggableZoomCore;
                    if (draggableZoomCore != null) {
                        draggableZoomCore.adjustScaleViewToCorrectLocation();
                    }
                    DraggableImageView.this.loadAvailableImage(false, z);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.draggable.library.core.DraggableImageView$showImageWithAnimator$1, reason: invalid class name and case insensitive filesystem */
    public static final class C08321 extends ah8 implements an6<Boolean, Float, Boolean, u1h> {
        final /* synthetic */ DraggableImageInfo $paramsInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08321(DraggableImageInfo draggableImageInfo) {
            super(3);
            this.$paramsInfo = draggableImageInfo;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ u1h invoke(Boolean bool, Float f, Boolean bool2) {
            invoke(bool.booleanValue(), f.floatValue(), bool2.booleanValue());
            return u1h.a;
        }

        public final void invoke(final boolean z, final float f, final boolean z2) {
            DraggableParamsInfo draggableInfo;
            DraggableImageInfo draggableImageInfo = DraggableImageView.this.draggableImageInfo;
            if (draggableImageInfo != null && (draggableInfo = draggableImageInfo.getDraggableInfo()) != null) {
                draggableInfo.setScaledViewWhRadio(f);
            }
            DraggableImageView.this.post(new Runnable() { // from class: com.draggable.library.core.DraggableImageView.showImageWithAnimator.1.1
                @Override // java.lang.Runnable
                public final void run() {
                    DraggableImageView draggableImageView = DraggableImageView.this;
                    draggableImageView.viewSelfWhRadio = (draggableImageView.getWidth() * 1.0f) / DraggableImageView.this.getHeight();
                    DraggableImageView draggableImageView2 = DraggableImageView.this;
                    draggableImageView2.needFitCenter = f > draggableImageView2.viewSelfWhRadio;
                    if (!C08321.this.$paramsInfo.getDraggableInfo().isValid() || (z2 && !DraggableImageView.this.needFitCenter)) {
                        C08321.this.$paramsInfo.setDraggableInfo(new DraggableParamsInfo(0, 0, 0, 0, 0.0f, 31, null));
                        C08321 c08321 = C08321.this;
                        DraggableImageView.this.showImage(c08321.$paramsInfo);
                        return;
                    }
                    C08321 c08322 = C08321.this;
                    DraggableImageView draggableImageView3 = DraggableImageView.this;
                    DraggableParamsInfo draggableInfo2 = c08322.$paramsInfo.getDraggableInfo();
                    PhotoView photoView = (PhotoView) DraggableImageView.this._$_findCachedViewById(R.id.mDraggableImageViewPhotoView);
                    t08.checkExpressionValueIsNotNull(photoView, "mDraggableImageViewPhotoView");
                    draggableImageView3.draggableZoomCore = new DraggableZoomCore(draggableInfo2, photoView, DraggableImageView.this.getWidth(), DraggableImageView.this.getHeight(), DraggableImageView.this.draggableZoomActionListener, DraggableImageView.this.exitAnimatorCallback);
                    DraggableZoomCore draggableZoomCore = DraggableImageView.this.draggableZoomCore;
                    if (draggableZoomCore != null) {
                        draggableZoomCore.adjustScaleViewToInitLocation();
                    }
                    DraggableImageView.this.loadAvailableImage(true, z);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v6, types: [com.draggable.library.core.DraggableImageView$draggableZoomActionListener$1] */
    /* JADX WARN: Type inference failed for: r2v7, types: [com.draggable.library.core.DraggableImageView$exitAnimatorCallback$1] */
    public DraggableImageView(@dza Context context) {
        super(context);
        t08.checkParameterIsNotNull(context, "context");
        this.TAG = DraggableImageView.class.getSimpleName();
        this.currentLoadUrl = "";
        this.needFitCenter = true;
        this.viewSelfWhRadio = 1.0f;
        this.draggableZoomActionListener = new DraggableZoomCore.ActionListener() { // from class: com.draggable.library.core.DraggableImageView$draggableZoomActionListener$1
            @Override // com.draggable.library.core.DraggableZoomCore.ActionListener
            public void currentAlphaValue(int i) {
                this.this$0.setBackground(new ColorDrawable(Color.argb(i, 0, 0, 0)));
            }

            @Override // com.draggable.library.core.DraggableZoomCore.ActionListener
            public void onExit() {
                DraggableImageView.ActionListener actionListener = this.this$0.getActionListener();
                if (actionListener != null) {
                    actionListener.onExit();
                }
            }
        };
        this.exitAnimatorCallback = new DraggableZoomCore.ExitAnimatorCallback() { // from class: com.draggable.library.core.DraggableImageView$exitAnimatorCallback$1
            @Override // com.draggable.library.core.DraggableZoomCore.ExitAnimatorCallback
            public void onStartInitAnimatorParams() {
                PhotoView photoView = (PhotoView) this.this$0._$_findCachedViewById(R.id.mDraggableImageViewPhotoView);
                t08.checkExpressionValueIsNotNull(photoView, "mDraggableImageViewPhotoView");
                photoView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            }
        };
        initView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clickToExit() {
        DraggableZoomCore draggableZoomCore = this.draggableZoomCore;
        if (draggableZoomCore == null || !draggableZoomCore.isAnimating()) {
            ProgressBar progressBar = (ProgressBar) _$_findCachedViewById(R.id.mDraggableImageViewViewOProgressBar);
            t08.checkExpressionValueIsNotNull(progressBar, "mDraggableImageViewViewOProgressBar");
            progressBar.setVisibility(8);
            PhotoView photoView = (PhotoView) _$_findCachedViewById(R.id.mDraggableImageViewPhotoView);
            t08.checkExpressionValueIsNotNull(photoView, "mDraggableImageViewPhotoView");
            if (photoView.getScale() != 1.0f) {
                ((PhotoView) _$_findCachedViewById(R.id.mDraggableImageViewPhotoView)).setScale(1.0f, true);
                return;
            }
            DraggableZoomCore draggableZoomCore2 = this.draggableZoomCore;
            if (draggableZoomCore2 != null) {
                draggableZoomCore2.adjustScaleViewToCorrectLocation();
            }
            DraggableZoomCore draggableZoomCore3 = this.draggableZoomCore;
            if (draggableZoomCore3 != null) {
                draggableZoomCore3.exitWithAnimator(false);
            }
            p84 p84Var = this.downloadDisposable;
            if (p84Var != null) {
                p84Var.dispose();
            }
        }
    }

    private final void initView() {
        LayoutInflater.from(getContext()).inflate(R.layout.view_draggable_simple_image, this);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        setOnClickListener(new View.OnClickListener() { // from class: com.draggable.library.core.DraggableImageView.initView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DraggableImageView.this.clickToExit();
            }
        });
        ((PhotoView) _$_findCachedViewById(R.id.mDraggableImageViewPhotoView)).setOnClickListener(new View.OnClickListener() { // from class: com.draggable.library.core.DraggableImageView.initView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DraggableImageView.this.clickToExit();
            }
        });
        ((TextView) _$_findCachedViewById(R.id.mDraggableImageViewViewOriginImage)).setOnClickListener(new View.OnClickListener() { // from class: com.draggable.library.core.DraggableImageView.initView.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String originImg;
                DraggableImageView draggableImageView = DraggableImageView.this;
                DraggableImageInfo draggableImageInfo = draggableImageView.draggableImageInfo;
                if (draggableImageInfo == null || (originImg = draggableImageInfo.getOriginImg()) == null) {
                    originImg = "";
                }
                draggableImageView.loadImage(originImg, false);
            }
        });
        ProgressBar progressBar = (ProgressBar) _$_findCachedViewById(R.id.mDraggableImageViewViewOProgressBar);
        t08.checkExpressionValueIsNotNull(progressBar, "mDraggableImageViewViewOProgressBar");
        progressBar.getIndeterminateDrawable().setColorFilter(Color.parseColor("#ebebeb"), PorterDuff.Mode.MULTIPLY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadAvailableImage(boolean z, boolean z2) {
        DraggableZoomCore draggableZoomCore;
        Context context = getContext();
        if (!(context instanceof AppCompatActivity)) {
            context = null;
        }
        AppCompatActivity appCompatActivity = (AppCompatActivity) context;
        if (appCompatActivity == null || !appCompatActivity.isDestroyed()) {
            Context context2 = getContext();
            AppCompatActivity appCompatActivity2 = (AppCompatActivity) (context2 instanceof AppCompatActivity ? context2 : null);
            if (appCompatActivity2 == null || !appCompatActivity2.isFinishing()) {
                PhotoView photoView = (PhotoView) _$_findCachedViewById(R.id.mDraggableImageViewPhotoView);
                t08.checkExpressionValueIsNotNull(photoView, "mDraggableImageViewPhotoView");
                photoView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                ((PhotoView) _$_findCachedViewById(R.id.mDraggableImageViewPhotoView)).setImageResource(R.drawable.place_holder_transparent);
                DraggableImageInfo draggableImageInfo = this.draggableImageInfo;
                if (draggableImageInfo == null) {
                    t08.throwNpe();
                }
                String thumbnailImg = draggableImageInfo.getThumbnailImg();
                DraggableImageInfo draggableImageInfo2 = this.draggableImageInfo;
                if (draggableImageInfo2 == null) {
                    t08.throwNpe();
                }
                String originImg = draggableImageInfo2.getOriginImg();
                Utils utils = Utils.INSTANCE;
                Context context3 = getContext();
                t08.checkExpressionValueIsNotNull(context3, "context");
                boolean zIsWifiConnected = utils.isWifiConnected(context3);
                GlideHelper glideHelper = GlideHelper.INSTANCE;
                Context context4 = getContext();
                t08.checkExpressionValueIsNotNull(context4, "context");
                final boolean zImageIsInCache = glideHelper.imageIsInCache(context4, originImg);
                final String str = (zIsWifiConnected || zImageIsInCache) ? originImg : thumbnailImg;
                setViewOriginImageBtnVisible(true ^ t08.areEqual(str, originImg));
                if (z2) {
                    loadImage(thumbnailImg, zImageIsInCache);
                }
                if (z2 && z) {
                    DraggableZoomCore draggableZoomCore2 = this.draggableZoomCore;
                    if (draggableZoomCore2 != null) {
                        draggableZoomCore2.enterWithAnimator(new DraggableZoomCore.EnterAnimatorCallback() { // from class: com.draggable.library.core.DraggableImageView.loadAvailableImage.1
                            @Override // com.draggable.library.core.DraggableZoomCore.EnterAnimatorCallback
                            public void onEnterAnimatorEnd() {
                                if (DraggableImageView.this.needFitCenter) {
                                    PhotoView photoView2 = (PhotoView) DraggableImageView.this._$_findCachedViewById(R.id.mDraggableImageViewPhotoView);
                                    t08.checkExpressionValueIsNotNull(photoView2, "mDraggableImageViewPhotoView");
                                    photoView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
                                    DraggableZoomCore draggableZoomCore3 = DraggableImageView.this.draggableZoomCore;
                                    if (draggableZoomCore3 != null) {
                                        draggableZoomCore3.adjustViewToMatchParent();
                                    }
                                }
                                DraggableImageView.this.loadImage(str, zImageIsInCache);
                            }

                            @Override // com.draggable.library.core.DraggableZoomCore.EnterAnimatorCallback
                            public void onEnterAnimatorStart() {
                                PhotoView photoView2 = (PhotoView) DraggableImageView.this._$_findCachedViewById(R.id.mDraggableImageViewPhotoView);
                                t08.checkExpressionValueIsNotNull(photoView2, "mDraggableImageViewPhotoView");
                                photoView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
                            }
                        });
                        return;
                    }
                    return;
                }
                loadImage(str, zImageIsInCache);
                if (!this.needFitCenter || (draggableZoomCore = this.draggableZoomCore) == null) {
                    return;
                }
                draggableZoomCore.adjustViewToMatchParent();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadImage(final String str, boolean z) {
        if (t08.areEqual(str, this.currentLoadUrl)) {
            return;
        }
        if (getContext() instanceof Activity) {
            Context context = getContext();
            if (context == null) {
                throw new gug("null cannot be cast to non-null type android.app.Activity");
            }
            if (((Activity) context).isFinishing()) {
                return;
            }
            Context context2 = getContext();
            if (context2 == null) {
                throw new gug("null cannot be cast to non-null type android.app.Activity");
            }
            if (((Activity) context2).isDestroyed()) {
                return;
            }
        }
        this.currentLoadUrl = str;
        DraggableImageInfo draggableImageInfo = this.draggableImageInfo;
        if (t08.areEqual(str, draggableImageInfo != null ? draggableImageInfo.getOriginImg() : null) && !z) {
            ProgressBar progressBar = (ProgressBar) _$_findCachedViewById(R.id.mDraggableImageViewViewOProgressBar);
            t08.checkExpressionValueIsNotNull(progressBar, "mDraggableImageViewViewOProgressBar");
            progressBar.setVisibility(0);
        }
        RequestOptions requestOptionsPriority = new RequestOptions().priority(Priority.HIGH);
        t08.checkExpressionValueIsNotNull(requestOptionsPriority, "RequestOptions().priority(Priority.HIGH)");
        a.with(getContext()).load(str).apply((cs0<?>) requestOptionsPriority).into(new kxe<Drawable>() { // from class: com.draggable.library.core.DraggableImageView.loadImage.1
            @Override // defpackage.gs0, defpackage.kxf
            public void onLoadFailed(@k1b Drawable drawable) {
                super.onLoadFailed(drawable);
                ProgressBar progressBar2 = (ProgressBar) DraggableImageView.this._$_findCachedViewById(R.id.mDraggableImageViewViewOProgressBar);
                t08.checkExpressionValueIsNotNull(progressBar2, "mDraggableImageViewViewOProgressBar");
                progressBar2.setVisibility(8);
            }

            @Override // defpackage.kxf
            public /* bridge */ /* synthetic */ void onResourceReady(Object obj, jog jogVar) {
                onResourceReady((Drawable) obj, (jog<? super Drawable>) jogVar);
            }

            public void onResourceReady(@dza Drawable drawable, @k1b jog<? super Drawable> jogVar) {
                t08.checkParameterIsNotNull(drawable, "resource");
                boolean z2 = drawable instanceof GifDrawable;
                ProgressBar progressBar2 = (ProgressBar) DraggableImageView.this._$_findCachedViewById(R.id.mDraggableImageViewViewOProgressBar);
                t08.checkExpressionValueIsNotNull(progressBar2, "mDraggableImageViewViewOProgressBar");
                progressBar2.setVisibility(8);
                boolean z3 = (((float) drawable.getIntrinsicWidth()) * 1.0f) / ((float) drawable.getIntrinsicHeight()) < DraggableImageView.this.viewSelfWhRadio;
                if (z2) {
                    if (z3) {
                        PhotoView photoView = (PhotoView) DraggableImageView.this._$_findCachedViewById(R.id.mDraggableImageViewPhotoView);
                        t08.checkExpressionValueIsNotNull(photoView, "mDraggableImageViewPhotoView");
                        photoView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    }
                    t08.checkExpressionValueIsNotNull(a.with(DraggableImageView.this.getContext()).load(str).into((PhotoView) DraggableImageView.this._$_findCachedViewById(R.id.mDraggableImageViewPhotoView)), "Glide.with(context).load…ggableImageViewPhotoView)");
                } else {
                    PhotoView photoView2 = (PhotoView) DraggableImageView.this._$_findCachedViewById(R.id.mDraggableImageViewPhotoView);
                    t08.checkExpressionValueIsNotNull(photoView2, "mDraggableImageViewPhotoView");
                    photoView2.setScaleType(z3 ? ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.FIT_CENTER);
                    ((PhotoView) DraggableImageView.this._$_findCachedViewById(R.id.mDraggableImageViewPhotoView)).setImageBitmap(DraggableImageView.this.translateToFixedBitmap(drawable));
                }
                String str2 = str;
                DraggableImageInfo draggableImageInfo2 = DraggableImageView.this.draggableImageInfo;
                if (t08.areEqual(str2, draggableImageInfo2 != null ? draggableImageInfo2.getOriginImg() : null)) {
                    TextView textView = (TextView) DraggableImageView.this._$_findCachedViewById(R.id.mDraggableImageViewViewOriginImage);
                    t08.checkExpressionValueIsNotNull(textView, "mDraggableImageViewViewOriginImage");
                    textView.setVisibility(8);
                }
            }
        });
    }

    private final void refreshOriginImageInfo() {
        DraggableImageInfo draggableImageInfo = this.draggableImageInfo;
        if (draggableImageInfo == null) {
            t08.throwNpe();
        }
        if (draggableImageInfo.getImageSize() <= 0) {
            TextView textView = (TextView) _$_findCachedViewById(R.id.mDraggableImageViewViewOriginImage);
            t08.checkExpressionValueIsNotNull(textView, "mDraggableImageViewViewOriginImage");
            textView.setText("查看原图");
            return;
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.mDraggableImageViewViewOriginImage);
        t08.checkExpressionValueIsNotNull(textView2, "mDraggableImageViewViewOriginImage");
        StringBuilder sb = new StringBuilder();
        sb.append("查看原图(");
        Utils utils = Utils.INSTANCE;
        DraggableImageInfo draggableImageInfo2 = this.draggableImageInfo;
        sb.append(utils.formatImageSize(draggableImageInfo2 != null ? draggableImageInfo2.getImageSize() : 0L));
        sb.append(')');
        textView2.setText(sb.toString());
    }

    private final void setViewOriginImageBtnVisible(boolean z) {
        TextView textView = (TextView) _$_findCachedViewById(R.id.mDraggableImageViewViewOriginImage);
        t08.checkExpressionValueIsNotNull(textView, "mDraggableImageViewViewOriginImage");
        textView.setVisibility(z ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap translateToFixedBitmap(Drawable drawable) {
        int intrinsicWidth;
        float intrinsicWidth2 = (drawable.getIntrinsicWidth() * 1.0f) / drawable.getIntrinsicHeight();
        int screenWidth = Utils.getScreenWidth();
        if (getWidth() != 0) {
            intrinsicWidth = drawable.getIntrinsicWidth() > getWidth() ? getWidth() : drawable.getIntrinsicWidth();
        } else {
            intrinsicWidth = drawable.getIntrinsicWidth() > screenWidth ? screenWidth : drawable.getIntrinsicWidth();
        }
        if (intrinsicWidth <= screenWidth) {
            screenWidth = intrinsicWidth;
        }
        int i = (int) ((screenWidth * 1.0f) / intrinsicWidth2);
        StringBuilder sb = new StringBuilder();
        sb.append("bpWidth : ");
        sb.append(screenWidth);
        sb.append("  bpHeight : ");
        sb.append(i);
        a aVar = a.get(getContext());
        t08.checkExpressionValueIsNotNull(aVar, "Glide.get(context)");
        Bitmap bitmapCreateBitmap = aVar.getBitmapPool().get(screenWidth, i, i > 4000 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888);
        t08.checkExpressionValueIsNotNull(bitmapCreateBitmap, "Glide.get(context).bitma…onfig.ARGB_8888\n        )");
        if (bitmapCreateBitmap == null) {
            bitmapCreateBitmap = Bitmap.createBitmap(screenWidth, i, Bitmap.Config.ARGB_8888);
            t08.checkExpressionValueIsNotNull(bitmapCreateBitmap, "Bitmap.createBitmap(\n   …g.ARGB_8888\n            )");
        }
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, screenWidth, i);
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public void _$_clearFindViewByIdCache() {
        HashMap map = this._$_findViewCache;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public final void closeWithAnimator() {
        DraggableZoomCore draggableZoomCore = this.draggableZoomCore;
        if (draggableZoomCore != null) {
            draggableZoomCore.adjustScaleViewToCorrectLocation();
        }
        DraggableZoomCore draggableZoomCore2 = this.draggableZoomCore;
        if (draggableZoomCore2 != null) {
            draggableZoomCore2.exitWithAnimator(false);
        }
        p84 p84Var = this.downloadDisposable;
        if (p84Var != null) {
            p84Var.dispose();
        }
    }

    @k1b
    public final ActionListener getActionListener() {
        return this.actionListener;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(@dza MotionEvent motionEvent) {
        DraggableZoomCore draggableZoomCore;
        t08.checkParameterIsNotNull(motionEvent, "ev");
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        DraggableZoomCore draggableZoomCore2 = this.draggableZoomCore;
        if (draggableZoomCore2 != null && draggableZoomCore2.isAnimating()) {
            return false;
        }
        PhotoView photoView = (PhotoView) _$_findCachedViewById(R.id.mDraggableImageViewPhotoView);
        t08.checkExpressionValueIsNotNull(photoView, "mDraggableImageViewPhotoView");
        if (photoView.getScale() != 1.0f) {
            return false;
        }
        PhotoView photoView2 = (PhotoView) _$_findCachedViewById(R.id.mDraggableImageViewPhotoView);
        t08.checkExpressionValueIsNotNull(photoView2, "mDraggableImageViewPhotoView");
        if (!photoView2.getAttacher().displyRectIsFromTop()) {
            return false;
        }
        ProgressBar progressBar = (ProgressBar) _$_findCachedViewById(R.id.mDraggableImageViewViewOProgressBar);
        t08.checkExpressionValueIsNotNull(progressBar, "mDraggableImageViewViewOProgressBar");
        if (progressBar.getVisibility() == 0 || (draggableZoomCore = this.draggableZoomCore) == null) {
            return false;
        }
        return draggableZoomCore.onInterceptTouchEvent(zOnInterceptTouchEvent, motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(@dza MotionEvent motionEvent) {
        t08.checkParameterIsNotNull(motionEvent, "event");
        DraggableZoomCore draggableZoomCore = this.draggableZoomCore;
        if (draggableZoomCore != null) {
            draggableZoomCore.onTouchEvent(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setActionListener(@k1b ActionListener actionListener) {
        this.actionListener = actionListener;
    }

    public final void showImage(@dza DraggableImageInfo draggableImageInfo) {
        t08.checkParameterIsNotNull(draggableImageInfo, "paramsInfo");
        this.draggableImageInfo = draggableImageInfo;
        this.currentLoadUrl = "";
        refreshOriginImageInfo();
        GlideHelper glideHelper = GlideHelper.INSTANCE;
        Context context = getContext();
        t08.checkExpressionValueIsNotNull(context, "context");
        glideHelper.retrieveImageWhRadioFromMemoryCache(context, draggableImageInfo.getThumbnailImg(), new C08311(draggableImageInfo));
    }

    public final void showImageWithAnimator(@dza DraggableImageInfo draggableImageInfo) {
        t08.checkParameterIsNotNull(draggableImageInfo, "paramsInfo");
        this.draggableImageInfo = draggableImageInfo;
        this.currentLoadUrl = "";
        refreshOriginImageInfo();
        GlideHelper glideHelper = GlideHelper.INSTANCE;
        Context context = getContext();
        t08.checkExpressionValueIsNotNull(context, "context");
        glideHelper.retrieveImageWhRadioFromMemoryCache(context, draggableImageInfo.getThumbnailImg(), new C08321(draggableImageInfo));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v6, types: [com.draggable.library.core.DraggableImageView$draggableZoomActionListener$1] */
    /* JADX WARN: Type inference failed for: r2v7, types: [com.draggable.library.core.DraggableImageView$exitAnimatorCallback$1] */
    public DraggableImageView(@dza Context context, @dza AttributeSet attributeSet) {
        super(context, attributeSet);
        t08.checkParameterIsNotNull(context, "context");
        t08.checkParameterIsNotNull(attributeSet, "attributeSet");
        this.TAG = DraggableImageView.class.getSimpleName();
        this.currentLoadUrl = "";
        this.needFitCenter = true;
        this.viewSelfWhRadio = 1.0f;
        this.draggableZoomActionListener = new DraggableZoomCore.ActionListener() { // from class: com.draggable.library.core.DraggableImageView$draggableZoomActionListener$1
            @Override // com.draggable.library.core.DraggableZoomCore.ActionListener
            public void currentAlphaValue(int i) {
                this.this$0.setBackground(new ColorDrawable(Color.argb(i, 0, 0, 0)));
            }

            @Override // com.draggable.library.core.DraggableZoomCore.ActionListener
            public void onExit() {
                DraggableImageView.ActionListener actionListener = this.this$0.getActionListener();
                if (actionListener != null) {
                    actionListener.onExit();
                }
            }
        };
        this.exitAnimatorCallback = new DraggableZoomCore.ExitAnimatorCallback() { // from class: com.draggable.library.core.DraggableImageView$exitAnimatorCallback$1
            @Override // com.draggable.library.core.DraggableZoomCore.ExitAnimatorCallback
            public void onStartInitAnimatorParams() {
                PhotoView photoView = (PhotoView) this.this$0._$_findCachedViewById(R.id.mDraggableImageViewPhotoView);
                t08.checkExpressionValueIsNotNull(photoView, "mDraggableImageViewPhotoView");
                photoView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            }
        };
        initView();
    }
}
