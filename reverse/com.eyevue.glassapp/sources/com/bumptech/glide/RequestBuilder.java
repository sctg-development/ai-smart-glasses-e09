package com.bumptech.glide;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.bumptech.glide.request.RequestOptions;
import defpackage.ajh;
import defpackage.cs0;
import defpackage.cx4;
import defpackage.hag;
import defpackage.i7d;
import defpackage.jld;
import defpackage.jp6;
import defpackage.kxf;
import defpackage.kya;
import defpackage.l1b;
import defpackage.msc;
import defpackage.nga;
import defpackage.nrf;
import defpackage.p05;
import defpackage.q74;
import defpackage.qld;
import defpackage.tld;
import defpackage.tog;
import defpackage.tu;
import defpackage.ui4;
import defpackage.vv1;
import defpackage.xld;
import defpackage.z1f;
import defpackage.z8h;
import defpackage.zld;
import defpackage.zpc;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public class RequestBuilder<TranscodeType> extends cs0<RequestBuilder<TranscodeType>> implements Cloneable, nga<RequestBuilder<TranscodeType>> {
    public static final RequestOptions Y1 = new RequestOptions().diskCacheStrategy(q74.c).priority(Priority.LOW).skipMemoryCache(true);
    public final Context K1;
    public final zld L1;
    public final Class<TranscodeType> M1;
    public final com.bumptech.glide.a N1;
    public final c O1;

    @kya
    public tog<?, ? super TranscodeType> P1;

    @l1b
    public Object Q1;

    @l1b
    public List<xld<TranscodeType>> R1;

    @l1b
    public RequestBuilder<TranscodeType> S1;

    @l1b
    public RequestBuilder<TranscodeType> T1;

    @l1b
    public Float U1;
    public boolean V1;
    public boolean W1;
    public boolean X1;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[Priority.values().length];
            b = iArr;
            try {
                iArr[Priority.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[Priority.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[Priority.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[Priority.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    @nrf({"CheckResult"})
    public RequestBuilder(@kya com.bumptech.glide.a aVar, zld zldVar, Class<TranscodeType> cls, Context context) {
        this.V1 = true;
        this.N1 = aVar;
        this.L1 = zldVar;
        this.M1 = cls;
        this.K1 = context;
        this.P1 = zldVar.c(cls);
        this.O1 = aVar.b();
        initRequestListeners(zldVar.a());
        apply((cs0<?>) zldVar.b());
    }

    private jld buildRequest(kxf<TranscodeType> kxfVar, @l1b xld<TranscodeType> xldVar, cs0<?> cs0Var, Executor executor) {
        return buildRequestRecursive(new Object(), kxfVar, xldVar, null, this.P1, cs0Var.getPriority(), cs0Var.getOverrideWidth(), cs0Var.getOverrideHeight(), cs0Var, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private jld buildRequestRecursive(Object obj, kxf<TranscodeType> kxfVar, @l1b xld<TranscodeType> xldVar, @l1b qld qldVar, tog<?, ? super TranscodeType> togVar, Priority priority, int i, int i2, cs0<?> cs0Var, Executor executor) {
        qld qldVar2;
        qld cx4Var;
        if (this.T1 != null) {
            cx4Var = new cx4(obj, qldVar);
            qldVar2 = cx4Var;
        } else {
            qldVar2 = null;
            cx4Var = qldVar;
        }
        jld jldVarBuildThumbnailRequestRecursive = buildThumbnailRequestRecursive(obj, kxfVar, xldVar, cx4Var, togVar, priority, i, i2, cs0Var, executor);
        if (qldVar2 == null) {
            return jldVarBuildThumbnailRequestRecursive;
        }
        int overrideWidth = this.T1.getOverrideWidth();
        int overrideHeight = this.T1.getOverrideHeight();
        if (z8h.isValidDimensions(i, i2) && !this.T1.isValidOverride()) {
            overrideWidth = cs0Var.getOverrideWidth();
            overrideHeight = cs0Var.getOverrideHeight();
        }
        RequestBuilder<TranscodeType> requestBuilder = this.T1;
        cx4 cx4Var2 = qldVar2;
        cx4Var2.setRequests(jldVarBuildThumbnailRequestRecursive, requestBuilder.buildRequestRecursive(obj, kxfVar, xldVar, cx4Var2, requestBuilder.P1, requestBuilder.getPriority(), overrideWidth, overrideHeight, this.T1, executor));
        return cx4Var2;
    }

    private jld buildThumbnailRequestRecursive(Object obj, kxf<TranscodeType> kxfVar, xld<TranscodeType> xldVar, @l1b qld qldVar, tog<?, ? super TranscodeType> togVar, Priority priority, int i, int i2, cs0<?> cs0Var, Executor executor) {
        RequestBuilder<TranscodeType> requestBuilder = this.S1;
        if (requestBuilder == null) {
            if (this.U1 == null) {
                return obtainRequest(obj, kxfVar, xldVar, cs0Var, qldVar, togVar, priority, i, i2, executor);
            }
            hag hagVar = new hag(obj, qldVar);
            hagVar.setRequests(obtainRequest(obj, kxfVar, xldVar, cs0Var, hagVar, togVar, priority, i, i2, executor), obtainRequest(obj, kxfVar, xldVar, cs0Var.mo1047clone().sizeMultiplier(this.U1.floatValue()), hagVar, togVar, getThumbnailPriority(priority), i, i2, executor));
            return hagVar;
        }
        if (this.X1) {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        }
        tog<?, ? super TranscodeType> togVar2 = requestBuilder.V1 ? togVar : requestBuilder.P1;
        Priority priority2 = requestBuilder.isPrioritySet() ? this.S1.getPriority() : getThumbnailPriority(priority);
        int overrideWidth = this.S1.getOverrideWidth();
        int overrideHeight = this.S1.getOverrideHeight();
        if (z8h.isValidDimensions(i, i2) && !this.S1.isValidOverride()) {
            overrideWidth = cs0Var.getOverrideWidth();
            overrideHeight = cs0Var.getOverrideHeight();
        }
        hag hagVar2 = new hag(obj, qldVar);
        jld jldVarObtainRequest = obtainRequest(obj, kxfVar, xldVar, cs0Var, hagVar2, togVar, priority, i, i2, executor);
        this.X1 = true;
        RequestBuilder<TranscodeType> requestBuilder2 = this.S1;
        jld jldVarBuildRequestRecursive = requestBuilder2.buildRequestRecursive(obj, kxfVar, xldVar, hagVar2, togVar2, priority2, overrideWidth, overrideHeight, requestBuilder2, executor);
        this.X1 = false;
        hagVar2.setRequests(jldVarObtainRequest, jldVarBuildRequestRecursive);
        return hagVar2;
    }

    private RequestBuilder<TranscodeType> cloneWithNullErrorAndThumbnail() {
        return mo1047clone().error((RequestBuilder) null).thumbnail((RequestBuilder) null);
    }

    @kya
    private Priority getThumbnailPriority(@kya Priority priority) {
        int i = a.b[priority.ordinal()];
        if (i == 1) {
            return Priority.NORMAL;
        }
        if (i == 2) {
            return Priority.HIGH;
        }
        if (i == 3 || i == 4) {
            return Priority.IMMEDIATE;
        }
        throw new IllegalArgumentException("unknown priority: " + getPriority());
    }

    @nrf({"CheckResult"})
    private void initRequestListeners(List<xld<Object>> list) {
        Iterator<xld<Object>> it = list.iterator();
        while (it.hasNext()) {
            addListener((xld) it.next());
        }
    }

    private boolean isSkipMemoryCacheWithCompletePreviousRequest(cs0<?> cs0Var, jld jldVar) {
        return !cs0Var.isMemoryCacheable() && jldVar.isComplete();
    }

    @kya
    private RequestBuilder<TranscodeType> loadGeneric(@l1b Object obj) {
        if (a()) {
            return mo1047clone().loadGeneric(obj);
        }
        this.Q1 = obj;
        this.W1 = true;
        return d();
    }

    private jld obtainRequest(Object obj, kxf<TranscodeType> kxfVar, xld<TranscodeType> xldVar, cs0<?> cs0Var, qld qldVar, tog<?, ? super TranscodeType> togVar, Priority priority, int i, int i2, Executor executor) {
        Context context = this.K1;
        c cVar = this.O1;
        return z1f.obtain(context, cVar, obj, this.Q1, this.M1, cs0Var, i, i2, priority, kxfVar, xldVar, this.R1, qldVar, cVar.getEngine(), togVar.a(), executor);
    }

    @vv1
    @kya
    public RequestBuilder<TranscodeType> addListener(@l1b xld<TranscodeType> xldVar) {
        if (a()) {
            return mo1047clone().addListener(xldVar);
        }
        if (xldVar != null) {
            if (this.R1 == null) {
                this.R1 = new ArrayList();
            }
            this.R1.add(xldVar);
        }
        return d();
    }

    @Override // defpackage.cs0
    @vv1
    @kya
    public /* bridge */ /* synthetic */ cs0 apply(@kya cs0 cs0Var) {
        return apply((cs0<?>) cs0Var);
    }

    @vv1
    @Deprecated
    public <Y extends kxf<File>> Y downloadOnly(@kya Y y) {
        return (Y) h().into(y);
    }

    @kya
    public RequestBuilder<TranscodeType> error(@l1b RequestBuilder<TranscodeType> requestBuilder) {
        if (a()) {
            return mo1047clone().error((RequestBuilder) requestBuilder);
        }
        this.T1 = requestBuilder;
        return d();
    }

    @vv1
    @kya
    public RequestBuilder<File> h() {
        return new RequestBuilder(File.class, this).apply((cs0<?>) Y1);
    }

    @kya
    public <Y extends kxf<TranscodeType>> Y i(@kya Y y, @l1b xld<TranscodeType> xldVar, Executor executor) {
        return (Y) into(y, xldVar, this, executor);
    }

    @kya
    public <Y extends kxf<TranscodeType>> Y into(@kya Y y) {
        return (Y) i(y, null, p05.mainThreadExecutor());
    }

    @vv1
    @kya
    public RequestBuilder<TranscodeType> listener(@l1b xld<TranscodeType> xldVar) {
        if (a()) {
            return mo1047clone().listener(xldVar);
        }
        this.R1 = null;
        return addListener(xldVar);
    }

    @kya
    public kxf<TranscodeType> preload(int i, int i2) {
        return into(msc.obtain(this.L1, i, i2));
    }

    @kya
    public jp6<TranscodeType> submit() {
        return submit(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @vv1
    @kya
    public RequestBuilder<TranscodeType> thumbnail(@l1b RequestBuilder<TranscodeType> requestBuilder) {
        if (a()) {
            return mo1047clone().thumbnail(requestBuilder);
        }
        this.S1 = requestBuilder;
        return d();
    }

    @vv1
    @kya
    public RequestBuilder<TranscodeType> transition(@kya tog<?, ? super TranscodeType> togVar) {
        if (a()) {
            return mo1047clone().transition(togVar);
        }
        this.P1 = (tog) zpc.checkNotNull(togVar);
        this.V1 = false;
        return d();
    }

    private <Y extends kxf<TranscodeType>> Y into(@kya Y y, @l1b xld<TranscodeType> xldVar, cs0<?> cs0Var, Executor executor) {
        zpc.checkNotNull(y);
        if (!this.W1) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        jld jldVarBuildRequest = buildRequest(y, xldVar, cs0Var, executor);
        jld request = y.getRequest();
        if (jldVarBuildRequest.isEquivalentTo(request) && !isSkipMemoryCacheWithCompletePreviousRequest(cs0Var, request)) {
            if (!((jld) zpc.checkNotNull(request)).isRunning()) {
                request.begin();
            }
            return y;
        }
        this.L1.clear((kxf<?>) y);
        y.setRequest(jldVarBuildRequest);
        this.L1.e(y, jldVarBuildRequest);
        return y;
    }

    @Override // defpackage.cs0
    @vv1
    @kya
    public RequestBuilder<TranscodeType> apply(@kya cs0<?> cs0Var) {
        zpc.checkNotNull(cs0Var);
        return (RequestBuilder) super.apply(cs0Var);
    }

    @vv1
    @Deprecated
    public jp6<File> downloadOnly(int i, int i2) {
        return h().submit(i, i2);
    }

    @kya
    public jp6<TranscodeType> submit(int i, int i2) {
        tld tldVar = new tld(i, i2);
        return (jp6) i(tldVar, tldVar, p05.directExecutor());
    }

    @Override // defpackage.cs0
    @vv1
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public RequestBuilder<TranscodeType> mo1047clone() {
        RequestBuilder<TranscodeType> requestBuilder = (RequestBuilder) super.mo1047clone();
        requestBuilder.P1 = requestBuilder.P1.clone();
        if (requestBuilder.R1 != null) {
            requestBuilder.R1 = new ArrayList(requestBuilder.R1);
        }
        RequestBuilder<TranscodeType> requestBuilder2 = requestBuilder.S1;
        if (requestBuilder2 != null) {
            requestBuilder.S1 = requestBuilder2.mo1047clone();
        }
        RequestBuilder<TranscodeType> requestBuilder3 = requestBuilder.T1;
        if (requestBuilder3 != null) {
            requestBuilder.T1 = requestBuilder3.mo1047clone();
        }
        return requestBuilder;
    }

    @kya
    public kxf<TranscodeType> preload() {
        return preload(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @vv1
    @kya
    public RequestBuilder<TranscodeType> error(Object obj) {
        if (obj == null) {
            return error((RequestBuilder) null);
        }
        return error((RequestBuilder) cloneWithNullErrorAndThumbnail().load(obj));
    }

    @vv1
    @kya
    public RequestBuilder<TranscodeType> thumbnail(@l1b RequestBuilder<TranscodeType>... requestBuilderArr) {
        if (requestBuilderArr != null && requestBuilderArr.length != 0) {
            return thumbnail(Arrays.asList(requestBuilderArr));
        }
        return thumbnail((RequestBuilder) null);
    }

    @vv1
    @kya
    public RequestBuilder<TranscodeType> thumbnail(@l1b List<RequestBuilder<TranscodeType>> list) {
        RequestBuilder<TranscodeType> requestBuilderThumbnail = null;
        if (list != null && !list.isEmpty()) {
            for (int size = list.size() - 1; size >= 0; size--) {
                RequestBuilder<TranscodeType> requestBuilder = list.get(size);
                if (requestBuilder != null) {
                    requestBuilderThumbnail = requestBuilderThumbnail == null ? requestBuilder : requestBuilder.thumbnail(requestBuilderThumbnail);
                }
            }
            return thumbnail(requestBuilderThumbnail);
        }
        return thumbnail((RequestBuilder) null);
    }

    @Override // defpackage.nga
    @vv1
    @kya
    public RequestBuilder<TranscodeType> load(@l1b Object obj) {
        return loadGeneric(obj);
    }

    @nrf({"CheckResult"})
    public RequestBuilder(Class<TranscodeType> cls, RequestBuilder<?> requestBuilder) {
        this(requestBuilder.N1, requestBuilder.L1, cls, requestBuilder.K1);
        this.Q1 = requestBuilder.Q1;
        this.W1 = requestBuilder.W1;
        apply((cs0<?>) requestBuilder);
    }

    @Override // defpackage.nga
    @vv1
    @kya
    public RequestBuilder<TranscodeType> load(@l1b Bitmap bitmap) {
        return loadGeneric(bitmap).apply((cs0<?>) RequestOptions.diskCacheStrategyOf(q74.b));
    }

    @Override // defpackage.nga
    @vv1
    @kya
    public RequestBuilder<TranscodeType> load(@l1b Drawable drawable) {
        return loadGeneric(drawable).apply((cs0<?>) RequestOptions.diskCacheStrategyOf(q74.b));
    }

    @Override // defpackage.nga
    @vv1
    @kya
    public RequestBuilder<TranscodeType> load(@l1b String str) {
        return loadGeneric(str);
    }

    @kya
    public ajh<ImageView, TranscodeType> into(@kya ImageView imageView) {
        cs0 cs0VarOptionalCenterCrop;
        z8h.assertMainThread();
        zpc.checkNotNull(imageView);
        if (!isTransformationSet() && isTransformationAllowed() && imageView.getScaleType() != null) {
            switch (a.a[imageView.getScaleType().ordinal()]) {
                case 1:
                    cs0VarOptionalCenterCrop = mo1047clone().optionalCenterCrop();
                    break;
                case 2:
                    cs0VarOptionalCenterCrop = mo1047clone().optionalCenterInside();
                    break;
                case 3:
                case 4:
                case 5:
                    cs0VarOptionalCenterCrop = mo1047clone().optionalFitCenter();
                    break;
                case 6:
                    cs0VarOptionalCenterCrop = mo1047clone().optionalCenterInside();
                    break;
                default:
                    cs0VarOptionalCenterCrop = this;
                    break;
            }
        } else {
            cs0VarOptionalCenterCrop = this;
        }
        return (ajh) into(this.O1.buildImageViewTarget(imageView, this.M1), null, cs0VarOptionalCenterCrop, p05.mainThreadExecutor());
    }

    @Override // defpackage.nga
    @vv1
    @kya
    public RequestBuilder<TranscodeType> load(@l1b Uri uri) {
        return loadGeneric(uri);
    }

    @vv1
    @kya
    @Deprecated
    public RequestBuilder<TranscodeType> thumbnail(float f) {
        if (a()) {
            return mo1047clone().thumbnail(f);
        }
        if (f >= 0.0f && f <= 1.0f) {
            this.U1 = Float.valueOf(f);
            return d();
        }
        throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
    }

    @Override // defpackage.nga
    @vv1
    @kya
    public RequestBuilder<TranscodeType> load(@l1b File file) {
        return loadGeneric(file);
    }

    @Override // defpackage.nga
    @vv1
    @kya
    public RequestBuilder<TranscodeType> load(@i7d @l1b @ui4 Integer num) {
        return loadGeneric(num).apply((cs0<?>) RequestOptions.signatureOf(tu.obtain(this.K1)));
    }

    @Override // defpackage.nga
    @vv1
    @Deprecated
    public RequestBuilder<TranscodeType> load(@l1b URL url) {
        return loadGeneric(url);
    }

    @Override // defpackage.nga
    @vv1
    @kya
    public RequestBuilder<TranscodeType> load(@l1b byte[] bArr) {
        RequestBuilder<TranscodeType> requestBuilderLoadGeneric = loadGeneric(bArr);
        if (!requestBuilderLoadGeneric.isDiskCacheStrategySet()) {
            requestBuilderLoadGeneric = requestBuilderLoadGeneric.apply((cs0<?>) RequestOptions.diskCacheStrategyOf(q74.b));
        }
        return !requestBuilderLoadGeneric.isSkipMemoryCacheSet() ? requestBuilderLoadGeneric.apply((cs0<?>) RequestOptions.skipMemoryCacheOf(true)) : requestBuilderLoadGeneric;
    }

    @Deprecated
    public jp6<TranscodeType> into(int i, int i2) {
        return submit(i, i2);
    }
}
