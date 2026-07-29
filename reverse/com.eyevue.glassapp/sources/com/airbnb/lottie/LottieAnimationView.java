package com.airbnb.lottie;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.airbnb.lottie.LottieAnimationView;
import defpackage.be9;
import defpackage.fa9;
import defpackage.fb9;
import defpackage.h9h;
import defpackage.hc6;
import defpackage.i7d;
import defpackage.ig8;
import defpackage.it5;
import defpackage.jb9;
import defpackage.kb9;
import defpackage.kya;
import defpackage.l1b;
import defpackage.ne8;
import defpackage.ob9;
import defpackage.owe;
import defpackage.qb0;
import defpackage.qb9;
import defpackage.r1g;
import defpackage.r20;
import defpackage.s99;
import defpackage.sb9;
import defpackage.sf7;
import defpackage.smd;
import defpackage.ui4;
import defpackage.v59;
import defpackage.v6c;
import defpackage.vhd;
import defpackage.vwe;
import defpackage.xa9;
import defpackage.za9;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public class LottieAnimationView extends AppCompatImageView {
    public static final String h1 = "LottieAnimationView";
    public static final fb9<Throwable> i1 = new fb9() { // from class: q99
        @Override // defpackage.fb9
        public final void onResult(Object obj) {
            LottieAnimationView.lambda$static$0((Throwable) obj);
        }
    };

    @i7d
    public int C;
    public boolean F;
    public boolean H;
    public boolean L;
    public final Set<c> M;
    public final Set<jb9> N;

    @l1b
    public qb9<s99> Q;
    public final fb9<s99> a;
    public final fb9<Throwable> b;

    @l1b
    public fb9<Throwable> c;

    @ui4
    public int d;
    public final xa9 e;
    public String f;

    @l1b
    public s99 g1;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public String a;
        public int b;
        public float c;
        public boolean d;
        public String e;
        public int f;
        public int m;

        public class a implements Parcelable.Creator<SavedState> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public /* synthetic */ SavedState(Parcel parcel, a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.a);
            parcel.writeFloat(this.c);
            parcel.writeInt(this.d ? 1 : 0);
            parcel.writeString(this.e);
            parcel.writeInt(this.f);
            parcel.writeInt(this.m);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.a = parcel.readString();
            this.c = parcel.readFloat();
            this.d = parcel.readInt() == 1;
            this.e = parcel.readString();
            this.f = parcel.readInt();
            this.m = parcel.readInt();
        }
    }

    public class a implements fb9<Throwable> {
        public a() {
        }

        @Override // defpackage.fb9
        public void onResult(Throwable th) {
            if (LottieAnimationView.this.d != 0) {
                LottieAnimationView lottieAnimationView = LottieAnimationView.this;
                lottieAnimationView.setImageResource(lottieAnimationView.d);
            }
            (LottieAnimationView.this.c == null ? LottieAnimationView.i1 : LottieAnimationView.this.c).onResult(th);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class b<T> extends sb9<T> {
        public final /* synthetic */ vwe d;

        public b(vwe vweVar) {
            this.d = vweVar;
        }

        @Override // defpackage.sb9
        public T getValue(za9<T> za9Var) {
            return (T) this.d.getValue(za9Var);
        }
    }

    public enum c {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    public LottieAnimationView(Context context) {
        super(context);
        this.a = new fb9() { // from class: o99
            @Override // defpackage.fb9
            public final void onResult(Object obj) {
                this.a.setComposition((s99) obj);
            }
        };
        this.b = new a();
        this.d = 0;
        this.e = new xa9();
        this.F = false;
        this.H = false;
        this.L = true;
        this.M = new HashSet();
        this.N = new HashSet();
        init(null, R.attr.lottieAnimationViewStyle);
    }

    private void cancelLoaderTask() {
        qb9<s99> qb9Var = this.Q;
        if (qb9Var != null) {
            qb9Var.removeListener(this.a);
            this.Q.removeFailureListener(this.b);
        }
    }

    private void clearComposition() {
        this.g1 = null;
        this.e.clearComposition();
    }

    private qb9<s99> fromAssets(final String str) {
        if (isInEditMode()) {
            return new qb9<>(new Callable() { // from class: p99
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.a.lambda$fromAssets$2(str);
                }
            }, true);
        }
        return this.L ? fa9.fromAsset(getContext(), str) : fa9.fromAsset(getContext(), str, null);
    }

    private qb9<s99> fromRawRes(@i7d final int i) {
        if (isInEditMode()) {
            return new qb9<>(new Callable() { // from class: r99
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.a.lambda$fromRawRes$1(i);
                }
            }, true);
        }
        return this.L ? fa9.fromRawRes(getContext(), i) : fa9.fromRawRes(getContext(), i, null);
    }

    private void init(@l1b AttributeSet attributeSet, @qb0 int i) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.LottieAnimationView, i, 0);
        this.L = typedArrayObtainStyledAttributes.getBoolean(R.styleable.LottieAnimationView_lottie_cacheComposition, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(R.styleable.LottieAnimationView_lottie_rawRes);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(R.styleable.LottieAnimationView_lottie_fileName);
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(R.styleable.LottieAnimationView_lottie_url);
        if (zHasValue && zHasValue2) {
            throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.LottieAnimationView_lottie_rawRes, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.LottieAnimationView_lottie_fileName);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(R.styleable.LottieAnimationView_lottie_url)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(R.styleable.LottieAnimationView_lottie_fallbackRes, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(R.styleable.LottieAnimationView_lottie_autoPlay, false)) {
            this.H = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R.styleable.LottieAnimationView_lottie_loop, false)) {
            this.e.setRepeatCount(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.LottieAnimationView_lottie_repeatMode)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(R.styleable.LottieAnimationView_lottie_repeatMode, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.LottieAnimationView_lottie_repeatCount)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(R.styleable.LottieAnimationView_lottie_repeatCount, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.LottieAnimationView_lottie_speed)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(R.styleable.LottieAnimationView_lottie_speed, 1.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.LottieAnimationView_lottie_clipToCompositionBounds)) {
            setClipToCompositionBounds(typedArrayObtainStyledAttributes.getBoolean(R.styleable.LottieAnimationView_lottie_clipToCompositionBounds, true));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(R.styleable.LottieAnimationView_lottie_imageAssetsFolder));
        setProgress(typedArrayObtainStyledAttributes.getFloat(R.styleable.LottieAnimationView_lottie_progress, 0.0f));
        enableMergePathsForKitKatAndAbove(typedArrayObtainStyledAttributes.getBoolean(R.styleable.LottieAnimationView_lottie_enableMergePathsForKitKatAndAbove, false));
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.LottieAnimationView_lottie_colorFilter)) {
            addValueCallback(new ne8("**"), kb9.K, (sb9<ColorFilter>) new sb9(new owe(r20.getColorStateList(getContext(), typedArrayObtainStyledAttributes.getResourceId(R.styleable.LottieAnimationView_lottie_colorFilter, -1)).getDefaultColor())));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.LottieAnimationView_lottie_renderMode)) {
            int i2 = R.styleable.LottieAnimationView_lottie_renderMode;
            vhd vhdVar = vhd.AUTOMATIC;
            int iOrdinal = typedArrayObtainStyledAttributes.getInt(i2, vhdVar.ordinal());
            if (iOrdinal >= vhd.values().length) {
                iOrdinal = vhdVar.ordinal();
            }
            setRenderMode(vhd.values()[iOrdinal]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(R.styleable.LottieAnimationView_lottie_ignoreDisabledSystemAnimations, false));
        typedArrayObtainStyledAttributes.recycle();
        this.e.setSystemAnimationsAreEnabled(Boolean.valueOf(h9h.getAnimationScale(getContext()) != 0.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ob9 lambda$fromAssets$2(String str) throws Exception {
        return this.L ? fa9.fromAssetSync(getContext(), str) : fa9.fromAssetSync(getContext(), str, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ob9 lambda$fromRawRes$1(int i) throws Exception {
        return this.L ? fa9.fromRawResSync(getContext(), i) : fa9.fromRawResSync(getContext(), i, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$0(Throwable th) {
        if (!h9h.isNetworkException(th)) {
            throw new IllegalStateException("Unable to parse composition", th);
        }
        v59.warning("Unable to load composition.", th);
    }

    private void setCompositionTask(qb9<s99> qb9Var) {
        this.M.add(c.SET_ANIMATION);
        clearComposition();
        cancelLoaderTask();
        this.Q = qb9Var.addListener(this.a).addFailureListener(this.b);
    }

    private void setLottieDrawable() {
        boolean zIsAnimating = isAnimating();
        setImageDrawable(null);
        setImageDrawable(this.e);
        if (zIsAnimating) {
            this.e.resumeAnimation();
        }
    }

    public void addAnimatorListener(Animator.AnimatorListener animatorListener) {
        this.e.addAnimatorListener(animatorListener);
    }

    @smd(api = 19)
    public void addAnimatorPauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.e.addAnimatorPauseListener(animatorPauseListener);
    }

    public void addAnimatorUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.e.addAnimatorUpdateListener(animatorUpdateListener);
    }

    public boolean addLottieOnCompositionLoadedListener(@kya jb9 jb9Var) {
        s99 s99Var = this.g1;
        if (s99Var != null) {
            jb9Var.onCompositionLoaded(s99Var);
        }
        return this.N.add(jb9Var);
    }

    public <T> void addValueCallback(ne8 ne8Var, T t, sb9<T> sb9Var) {
        this.e.addValueCallback(ne8Var, t, sb9Var);
    }

    @be9
    public void cancelAnimation() {
        this.M.add(c.PLAY_OPTION);
        this.e.cancelAnimation();
    }

    @Deprecated
    public void disableExtraScaleModeInFitXY() {
        this.e.disableExtraScaleModeInFitXY();
    }

    public void enableMergePathsForKitKatAndAbove(boolean z) {
        this.e.enableMergePathsForKitKatAndAbove(z);
    }

    public boolean getClipToCompositionBounds() {
        return this.e.getClipToCompositionBounds();
    }

    @l1b
    public s99 getComposition() {
        return this.g1;
    }

    public long getDuration() {
        s99 s99Var = this.g1;
        if (s99Var != null) {
            return (long) s99Var.getDuration();
        }
        return 0L;
    }

    public int getFrame() {
        return this.e.getFrame();
    }

    @l1b
    public String getImageAssetsFolder() {
        return this.e.getImageAssetsFolder();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.e.getMaintainOriginalImageBounds();
    }

    public float getMaxFrame() {
        return this.e.getMaxFrame();
    }

    public float getMinFrame() {
        return this.e.getMinFrame();
    }

    @l1b
    public v6c getPerformanceTracker() {
        return this.e.getPerformanceTracker();
    }

    @it5(from = 0.0d, to = 1.0d)
    public float getProgress() {
        return this.e.getProgress();
    }

    public vhd getRenderMode() {
        return this.e.getRenderMode();
    }

    public int getRepeatCount() {
        return this.e.getRepeatCount();
    }

    public int getRepeatMode() {
        return this.e.getRepeatMode();
    }

    public float getSpeed() {
        return this.e.getSpeed();
    }

    public boolean hasMasks() {
        return this.e.hasMasks();
    }

    public boolean hasMatte() {
        return this.e.hasMatte();
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof xa9) && ((xa9) drawable).getRenderMode() == vhd.SOFTWARE) {
            this.e.invalidateSelf();
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@kya Drawable drawable) {
        Drawable drawable2 = getDrawable();
        xa9 xa9Var = this.e;
        if (drawable2 == xa9Var) {
            super.invalidateDrawable(xa9Var);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public boolean isAnimating() {
        return this.e.isAnimating();
    }

    public boolean isMergePathsEnabledForKitKatAndAbove() {
        return this.e.isMergePathsEnabledForKitKatAndAbove();
    }

    @Deprecated
    public void loop(boolean z) {
        this.e.setRepeatCount(z ? -1 : 0);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.H) {
            return;
        }
        this.e.playAnimation();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        int i;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f = savedState.a;
        Set<c> set = this.M;
        c cVar = c.SET_ANIMATION;
        if (!set.contains(cVar) && !TextUtils.isEmpty(this.f)) {
            setAnimation(this.f);
        }
        this.C = savedState.b;
        if (!this.M.contains(cVar) && (i = this.C) != 0) {
            setAnimation(i);
        }
        if (!this.M.contains(c.SET_PROGRESS)) {
            setProgress(savedState.c);
        }
        if (!this.M.contains(c.PLAY_OPTION) && savedState.d) {
            playAnimation();
        }
        if (!this.M.contains(c.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(savedState.e);
        }
        if (!this.M.contains(c.SET_REPEAT_MODE)) {
            setRepeatMode(savedState.f);
        }
        if (this.M.contains(c.SET_REPEAT_COUNT)) {
            return;
        }
        setRepeatCount(savedState.m);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.f;
        savedState.b = this.C;
        savedState.c = this.e.getProgress();
        savedState.d = this.e.r();
        savedState.e = this.e.getImageAssetsFolder();
        savedState.f = this.e.getRepeatMode();
        savedState.m = this.e.getRepeatCount();
        return savedState;
    }

    @be9
    public void pauseAnimation() {
        this.H = false;
        this.e.pauseAnimation();
    }

    @be9
    public void playAnimation() {
        this.M.add(c.PLAY_OPTION);
        this.e.playAnimation();
    }

    public void removeAllAnimatorListeners() {
        this.e.removeAllAnimatorListeners();
    }

    public void removeAllLottieOnCompositionLoadedListener() {
        this.N.clear();
    }

    public void removeAllUpdateListeners() {
        this.e.removeAllUpdateListeners();
    }

    public void removeAnimatorListener(Animator.AnimatorListener animatorListener) {
        this.e.removeAnimatorListener(animatorListener);
    }

    @smd(api = 19)
    public void removeAnimatorPauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.e.removeAnimatorPauseListener(animatorPauseListener);
    }

    public boolean removeLottieOnCompositionLoadedListener(@kya jb9 jb9Var) {
        return this.N.remove(jb9Var);
    }

    public void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.e.removeAnimatorUpdateListener(animatorUpdateListener);
    }

    public List<ne8> resolveKeyPath(ne8 ne8Var) {
        return this.e.resolveKeyPath(ne8Var);
    }

    @be9
    public void resumeAnimation() {
        this.M.add(c.PLAY_OPTION);
        this.e.resumeAnimation();
    }

    public void reverseAnimationSpeed() {
        this.e.reverseAnimationSpeed();
    }

    public void setAnimation(@i7d int i) {
        this.C = i;
        this.f = null;
        setCompositionTask(fromRawRes(i));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        setAnimationFromJson(str, null);
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.L ? fa9.fromUrl(getContext(), str) : fa9.fromUrl(getContext(), str, null));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.e.setApplyingOpacityToLayersEnabled(z);
    }

    public void setCacheComposition(boolean z) {
        this.L = z;
    }

    public void setClipToCompositionBounds(boolean z) {
        this.e.setClipToCompositionBounds(z);
    }

    public void setComposition(@kya s99 s99Var) {
        if (ig8.a) {
            StringBuilder sb = new StringBuilder();
            sb.append("Set Composition \n");
            sb.append(s99Var);
        }
        this.e.setCallback(this);
        this.g1 = s99Var;
        this.F = true;
        boolean composition = this.e.setComposition(s99Var);
        this.F = false;
        if (getDrawable() != this.e || composition) {
            if (!composition) {
                setLottieDrawable();
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator<jb9> it = this.N.iterator();
            while (it.hasNext()) {
                it.next().onCompositionLoaded(s99Var);
            }
        }
    }

    public void setFailureListener(@l1b fb9<Throwable> fb9Var) {
        this.c = fb9Var;
    }

    public void setFallbackResource(@ui4 int i) {
        this.d = i;
    }

    public void setFontAssetDelegate(hc6 hc6Var) {
        this.e.setFontAssetDelegate(hc6Var);
    }

    public void setFrame(int i) {
        this.e.setFrame(i);
    }

    public void setIgnoreDisabledSystemAnimations(boolean z) {
        this.e.setIgnoreDisabledSystemAnimations(z);
    }

    public void setImageAssetDelegate(sf7 sf7Var) {
        this.e.setImageAssetDelegate(sf7Var);
    }

    public void setImageAssetsFolder(String str) {
        this.e.setImagesAssetsFolder(str);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        cancelLoaderTask();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        cancelLoaderTask();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        cancelLoaderTask();
        super.setImageResource(i);
    }

    public void setMaintainOriginalImageBounds(boolean z) {
        this.e.setMaintainOriginalImageBounds(z);
    }

    public void setMaxFrame(int i) {
        this.e.setMaxFrame(i);
    }

    public void setMaxProgress(@it5(from = 0.0d, to = 1.0d) float f) {
        this.e.setMaxProgress(f);
    }

    public void setMinAndMaxFrame(String str) {
        this.e.setMinAndMaxFrame(str);
    }

    public void setMinAndMaxProgress(@it5(from = 0.0d, to = 1.0d) float f, @it5(from = 0.0d, to = 1.0d) float f2) {
        this.e.setMinAndMaxProgress(f, f2);
    }

    public void setMinFrame(int i) {
        this.e.setMinFrame(i);
    }

    public void setMinProgress(float f) {
        this.e.setMinProgress(f);
    }

    public void setOutlineMasksAndMattes(boolean z) {
        this.e.setOutlineMasksAndMattes(z);
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.e.setPerformanceTrackingEnabled(z);
    }

    public void setProgress(@it5(from = 0.0d, to = 1.0d) float f) {
        this.M.add(c.SET_PROGRESS);
        this.e.setProgress(f);
    }

    public void setRenderMode(vhd vhdVar) {
        this.e.setRenderMode(vhdVar);
    }

    public void setRepeatCount(int i) {
        this.M.add(c.SET_REPEAT_COUNT);
        this.e.setRepeatCount(i);
    }

    public void setRepeatMode(int i) {
        this.M.add(c.SET_REPEAT_MODE);
        this.e.setRepeatMode(i);
    }

    public void setSafeMode(boolean z) {
        this.e.setSafeMode(z);
    }

    public void setSpeed(float f) {
        this.e.setSpeed(f);
    }

    public void setTextDelegate(r1g r1gVar) {
        this.e.setTextDelegate(r1gVar);
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        xa9 xa9Var;
        if (!this.F && drawable == (xa9Var = this.e) && xa9Var.isAnimating()) {
            pauseAnimation();
        } else if (!this.F && (drawable instanceof xa9)) {
            xa9 xa9Var2 = (xa9) drawable;
            if (xa9Var2.isAnimating()) {
                xa9Var2.pauseAnimation();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    @l1b
    public Bitmap updateBitmap(String str, @l1b Bitmap bitmap) {
        return this.e.updateBitmap(str, bitmap);
    }

    public <T> void addValueCallback(ne8 ne8Var, T t, vwe<T> vweVar) {
        this.e.addValueCallback(ne8Var, t, new b(vweVar));
    }

    public void setAnimationFromJson(String str, @l1b String str2) {
        setAnimation(new ByteArrayInputStream(str.getBytes()), str2);
    }

    public void setMaxFrame(String str) {
        this.e.setMaxFrame(str);
    }

    public void setMinAndMaxFrame(String str, String str2, boolean z) {
        this.e.setMinAndMaxFrame(str, str2, z);
    }

    public void setMinFrame(String str) {
        this.e.setMinFrame(str);
    }

    public void setMinAndMaxFrame(int i, int i2) {
        this.e.setMinAndMaxFrame(i, i2);
    }

    public void setAnimation(String str) {
        this.f = str;
        this.C = 0;
        setCompositionTask(fromAssets(str));
    }

    public void setAnimationFromUrl(String str, @l1b String str2) {
        setCompositionTask(fa9.fromUrl(getContext(), str, str2));
    }

    public void setAnimation(InputStream inputStream, @l1b String str) {
        setCompositionTask(fa9.fromJsonInputStream(inputStream, str));
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new fb9() { // from class: o99
            @Override // defpackage.fb9
            public final void onResult(Object obj) {
                this.a.setComposition((s99) obj);
            }
        };
        this.b = new a();
        this.d = 0;
        this.e = new xa9();
        this.F = false;
        this.H = false;
        this.L = true;
        this.M = new HashSet();
        this.N = new HashSet();
        init(attributeSet, R.attr.lottieAnimationViewStyle);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new fb9() { // from class: o99
            @Override // defpackage.fb9
            public final void onResult(Object obj) {
                this.a.setComposition((s99) obj);
            }
        };
        this.b = new a();
        this.d = 0;
        this.e = new xa9();
        this.F = false;
        this.H = false;
        this.L = true;
        this.M = new HashSet();
        this.N = new HashSet();
        init(attributeSet, i);
    }
}
