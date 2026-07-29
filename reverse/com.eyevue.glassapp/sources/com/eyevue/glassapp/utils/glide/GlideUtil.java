package com.eyevue.glassapp.utils.glide;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.bumptech.glide.a;
import com.bumptech.glide.request.RequestOptions;
import com.eyevue.common.R;
import defpackage.bfc;
import defpackage.cs0;
import defpackage.h81;
import defpackage.j4f;
import defpackage.lng;
import defpackage.q74;
import defpackage.q83;
import defpackage.r83;
import defpackage.rb1;
import defpackage.ry6;
import defpackage.ui4;
import defpackage.wf4;
import defpackage.xfe;

/* JADX INFO: loaded from: classes4.dex */
public class GlideUtil {

    @ui4
    private static final int ERROR_IMAGE;

    @ui4
    private static final int PLACEHOLDER_IMAGE;
    private static final RequestOptions mRequestOptions;

    static {
        int i = R.drawable.placeholder;
        ERROR_IMAGE = i;
        PLACEHOLDER_IMAGE = i;
        mRequestOptions = new RequestOptions().set(wf4.k, Boolean.TRUE);
    }

    private static void applyFilterTransformation(Context context, String url, ImageView imageView, lng<Bitmap> transformation) {
        a.with(context).load(url).apply((cs0<?>) getDefaultRequestOptions().transform(transformation)).into(imageView);
    }

    public static void clearDiskCache(Context context) {
        a.get(context).clearDiskCache();
    }

    public static void clearMemory(Context context) {
        a.get(context).clearMemory();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float dpToPx(Context context, float dp) {
        return dp * context.getResources().getDisplayMetrics().density;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static RequestOptions getDefaultRequestOptions() {
        RequestOptions requestOptions = new RequestOptions();
        int i = ERROR_IMAGE;
        return requestOptions.error(i).placeholder(PLACEHOLDER_IMAGE).fallback(i).diskCacheStrategy(q74.a);
    }

    public static void loadBrightnessFilterTransformationImage(Context context, String url, ImageView imageView) {
        applyFilterTransformation(context, url, imageView, new rb1(0.5f));
    }

    public static void loadCircleImage(Context context, String url, ImageView imageView) {
        a.with(context).load(url).apply((cs0<?>) getDefaultRequestOptions().circleCrop()).into(imageView);
    }

    public static void loadCropTransformationImage(Context context, String url, ImageView imageView, int width, int height, r83.b cropType) {
        a.with(context).load(url).apply((cs0<?>) getDefaultRequestOptions().transform(new r83(width, height, cropType))).skipMemoryCache(true).into(imageView);
    }

    public static void loadFileImage(Context context, Uri url, ImageView imageView, int radius) {
        a.with(context).load(url).apply((cs0<?>) getDefaultRequestOptions().transform(new MultiRadiusRoundTransform(dpToPx(context, radius), CornerType.ALL, imageView.getWidth(), imageView.getHeight()))).override(imageView.getWidth(), imageView.getHeight()).into(imageView);
    }

    public static void loadGifImage(Context context, String url, ImageView imageView) {
        a.with(context).asGif().load(url).apply((cs0<?>) getDefaultRequestOptions()).into(imageView);
    }

    public static void loadGrayscaleImage(Context context, String url, ImageView imageView) {
        a.with(context).load(url).apply((cs0<?>) getDefaultRequestOptions().transform(new ry6())).into(imageView);
    }

    public static void loadImage(Object obj, ImageView imageView) {
        loadImageWithContext(imageView.getContext(), obj, imageView);
    }

    private static void loadImageWithContext(Context context, Object obj, ImageView imageView) {
        a.with(context).load(obj).apply((cs0<?>) getDefaultRequestOptions()).into(imageView);
    }

    public static void loadPixelationFilterTransformationImage(Context context, String url, ImageView imageView) {
        applyFilterTransformation(context, url, imageView, new bfc(20.0f));
    }

    public static void loadRoundedImage(Context context, String url, ImageView imageView, int radius) {
        loadRoundedImage(context, url, imageView, radius, CornerType.ALL);
    }

    public static void loadSepiaFilterTransformationImage(Context context, String url, ImageView imageView) {
        applyFilterTransformation(context, url, imageView, new xfe(1.0f));
    }

    public static void loadSketchFilterTransformationImage(Context context, String url, ImageView imageView) {
        applyFilterTransformation(context, url, imageView, new j4f());
    }

    public static void loadSquareImage(Context context, String url, ImageView imageView) {
        a.with(context).load(url).apply((cs0<?>) getDefaultRequestOptions().transform(new q83())).into(imageView);
    }

    public static void loadThumbnailImage(String url, ImageView imageView, float sizeMultiplier) {
        a.with(imageView.getContext()).load(url).thumbnail(sizeMultiplier).apply((cs0<?>) getDefaultRequestOptions()).into(imageView);
    }

    public static void loadTransformImage(String url, ImageView imageView, int ambiguity) {
        a.with(imageView.getContext()).load(url).apply((cs0<?>) getDefaultRequestOptions().transform(new h81(ambiguity))).into(imageView);
    }

    public static void showGifImg(Context context, int id, ImageView imageView) {
        try {
            a.with(context).asGif().load(Integer.valueOf(id)).error(R.drawable.error).centerCrop().apply((cs0<?>) mRequestOptions).placeholder(R.drawable.placeholder).into(imageView);
        } catch (Exception unused) {
        }
    }

    public static void loadRoundedImage(Context context, Uri url, ImageView imageView, int radius) {
        loadRoundedImage(context, url, imageView, radius, CornerType.ALL);
    }

    public static void loadRoundedImage(Context context, byte[] bytes, ImageView imageView, int radius) {
        a.with(context).load(bytes).apply((cs0<?>) getDefaultRequestOptions().transform(new MultiRadiusRoundTransform(dpToPx(context, radius), CornerType.ALL, imageView.getWidth(), imageView.getHeight()))).into(imageView);
    }

    public static void loadCropTransformationImage(Context context, String url, ImageView imageView, int width, int height) {
        loadCropTransformationImage(context, url, imageView, width, height, r83.b.CENTER);
    }

    public static void loadGifImage(String url, ImageView imageView) {
        loadGifImage(imageView.getContext(), url, imageView);
    }

    public static void loadRoundedImage(final Context context, final String url, final ImageView imageView, final int radius, final CornerType cornerType) {
        imageView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.eyevue.glassapp.utils.glide.GlideUtil.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                imageView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                if (imageView.getWidth() <= 0 || imageView.getHeight() <= 0) {
                    return;
                }
                a.with(context).load(url).apply((cs0<?>) GlideUtil.getDefaultRequestOptions().transform(new MultiRadiusRoundTransform(GlideUtil.dpToPx(context, radius), cornerType, imageView.getWidth(), imageView.getHeight()))).diskCacheStrategy(q74.a).into(imageView);
            }
        });
    }

    public static void loadRoundedImage(final Context context, final Uri url, final ImageView imageView, final int radius, final CornerType cornerType) {
        imageView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.eyevue.glassapp.utils.glide.GlideUtil.2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                imageView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                if (imageView.getWidth() <= 0 || imageView.getHeight() <= 0) {
                    return;
                }
                a.with(context).load(url).apply((cs0<?>) GlideUtil.getDefaultRequestOptions().transform(new MultiRadiusRoundTransform(GlideUtil.dpToPx(context, radius), cornerType, imageView.getWidth(), imageView.getHeight()))).into(imageView);
            }
        });
    }
}
