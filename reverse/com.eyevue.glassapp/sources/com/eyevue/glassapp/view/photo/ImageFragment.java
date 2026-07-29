package com.eyevue.glassapp.view.photo;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.RequestBuilder;
import com.eyevue.common.R;
import com.eyevue.glassapp.utils.photo.AutoImageEnhancer;
import com.eyevue.glassapp.utils.photo.PermissionUtils;
import com.eyevue.glassapp.utils.photo.StyleFilterUtil;
import com.eyevue.glassapp.view.photo.ImageFragment;
import com.watchfun.base.BaseFragment;
import defpackage.ddf;
import defpackage.dm6;
import defpackage.dza;
import defpackage.ekh;
import defpackage.fb1;
import defpackage.fkh;
import defpackage.g32;
import defpackage.g84;
import defpackage.gdd;
import defpackage.gm6;
import defpackage.h3b;
import defpackage.j38;
import defpackage.k1b;
import defpackage.kd3;
import defpackage.kk8;
import defpackage.ks8;
import defpackage.lb8;
import defpackage.mcc;
import defpackage.mf1;
import defpackage.mm8;
import defpackage.nj5;
import defpackage.nrf;
import defpackage.of1;
import defpackage.oi6;
import defpackage.oo3;
import defpackage.opd;
import defpackage.oy8;
import defpackage.p9f;
import defpackage.pc3;
import defpackage.q74;
import defpackage.qfh;
import defpackage.qw3;
import defpackage.r13;
import defpackage.si3;
import defpackage.t08;
import defpackage.t82;
import defpackage.u1h;
import defpackage.ulf;
import defpackage.uy2;
import defpackage.w08;
import defpackage.wd9;
import defpackage.wdg;
import defpackage.wm6;
import defpackage.yrf;
import defpackage.zlf;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes4.dex */
@p9f({"SMAP\nImageFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageFragment.kt\ncom/eyevue/glassapp/view/photo/ImageFragment\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1336:1\n29#2:1337\n1755#3,3:1338\n1863#3,2:1348\n1872#3,3:1350\n1872#3,3:1353\n1863#3,2:1356\n1863#3,2:1372\n254#4:1341\n256#4,2:1342\n256#4,2:1344\n256#4,2:1346\n256#4,2:1358\n256#4,2:1360\n256#4,2:1362\n256#4,2:1364\n256#4,2:1366\n256#4,2:1368\n256#4,2:1370\n256#4,2:1374\n256#4,2:1376\n256#4,2:1378\n256#4,2:1380\n256#4,2:1382\n256#4,2:1384\n256#4,2:1386\n256#4,2:1388\n256#4,2:1390\n256#4,2:1392\n256#4,2:1394\n256#4,2:1396\n256#4,2:1398\n254#4:1400\n254#4:1401\n254#4:1402\n256#4,2:1403\n256#4,2:1405\n256#4,2:1407\n256#4,2:1409\n256#4,2:1411\n256#4,2:1413\n256#4,2:1415\n256#4,2:1417\n256#4,2:1419\n256#4,2:1421\n256#4,2:1423\n256#4,2:1425\n256#4,2:1427\n256#4,2:1429\n256#4,2:1431\n256#4,2:1433\n256#4,2:1435\n256#4,2:1437\n256#4,2:1439\n254#4:1441\n256#4,2:1442\n256#4,2:1444\n256#4,2:1446\n256#4,2:1448\n254#4:1450\n256#4,2:1451\n256#4,2:1453\n256#4,2:1455\n256#4,2:1457\n256#4,2:1459\n254#4:1461\n256#4,2:1462\n256#4,2:1464\n256#4,2:1466\n256#4,2:1468\n256#4,2:1470\n256#4,2:1472\n256#4,2:1474\n256#4,2:1476\n256#4,2:1478\n256#4,2:1480\n256#4,2:1482\n256#4,2:1484\n256#4,2:1486\n256#4,2:1488\n256#4,2:1490\n256#4,2:1492\n256#4,2:1494\n256#4,2:1496\n256#4,2:1498\n256#4,2:1500\n256#4,2:1502\n256#4,2:1504\n256#4,2:1506\n256#4,2:1508\n256#4,2:1510\n256#4,2:1512\n256#4,2:1514\n256#4,2:1516\n256#4,2:1518\n256#4,2:1520\n256#4,2:1522\n256#4,2:1524\n256#4,2:1526\n256#4,2:1528\n256#4,2:1530\n256#4,2:1532\n256#4,2:1534\n256#4,2:1536\n256#4,2:1538\n256#4,2:1540\n256#4,2:1542\n256#4,2:1544\n256#4,2:1546\n256#4,2:1548\n256#4,2:1550\n256#4,2:1552\n256#4,2:1554\n256#4,2:1556\n256#4,2:1558\n256#4,2:1560\n256#4,2:1562\n256#4,2:1564\n256#4,2:1566\n256#4,2:1568\n256#4,2:1570\n256#4,2:1572\n256#4,2:1574\n256#4,2:1576\n256#4,2:1578\n*S KotlinDebug\n*F\n+ 1 ImageFragment.kt\ncom/eyevue/glassapp/view/photo/ImageFragment\n*L\n146#1:1337\n155#1:1338,3\n931#1:1348,2\n948#1:1350,3\n971#1:1353,3\n1012#1:1356,2\n1155#1:1372,2\n162#1:1341\n266#1:1342,2\n276#1:1344,2\n280#1:1346,2\n1055#1:1358,2\n1056#1:1360,2\n1058#1:1362,2\n1094#1:1364,2\n1095#1:1366,2\n1112#1:1368,2\n1113#1:1370,2\n1182#1:1374,2\n1183#1:1376,2\n1184#1:1378,2\n1185#1:1380,2\n1186#1:1382,2\n1187#1:1384,2\n1199#1:1386,2\n1207#1:1388,2\n1213#1:1390,2\n1219#1:1392,2\n1225#1:1394,2\n1231#1:1396,2\n1269#1:1398,2\n179#1:1400\n196#1:1401\n230#1:1402\n234#1:1403,2\n235#1:1405,2\n236#1:1407,2\n237#1:1409,2\n296#1:1411,2\n298#1:1413,2\n299#1:1415,2\n300#1:1417,2\n301#1:1419,2\n309#1:1421,2\n311#1:1423,2\n312#1:1425,2\n313#1:1427,2\n314#1:1429,2\n367#1:1431,2\n369#1:1433,2\n370#1:1435,2\n371#1:1437,2\n372#1:1439,2\n390#1:1441\n398#1:1442,2\n399#1:1444,2\n400#1:1446,2\n403#1:1448,2\n408#1:1450\n430#1:1451,2\n431#1:1453,2\n433#1:1455,2\n434#1:1457,2\n435#1:1459,2\n440#1:1461\n448#1:1462,2\n449#1:1464,2\n450#1:1466,2\n460#1:1468,2\n461#1:1470,2\n474#1:1472,2\n493#1:1474,2\n494#1:1476,2\n496#1:1478,2\n510#1:1480,2\n511#1:1482,2\n579#1:1484,2\n580#1:1486,2\n581#1:1488,2\n582#1:1490,2\n587#1:1492,2\n588#1:1494,2\n589#1:1496,2\n590#1:1498,2\n595#1:1500,2\n596#1:1502,2\n597#1:1504,2\n598#1:1506,2\n605#1:1508,2\n606#1:1510,2\n610#1:1512,2\n611#1:1514,2\n627#1:1516,2\n628#1:1518,2\n629#1:1520,2\n631#1:1522,2\n632#1:1524,2\n638#1:1526,2\n639#1:1528,2\n640#1:1530,2\n642#1:1532,2\n643#1:1534,2\n659#1:1536,2\n660#1:1538,2\n662#1:1540,2\n663#1:1542,2\n664#1:1544,2\n862#1:1546,2\n863#1:1548,2\n864#1:1550,2\n869#1:1552,2\n870#1:1554,2\n871#1:1556,2\n877#1:1558,2\n878#1:1560,2\n879#1:1562,2\n1240#1:1564,2\n1241#1:1566,2\n1245#1:1568,2\n1246#1:1570,2\n1256#1:1572,2\n1257#1:1574,2\n1261#1:1576,2\n1262#1:1578,2\n*E\n"})
@ddf(parameters = 0)
public final class ImageFragment extends BaseMediaFragment<oi6> {

    @dza
    public static final a t1 = new a(null);
    public static final int u1 = 8;

    @k1b
    public kd3 F;

    @k1b
    public Bitmap L;
    public ekh M;
    public fkh N;
    public boolean Q;
    public boolean X;
    public int Z;

    @k1b
    public Bitmap h1;
    public boolean o1;

    @k1b
    public AutoImageEnhancer.EnhancementParams q1;

    @dza
    public final String C = "ImageFragment";

    @dza
    public final kk8 H = mm8.lazy(new dm6() { // from class: ai7
        @Override // defpackage.dm6
        public final Object invoke() {
            return ImageFragment.mLoadingDialog_delegate$lambda$0(this.a);
        }
    });

    @dza
    public Matrix Y = new Matrix();

    @dza
    public final kk8 g1 = mm8.lazy(new dm6() { // from class: ci7
        @Override // defpackage.dm6
        public final Object invoke() {
            return ImageFragment.mStyleFilterUtil_delegate$lambda$1(this.a);
        }
    });

    @dza
    public final Map<String, Bitmap> i1 = new LinkedHashMap();

    @dza
    public final kk8 j1 = mm8.lazy(new dm6() { // from class: di7
        @Override // defpackage.dm6
        public final Object invoke() {
            return ImageFragment.mStyleFilterNameList_delegate$lambda$2(this.a);
        }
    });

    @dza
    public final List<String> k1 = t82.listOf((Object[]) new String[]{"", "lut/Siln.cube", "lut/Cyanate.cube", "lut/Mist.cube", "lut/Lux.cube", "lut/Frost.cube", "lut/Azure.cube", "lut/Polar.cube"});
    public int l1 = -1;

    @dza
    public String m1 = "";

    @dza
    public final List<j38> n1 = new ArrayList();
    public int p1 = -1;

    @dza
    @nrf({"ClickableViewAccessibility"})
    public final View.OnTouchListener r1 = new View.OnTouchListener() { // from class: ei7
        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            return ImageFragment.onTouchListener$lambda$66(this.a, view, motionEvent);
        }
    };

    @dza
    @nrf({"ClickableViewAccessibility"})
    public final View.OnTouchListener s1 = new View.OnTouchListener() { // from class: fi7
        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            return ImageFragment.onFilterTouchListener$lambda$67(this.a, view, motionEvent);
        }
    };

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @lb8
        @dza
        public final ImageFragment newInstance(@dza String str, int i) {
            t08.checkNotNullParameter(str, "fileName");
            Bundle bundle = new Bundle();
            bundle.putString("url", str);
            bundle.putInt(com.eyevue.glassapp.view.photo.a.r, i);
            ImageFragment imageFragment = new ImageFragment();
            imageFragment.setArguments(bundle);
            return imageFragment;
        }

        private a() {
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[AdvancedPhotoView.a.values().length];
            try {
                iArr[AdvancedPhotoView.a.ORIGINAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdvancedPhotoView.a.FREE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AdvancedPhotoView.a.RATIO_1_1.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AdvancedPhotoView.a.RATIO_2_3.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AdvancedPhotoView.a.RATIO_3_2.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AdvancedPhotoView.a.RATIO_3_4.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AdvancedPhotoView.a.RATIO_4_3.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[AdvancedPhotoView.a.RATIO_9_16.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[AdvancedPhotoView.a.RATIO_16_9.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            a = iArr;
        }
    }

    @si3(c = "com.eyevue.glassapp.view.photo.ImageFragment$initOperationListener$3$1$1", f = "ImageFragment.kt", i = {}, l = {358, 362}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ gdd.h<File> c;

        @si3(c = "com.eyevue.glassapp.view.photo.ImageFragment$initOperationListener$3$1$1$1", f = "ImageFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ ImageFragment b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ImageFragment imageFragment, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.b = imageFragment;
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                return new a(this.b, uy2Var);
            }

            @Override // defpackage.wm6
            public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
                return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                w08.getCOROUTINE_SUSPENDED();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
                com.bumptech.glide.a.get(this.b.requireContext()).clearMemory();
                return u1h.a;
            }
        }

        @si3(c = "com.eyevue.glassapp.view.photo.ImageFragment$initOperationListener$3$1$1$2", f = "ImageFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ ImageFragment b;
            public final /* synthetic */ gdd.h<File> c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(ImageFragment imageFragment, gdd.h<File> hVar, uy2<? super b> uy2Var) {
                super(2, uy2Var);
                this.b = imageFragment;
                this.c = hVar;
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                return new b(this.b, this.c, uy2Var);
            }

            @Override // defpackage.wm6
            public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
                return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                w08.getCOROUTINE_SUSPENDED();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
                ImageFragment imageFragment = this.b;
                String path = this.c.a.getPath();
                t08.checkNotNullExpressionValue(path, "getPath(...)");
                imageFragment.updateMedia(path);
                return u1h.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(gdd.h<File> hVar, uy2<? super c> uy2Var) {
            super(2, uy2Var);
            this.c = hVar;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            return ImageFragment.this.new c(this.c, uy2Var);
        }

        @Override // defpackage.wm6
        public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
            return ((c) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i != 0) {
                if (i == 1) {
                    opd.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                return u1h.a;
            }
            opd.throwOnFailure(obj);
            wd9 main = g84.getMain();
            a aVar = new a(ImageFragment.this, null);
            this.a = 1;
            if (mf1.withContext(main, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            com.bumptech.glide.a.get(ImageFragment.this.requireContext()).clearDiskCache();
            wd9 main2 = g84.getMain();
            b bVar = new b(ImageFragment.this, this.c, null);
            this.a = 2;
            if (mf1.withContext(main2, bVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return u1h.a;
        }
    }

    @si3(c = "com.eyevue.glassapp.view.photo.ImageFragment$initOperationListener$35$1$1", f = "ImageFragment.kt", i = {0}, l = {894}, m = "invokeSuspend", n = {"currentFile"}, s = {"L$0"})
    public static final class d extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public Object a;
        public int b;

        @p9f({"SMAP\nImageFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageFragment.kt\ncom/eyevue/glassapp/view/photo/ImageFragment$initOperationListener$35$1$1$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1336:1\n256#2,2:1337\n256#2,2:1339\n256#2,2:1341\n256#2,2:1343\n256#2,2:1345\n256#2,2:1347\n*S KotlinDebug\n*F\n+ 1 ImageFragment.kt\ncom/eyevue/glassapp/view/photo/ImageFragment$initOperationListener$35$1$1$1\n*L\n898#1:1337,2\n900#1:1339,2\n902#1:1341,2\n903#1:1343,2\n904#1:1345,2\n905#1:1347,2\n*E\n"})
        @si3(c = "com.eyevue.glassapp.view.photo.ImageFragment$initOperationListener$35$1$1$1", f = "ImageFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ ImageFragment b;
            public final /* synthetic */ File c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ImageFragment imageFragment, File file, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.b = imageFragment;
                this.c = file;
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                return new a(this.b, this.c, uy2Var);
            }

            @Override // defpackage.wm6
            public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
                return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                w08.getCOROUTINE_SUSPENDED();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
                com.bumptech.glide.a.with(this.b.requireContext()).clear(((oi6) ((BaseFragment) this.b).binding).H);
                ImageFragment imageFragment = this.b;
                String path = this.c.getPath();
                t08.checkNotNullExpressionValue(path, "getPath(...)");
                imageFragment.updateMedia(path);
                fkh fkhVar = this.b.N;
                fkh fkhVar2 = null;
                if (fkhVar == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                    fkhVar = null;
                }
                fkhVar.N.setVisibility(0);
                fkh fkhVar3 = this.b.N;
                if (fkhVar3 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                    fkhVar3 = null;
                }
                CardView cardView = fkhVar3.M;
                t08.checkNotNullExpressionValue(cardView, "cvRecover");
                cardView.setVisibility(8);
                this.b.resetAllImageOperation();
                fkh fkhVar4 = this.b.N;
                if (fkhVar4 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                    fkhVar4 = null;
                }
                ConstraintLayout constraintLayout = fkhVar4.L;
                t08.checkNotNullExpressionValue(constraintLayout, "clTopOpera");
                constraintLayout.setVisibility(8);
                fkh fkhVar5 = this.b.N;
                if (fkhVar5 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                    fkhVar5 = null;
                }
                fkhVar5.L1.clearAnimation();
                fkh fkhVar6 = this.b.N;
                if (fkhVar6 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                } else {
                    fkhVar2 = fkhVar6;
                }
                LinearLayout linearLayout = fkhVar2.L1;
                t08.checkNotNullExpressionValue(linearLayout, "llImageEdit");
                linearLayout.setVisibility(8);
                qfh qfhVar = ((BaseFragment) this.b).binding;
                t08.checkNotNull(qfhVar);
                LinearLayout linearLayout2 = ((oi6) qfhVar).C;
                t08.checkNotNullExpressionValue(linearLayout2, "llImageControl");
                linearLayout2.setVisibility(0);
                qfh qfhVar2 = ((BaseFragment) this.b).binding;
                t08.checkNotNull(qfhVar2);
                ImageView imageView = ((oi6) qfhVar2).c;
                t08.checkNotNullExpressionValue(imageView, "btnImgDownload");
                imageView.setVisibility(0);
                qfh qfhVar3 = ((BaseFragment) this.b).binding;
                t08.checkNotNull(qfhVar3);
                LinearLayout linearLayout3 = ((oi6) qfhVar3).F;
                t08.checkNotNullExpressionValue(linearLayout3, "llTop");
                linearLayout3.setVisibility(0);
                this.b.resetPhotoViewSize(false);
                this.b.sendViewPagerScrollEnable(true);
                return u1h.a;
            }
        }

        public d(uy2<? super d> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            return ImageFragment.this.new d(uy2Var);
        }

        @Override // defpackage.wm6
        public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
            return ((d) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            File file;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.b;
            if (i == 0) {
                opd.throwOnFailure(obj);
                File file2 = new File(ImageFragment.this.c.getPath());
                String path = file2.getPath();
                t08.checkNotNullExpressionValue(path, "getPath(...)");
                File file3 = new File(ulf.replace$default(ulf.replace$default(path, "edit_", "", false, 4, (Object) null), "_filter", "", false, 4, (Object) null));
                wd9 main = g84.getMain();
                a aVar = new a(ImageFragment.this, file3, null);
                this.a = file2;
                this.b = 1;
                if (mf1.withContext(main, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                file = file2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                file = (File) this.a;
                opd.throwOnFailure(obj);
            }
            file.delete();
            return u1h.a;
        }
    }

    public static final class e implements CropOverlayView.c {
        public e() {
        }

        @Override // com.eyevue.glassapp.view.photo.CropOverlayView.c
        public void onCropChanged(RectF rectF, Bitmap bitmap) {
            t08.checkNotNullParameter(rectF, "cropRect");
            if (bitmap != null) {
                ((oi6) ((BaseFragment) ImageFragment.this).binding).H.setRatioFreeBitmap(bitmap);
            }
            ekh ekhVar = ImageFragment.this.M;
            if (ekhVar == null) {
                t08.throwUninitializedPropertyAccessException("bindingPhoto");
                ekhVar = null;
            }
            CropOverlayView cropOverlayView = ekhVar.b;
            qfh qfhVar = ((BaseFragment) ImageFragment.this).binding;
            t08.checkNotNull(qfhVar);
            AdvancedPhotoView advancedPhotoView = ((oi6) qfhVar).H;
            t08.checkNotNullExpressionValue(advancedPhotoView, "photoView");
            cropOverlayView.restoreCropRectToFullSize(advancedPhotoView);
        }
    }

    @si3(c = "com.eyevue.glassapp.view.photo.ImageFragment$initStyleFilterBitmap$1$1$1$1", f = "ImageFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class f extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ StyleFilterUtil.StyleFilterResult b;
        public final /* synthetic */ ImageFragment c;
        public final /* synthetic */ String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(StyleFilterUtil.StyleFilterResult styleFilterResult, ImageFragment imageFragment, String str, uy2<? super f> uy2Var) {
            super(2, uy2Var);
            this.b = styleFilterResult;
            this.c = imageFragment;
            this.d = str;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            return new f(this.b, this.c, this.d, uy2Var);
        }

        @Override // defpackage.wm6
        public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
            return ((f) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            if (this.b.getErrorCode() == 0) {
                Map map = this.c.i1;
                String str = this.d;
                Bitmap bitmap = this.b.getBitmap();
                t08.checkNotNull(bitmap);
                map.put(str, bitmap);
                this.c.setStyleFilterBtimapUI(this.d);
            } else {
                fb1.boxInt(Log.e("xtest", "image style filter fail " + this.b.getErrorMsg()));
            }
            this.c.Z++;
            this.c.checkStyleFilterDone();
            return u1h.a;
        }
    }

    @si3(c = "com.eyevue.glassapp.view.photo.ImageFragment$initView$1", f = "ImageFragment.kt", i = {}, l = {BuiltinOperator.RANK, 111}, m = "invokeSuspend", n = {}, s = {})
    public static final class g extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;

        @si3(c = "com.eyevue.glassapp.view.photo.ImageFragment$initView$1$1", f = "ImageFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ ImageFragment b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ImageFragment imageFragment, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.b = imageFragment;
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                return new a(this.b, uy2Var);
            }

            @Override // defpackage.wm6
            public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
                return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                w08.getCOROUTINE_SUSPENDED();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
                qfh qfhVar = ((BaseFragment) this.b).binding;
                t08.checkNotNull(qfhVar);
                ((oi6) qfhVar).Q.inflate();
                qfh qfhVar2 = ((BaseFragment) this.b).binding;
                t08.checkNotNull(qfhVar2);
                ((oi6) qfhVar2).N.inflate();
                this.b.getMStyleFilterUtil().preloadAllLutFiles();
                return u1h.a;
            }
        }

        public g(uy2<? super g> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            return ImageFragment.this.new g(uy2Var);
        }

        @Override // defpackage.wm6
        public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
            return ((g) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i != 0) {
                if (i == 1) {
                    opd.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                return u1h.a;
            }
            opd.throwOnFailure(obj);
            this.a = 1;
            if (qw3.delay(200L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            wd9 main = g84.getMain();
            a aVar = new a(ImageFragment.this, null);
            this.a = 2;
            if (mf1.withContext(main, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return u1h.a;
        }
    }

    private final void applyRatio(AdvancedPhotoView.a aVar) {
        T t = this.binding;
        t08.checkNotNull(t);
        if (((oi6) t).H.getCurrentRatio() != aVar) {
            T t2 = this.binding;
            t08.checkNotNull(t2);
            ((oi6) t2).H.cropToRatio(aVar);
            switchRatioUI(aVar);
        }
    }

    private final void bottomOperaAnim() {
        fkh fkhVar = this.N;
        fkh fkhVar2 = null;
        if (fkhVar == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar = null;
        }
        LinearLayout linearLayout = fkhVar.L1;
        t08.checkNotNullExpressionValue(linearLayout, "llImageEdit");
        linearLayout.setVisibility(0);
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
        translateAnimation.setDuration(200L);
        translateAnimation.setFillAfter(true);
        fkh fkhVar3 = this.N;
        if (fkhVar3 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
        } else {
            fkhVar2 = fkhVar3;
        }
        fkhVar2.L1.startAnimation(translateAnimation);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0091  */
    private final void checkImageUpdate() {
        boolean z;
        T t = this.binding;
        t08.checkNotNull(t);
        fkh fkhVar = null;
        if (!((oi6) t).H.isAnyEffectsTransform()) {
            T t2 = this.binding;
            t08.checkNotNull(t2);
            if (!((oi6) t2).H.isRotationMirrorRatio() && !this.o1) {
                File file = new File(this.c.getPath());
                if (ulf.startsWith$default(nj5.getNameWithoutExtension(file), "edit_", false, 2, null) && ulf.endsWith$default(nj5.getNameWithoutExtension(file), "_filter", false, 2, null)) {
                    String path = file.getPath();
                    t08.checkNotNullExpressionValue(path, "getPath(...)");
                    if (new File(ulf.replace$default(ulf.replace$default(path, "edit_", "", false, 4, (Object) null), "_filter", "", false, 4, (Object) null)).exists()) {
                        fkh fkhVar2 = this.N;
                        if (fkhVar2 == null) {
                            t08.throwUninitializedPropertyAccessException("bindingOperation");
                            fkhVar2 = null;
                        }
                        CardView cardView = fkhVar2.M;
                        t08.checkNotNullExpressionValue(cardView, "cvRecover");
                        cardView.setVisibility(0);
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                fkh fkhVar3 = this.N;
                if (fkhVar3 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                } else {
                    fkhVar = fkhVar3;
                }
                CardView cardView2 = fkhVar.N;
                t08.checkNotNullExpressionValue(cardView2, "cvSave");
                cardView2.setVisibility(z ? 8 : 0);
                return;
            }
        }
        fkh fkhVar4 = this.N;
        if (fkhVar4 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar4 = null;
        }
        fkhVar4.N.setVisibility(0);
        fkh fkhVar5 = this.N;
        if (fkhVar5 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
        } else {
            fkhVar = fkhVar5;
        }
        CardView cardView3 = fkhVar.M;
        t08.checkNotNullExpressionValue(cardView3, "cvRecover");
        cardView3.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkStyleFilterDone() {
        if (this.Z == this.k1.size()) {
            getMLoadingDialog().dismiss();
        }
    }

    private final pc3 getMLoadingDialog() {
        return (pc3) this.H.getValue();
    }

    private final List<String> getMStyleFilterNameList() {
        return (List) this.j1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final StyleFilterUtil getMStyleFilterUtil() {
        return (StyleFilterUtil) this.g1.getValue();
    }

    private final void initMListener() {
        T t = this.binding;
        t08.checkNotNull(t);
        ((oi6) t).b.setOnClickListener(new View.OnClickListener() { // from class: rh7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageFragment.initMListener$lambda$5(this.a, view);
            }
        });
        T t2 = this.binding;
        t08.checkNotNull(t2);
        ((oi6) t2).c.setOnClickListener(new View.OnClickListener() { // from class: sh7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageFragment.initMListener$lambda$6(this.a, view);
            }
        });
        T t3 = this.binding;
        t08.checkNotNull(t3);
        ((oi6) t3).f.setOnClickListener(new View.OnClickListener() { // from class: th7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageFragment.initMListener$lambda$7(this.a, view);
            }
        });
        T t4 = this.binding;
        t08.checkNotNull(t4);
        ((oi6) t4).Q.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: uh7
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view) {
                ImageFragment.initMListener$lambda$8(this.a, viewStub, view);
            }
        });
        T t5 = this.binding;
        t08.checkNotNull(t5);
        ((oi6) t5).N.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: vh7
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view) {
                ImageFragment.initMListener$lambda$9(this.a, viewStub, view);
            }
        });
        T t6 = this.binding;
        t08.checkNotNull(t6);
        ((oi6) t6).d.setOnClickListener(new View.OnClickListener() { // from class: wh7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageFragment.initMListener$lambda$10(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initMListener$lambda$10(ImageFragment imageFragment, View view) {
        T t = imageFragment.binding;
        t08.checkNotNull(t);
        LinearLayout linearLayout = ((oi6) t).C;
        t08.checkNotNullExpressionValue(linearLayout, "llImageControl");
        if (linearLayout.getVisibility() == 0 && imageFragment.Q && imageFragment.X) {
            T t2 = imageFragment.binding;
            t08.checkNotNull(t2);
            LinearLayout linearLayout2 = ((oi6) t2).C;
            t08.checkNotNullExpressionValue(linearLayout2, "llImageControl");
            linearLayout2.setVisibility(8);
            T t3 = imageFragment.binding;
            t08.checkNotNull(t3);
            ImageView imageView = ((oi6) t3).c;
            t08.checkNotNullExpressionValue(imageView, "btnImgDownload");
            imageView.setVisibility(8);
            fkh fkhVar = imageFragment.N;
            if (fkhVar == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar = null;
            }
            ConstraintLayout constraintLayout = fkhVar.L;
            t08.checkNotNullExpressionValue(constraintLayout, "clTopOpera");
            constraintLayout.setVisibility(0);
            T t4 = imageFragment.binding;
            t08.checkNotNull(t4);
            LinearLayout linearLayout3 = ((oi6) t4).F;
            t08.checkNotNullExpressionValue(linearLayout3, "llTop");
            linearLayout3.setVisibility(8);
            imageFragment.bottomOperaAnim();
            imageFragment.resetPhotoViewSize(true);
            imageFragment.sendViewPagerScrollEnable(false);
            imageFragment.checkImageUpdate();
            T t5 = imageFragment.binding;
            t08.checkNotNull(t5);
            ((oi6) t5).H.setWatermarkVisible(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initMListener$lambda$5(final ImageFragment imageFragment, View view) {
        T t = imageFragment.binding;
        t08.checkNotNull(t);
        LinearLayout linearLayout = ((oi6) t).C;
        t08.checkNotNullExpressionValue(linearLayout, "llImageControl");
        if (linearLayout.getVisibility() == 0) {
            kd3 kd3Var = imageFragment.F;
            if (kd3Var != null) {
                kd3Var.dismiss();
            }
            FragmentActivity fragmentActivityRequireActivity = imageFragment.requireActivity();
            t08.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            kd3.a aVar = new kd3.a(fragmentActivityRequireActivity);
            String string = imageFragment.getString(R.string.tips);
            t08.checkNotNullExpressionValue(string, "getString(...)");
            kd3.a dialogTitle = aVar.setDialogTitle(string);
            String string2 = imageFragment.getString(R.string.confirm_delete);
            t08.checkNotNullExpressionValue(string2, "getString(...)");
            kd3.a dialogContent = dialogTitle.setDialogContent(string2);
            String string3 = imageFragment.getString(R.string.cancel);
            t08.checkNotNullExpressionValue(string3, "getString(...)");
            kd3.a dialogLeftButton$default = kd3.a.setDialogLeftButton$default(dialogContent, string3, null, 2, null);
            String string4 = imageFragment.getString(R.string.string_delete);
            t08.checkNotNullExpressionValue(string4, "getString(...)");
            kd3 kd3VarCreate = dialogLeftButton$default.setDialogRightButton(string4, new dm6() { // from class: gi7
                @Override // defpackage.dm6
                public final Object invoke() {
                    return ImageFragment.initMListener$lambda$5$lambda$4(this.a);
                }
            }).create();
            imageFragment.F = kd3VarCreate;
            t08.checkNotNull(kd3VarCreate);
            kd3VarCreate.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h initMListener$lambda$5$lambda$4(ImageFragment imageFragment) {
        imageFragment.e();
        return u1h.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initMListener$lambda$6(ImageFragment imageFragment, View view) {
        T t = imageFragment.binding;
        t08.checkNotNull(t);
        LinearLayout linearLayout = ((oi6) t).C;
        t08.checkNotNullExpressionValue(linearLayout, "llImageControl");
        if (linearLayout.getVisibility() == 0) {
            if (PermissionUtils.checkStoragePermission(imageFragment.getContext())) {
                imageFragment.g();
            } else {
                PermissionUtils.requestStoragePermission(imageFragment.getActivity());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initMListener$lambda$7(ImageFragment imageFragment, View view) {
        imageFragment.requireActivity().finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initMListener$lambda$8(ImageFragment imageFragment, ViewStub viewStub, View view) {
        imageFragment.M = ekh.bind(view);
        imageFragment.Q = true;
        imageFragment.initPhotoListener();
        ekh ekhVar = imageFragment.M;
        ekh ekhVar2 = null;
        if (ekhVar == null) {
            t08.throwUninitializedPropertyAccessException("bindingPhoto");
            ekhVar = null;
        }
        ekhVar.d.setScaleType(ImageView.ScaleType.FIT_CENTER);
        RequestBuilder requestBuilderDiskCacheStrategy = com.bumptech.glide.a.with(imageFragment).load(imageFragment.b).diskCacheStrategy(q74.e);
        ekh ekhVar3 = imageFragment.M;
        if (ekhVar3 == null) {
            t08.throwUninitializedPropertyAccessException("bindingPhoto");
        } else {
            ekhVar2 = ekhVar3;
        }
        requestBuilderDiskCacheStrategy.into(ekhVar2.d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initMListener$lambda$9(ImageFragment imageFragment, ViewStub viewStub, View view) {
        fkh fkhVarBind = fkh.bind(view);
        imageFragment.N = fkhVarBind;
        imageFragment.X = true;
        if (fkhVarBind == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVarBind = null;
        }
        fkhVarBind.N1.setTag(Boolean.FALSE);
        imageFragment.initOperationListener();
        imageFragment.initStyleFilterUI();
    }

    @nrf({"ClickableViewAccessibility"})
    private final void initOperationListener() {
        fkh fkhVar = this.N;
        fkh fkhVar2 = null;
        if (fkhVar == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar = null;
        }
        fkhVar.l1.setOnClickListener(new View.OnClickListener() { // from class: ug7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageFragment.initOperationListener$lambda$12(this.a, view);
            }
        });
        fkh fkhVar3 = this.N;
        if (fkhVar3 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar3 = null;
        }
        fkhVar3.x1.setOnClickListener(new View.OnClickListener() { // from class: mg7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageFragment.initOperationListener$lambda$14(this.a, view);
            }
        });
        fkh fkhVar4 = this.N;
        if (fkhVar4 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar4 = null;
        }
        fkhVar4.N.setOnClickListener(new View.OnClickListener() { // from class: yg7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageFragment.initOperationListener$lambda$17(this.a, view);
            }
        });
        fkh fkhVar5 = this.N;
        if (fkhVar5 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar5 = null;
        }
        fkhVar5.d.setOnClickListener(new View.OnClickListener() { // from class: eh7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageFragment.initOperationListener$lambda$18(this.a, view);
            }
        });
        fkh fkhVar6 = this.N;
        if (fkhVar6 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar6 = null;
        }
        fkhVar6.c.setOnClickListener(new View.OnClickListener() { // from class: gh7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageFragment.initOperationListener$lambda$19(this.a, view);
            }
        });
        fkh fkhVar7 = this.N;
        if (fkhVar7 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar7 = null;
        }
        fkhVar7.b.setOnClickListener(new View.OnClickListener() { // from class: hh7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageFragment.initOperationListener$lambda$20(this.a, view);
            }
        });
        fkh fkhVar8 = this.N;
        if (fkhVar8 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar8 = null;
        }
        fkhVar8.O1.setOnClickListener(new View.OnClickListener() { // from class: ih7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageFragment.initOperationListener$lambda$21(this.a, view);
            }
        });
        fkh fkhVar9 = this.N;
        if (fkhVar9 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar9 = null;
        }
        fkhVar9.M1.setOnClickListener(new View.OnClickListener() { // from class: jh7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageFragment.initOperationListener$lambda$22(this.a, view);
            }
        });
        fkh fkhVar10 = this.N;
        if (fkhVar10 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar10 = null;
        }
        fkhVar10.N1.setOnClickListener(new View.OnClickListener() { // from class: kh7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageFragment.initOperationListener$lambda$23(this.a, view);
            }
        });
        fkh fkhVar11 = this.N;
        if (fkhVar11 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar11 = null;
        }
        fkhVar11.A1.setOnClickListener(new View.OnClickListener() { // from class: lh7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageFragment.initOperationListener$lambda$24(this.a, view);
            }
        });
        fkh fkhVar12 = this.N;
        if (fkhVar12 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar12 = null;
        }
        fkhVar12.z1.setOnClickListener(new View.OnClickListener() { // from class: fh7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageFragment.initOperationListener$lambda$25(this.a, view);
            }
        });
        fkh fkhVar13 = this.N;
        if (fkhVar13 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar13 = null;
        }
        fkhVar13.a2.setOnClickListener(new View.OnClickListener() { // from class: qh7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageFragment.initOperationListener$lambda$26(this.a, view);
            }
        });
        fkh fkhVar14 = this.N;
        if (fkhVar14 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar14 = null;
        }
        fkhVar14.Y1.setOnClickListener(new View.OnClickListener() { // from class: bi7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageFragment.initOperationListener$lambda$27(this.a, view);
            }
        });
        fkh fkhVar15 = this.N;
        if (fkhVar15 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar15 = null;
        }
        fkhVar15.b2.setOnClickListener(new View.OnClickListener() { // from class: hi7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageFragment.initOperationListener$lambda$28(this.a, view);
            }
        });
        fkh fkhVar16 = this.N;
        if (fkhVar16 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar16 = null;
        }
        fkhVar16.d2.setOnClickListener(new View.OnClickListener() { // from class: ii7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageFragment.initOperationListener$lambda$29(this.a, view);
            }
        });
        fkh fkhVar17 = this.N;
        if (fkhVar17 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar17 = null;
        }
        fkhVar17.e2.setOnClickListener(new View.OnClickListener() { // from class: ji7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageFragment.initOperationListener$lambda$30(this.a, view);
            }
        });
        fkh fkhVar18 = this.N;
        if (fkhVar18 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar18 = null;
        }
        fkhVar18.f2.setOnClickListener(new View.OnClickListener() { // from class: ki7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageFragment.initOperationListener$lambda$31(this.a, view);
            }
        });
        fkh fkhVar19 = this.N;
        if (fkhVar19 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar19 = null;
        }
        fkhVar19.g2.setOnClickListener(new View.OnClickListener() { // from class: li7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageFragment.initOperationListener$lambda$32(this.a, view);
            }
        });
        fkh fkhVar20 = this.N;
        if (fkhVar20 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar20 = null;
        }
        fkhVar20.h2.setOnClickListener(new View.OnClickListener() { // from class: kg7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageFragment.initOperationListener$lambda$33(this.a, view);
            }
        });
        fkh fkhVar21 = this.N;
        if (fkhVar21 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar21 = null;
        }
        fkhVar21.c2.setOnClickListener(new View.OnClickListener() { // from class: lg7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageFragment.initOperationListener$lambda$34(this.a, view);
            }
        });
        fkh fkhVar22 = this.N;
        if (fkhVar22 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar22 = null;
        }
        fkhVar22.p1.setOnClickListener(new View.OnClickListener() { // from class: ng7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageFragment.initOperationListener$lambda$36(this.a, view);
            }
        });
        fkh fkhVar23 = this.N;
        if (fkhVar23 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar23 = null;
        }
        fkhVar23.r1.setOnClickListener(new View.OnClickListener() { // from class: og7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageFragment.initOperationListener$lambda$37(this.a, view);
            }
        });
        fkh fkhVar24 = this.N;
        if (fkhVar24 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar24 = null;
        }
        fkhVar24.q1.setOnTouchListener(new View.OnTouchListener() { // from class: pg7
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return ImageFragment.initOperationListener$lambda$38(this.a, view, motionEvent);
            }
        });
        fkh fkhVar25 = this.N;
        if (fkhVar25 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar25 = null;
        }
        fkhVar25.s1.setOnClickListener(new View.OnClickListener() { // from class: qg7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageFragment.initOperationListener$lambda$40(this.a, view);
            }
        });
        fkh fkhVar26 = this.N;
        if (fkhVar26 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar26 = null;
        }
        fkhVar26.u1.setOnClickListener(new View.OnClickListener() { // from class: rg7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageFragment.initOperationListener$lambda$41(this.a, view);
            }
        });
        fkh fkhVar27 = this.N;
        if (fkhVar27 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar27 = null;
        }
        fkhVar27.B1.setOnClickListener(new View.OnClickListener() { // from class: sg7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageFragment.initOperationListener$lambda$44(this.a, view);
            }
        });
        fkh fkhVar28 = this.N;
        if (fkhVar28 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar28 = null;
        }
        fkhVar28.C1.setOnClickListener(new View.OnClickListener() { // from class: tg7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageFragment.initOperationListener$lambda$45(this.a, view);
            }
        });
        fkh fkhVar29 = this.N;
        if (fkhVar29 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar29 = null;
        }
        fkhVar29.D1.setOnClickListener(new View.OnClickListener() { // from class: vg7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageFragment.initOperationListener$lambda$46(this.a, view);
            }
        });
        fkh fkhVar30 = this.N;
        if (fkhVar30 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar30 = null;
        }
        fkhVar30.F1.setOnClickListener(new View.OnClickListener() { // from class: wg7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageFragment.initOperationListener$lambda$47(this.a, view);
            }
        });
        fkh fkhVar31 = this.N;
        if (fkhVar31 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar31 = null;
        }
        fkhVar31.G1.setOnClickListener(new View.OnClickListener() { // from class: xg7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageFragment.initOperationListener$lambda$48(this.a, view);
            }
        });
        fkh fkhVar32 = this.N;
        if (fkhVar32 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar32 = null;
        }
        fkhVar32.E1.setOnClickListener(new View.OnClickListener() { // from class: zg7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageFragment.initOperationListener$lambda$49(this.a, view);
            }
        });
        fkh fkhVar33 = this.N;
        if (fkhVar33 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar33 = null;
        }
        fkhVar33.R1.setOnValueChangeListener(new gm6() { // from class: ah7
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return ImageFragment.initOperationListener$lambda$50(this.a, ((Integer) obj).intValue());
            }
        });
        fkh fkhVar34 = this.N;
        if (fkhVar34 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar34 = null;
        }
        fkhVar34.m1.setOnClickListener(new View.OnClickListener() { // from class: bh7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageFragment.initOperationListener$lambda$52(this.a, view);
            }
        });
        fkh fkhVar35 = this.N;
        if (fkhVar35 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar35 = null;
        }
        fkhVar35.o1.setOnClickListener(new View.OnClickListener() { // from class: ch7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageFragment.initOperationListener$lambda$53(this.a, view);
            }
        });
        fkh fkhVar36 = this.N;
        if (fkhVar36 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar36 = null;
        }
        fkhVar36.M.setOnClickListener(new View.OnClickListener() { // from class: dh7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageFragment.initOperationListener$lambda$55(this.a, view);
            }
        });
        fkh fkhVar37 = this.N;
        if (fkhVar37 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar37 = null;
        }
        fkhVar37.q1.setOnTouchListener(this.r1);
        fkh fkhVar38 = this.N;
        if (fkhVar38 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar38 = null;
        }
        fkhVar38.t1.setOnTouchListener(this.s1);
        fkh fkhVar39 = this.N;
        if (fkhVar39 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
        } else {
            fkhVar2 = fkhVar39;
        }
        fkhVar2.n1.setOnTouchListener(this.r1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOperationListener$lambda$12(final ImageFragment imageFragment, View view) {
        T t = imageFragment.binding;
        t08.checkNotNull(t);
        fkh fkhVar = null;
        if (!((oi6) t).H.isAnyEffectsTransform()) {
            T t2 = imageFragment.binding;
            t08.checkNotNull(t2);
            if (!((oi6) t2).H.isRotationMirrorRatio() && !imageFragment.o1) {
                fkh fkhVar2 = imageFragment.N;
                if (fkhVar2 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                    fkhVar2 = null;
                }
                ConstraintLayout constraintLayout = fkhVar2.L;
                t08.checkNotNullExpressionValue(constraintLayout, "clTopOpera");
                constraintLayout.setVisibility(8);
                fkh fkhVar3 = imageFragment.N;
                if (fkhVar3 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                    fkhVar3 = null;
                }
                fkhVar3.L1.clearAnimation();
                fkh fkhVar4 = imageFragment.N;
                if (fkhVar4 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                } else {
                    fkhVar = fkhVar4;
                }
                LinearLayout linearLayout = fkhVar.L1;
                t08.checkNotNullExpressionValue(linearLayout, "llImageEdit");
                linearLayout.setVisibility(8);
                T t3 = imageFragment.binding;
                t08.checkNotNull(t3);
                LinearLayout linearLayout2 = ((oi6) t3).C;
                t08.checkNotNullExpressionValue(linearLayout2, "llImageControl");
                linearLayout2.setVisibility(0);
                T t4 = imageFragment.binding;
                t08.checkNotNull(t4);
                ImageView imageView = ((oi6) t4).c;
                t08.checkNotNullExpressionValue(imageView, "btnImgDownload");
                imageView.setVisibility(0);
                T t5 = imageFragment.binding;
                t08.checkNotNull(t5);
                LinearLayout linearLayout3 = ((oi6) t5).F;
                t08.checkNotNullExpressionValue(linearLayout3, "llTop");
                linearLayout3.setVisibility(0);
                imageFragment.resetPhotoViewSize(false);
                imageFragment.sendViewPagerScrollEnable(true);
                T t6 = imageFragment.binding;
                t08.checkNotNull(t6);
                ((oi6) t6).H.setWatermarkVisible(true);
                return;
            }
        }
        kd3 kd3Var = imageFragment.F;
        if (kd3Var != null) {
            kd3Var.dismiss();
        }
        FragmentActivity fragmentActivityRequireActivity = imageFragment.requireActivity();
        t08.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        kd3.a aVar = new kd3.a(fragmentActivityRequireActivity);
        String string = imageFragment.getString(R.string.tips);
        t08.checkNotNullExpressionValue(string, "getString(...)");
        kd3.a dialogTitle = aVar.setDialogTitle(string);
        String string2 = imageFragment.getString(R.string.discard_changes_confirm);
        t08.checkNotNullExpressionValue(string2, "getString(...)");
        kd3.a dialogContent = dialogTitle.setDialogContent(string2);
        String string3 = imageFragment.getString(R.string.cancel);
        t08.checkNotNullExpressionValue(string3, "getString(...)");
        kd3.a dialogLeftButton$default = kd3.a.setDialogLeftButton$default(dialogContent, string3, null, 2, null);
        String string4 = imageFragment.getString(R.string.abandon);
        t08.checkNotNullExpressionValue(string4, "getString(...)");
        kd3 kd3VarCreate = dialogLeftButton$default.setDialogRightButton(string4, new dm6() { // from class: yh7
            @Override // defpackage.dm6
            public final Object invoke() {
                return ImageFragment.initOperationListener$lambda$12$lambda$11(this.a);
            }
        }).create();
        imageFragment.F = kd3VarCreate;
        t08.checkNotNull(kd3VarCreate);
        kd3VarCreate.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h initOperationListener$lambda$12$lambda$11(ImageFragment imageFragment) {
        imageFragment.resetAllImageOperation();
        fkh fkhVar = imageFragment.N;
        fkh fkhVar2 = null;
        if (fkhVar == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar = null;
        }
        ConstraintLayout constraintLayout = fkhVar.L;
        t08.checkNotNullExpressionValue(constraintLayout, "clTopOpera");
        constraintLayout.setVisibility(8);
        fkh fkhVar3 = imageFragment.N;
        if (fkhVar3 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar3 = null;
        }
        fkhVar3.L1.clearAnimation();
        fkh fkhVar4 = imageFragment.N;
        if (fkhVar4 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
        } else {
            fkhVar2 = fkhVar4;
        }
        LinearLayout linearLayout = fkhVar2.L1;
        t08.checkNotNullExpressionValue(linearLayout, "llImageEdit");
        linearLayout.setVisibility(8);
        T t = imageFragment.binding;
        t08.checkNotNull(t);
        LinearLayout linearLayout2 = ((oi6) t).C;
        t08.checkNotNullExpressionValue(linearLayout2, "llImageControl");
        linearLayout2.setVisibility(0);
        T t2 = imageFragment.binding;
        t08.checkNotNull(t2);
        ImageView imageView = ((oi6) t2).c;
        t08.checkNotNullExpressionValue(imageView, "btnImgDownload");
        imageView.setVisibility(0);
        T t3 = imageFragment.binding;
        t08.checkNotNull(t3);
        LinearLayout linearLayout3 = ((oi6) t3).F;
        t08.checkNotNullExpressionValue(linearLayout3, "llTop");
        linearLayout3.setVisibility(0);
        imageFragment.resetPhotoViewSize(false);
        imageFragment.sendViewPagerScrollEnable(true);
        T t4 = imageFragment.binding;
        t08.checkNotNull(t4);
        ((oi6) t4).H.setWatermarkVisible(true);
        return u1h.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOperationListener$lambda$14(final ImageFragment imageFragment, View view) {
        T t = imageFragment.binding;
        t08.checkNotNull(t);
        if (!((oi6) t).H.isAnyEffectsTransform()) {
            T t2 = imageFragment.binding;
            t08.checkNotNull(t2);
            if (!((oi6) t2).H.isRotationMirrorRatio() && !imageFragment.o1) {
                return;
            }
        }
        kd3 kd3Var = imageFragment.F;
        if (kd3Var != null) {
            kd3Var.dismiss();
        }
        FragmentActivity fragmentActivityRequireActivity = imageFragment.requireActivity();
        t08.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        kd3.a aVar = new kd3.a(fragmentActivityRequireActivity);
        String string = imageFragment.getString(R.string.tips);
        t08.checkNotNullExpressionValue(string, "getString(...)");
        kd3.a dialogTitle = aVar.setDialogTitle(string);
        String string2 = imageFragment.getString(R.string.reset_confirm_message);
        t08.checkNotNullExpressionValue(string2, "getString(...)");
        kd3.a dialogContent = dialogTitle.setDialogContent(string2);
        String string3 = imageFragment.getString(R.string.cancel);
        t08.checkNotNullExpressionValue(string3, "getString(...)");
        kd3.a dialogLeftButton$default = kd3.a.setDialogLeftButton$default(dialogContent, string3, null, 2, null);
        String string4 = imageFragment.getString(R.string.reset);
        t08.checkNotNullExpressionValue(string4, "getString(...)");
        kd3 kd3VarCreate = dialogLeftButton$default.setDialogRightButton(string4, new dm6() { // from class: jg7
            @Override // defpackage.dm6
            public final Object invoke() {
                return ImageFragment.initOperationListener$lambda$14$lambda$13(this.a);
            }
        }).create();
        imageFragment.F = kd3VarCreate;
        t08.checkNotNull(kd3VarCreate);
        kd3VarCreate.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h initOperationListener$lambda$14$lambda$13(ImageFragment imageFragment) {
        imageFragment.resetAllImageOperation();
        return u1h.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.io.File] */
    /* JADX WARN: Type inference failed for: r5v2, types: [T, java.io.File] */
    public static final void initOperationListener$lambda$17(ImageFragment imageFragment, View view) {
        fkh fkhVar = imageFragment.N;
        fkh fkhVar2 = null;
        if (fkhVar == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar = null;
        }
        fkhVar.N.setEnabled(false);
        imageFragment.getMLoadingDialog().show();
        T t = imageFragment.binding;
        t08.checkNotNull(t);
        AdvancedPhotoView advancedPhotoView = ((oi6) t).H;
        Uri uri = imageFragment.c;
        t08.checkNotNullExpressionValue(uri, androidx.media3.exoplayer.offline.a.j);
        Bitmap dealBitmap = advancedPhotoView.getDealBitmap(uri, imageFragment.o1);
        if (dealBitmap != null) {
            ?? file = new File(imageFragment.c.getPath());
            gdd.h hVar = new gdd.h();
            if (ulf.startsWith$default(nj5.getNameWithoutExtension(file), "edit_", false, 2, null) && ulf.endsWith$default(nj5.getNameWithoutExtension(file), "_filter", false, 2, null)) {
                hVar.a = file;
            } else {
                hVar.a = new File(imageFragment.requireActivity().getFilesDir(), "media/edit_" + nj5.getNameWithoutExtension(file) + "_filter." + nj5.getExtension(file));
            }
            if (l0(imageFragment, dealBitmap, (File) hVar.a, null, 0, 12, null)) {
                of1.launch$default(ks8.getLifecycleScope(imageFragment), g84.getIO(), null, imageFragment.new c(hVar, null), 2, null);
                imageFragment.resetAllImageOperation();
                fkh fkhVar3 = imageFragment.N;
                if (fkhVar3 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                    fkhVar3 = null;
                }
                ConstraintLayout constraintLayout = fkhVar3.L;
                t08.checkNotNullExpressionValue(constraintLayout, "clTopOpera");
                constraintLayout.setVisibility(8);
                fkh fkhVar4 = imageFragment.N;
                if (fkhVar4 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                    fkhVar4 = null;
                }
                fkhVar4.L1.clearAnimation();
                fkh fkhVar5 = imageFragment.N;
                if (fkhVar5 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                    fkhVar5 = null;
                }
                LinearLayout linearLayout = fkhVar5.L1;
                t08.checkNotNullExpressionValue(linearLayout, "llImageEdit");
                linearLayout.setVisibility(8);
                T t2 = imageFragment.binding;
                t08.checkNotNull(t2);
                LinearLayout linearLayout2 = ((oi6) t2).C;
                t08.checkNotNullExpressionValue(linearLayout2, "llImageControl");
                linearLayout2.setVisibility(0);
                T t3 = imageFragment.binding;
                t08.checkNotNull(t3);
                ImageView imageView = ((oi6) t3).c;
                t08.checkNotNullExpressionValue(imageView, "btnImgDownload");
                imageView.setVisibility(0);
                T t4 = imageFragment.binding;
                t08.checkNotNull(t4);
                LinearLayout linearLayout3 = ((oi6) t4).F;
                t08.checkNotNullExpressionValue(linearLayout3, "llTop");
                linearLayout3.setVisibility(0);
                imageFragment.resetPhotoViewSize(false);
                imageFragment.sendViewPagerScrollEnable(true);
                wdg.showToastShort(imageFragment.getResources().getString(R.string.save_success));
            } else {
                wdg.showToastShort(imageFragment.getResources().getString(R.string.save_image_failed));
            }
            fkh fkhVar6 = imageFragment.N;
            if (fkhVar6 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
            } else {
                fkhVar2 = fkhVar6;
            }
            fkhVar2.N.setEnabled(true);
            imageFragment.getMLoadingDialog().dismiss();
        } else {
            imageFragment.getMLoadingDialog().dismiss();
            fkh fkhVar7 = imageFragment.N;
            if (fkhVar7 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
            } else {
                fkhVar2 = fkhVar7;
            }
            fkhVar2.N.setEnabled(true);
            wdg.showToastShort(imageFragment.getResources().getString(R.string.save_image_failed));
        }
        T t5 = imageFragment.binding;
        t08.checkNotNull(t5);
        ((oi6) t5).H.setWatermarkVisible(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOperationListener$lambda$18(ImageFragment imageFragment, View view) {
        fkh fkhVar = imageFragment.N;
        ekh ekhVar = null;
        if (fkhVar == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar = null;
        }
        LinearLayout linearLayout = fkhVar.L1;
        t08.checkNotNullExpressionValue(linearLayout, "llImageEdit");
        if (linearLayout.getVisibility() == 0) {
            fkh fkhVar2 = imageFragment.N;
            if (fkhVar2 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar2 = null;
            }
            fkhVar2.d.setEnabled(false);
            if (imageFragment.l1 != 0) {
                imageFragment.l1 = 0;
            }
            fkh fkhVar3 = imageFragment.N;
            if (fkhVar3 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar3 = null;
            }
            ConstraintLayout constraintLayout = fkhVar3.L;
            t08.checkNotNullExpressionValue(constraintLayout, "clTopOpera");
            constraintLayout.setVisibility(8);
            fkh fkhVar4 = imageFragment.N;
            if (fkhVar4 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar4 = null;
            }
            LinearLayout linearLayout2 = fkhVar4.L1;
            t08.checkNotNullExpressionValue(linearLayout2, "llImageEdit");
            linearLayout2.setVisibility(8);
            fkh fkhVar5 = imageFragment.N;
            if (fkhVar5 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar5 = null;
            }
            ConstraintLayout constraintLayout2 = fkhVar5.C;
            t08.checkNotNullExpressionValue(constraintLayout2, "clImageCrop");
            constraintLayout2.setVisibility(0);
            fkh fkhVar6 = imageFragment.N;
            if (fkhVar6 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar6 = null;
            }
            fkhVar6.d.setEnabled(true);
            if (((oi6) imageFragment.binding).H.getCurrentRatio() == AdvancedPhotoView.a.FREE) {
                ekh ekhVar2 = imageFragment.M;
                if (ekhVar2 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingPhoto");
                } else {
                    ekhVar = ekhVar2;
                }
                CropOverlayView cropOverlayView = ekhVar.b;
                t08.checkNotNullExpressionValue(cropOverlayView, "covPhotoView");
                cropOverlayView.setVisibility(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOperationListener$lambda$19(ImageFragment imageFragment, View view) {
        fkh fkhVar = imageFragment.N;
        fkh fkhVar2 = null;
        if (fkhVar == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar = null;
        }
        LinearLayout linearLayout = fkhVar.L1;
        t08.checkNotNullExpressionValue(linearLayout, "llImageEdit");
        if (linearLayout.getVisibility() == 0) {
            fkh fkhVar3 = imageFragment.N;
            if (fkhVar3 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar3 = null;
            }
            fkhVar3.c.setEnabled(false);
            if (imageFragment.l1 != 1) {
                imageFragment.l1 = 1;
                imageFragment.m1 = "";
                T t = imageFragment.binding;
                t08.checkNotNull(t);
                AdvancedPhotoView advancedPhotoView = ((oi6) t).H;
                Uri uri = imageFragment.c;
                t08.checkNotNullExpressionValue(uri, androidx.media3.exoplayer.offline.a.j);
                Bitmap dealBitmap = advancedPhotoView.getDealBitmap(uri, imageFragment.o1);
                Bitmap bitmap = imageFragment.L;
                if (bitmap == null) {
                    imageFragment.L = dealBitmap;
                    ekh ekhVar = imageFragment.M;
                    if (ekhVar == null) {
                        t08.throwUninitializedPropertyAccessException("bindingPhoto");
                        ekhVar = null;
                    }
                    ekhVar.c.setImageDrawable(new BitmapDrawable(imageFragment.L));
                    imageFragment.initStyleFilterBitmap();
                    imageFragment.switchFilterUI("");
                } else if (bitmap != null && !bitmap.sameAs(dealBitmap)) {
                    imageFragment.L = dealBitmap;
                    ekh ekhVar2 = imageFragment.M;
                    if (ekhVar2 == null) {
                        t08.throwUninitializedPropertyAccessException("bindingPhoto");
                        ekhVar2 = null;
                    }
                    ekhVar2.c.setImageDrawable(new BitmapDrawable(imageFragment.L));
                    imageFragment.Z = 0;
                    imageFragment.initStyleFilterBitmap();
                    imageFragment.switchFilterUI("");
                }
            }
            ekh ekhVar3 = imageFragment.M;
            if (ekhVar3 == null) {
                t08.throwUninitializedPropertyAccessException("bindingPhoto");
                ekhVar3 = null;
            }
            AdvancedPhotoView advancedPhotoView2 = ekhVar3.c;
            t08.checkNotNullExpressionValue(advancedPhotoView2, "filterPhotoView");
            advancedPhotoView2.setVisibility(0);
            T t2 = imageFragment.binding;
            t08.checkNotNull(t2);
            AdvancedPhotoView advancedPhotoView3 = ((oi6) t2).H;
            t08.checkNotNullExpressionValue(advancedPhotoView3, "photoView");
            advancedPhotoView3.setVisibility(8);
            fkh fkhVar4 = imageFragment.N;
            if (fkhVar4 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar4 = null;
            }
            ConstraintLayout constraintLayout = fkhVar4.L;
            t08.checkNotNullExpressionValue(constraintLayout, "clTopOpera");
            constraintLayout.setVisibility(8);
            fkh fkhVar5 = imageFragment.N;
            if (fkhVar5 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar5 = null;
            }
            LinearLayout linearLayout2 = fkhVar5.L1;
            t08.checkNotNullExpressionValue(linearLayout2, "llImageEdit");
            linearLayout2.setVisibility(8);
            fkh fkhVar6 = imageFragment.N;
            if (fkhVar6 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar6 = null;
            }
            ConstraintLayout constraintLayout2 = fkhVar6.F;
            t08.checkNotNullExpressionValue(constraintLayout2, "clImageFilter");
            constraintLayout2.setVisibility(0);
            fkh fkhVar7 = imageFragment.N;
            if (fkhVar7 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
            } else {
                fkhVar2 = fkhVar7;
            }
            fkhVar2.c.setEnabled(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOperationListener$lambda$20(ImageFragment imageFragment, View view) {
        fkh fkhVar = imageFragment.N;
        fkh fkhVar2 = null;
        if (fkhVar == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar = null;
        }
        LinearLayout linearLayout = fkhVar.L1;
        t08.checkNotNullExpressionValue(linearLayout, "llImageEdit");
        if (linearLayout.getVisibility() == 0) {
            fkh fkhVar3 = imageFragment.N;
            if (fkhVar3 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar3 = null;
            }
            fkhVar3.b.setEnabled(false);
            if (imageFragment.l1 != 2) {
                imageFragment.l1 = 2;
            }
            fkh fkhVar4 = imageFragment.N;
            if (fkhVar4 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar4 = null;
            }
            ConstraintLayout constraintLayout = fkhVar4.L;
            t08.checkNotNullExpressionValue(constraintLayout, "clTopOpera");
            constraintLayout.setVisibility(8);
            fkh fkhVar5 = imageFragment.N;
            if (fkhVar5 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar5 = null;
            }
            LinearLayout linearLayout2 = fkhVar5.L1;
            t08.checkNotNullExpressionValue(linearLayout2, "llImageEdit");
            linearLayout2.setVisibility(8);
            fkh fkhVar6 = imageFragment.N;
            if (fkhVar6 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar6 = null;
            }
            ConstraintLayout constraintLayout2 = fkhVar6.f;
            t08.checkNotNullExpressionValue(constraintLayout2, "clImageAdjust");
            constraintLayout2.setVisibility(0);
            imageFragment.switchAdjustUI();
            fkh fkhVar7 = imageFragment.N;
            if (fkhVar7 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
            } else {
                fkhVar2 = fkhVar7;
            }
            fkhVar2.b.setEnabled(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOperationListener$lambda$21(ImageFragment imageFragment, View view) {
        T t = imageFragment.binding;
        t08.checkNotNull(t);
        float currentRotation = ((oi6) t).H.getCurrentRotation() + 90.0f;
        T t2 = imageFragment.binding;
        t08.checkNotNull(t2);
        ((oi6) t2).H.setAdvancedRotation(currentRotation);
        fkh fkhVar = imageFragment.N;
        ekh ekhVar = null;
        if (fkhVar == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar = null;
        }
        LinearLayout linearLayout = fkhVar.P1;
        t08.checkNotNullExpressionValue(linearLayout, "llScaleOrientation");
        linearLayout.setVisibility(8);
        fkh fkhVar2 = imageFragment.N;
        if (fkhVar2 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar2 = null;
        }
        CardView cardView = fkhVar2.Q;
        t08.checkNotNullExpressionValue(cardView, "cvScaleDetail");
        cardView.setVisibility(8);
        fkh fkhVar3 = imageFragment.N;
        if (fkhVar3 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar3 = null;
        }
        if (fkhVar3.j2.getCurrentTextColor() == imageFragment.requireActivity().getColor(R.color.t_ecf3f3)) {
            fkh fkhVar4 = imageFragment.N;
            if (fkhVar4 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar4 = null;
            }
            fkhVar4.y1.setImageResource(R.drawable.ic_image_rotate_selected);
            fkh fkhVar5 = imageFragment.N;
            if (fkhVar5 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar5 = null;
            }
            fkhVar5.j2.setTextColor(imageFragment.requireActivity().getColor(R.color.t_ffd100));
        } else {
            fkh fkhVar6 = imageFragment.N;
            if (fkhVar6 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar6 = null;
            }
            fkhVar6.y1.setImageResource(R.drawable.ic_image_rotate);
            fkh fkhVar7 = imageFragment.N;
            if (fkhVar7 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar7 = null;
            }
            fkhVar7.j2.setTextColor(imageFragment.requireActivity().getColor(R.color.t_ecf3f3));
        }
        fkh fkhVar8 = imageFragment.N;
        if (fkhVar8 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar8 = null;
        }
        fkhVar8.v1.setImageResource(R.drawable.ic_image_mirror);
        fkh fkhVar9 = imageFragment.N;
        if (fkhVar9 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar9 = null;
        }
        fkhVar9.Z1.setTextColor(imageFragment.requireActivity().getColor(R.color.t_ecf3f3));
        fkh fkhVar10 = imageFragment.N;
        if (fkhVar10 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar10 = null;
        }
        fkhVar10.w1.setImageResource(R.drawable.ic_image_scale);
        fkh fkhVar11 = imageFragment.N;
        if (fkhVar11 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar11 = null;
        }
        fkhVar11.i2.setTextColor(imageFragment.requireActivity().getColor(R.color.t_ecf3f3));
        fkh fkhVar12 = imageFragment.N;
        if (fkhVar12 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar12 = null;
        }
        fkhVar12.N1.setTag(Boolean.FALSE);
        ekh ekhVar2 = imageFragment.M;
        if (ekhVar2 == null) {
            t08.throwUninitializedPropertyAccessException("bindingPhoto");
        } else {
            ekhVar = ekhVar2;
        }
        CropOverlayView cropOverlayView = ekhVar.b;
        t08.checkNotNullExpressionValue(cropOverlayView, "covPhotoView");
        cropOverlayView.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOperationListener$lambda$22(ImageFragment imageFragment, View view) {
        T t = imageFragment.binding;
        t08.checkNotNull(t);
        boolean zIsMirrored = ((oi6) t).H.isMirrored();
        T t2 = imageFragment.binding;
        t08.checkNotNull(t2);
        ((oi6) t2).H.setAdvancedMirror(!zIsMirrored);
        fkh fkhVar = imageFragment.N;
        ekh ekhVar = null;
        if (fkhVar == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar = null;
        }
        if (fkhVar.Z1.getCurrentTextColor() == imageFragment.requireActivity().getColor(R.color.t_ecf3f3)) {
            fkh fkhVar2 = imageFragment.N;
            if (fkhVar2 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar2 = null;
            }
            fkhVar2.v1.setImageResource(R.drawable.ic_image_mirror_selected);
            fkh fkhVar3 = imageFragment.N;
            if (fkhVar3 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar3 = null;
            }
            fkhVar3.Z1.setTextColor(imageFragment.requireActivity().getColor(R.color.t_ffd100));
        } else {
            fkh fkhVar4 = imageFragment.N;
            if (fkhVar4 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar4 = null;
            }
            fkhVar4.v1.setImageResource(R.drawable.ic_image_mirror);
            fkh fkhVar5 = imageFragment.N;
            if (fkhVar5 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar5 = null;
            }
            fkhVar5.Z1.setTextColor(imageFragment.requireActivity().getColor(R.color.t_ecf3f3));
        }
        fkh fkhVar6 = imageFragment.N;
        if (fkhVar6 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar6 = null;
        }
        fkhVar6.y1.setImageResource(R.drawable.ic_image_rotate);
        fkh fkhVar7 = imageFragment.N;
        if (fkhVar7 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar7 = null;
        }
        fkhVar7.j2.setTextColor(imageFragment.requireActivity().getColor(R.color.t_ecf3f3));
        fkh fkhVar8 = imageFragment.N;
        if (fkhVar8 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar8 = null;
        }
        fkhVar8.w1.setImageResource(R.drawable.ic_image_scale);
        fkh fkhVar9 = imageFragment.N;
        if (fkhVar9 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar9 = null;
        }
        fkhVar9.i2.setTextColor(imageFragment.requireActivity().getColor(R.color.t_ecf3f3));
        fkh fkhVar10 = imageFragment.N;
        if (fkhVar10 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar10 = null;
        }
        LinearLayout linearLayout = fkhVar10.P1;
        t08.checkNotNullExpressionValue(linearLayout, "llScaleOrientation");
        linearLayout.setVisibility(8);
        fkh fkhVar11 = imageFragment.N;
        if (fkhVar11 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar11 = null;
        }
        CardView cardView = fkhVar11.Q;
        t08.checkNotNullExpressionValue(cardView, "cvScaleDetail");
        cardView.setVisibility(8);
        fkh fkhVar12 = imageFragment.N;
        if (fkhVar12 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar12 = null;
        }
        fkhVar12.N1.setTag(Boolean.FALSE);
        ekh ekhVar2 = imageFragment.M;
        if (ekhVar2 == null) {
            t08.throwUninitializedPropertyAccessException("bindingPhoto");
        } else {
            ekhVar = ekhVar2;
        }
        CropOverlayView cropOverlayView = ekhVar.b;
        t08.checkNotNullExpressionValue(cropOverlayView, "covPhotoView");
        cropOverlayView.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOperationListener$lambda$23(ImageFragment imageFragment, View view) {
        fkh fkhVar = imageFragment.N;
        ekh ekhVar = null;
        if (fkhVar == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar = null;
        }
        Object tag = fkhVar.N1.getTag();
        if (t08.areEqual(tag instanceof Boolean ? (Boolean) tag : null, Boolean.FALSE)) {
            fkh fkhVar2 = imageFragment.N;
            if (fkhVar2 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar2 = null;
            }
            fkhVar2.N1.setTag(Boolean.TRUE);
            fkh fkhVar3 = imageFragment.N;
            if (fkhVar3 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar3 = null;
            }
            fkhVar3.y1.setImageResource(R.drawable.ic_image_rotate);
            fkh fkhVar4 = imageFragment.N;
            if (fkhVar4 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar4 = null;
            }
            fkhVar4.j2.setTextColor(imageFragment.requireActivity().getColor(R.color.t_ecf3f3));
            fkh fkhVar5 = imageFragment.N;
            if (fkhVar5 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar5 = null;
            }
            fkhVar5.v1.setImageResource(R.drawable.ic_image_mirror);
            fkh fkhVar6 = imageFragment.N;
            if (fkhVar6 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar6 = null;
            }
            fkhVar6.Z1.setTextColor(imageFragment.requireActivity().getColor(R.color.t_ecf3f3));
            fkh fkhVar7 = imageFragment.N;
            if (fkhVar7 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar7 = null;
            }
            fkhVar7.w1.setImageResource(R.drawable.ic_image_scale_selected);
            fkh fkhVar8 = imageFragment.N;
            if (fkhVar8 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar8 = null;
            }
            fkhVar8.i2.setTextColor(imageFragment.requireActivity().getColor(R.color.t_ffd100));
            fkh fkhVar9 = imageFragment.N;
            if (fkhVar9 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar9 = null;
            }
            LinearLayout linearLayout = fkhVar9.P1;
            t08.checkNotNullExpressionValue(linearLayout, "llScaleOrientation");
            linearLayout.setVisibility(0);
            fkh fkhVar10 = imageFragment.N;
            if (fkhVar10 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar10 = null;
            }
            CardView cardView = fkhVar10.Q;
            t08.checkNotNullExpressionValue(cardView, "cvScaleDetail");
            cardView.setVisibility(0);
            ekh ekhVar2 = imageFragment.M;
            if (ekhVar2 == null) {
                t08.throwUninitializedPropertyAccessException("bindingPhoto");
            } else {
                ekhVar = ekhVar2;
            }
            CropOverlayView cropOverlayView = ekhVar.b;
            T t = imageFragment.binding;
            t08.checkNotNull(t);
            AdvancedPhotoView advancedPhotoView = ((oi6) t).H;
            t08.checkNotNullExpressionValue(advancedPhotoView, "photoView");
            cropOverlayView.setPhotoView(advancedPhotoView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOperationListener$lambda$24(ImageFragment imageFragment, View view) {
        T t = imageFragment.binding;
        t08.checkNotNull(t);
        AdvancedPhotoView.a currentRatio = ((oi6) t).H.getCurrentRatio();
        AdvancedPhotoView.a aVar = AdvancedPhotoView.a.PORTRAIT;
        if (currentRatio != aVar) {
            imageFragment.applyRatio(aVar);
            fkh fkhVar = imageFragment.N;
            fkh fkhVar2 = null;
            if (fkhVar == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar = null;
            }
            fkhVar.A1.setImageResource(R.drawable.ic_image_vertical_selected);
            fkh fkhVar3 = imageFragment.N;
            if (fkhVar3 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
            } else {
                fkhVar2 = fkhVar3;
            }
            fkhVar2.z1.setImageResource(R.drawable.ic_image_landscape);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOperationListener$lambda$25(ImageFragment imageFragment, View view) {
        T t = imageFragment.binding;
        t08.checkNotNull(t);
        AdvancedPhotoView.a currentRatio = ((oi6) t).H.getCurrentRatio();
        AdvancedPhotoView.a aVar = AdvancedPhotoView.a.LANDSCAPE;
        if (currentRatio != aVar) {
            imageFragment.applyRatio(aVar);
            fkh fkhVar = imageFragment.N;
            fkh fkhVar2 = null;
            if (fkhVar == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar = null;
            }
            fkhVar.A1.setImageResource(R.drawable.ic_image_vertical);
            fkh fkhVar3 = imageFragment.N;
            if (fkhVar3 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
            } else {
                fkhVar2 = fkhVar3;
            }
            fkhVar2.z1.setImageResource(R.drawable.ic_image_landscape_selected);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOperationListener$lambda$26(ImageFragment imageFragment, View view) {
        imageFragment.applyRatio(AdvancedPhotoView.a.ORIGINAL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOperationListener$lambda$27(ImageFragment imageFragment, View view) {
        imageFragment.applyRatio(AdvancedPhotoView.a.FREE);
        ekh ekhVar = imageFragment.M;
        if (ekhVar == null) {
            t08.throwUninitializedPropertyAccessException("bindingPhoto");
            ekhVar = null;
        }
        CropOverlayView cropOverlayView = ekhVar.b;
        T t = imageFragment.binding;
        t08.checkNotNull(t);
        AdvancedPhotoView advancedPhotoView = ((oi6) t).H;
        t08.checkNotNullExpressionValue(advancedPhotoView, "photoView");
        cropOverlayView.restoreCropRectToFullSize(advancedPhotoView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOperationListener$lambda$28(ImageFragment imageFragment, View view) {
        imageFragment.applyRatio(AdvancedPhotoView.a.RATIO_1_1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOperationListener$lambda$29(ImageFragment imageFragment, View view) {
        imageFragment.applyRatio(AdvancedPhotoView.a.RATIO_2_3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOperationListener$lambda$30(ImageFragment imageFragment, View view) {
        imageFragment.applyRatio(AdvancedPhotoView.a.RATIO_3_2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOperationListener$lambda$31(ImageFragment imageFragment, View view) {
        imageFragment.applyRatio(AdvancedPhotoView.a.RATIO_3_4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOperationListener$lambda$32(ImageFragment imageFragment, View view) {
        imageFragment.applyRatio(AdvancedPhotoView.a.RATIO_4_3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOperationListener$lambda$33(ImageFragment imageFragment, View view) {
        imageFragment.applyRatio(AdvancedPhotoView.a.RATIO_9_16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOperationListener$lambda$34(ImageFragment imageFragment, View view) {
        imageFragment.applyRatio(AdvancedPhotoView.a.RATIO_16_9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOperationListener$lambda$36(final ImageFragment imageFragment, View view) {
        T t = imageFragment.binding;
        t08.checkNotNull(t);
        fkh fkhVar = null;
        if (((oi6) t).H.isRotationMirrorRatio()) {
            kd3 kd3Var = imageFragment.F;
            if (kd3Var != null) {
                kd3Var.dismiss();
            }
            FragmentActivity fragmentActivityRequireActivity = imageFragment.requireActivity();
            t08.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            kd3.a aVar = new kd3.a(fragmentActivityRequireActivity);
            String string = imageFragment.getString(R.string.tips);
            t08.checkNotNullExpressionValue(string, "getString(...)");
            kd3.a dialogTitle = aVar.setDialogTitle(string);
            String string2 = imageFragment.getString(R.string.discard_changes_confirm);
            t08.checkNotNullExpressionValue(string2, "getString(...)");
            kd3.a dialogContent = dialogTitle.setDialogContent(string2);
            String string3 = imageFragment.getString(R.string.cancel);
            t08.checkNotNullExpressionValue(string3, "getString(...)");
            kd3.a dialogLeftButton$default = kd3.a.setDialogLeftButton$default(dialogContent, string3, null, 2, null);
            String string4 = imageFragment.getString(R.string.abandon);
            t08.checkNotNullExpressionValue(string4, "getString(...)");
            kd3 kd3VarCreate = dialogLeftButton$default.setDialogRightButton(string4, new dm6() { // from class: ph7
                @Override // defpackage.dm6
                public final Object invoke() {
                    return ImageFragment.initOperationListener$lambda$36$lambda$35(this.a);
                }
            }).create();
            imageFragment.F = kd3VarCreate;
            t08.checkNotNull(kd3VarCreate);
            kd3VarCreate.show();
            return;
        }
        ekh ekhVar = imageFragment.M;
        if (ekhVar == null) {
            t08.throwUninitializedPropertyAccessException("bindingPhoto");
            ekhVar = null;
        }
        CropOverlayView cropOverlayView = ekhVar.b;
        t08.checkNotNullExpressionValue(cropOverlayView, "covPhotoView");
        cropOverlayView.setVisibility(8);
        fkh fkhVar2 = imageFragment.N;
        if (fkhVar2 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar2 = null;
        }
        ConstraintLayout constraintLayout = fkhVar2.C;
        t08.checkNotNullExpressionValue(constraintLayout, "clImageCrop");
        constraintLayout.setVisibility(8);
        fkh fkhVar3 = imageFragment.N;
        if (fkhVar3 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar3 = null;
        }
        ConstraintLayout constraintLayout2 = fkhVar3.L;
        t08.checkNotNullExpressionValue(constraintLayout2, "clTopOpera");
        constraintLayout2.setVisibility(0);
        fkh fkhVar4 = imageFragment.N;
        if (fkhVar4 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
        } else {
            fkhVar = fkhVar4;
        }
        LinearLayout linearLayout = fkhVar.L1;
        t08.checkNotNullExpressionValue(linearLayout, "llImageEdit");
        linearLayout.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h initOperationListener$lambda$36$lambda$35(ImageFragment imageFragment) {
        imageFragment.resetEdit();
        ekh ekhVar = imageFragment.M;
        fkh fkhVar = null;
        if (ekhVar == null) {
            t08.throwUninitializedPropertyAccessException("bindingPhoto");
            ekhVar = null;
        }
        CropOverlayView cropOverlayView = ekhVar.b;
        t08.checkNotNullExpressionValue(cropOverlayView, "covPhotoView");
        cropOverlayView.setVisibility(8);
        fkh fkhVar2 = imageFragment.N;
        if (fkhVar2 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar2 = null;
        }
        ConstraintLayout constraintLayout = fkhVar2.C;
        t08.checkNotNullExpressionValue(constraintLayout, "clImageCrop");
        constraintLayout.setVisibility(8);
        fkh fkhVar3 = imageFragment.N;
        if (fkhVar3 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar3 = null;
        }
        ConstraintLayout constraintLayout2 = fkhVar3.L;
        t08.checkNotNullExpressionValue(constraintLayout2, "clTopOpera");
        constraintLayout2.setVisibility(0);
        fkh fkhVar4 = imageFragment.N;
        if (fkhVar4 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
        } else {
            fkhVar = fkhVar4;
        }
        LinearLayout linearLayout = fkhVar.L1;
        t08.checkNotNullExpressionValue(linearLayout, "llImageEdit");
        linearLayout.setVisibility(0);
        return u1h.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOperationListener$lambda$37(ImageFragment imageFragment, View view) {
        ekh ekhVar = imageFragment.M;
        fkh fkhVar = null;
        if (ekhVar == null) {
            t08.throwUninitializedPropertyAccessException("bindingPhoto");
            ekhVar = null;
        }
        CropOverlayView cropOverlayView = ekhVar.b;
        t08.checkNotNullExpressionValue(cropOverlayView, "covPhotoView");
        cropOverlayView.setVisibility(8);
        fkh fkhVar2 = imageFragment.N;
        if (fkhVar2 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar2 = null;
        }
        ConstraintLayout constraintLayout = fkhVar2.C;
        t08.checkNotNullExpressionValue(constraintLayout, "clImageCrop");
        constraintLayout.setVisibility(8);
        fkh fkhVar3 = imageFragment.N;
        if (fkhVar3 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar3 = null;
        }
        ConstraintLayout constraintLayout2 = fkhVar3.L;
        t08.checkNotNullExpressionValue(constraintLayout2, "clTopOpera");
        constraintLayout2.setVisibility(0);
        fkh fkhVar4 = imageFragment.N;
        if (fkhVar4 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
        } else {
            fkhVar = fkhVar4;
        }
        LinearLayout linearLayout = fkhVar.L1;
        t08.checkNotNullExpressionValue(linearLayout, "llImageEdit");
        linearLayout.setVisibility(0);
        imageFragment.checkImageUpdate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:13:0x0038  */
    /* JADX WARN: Code duplicated, block: B:15:0x003c  */
    /* JADX WARN: Code duplicated, block: B:16:0x0040  */
    public static final boolean initOperationListener$lambda$38(ImageFragment imageFragment, View view, MotionEvent motionEvent) {
        ekh ekhVar;
        int action = motionEvent.getAction();
        ekh ekhVar2 = null;
        if (action == 0) {
            ekhVar = imageFragment.M;
            if (ekhVar == null) {
                t08.throwUninitializedPropertyAccessException("bindingPhoto");
            } else {
                ekhVar2 = ekhVar;
            }
            AdvancedPhotoView advancedPhotoView = ekhVar2.d;
            t08.checkNotNullExpressionValue(advancedPhotoView, "originPhotoView");
            advancedPhotoView.setVisibility(0);
            T t = imageFragment.binding;
            t08.checkNotNull(t);
            AdvancedPhotoView advancedPhotoView2 = ((oi6) t).H;
            t08.checkNotNullExpressionValue(advancedPhotoView2, "photoView");
            advancedPhotoView2.setVisibility(8);
        } else if (action == 1) {
            ekh ekhVar3 = imageFragment.M;
            if (ekhVar3 == null) {
                t08.throwUninitializedPropertyAccessException("bindingPhoto");
            } else {
                ekhVar2 = ekhVar3;
            }
            AdvancedPhotoView advancedPhotoView3 = ekhVar2.d;
            t08.checkNotNullExpressionValue(advancedPhotoView3, "originPhotoView");
            advancedPhotoView3.setVisibility(8);
            T t2 = imageFragment.binding;
            t08.checkNotNull(t2);
            AdvancedPhotoView advancedPhotoView4 = ((oi6) t2).H;
            t08.checkNotNullExpressionValue(advancedPhotoView4, "photoView");
            advancedPhotoView4.setVisibility(0);
        } else if (action == 2) {
            ekhVar = imageFragment.M;
            if (ekhVar == null) {
                t08.throwUninitializedPropertyAccessException("bindingPhoto");
            } else {
                ekhVar2 = ekhVar;
            }
            AdvancedPhotoView advancedPhotoView5 = ekhVar2.d;
            t08.checkNotNullExpressionValue(advancedPhotoView5, "originPhotoView");
            advancedPhotoView5.setVisibility(0);
            T t3 = imageFragment.binding;
            t08.checkNotNull(t3);
            AdvancedPhotoView advancedPhotoView6 = ((oi6) t3).H;
            t08.checkNotNullExpressionValue(advancedPhotoView6, "photoView");
            advancedPhotoView6.setVisibility(8);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOperationListener$lambda$40(final ImageFragment imageFragment, View view) {
        ekh ekhVar = null;
        if (imageFragment.m1.length() > 0) {
            kd3 kd3Var = imageFragment.F;
            if (kd3Var != null) {
                kd3Var.dismiss();
            }
            FragmentActivity fragmentActivityRequireActivity = imageFragment.requireActivity();
            t08.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            kd3.a aVar = new kd3.a(fragmentActivityRequireActivity);
            String string = imageFragment.getString(R.string.tips);
            t08.checkNotNullExpressionValue(string, "getString(...)");
            kd3.a dialogTitle = aVar.setDialogTitle(string);
            String string2 = imageFragment.getString(R.string.discard_changes_confirm);
            t08.checkNotNullExpressionValue(string2, "getString(...)");
            kd3.a dialogContent = dialogTitle.setDialogContent(string2);
            String string3 = imageFragment.getString(R.string.cancel);
            t08.checkNotNullExpressionValue(string3, "getString(...)");
            kd3.a dialogLeftButton$default = kd3.a.setDialogLeftButton$default(dialogContent, string3, null, 2, null);
            String string4 = imageFragment.getString(R.string.abandon);
            t08.checkNotNullExpressionValue(string4, "getString(...)");
            kd3 kd3VarCreate = dialogLeftButton$default.setDialogRightButton(string4, new dm6() { // from class: xh7
                @Override // defpackage.dm6
                public final Object invoke() {
                    return ImageFragment.initOperationListener$lambda$40$lambda$39(this.a);
                }
            }).create();
            imageFragment.F = kd3VarCreate;
            t08.checkNotNull(kd3VarCreate);
            kd3VarCreate.show();
            return;
        }
        fkh fkhVar = imageFragment.N;
        if (fkhVar == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar = null;
        }
        ConstraintLayout constraintLayout = fkhVar.F;
        t08.checkNotNullExpressionValue(constraintLayout, "clImageFilter");
        constraintLayout.setVisibility(8);
        fkh fkhVar2 = imageFragment.N;
        if (fkhVar2 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar2 = null;
        }
        ConstraintLayout constraintLayout2 = fkhVar2.L;
        t08.checkNotNullExpressionValue(constraintLayout2, "clTopOpera");
        constraintLayout2.setVisibility(0);
        fkh fkhVar3 = imageFragment.N;
        if (fkhVar3 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar3 = null;
        }
        LinearLayout linearLayout = fkhVar3.L1;
        t08.checkNotNullExpressionValue(linearLayout, "llImageEdit");
        linearLayout.setVisibility(0);
        ekh ekhVar2 = imageFragment.M;
        if (ekhVar2 == null) {
            t08.throwUninitializedPropertyAccessException("bindingPhoto");
        } else {
            ekhVar = ekhVar2;
        }
        AdvancedPhotoView advancedPhotoView = ekhVar.c;
        t08.checkNotNullExpressionValue(advancedPhotoView, "filterPhotoView");
        advancedPhotoView.setVisibility(8);
        T t = imageFragment.binding;
        t08.checkNotNull(t);
        AdvancedPhotoView advancedPhotoView2 = ((oi6) t).H;
        t08.checkNotNullExpressionValue(advancedPhotoView2, "photoView");
        advancedPhotoView2.setVisibility(0);
        imageFragment.checkImageUpdate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h initOperationListener$lambda$40$lambda$39(ImageFragment imageFragment) {
        imageFragment.switchFilterUI("");
        fkh fkhVar = imageFragment.N;
        ekh ekhVar = null;
        if (fkhVar == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar = null;
        }
        ConstraintLayout constraintLayout = fkhVar.F;
        t08.checkNotNullExpressionValue(constraintLayout, "clImageFilter");
        constraintLayout.setVisibility(8);
        fkh fkhVar2 = imageFragment.N;
        if (fkhVar2 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar2 = null;
        }
        ConstraintLayout constraintLayout2 = fkhVar2.L;
        t08.checkNotNullExpressionValue(constraintLayout2, "clTopOpera");
        constraintLayout2.setVisibility(0);
        fkh fkhVar3 = imageFragment.N;
        if (fkhVar3 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar3 = null;
        }
        LinearLayout linearLayout = fkhVar3.L1;
        t08.checkNotNullExpressionValue(linearLayout, "llImageEdit");
        linearLayout.setVisibility(0);
        ekh ekhVar2 = imageFragment.M;
        if (ekhVar2 == null) {
            t08.throwUninitializedPropertyAccessException("bindingPhoto");
        } else {
            ekhVar = ekhVar2;
        }
        AdvancedPhotoView advancedPhotoView = ekhVar.c;
        t08.checkNotNullExpressionValue(advancedPhotoView, "filterPhotoView");
        advancedPhotoView.setVisibility(8);
        T t = imageFragment.binding;
        t08.checkNotNull(t);
        AdvancedPhotoView advancedPhotoView2 = ((oi6) t).H;
        t08.checkNotNullExpressionValue(advancedPhotoView2, "photoView");
        advancedPhotoView2.setVisibility(0);
        imageFragment.checkImageUpdate();
        return u1h.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOperationListener$lambda$41(ImageFragment imageFragment, View view) {
        if (!imageFragment.o1) {
            imageFragment.o1 = imageFragment.m1.length() > 0;
        }
        if (imageFragment.m1.length() > 0) {
            imageFragment.resetEdit();
            imageFragment.resetEffects();
            imageFragment.resetRatioUI();
            T t = imageFragment.binding;
            t08.checkNotNull(t);
            ((oi6) t).H.setImageDrawable(new BitmapDrawable(imageFragment.i1.get(imageFragment.m1)));
        }
        ekh ekhVar = imageFragment.M;
        fkh fkhVar = null;
        if (ekhVar == null) {
            t08.throwUninitializedPropertyAccessException("bindingPhoto");
            ekhVar = null;
        }
        AdvancedPhotoView advancedPhotoView = ekhVar.c;
        t08.checkNotNullExpressionValue(advancedPhotoView, "filterPhotoView");
        advancedPhotoView.setVisibility(8);
        T t2 = imageFragment.binding;
        t08.checkNotNull(t2);
        AdvancedPhotoView advancedPhotoView2 = ((oi6) t2).H;
        t08.checkNotNullExpressionValue(advancedPhotoView2, "photoView");
        advancedPhotoView2.setVisibility(0);
        fkh fkhVar2 = imageFragment.N;
        if (fkhVar2 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar2 = null;
        }
        ConstraintLayout constraintLayout = fkhVar2.F;
        t08.checkNotNullExpressionValue(constraintLayout, "clImageFilter");
        constraintLayout.setVisibility(8);
        fkh fkhVar3 = imageFragment.N;
        if (fkhVar3 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar3 = null;
        }
        ConstraintLayout constraintLayout2 = fkhVar3.L;
        t08.checkNotNullExpressionValue(constraintLayout2, "clTopOpera");
        constraintLayout2.setVisibility(0);
        fkh fkhVar4 = imageFragment.N;
        if (fkhVar4 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
        } else {
            fkhVar = fkhVar4;
        }
        LinearLayout linearLayout = fkhVar.L1;
        t08.checkNotNullExpressionValue(linearLayout, "llImageEdit");
        linearLayout.setVisibility(0);
        imageFragment.checkImageUpdate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOperationListener$lambda$44(ImageFragment imageFragment, View view) {
        Bitmap bitmap;
        if (imageFragment.p1 != 0) {
            imageFragment.p1 = 0;
            imageFragment.switchAdjustUI();
            if (imageFragment.q1 == null && (bitmap = imageFragment.L) != null) {
                imageFragment.q1 = new AutoImageEnhancer().analyzeAndGetParams(bitmap);
            }
            AutoImageEnhancer.EnhancementParams enhancementParams = imageFragment.q1;
            if (enhancementParams != null) {
                T t = imageFragment.binding;
                t08.checkNotNull(t);
                ((oi6) t).H.setAllEffects(enhancementParams.getBrightness(), enhancementParams.getContrast(), enhancementParams.getSaturation(), enhancementParams.getExposure(), enhancementParams.getSharpness());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOperationListener$lambda$45(ImageFragment imageFragment, View view) {
        String strValueOf;
        if (imageFragment.p1 != 1) {
            imageFragment.p1 = 1;
            T t = imageFragment.binding;
            t08.checkNotNull(t);
            int brightness = ((oi6) t).H.getBrightness();
            fkh fkhVar = imageFragment.N;
            fkh fkhVar2 = null;
            if (fkhVar == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar = null;
            }
            fkhVar.R1.setCurrentValue(brightness);
            fkh fkhVar3 = imageFragment.N;
            if (fkhVar3 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
            } else {
                fkhVar2 = fkhVar3;
            }
            TextView textView = fkhVar2.k2;
            if (brightness > 0) {
                StringBuilder sb = new StringBuilder();
                sb.append('+');
                sb.append(brightness);
                strValueOf = sb.toString();
            } else if (brightness < 0) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append('-');
                sb2.append(brightness);
                strValueOf = sb2.toString();
            } else {
                strValueOf = String.valueOf(brightness);
            }
            textView.setText(strValueOf);
            imageFragment.switchAdjustUI();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOperationListener$lambda$46(ImageFragment imageFragment, View view) {
        String strValueOf;
        if (imageFragment.p1 != 2) {
            imageFragment.p1 = 2;
            T t = imageFragment.binding;
            t08.checkNotNull(t);
            int contrast = ((oi6) t).H.getContrast();
            fkh fkhVar = imageFragment.N;
            fkh fkhVar2 = null;
            if (fkhVar == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar = null;
            }
            fkhVar.R1.setCurrentValue(contrast);
            fkh fkhVar3 = imageFragment.N;
            if (fkhVar3 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
            } else {
                fkhVar2 = fkhVar3;
            }
            TextView textView = fkhVar2.k2;
            if (contrast > 0) {
                StringBuilder sb = new StringBuilder();
                sb.append('+');
                sb.append(contrast);
                strValueOf = sb.toString();
            } else if (contrast < 0) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append('-');
                sb2.append(contrast);
                strValueOf = sb2.toString();
            } else {
                strValueOf = String.valueOf(contrast);
            }
            textView.setText(strValueOf);
            imageFragment.switchAdjustUI();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOperationListener$lambda$47(ImageFragment imageFragment, View view) {
        String strValueOf;
        if (imageFragment.p1 != 3) {
            imageFragment.p1 = 3;
            T t = imageFragment.binding;
            t08.checkNotNull(t);
            int saturation = ((oi6) t).H.getSaturation();
            fkh fkhVar = imageFragment.N;
            fkh fkhVar2 = null;
            if (fkhVar == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar = null;
            }
            fkhVar.R1.setCurrentValue(saturation);
            fkh fkhVar3 = imageFragment.N;
            if (fkhVar3 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
            } else {
                fkhVar2 = fkhVar3;
            }
            TextView textView = fkhVar2.k2;
            if (saturation > 0) {
                StringBuilder sb = new StringBuilder();
                sb.append('+');
                sb.append(saturation);
                strValueOf = sb.toString();
            } else if (saturation < 0) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append('-');
                sb2.append(saturation);
                strValueOf = sb2.toString();
            } else {
                strValueOf = String.valueOf(saturation);
            }
            textView.setText(strValueOf);
            imageFragment.switchAdjustUI();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOperationListener$lambda$48(ImageFragment imageFragment, View view) {
        String strValueOf;
        if (imageFragment.p1 != 4) {
            imageFragment.p1 = 4;
            T t = imageFragment.binding;
            t08.checkNotNull(t);
            int sharpness = ((oi6) t).H.getSharpness();
            fkh fkhVar = imageFragment.N;
            fkh fkhVar2 = null;
            if (fkhVar == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar = null;
            }
            fkhVar.R1.setCurrentValue(sharpness);
            fkh fkhVar3 = imageFragment.N;
            if (fkhVar3 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
            } else {
                fkhVar2 = fkhVar3;
            }
            TextView textView = fkhVar2.k2;
            if (sharpness > 0) {
                StringBuilder sb = new StringBuilder();
                sb.append('+');
                sb.append(sharpness);
                strValueOf = sb.toString();
            } else if (sharpness < 0) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append('-');
                sb2.append(sharpness);
                strValueOf = sb2.toString();
            } else {
                strValueOf = String.valueOf(sharpness);
            }
            textView.setText(strValueOf);
            imageFragment.switchAdjustUI();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOperationListener$lambda$49(ImageFragment imageFragment, View view) {
        String strValueOf;
        if (imageFragment.p1 != 5) {
            imageFragment.p1 = 5;
            T t = imageFragment.binding;
            t08.checkNotNull(t);
            int exposure = ((oi6) t).H.getExposure();
            fkh fkhVar = imageFragment.N;
            fkh fkhVar2 = null;
            if (fkhVar == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar = null;
            }
            fkhVar.R1.setCurrentValue(exposure);
            fkh fkhVar3 = imageFragment.N;
            if (fkhVar3 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
            } else {
                fkhVar2 = fkhVar3;
            }
            TextView textView = fkhVar2.k2;
            if (exposure > 0) {
                StringBuilder sb = new StringBuilder();
                sb.append('+');
                sb.append(exposure);
                strValueOf = sb.toString();
            } else if (exposure < 0) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append('-');
                sb2.append(exposure);
                strValueOf = sb2.toString();
            } else {
                strValueOf = String.valueOf(exposure);
            }
            textView.setText(strValueOf);
            imageFragment.switchAdjustUI();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h initOperationListener$lambda$50(ImageFragment imageFragment, int i) {
        String strValueOf;
        String strValueOf2;
        String strValueOf3;
        String strValueOf4;
        String strValueOf5;
        int i2 = imageFragment.p1;
        fkh fkhVar = null;
        if (i2 == 1) {
            T t = imageFragment.binding;
            t08.checkNotNull(t);
            if (((oi6) t).H.getBrightness() != i) {
                T t2 = imageFragment.binding;
                t08.checkNotNull(t2);
                ((oi6) t2).H.setBrightnessValue(i);
                fkh fkhVar2 = imageFragment.N;
                if (fkhVar2 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                } else {
                    fkhVar = fkhVar2;
                }
                TextView textView = fkhVar.k2;
                if (i > 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append('+');
                    sb.append(i);
                    strValueOf = sb.toString();
                } else if (i < 0) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append('-');
                    sb2.append(i);
                    strValueOf = sb2.toString();
                } else {
                    strValueOf = String.valueOf(i);
                }
                textView.setText(strValueOf);
            }
        } else if (i2 == 2) {
            T t3 = imageFragment.binding;
            t08.checkNotNull(t3);
            if (((oi6) t3).H.getContrast() != i) {
                T t4 = imageFragment.binding;
                t08.checkNotNull(t4);
                ((oi6) t4).H.setContrastValue(i);
                fkh fkhVar3 = imageFragment.N;
                if (fkhVar3 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                } else {
                    fkhVar = fkhVar3;
                }
                TextView textView2 = fkhVar.k2;
                if (i > 0) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append('+');
                    sb3.append(i);
                    strValueOf2 = sb3.toString();
                } else if (i < 0) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append('-');
                    sb4.append(i);
                    strValueOf2 = sb4.toString();
                } else {
                    strValueOf2 = String.valueOf(i);
                }
                textView2.setText(strValueOf2);
            }
        } else if (i2 == 3) {
            T t5 = imageFragment.binding;
            t08.checkNotNull(t5);
            if (((oi6) t5).H.getSaturation() != i) {
                T t6 = imageFragment.binding;
                t08.checkNotNull(t6);
                ((oi6) t6).H.setSaturationValue(i);
                fkh fkhVar4 = imageFragment.N;
                if (fkhVar4 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                } else {
                    fkhVar = fkhVar4;
                }
                TextView textView3 = fkhVar.k2;
                if (i > 0) {
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append('+');
                    sb5.append(i);
                    strValueOf3 = sb5.toString();
                } else if (i < 0) {
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append('-');
                    sb6.append(i);
                    strValueOf3 = sb6.toString();
                } else {
                    strValueOf3 = String.valueOf(i);
                }
                textView3.setText(strValueOf3);
            }
        } else if (i2 == 4) {
            T t7 = imageFragment.binding;
            t08.checkNotNull(t7);
            if (((oi6) t7).H.getSharpness() != i) {
                T t8 = imageFragment.binding;
                t08.checkNotNull(t8);
                ((oi6) t8).H.setSharpnessValue(i);
                fkh fkhVar5 = imageFragment.N;
                if (fkhVar5 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                } else {
                    fkhVar = fkhVar5;
                }
                TextView textView4 = fkhVar.k2;
                if (i > 0) {
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append('+');
                    sb7.append(i);
                    strValueOf4 = sb7.toString();
                } else if (i < 0) {
                    StringBuilder sb8 = new StringBuilder();
                    sb8.append('-');
                    sb8.append(i);
                    strValueOf4 = sb8.toString();
                } else {
                    strValueOf4 = String.valueOf(i);
                }
                textView4.setText(strValueOf4);
            }
        } else if (i2 == 5) {
            T t9 = imageFragment.binding;
            t08.checkNotNull(t9);
            if (((oi6) t9).H.getExposure() != i) {
                T t10 = imageFragment.binding;
                t08.checkNotNull(t10);
                ((oi6) t10).H.setExposureValue(i);
                fkh fkhVar6 = imageFragment.N;
                if (fkhVar6 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                } else {
                    fkhVar = fkhVar6;
                }
                TextView textView5 = fkhVar.k2;
                if (i > 0) {
                    StringBuilder sb9 = new StringBuilder();
                    sb9.append('+');
                    sb9.append(i);
                    strValueOf5 = sb9.toString();
                } else if (i < 0) {
                    StringBuilder sb10 = new StringBuilder();
                    sb10.append('-');
                    sb10.append(i);
                    strValueOf5 = sb10.toString();
                } else {
                    strValueOf5 = String.valueOf(i);
                }
                textView5.setText(strValueOf5);
            }
        }
        return u1h.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOperationListener$lambda$52(final ImageFragment imageFragment, View view) {
        T t = imageFragment.binding;
        t08.checkNotNull(t);
        fkh fkhVar = null;
        if (((oi6) t).H.isAnyEffectsTransform()) {
            kd3 kd3Var = imageFragment.F;
            if (kd3Var != null) {
                kd3Var.dismiss();
            }
            FragmentActivity fragmentActivityRequireActivity = imageFragment.requireActivity();
            t08.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            kd3.a aVar = new kd3.a(fragmentActivityRequireActivity);
            String string = imageFragment.getString(R.string.tips);
            t08.checkNotNullExpressionValue(string, "getString(...)");
            kd3.a dialogTitle = aVar.setDialogTitle(string);
            String string2 = imageFragment.getString(R.string.discard_changes_confirm);
            t08.checkNotNullExpressionValue(string2, "getString(...)");
            kd3.a dialogContent = dialogTitle.setDialogContent(string2);
            String string3 = imageFragment.getString(R.string.cancel);
            t08.checkNotNullExpressionValue(string3, "getString(...)");
            kd3.a dialogLeftButton$default = kd3.a.setDialogLeftButton$default(dialogContent, string3, null, 2, null);
            String string4 = imageFragment.getString(R.string.abandon);
            t08.checkNotNullExpressionValue(string4, "getString(...)");
            kd3 kd3VarCreate = dialogLeftButton$default.setDialogRightButton(string4, new dm6() { // from class: oh7
                @Override // defpackage.dm6
                public final Object invoke() {
                    return ImageFragment.initOperationListener$lambda$52$lambda$51(this.a);
                }
            }).create();
            imageFragment.F = kd3VarCreate;
            t08.checkNotNull(kd3VarCreate);
            kd3VarCreate.show();
            return;
        }
        fkh fkhVar2 = imageFragment.N;
        if (fkhVar2 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar2 = null;
        }
        ConstraintLayout constraintLayout = fkhVar2.f;
        t08.checkNotNullExpressionValue(constraintLayout, "clImageAdjust");
        constraintLayout.setVisibility(8);
        fkh fkhVar3 = imageFragment.N;
        if (fkhVar3 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar3 = null;
        }
        ConstraintLayout constraintLayout2 = fkhVar3.L;
        t08.checkNotNullExpressionValue(constraintLayout2, "clTopOpera");
        constraintLayout2.setVisibility(0);
        fkh fkhVar4 = imageFragment.N;
        if (fkhVar4 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
        } else {
            fkhVar = fkhVar4;
        }
        LinearLayout linearLayout = fkhVar.L1;
        t08.checkNotNullExpressionValue(linearLayout, "llImageEdit");
        linearLayout.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h initOperationListener$lambda$52$lambda$51(ImageFragment imageFragment) {
        imageFragment.resetEffects();
        fkh fkhVar = imageFragment.N;
        fkh fkhVar2 = null;
        if (fkhVar == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar = null;
        }
        ConstraintLayout constraintLayout = fkhVar.f;
        t08.checkNotNullExpressionValue(constraintLayout, "clImageAdjust");
        constraintLayout.setVisibility(8);
        fkh fkhVar3 = imageFragment.N;
        if (fkhVar3 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar3 = null;
        }
        ConstraintLayout constraintLayout2 = fkhVar3.L;
        t08.checkNotNullExpressionValue(constraintLayout2, "clTopOpera");
        constraintLayout2.setVisibility(0);
        fkh fkhVar4 = imageFragment.N;
        if (fkhVar4 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
        } else {
            fkhVar2 = fkhVar4;
        }
        LinearLayout linearLayout = fkhVar2.L1;
        t08.checkNotNullExpressionValue(linearLayout, "llImageEdit");
        linearLayout.setVisibility(0);
        return u1h.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOperationListener$lambda$53(ImageFragment imageFragment, View view) {
        fkh fkhVar = imageFragment.N;
        fkh fkhVar2 = null;
        if (fkhVar == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar = null;
        }
        ConstraintLayout constraintLayout = fkhVar.f;
        t08.checkNotNullExpressionValue(constraintLayout, "clImageAdjust");
        constraintLayout.setVisibility(8);
        fkh fkhVar3 = imageFragment.N;
        if (fkhVar3 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar3 = null;
        }
        ConstraintLayout constraintLayout2 = fkhVar3.L;
        t08.checkNotNullExpressionValue(constraintLayout2, "clTopOpera");
        constraintLayout2.setVisibility(0);
        fkh fkhVar4 = imageFragment.N;
        if (fkhVar4 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
        } else {
            fkhVar2 = fkhVar4;
        }
        LinearLayout linearLayout = fkhVar2.L1;
        t08.checkNotNullExpressionValue(linearLayout, "llImageEdit");
        linearLayout.setVisibility(0);
        imageFragment.checkImageUpdate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOperationListener$lambda$55(final ImageFragment imageFragment, View view) {
        kd3 kd3Var = imageFragment.F;
        if (kd3Var != null) {
            kd3Var.dismiss();
        }
        FragmentActivity fragmentActivityRequireActivity = imageFragment.requireActivity();
        t08.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        kd3.a aVar = new kd3.a(fragmentActivityRequireActivity);
        String string = imageFragment.getString(R.string.tips);
        t08.checkNotNullExpressionValue(string, "getString(...)");
        kd3.a dialogTitle = aVar.setDialogTitle(string);
        String string2 = imageFragment.getString(R.string.reset_confirm_message);
        t08.checkNotNullExpressionValue(string2, "getString(...)");
        kd3.a dialogContent = dialogTitle.setDialogContent(string2);
        String string3 = imageFragment.getString(R.string.cancel);
        t08.checkNotNullExpressionValue(string3, "getString(...)");
        kd3.a dialogLeftButton$default = kd3.a.setDialogLeftButton$default(dialogContent, string3, null, 2, null);
        String string4 = imageFragment.getString(R.string.reset);
        t08.checkNotNullExpressionValue(string4, "getString(...)");
        kd3 kd3VarCreate = dialogLeftButton$default.setDialogRightButton(string4, new dm6() { // from class: zh7
            @Override // defpackage.dm6
            public final Object invoke() {
                return ImageFragment.initOperationListener$lambda$55$lambda$54(this.a);
            }
        }).create();
        imageFragment.F = kd3VarCreate;
        t08.checkNotNull(kd3VarCreate);
        kd3VarCreate.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h initOperationListener$lambda$55$lambda$54(ImageFragment imageFragment) {
        of1.launch$default(ks8.getLifecycleScope(imageFragment), g84.getIO(), null, imageFragment.new d(null), 2, null);
        return u1h.a;
    }

    private final void initPhotoListener() {
        ekh ekhVar = this.M;
        if (ekhVar == null) {
            t08.throwUninitializedPropertyAccessException("bindingPhoto");
            ekhVar = null;
        }
        ekhVar.b.setOnCropChangeListener(new e());
    }

    private final void initStyleFilterBitmap() {
        getMLoadingDialog().show();
        int i = 0;
        for (Object obj : this.k1) {
            int i2 = i + 1;
            if (i < 0) {
                t82.throwIndexOverflow();
            }
            final String str = (String) obj;
            if (str.length() > 0) {
                Bitmap bitmap = this.L;
                if (bitmap != null) {
                    getMStyleFilterUtil().applyStyleFilter(str, bitmap, new gm6() { // from class: mh7
                        @Override // defpackage.gm6
                        public final Object invoke(Object obj2) {
                            return ImageFragment.initStyleFilterBitmap$lambda$62$lambda$60$lambda$59(this.a, str, (StyleFilterUtil.StyleFilterResult) obj2);
                        }
                    });
                }
            } else {
                Bitmap bitmap2 = this.L;
                this.h1 = bitmap2;
                if (bitmap2 != null) {
                    this.i1.put(str, bitmap2);
                    setStyleFilterBtimapUI(str);
                }
                this.Z++;
                checkStyleFilterDone();
            }
            i = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h initStyleFilterBitmap$lambda$62$lambda$60$lambda$59(ImageFragment imageFragment, String str, StyleFilterUtil.StyleFilterResult styleFilterResult) {
        t08.checkNotNullParameter(styleFilterResult, "it");
        of1.launch$default(ks8.getLifecycleScope(imageFragment), g84.getMain(), null, new f(styleFilterResult, imageFragment, str, null), 2, null);
        return u1h.a;
    }

    private final void initStyleFilterUI() {
        fkh fkhVar = this.N;
        if (fkhVar == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar = null;
        }
        fkhVar.J1.removeAllViews();
        final int i = 0;
        for (Object obj : getMStyleFilterNameList()) {
            int i2 = i + 1;
            if (i < 0) {
                t82.throwIndexOverflow();
            }
            String str = (String) obj;
            j38 j38VarInflate = j38.inflate(getLayoutInflater());
            t08.checkNotNullExpressionValue(j38VarInflate, "inflate(...)");
            if (i != 0) {
                ViewGroup.LayoutParams layoutParams = j38VarInflate.c.getLayoutParams();
                t08.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                layoutParams2.setMarginStart(getResources().getDimensionPixelSize(R.dimen.dp_23));
                j38VarInflate.c.setLayoutParams(layoutParams2);
                com.bumptech.glide.a.with(this).asGif().load(Integer.valueOf(R.drawable.ic_loading)).into(j38VarInflate.b);
            }
            j38VarInflate.e.setText(str);
            j38VarInflate.c.setTag(this.k1.get(i));
            j38VarInflate.c.setOnClickListener(new View.OnClickListener() { // from class: nh7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ImageFragment.initStyleFilterUI$lambda$58$lambda$57(this.a, i, view);
                }
            });
            this.n1.add(j38VarInflate);
            fkh fkhVar2 = this.N;
            if (fkhVar2 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar2 = null;
            }
            fkhVar2.J1.addView(j38VarInflate.getRoot());
            i = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initStyleFilterUI$lambda$58$lambda$57(ImageFragment imageFragment, int i, View view) {
        imageFragment.switchFilterUI(imageFragment.k1.get(i));
    }

    public static /* synthetic */ boolean l0(ImageFragment imageFragment, Bitmap bitmap, File file, Bitmap.CompressFormat compressFormat, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            compressFormat = Bitmap.CompressFormat.JPEG;
        }
        if ((i2 & 8) != 0) {
            i = 90;
        }
        return imageFragment.saveBitmapToFile(bitmap, file, compressFormat, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final pc3 mLoadingDialog_delegate$lambda$0(ImageFragment imageFragment) {
        FragmentActivity fragmentActivityRequireActivity = imageFragment.requireActivity();
        t08.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return new pc3.a(fragmentActivityRequireActivity).create();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List mStyleFilterNameList_delegate$lambda$2(ImageFragment imageFragment) {
        return t82.listOf((Object[]) new String[]{imageFragment.getResources().getString(R.string.original_image), imageFragment.getResources().getString(R.string.style_filter_siln), imageFragment.getResources().getString(R.string.style_filter_cyanate), imageFragment.getResources().getString(R.string.style_filter_mist), imageFragment.getResources().getString(R.string.style_filter_lux), imageFragment.getResources().getString(R.string.style_filter_frost), imageFragment.getResources().getString(R.string.style_filter_azure), imageFragment.getResources().getString(R.string.style_filter_polar)});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StyleFilterUtil mStyleFilterUtil_delegate$lambda$1(ImageFragment imageFragment) {
        StyleFilterUtil.Companion companion = StyleFilterUtil.Companion;
        FragmentActivity fragmentActivityRequireActivity = imageFragment.requireActivity();
        t08.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        return companion.init((AppCompatActivity) fragmentActivityRequireActivity);
    }

    @lb8
    @dza
    public static final ImageFragment newInstance(@dza String str, int i) {
        return t1.newInstance(str, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onFilterTouchListener$lambda$67(ImageFragment imageFragment, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ekh ekhVar = null;
        if (action == 0) {
            ekh ekhVar2 = imageFragment.M;
            if (ekhVar2 == null) {
                t08.throwUninitializedPropertyAccessException("bindingPhoto");
                ekhVar2 = null;
            }
            AdvancedPhotoView advancedPhotoView = ekhVar2.d;
            t08.checkNotNullExpressionValue(advancedPhotoView, "originPhotoView");
            advancedPhotoView.setVisibility(0);
            ekh ekhVar3 = imageFragment.M;
            if (ekhVar3 == null) {
                t08.throwUninitializedPropertyAccessException("bindingPhoto");
            } else {
                ekhVar = ekhVar3;
            }
            AdvancedPhotoView advancedPhotoView2 = ekhVar.c;
            t08.checkNotNullExpressionValue(advancedPhotoView2, "filterPhotoView");
            advancedPhotoView2.setVisibility(8);
        } else if (action == 1) {
            ekh ekhVar4 = imageFragment.M;
            if (ekhVar4 == null) {
                t08.throwUninitializedPropertyAccessException("bindingPhoto");
                ekhVar4 = null;
            }
            AdvancedPhotoView advancedPhotoView3 = ekhVar4.c;
            t08.checkNotNullExpressionValue(advancedPhotoView3, "filterPhotoView");
            advancedPhotoView3.setVisibility(0);
            ekh ekhVar5 = imageFragment.M;
            if (ekhVar5 == null) {
                t08.throwUninitializedPropertyAccessException("bindingPhoto");
            } else {
                ekhVar = ekhVar5;
            }
            AdvancedPhotoView advancedPhotoView4 = ekhVar.d;
            t08.checkNotNullExpressionValue(advancedPhotoView4, "originPhotoView");
            advancedPhotoView4.setVisibility(8);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onTouchListener$lambda$66(ImageFragment imageFragment, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ekh ekhVar = null;
        if (action == 0) {
            ekh ekhVar2 = imageFragment.M;
            if (ekhVar2 == null) {
                t08.throwUninitializedPropertyAccessException("bindingPhoto");
            } else {
                ekhVar = ekhVar2;
            }
            AdvancedPhotoView advancedPhotoView = ekhVar.d;
            t08.checkNotNullExpressionValue(advancedPhotoView, "originPhotoView");
            advancedPhotoView.setVisibility(0);
            T t = imageFragment.binding;
            t08.checkNotNull(t);
            AdvancedPhotoView advancedPhotoView2 = ((oi6) t).H;
            t08.checkNotNullExpressionValue(advancedPhotoView2, "photoView");
            advancedPhotoView2.setVisibility(8);
        } else if (action == 1) {
            T t2 = imageFragment.binding;
            t08.checkNotNull(t2);
            AdvancedPhotoView advancedPhotoView3 = ((oi6) t2).H;
            t08.checkNotNullExpressionValue(advancedPhotoView3, "photoView");
            advancedPhotoView3.setVisibility(0);
            ekh ekhVar3 = imageFragment.M;
            if (ekhVar3 == null) {
                t08.throwUninitializedPropertyAccessException("bindingPhoto");
            } else {
                ekhVar = ekhVar3;
            }
            AdvancedPhotoView advancedPhotoView4 = ekhVar.d;
            t08.checkNotNullExpressionValue(advancedPhotoView4, "originPhotoView");
            advancedPhotoView4.setVisibility(8);
        }
        return true;
    }

    private final void previewImage(String str) {
        boolean z;
        String lowerCase = str.toLowerCase(Locale.ROOT);
        t08.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Boolean boolValueOf = null;
        if (zlf.contains$default((CharSequence) lowerCase, (CharSequence) "thumbnail", false, 2, (Object) null)) {
            ((oi6) this.binding).e.setVisibility(0);
            ((oi6) this.binding).c.setVisibility(8);
        } else {
            ((oi6) this.binding).e.setVisibility(8);
            ((oi6) this.binding).c.setVisibility(0);
        }
        Uri uri = Uri.parse(str);
        this.c = uri;
        ((oi6) this.binding).M.setText(uri.getLastPathSegment());
        StringBuilder sb = new StringBuilder();
        sb.append("ImageFragment当前加载的图片地址：");
        sb.append(str);
        sb.append(",目前所有的在处理中的图片地址：");
        mcc mccVar = mcc.a;
        sb.append(mccVar.getFilterPhotoListLiveData());
        Log.e("xtest", sb.toString());
        CopyOnWriteArrayList<Uri> filterPhotoListLiveData = mccVar.getFilterPhotoListLiveData();
        if (filterPhotoListLiveData != null) {
            if (!filterPhotoListLiveData.isEmpty()) {
                Iterator<T> it = filterPhotoListLiveData.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    String string = ((Uri) it.next()).toString();
                    t08.checkNotNullExpressionValue(string, "toString(...)");
                    if (zlf.contains$default((CharSequence) string, (CharSequence) ulf.replace$default(str, "_filter", "", false, 4, (Object) null), false, 2, (Object) null)) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            boolValueOf = Boolean.valueOf(z);
        }
        Log.e("xtest", "ImageFragment当前图片是否正在降噪中：" + boolValueOf);
        if (t08.areEqual(boolValueOf, Boolean.TRUE)) {
            T t = this.binding;
            t08.checkNotNull(t);
            ((oi6) t).C.setVisibility(8);
            T t2 = this.binding;
            t08.checkNotNull(t2);
            ((oi6) t2).c.setVisibility(8);
        } else {
            T t3 = this.binding;
            t08.checkNotNull(t3);
            ((oi6) t3).C.setVisibility(0);
            FrameLayout frameLayout = ((oi6) this.binding).e;
            t08.checkNotNullExpressionValue(frameLayout, "flThumbnail");
            if (frameLayout.getVisibility() == 0) {
                T t4 = this.binding;
                t08.checkNotNull(t4);
                ((oi6) t4).c.setVisibility(8);
            } else {
                T t5 = this.binding;
                t08.checkNotNull(t5);
                ((oi6) t5).c.setVisibility(0);
            }
        }
        T t6 = this.binding;
        t08.checkNotNull(t6);
        ((oi6) t6).H.setVisibility(0);
        T t7 = this.binding;
        t08.checkNotNull(t7);
        ((oi6) t7).H.setScaleType(ImageView.ScaleType.FIT_CENTER);
        RequestBuilder requestBuilderSignature = com.bumptech.glide.a.with(this).load(str).diskCacheStrategy(q74.e).signature(new h3b(Long.valueOf(new File(str).lastModified())));
        T t8 = this.binding;
        t08.checkNotNull(t8);
        requestBuilderSignature.into(((oi6) t8).H);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetAllImageOperation() {
        resetEdit();
        this.m1 = "";
        resetEffects();
        resetRatioUI();
        this.l1 = -1;
        setStyleFilterBtimapUI(this.m1);
        Iterator<T> it = this.n1.iterator();
        while (it.hasNext()) {
            com.bumptech.glide.a.with(this).asGif().load(Integer.valueOf(R.drawable.ic_loading)).into(((j38) it.next()).b);
        }
        RequestBuilder<Drawable> requestBuilderLoad = com.bumptech.glide.a.with(this).load(this.b);
        q74 q74Var = q74.e;
        RequestBuilder requestBuilderDiskCacheStrategy = requestBuilderLoad.diskCacheStrategy(q74Var);
        ekh ekhVar = this.M;
        if (ekhVar == null) {
            t08.throwUninitializedPropertyAccessException("bindingPhoto");
            ekhVar = null;
        }
        requestBuilderDiskCacheStrategy.into(ekhVar.d);
        RequestBuilder requestBuilderDiskCacheStrategy2 = com.bumptech.glide.a.with(this).load(this.b).diskCacheStrategy(q74Var);
        T t = this.binding;
        t08.checkNotNull(t);
        requestBuilderDiskCacheStrategy2.into(((oi6) t).H);
    }

    private final void resetEdit() {
        fkh fkhVar = this.N;
        ekh ekhVar = null;
        if (fkhVar == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar = null;
        }
        fkhVar.y1.setImageResource(R.drawable.ic_image_rotate);
        fkh fkhVar2 = this.N;
        if (fkhVar2 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar2 = null;
        }
        fkhVar2.j2.setTextColor(requireActivity().getColor(R.color.t_ecf3f3));
        fkh fkhVar3 = this.N;
        if (fkhVar3 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar3 = null;
        }
        fkhVar3.v1.setImageResource(R.drawable.ic_image_mirror);
        fkh fkhVar4 = this.N;
        if (fkhVar4 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar4 = null;
        }
        fkhVar4.Z1.setTextColor(requireActivity().getColor(R.color.t_ecf3f3));
        fkh fkhVar5 = this.N;
        if (fkhVar5 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar5 = null;
        }
        fkhVar5.w1.setImageResource(R.drawable.ic_image_scale);
        fkh fkhVar6 = this.N;
        if (fkhVar6 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar6 = null;
        }
        fkhVar6.i2.setTextColor(requireActivity().getColor(R.color.t_ecf3f3));
        fkh fkhVar7 = this.N;
        if (fkhVar7 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar7 = null;
        }
        LinearLayout linearLayout = fkhVar7.P1;
        t08.checkNotNullExpressionValue(linearLayout, "llScaleOrientation");
        linearLayout.setVisibility(8);
        fkh fkhVar8 = this.N;
        if (fkhVar8 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar8 = null;
        }
        CardView cardView = fkhVar8.Q;
        t08.checkNotNullExpressionValue(cardView, "cvScaleDetail");
        cardView.setVisibility(8);
        fkh fkhVar9 = this.N;
        if (fkhVar9 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar9 = null;
        }
        fkhVar9.N1.setTag(Boolean.FALSE);
        ekh ekhVar2 = this.M;
        if (ekhVar2 == null) {
            t08.throwUninitializedPropertyAccessException("bindingPhoto");
        } else {
            ekhVar = ekhVar2;
        }
        CropOverlayView cropOverlayView = ekhVar.b;
        t08.checkNotNullExpressionValue(cropOverlayView, "covPhotoView");
        cropOverlayView.setVisibility(8);
        T t = this.binding;
        t08.checkNotNull(t);
        ((oi6) t).H.resetAllTransform();
    }

    private final void resetEffects() {
        T t = this.binding;
        t08.checkNotNull(t);
        ((oi6) t).H.resetEffects();
        fkh fkhVar = this.N;
        if (fkhVar == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar = null;
        }
        fkhVar.R1.setCurrentValue(0);
        this.p1 = -1;
        switchAdjustUI();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetPhotoViewSize(boolean z) {
        T t = this.binding;
        t08.checkNotNull(t);
        ViewGroup.LayoutParams layoutParams = ((oi6) t).H.getLayoutParams();
        t08.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
        if (z) {
            ((ViewGroup.MarginLayoutParams) bVar).width = 0;
            bVar.V = 0.8f;
            ((ViewGroup.MarginLayoutParams) bVar).height = 0;
            bVar.W = 0.8f;
            bVar.t = 0;
            bVar.v = 0;
            bVar.i = 0;
            bVar.l = 0;
        } else {
            ((ViewGroup.MarginLayoutParams) bVar).width = -1;
            ((ViewGroup.MarginLayoutParams) bVar).height = -1;
        }
        T t2 = this.binding;
        t08.checkNotNull(t2);
        ((oi6) t2).H.setLayoutParams(bVar);
    }

    private final void resetRatioUI() {
        fkh fkhVar = this.N;
        fkh fkhVar2 = null;
        if (fkhVar == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar = null;
        }
        fkhVar.a2.setTextColor(requireActivity().getColor(R.color.t_ecf3f3));
        fkh fkhVar3 = this.N;
        if (fkhVar3 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar3 = null;
        }
        fkhVar3.Y1.setTextColor(requireActivity().getColor(R.color.t_818588));
        fkh fkhVar4 = this.N;
        if (fkhVar4 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar4 = null;
        }
        fkhVar4.b2.setTextColor(requireActivity().getColor(R.color.t_818588));
        fkh fkhVar5 = this.N;
        if (fkhVar5 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar5 = null;
        }
        fkhVar5.g2.setTextColor(requireActivity().getColor(R.color.t_818588));
        fkh fkhVar6 = this.N;
        if (fkhVar6 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar6 = null;
        }
        fkhVar6.f2.setTextColor(requireActivity().getColor(R.color.t_818588));
        fkh fkhVar7 = this.N;
        if (fkhVar7 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar7 = null;
        }
        fkhVar7.h2.setTextColor(requireActivity().getColor(R.color.t_818588));
        fkh fkhVar8 = this.N;
        if (fkhVar8 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar8 = null;
        }
        fkhVar8.c2.setTextColor(requireActivity().getColor(R.color.t_818588));
        fkh fkhVar9 = this.N;
        if (fkhVar9 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar9 = null;
        }
        fkhVar9.d2.setTextColor(requireActivity().getColor(R.color.t_818588));
        fkh fkhVar10 = this.N;
        if (fkhVar10 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar10 = null;
        }
        fkhVar10.e2.setTextColor(requireActivity().getColor(R.color.t_818588));
        T t = this.binding;
        t08.checkNotNull(t);
        Bitmap currentBitmap = ((oi6) t).H.getCurrentBitmap();
        if (currentBitmap != null) {
            if (currentBitmap.getWidth() > currentBitmap.getHeight()) {
                fkh fkhVar11 = this.N;
                if (fkhVar11 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                    fkhVar11 = null;
                }
                fkhVar11.A1.setImageResource(R.drawable.ic_image_vertical);
                fkh fkhVar12 = this.N;
                if (fkhVar12 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                } else {
                    fkhVar2 = fkhVar12;
                }
                fkhVar2.z1.setImageResource(R.drawable.ic_image_landscape_selected);
                return;
            }
            fkh fkhVar13 = this.N;
            if (fkhVar13 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
                fkhVar13 = null;
            }
            fkhVar13.A1.setImageResource(R.drawable.ic_image_vertical_selected);
            fkh fkhVar14 = this.N;
            if (fkhVar14 == null) {
                t08.throwUninitializedPropertyAccessException("bindingOperation");
            } else {
                fkhVar2 = fkhVar14;
            }
            fkhVar2.z1.setImageResource(R.drawable.ic_image_landscape);
        }
    }

    private final boolean saveBitmapToFile(Bitmap bitmap, File file, Bitmap.CompressFormat compressFormat, int i) {
        try {
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                bitmap.compress(compressFormat, i, fileOutputStream);
                fileOutputStream.flush();
                u1h u1hVar = u1h.a;
                g32.closeFinally(fileOutputStream, null);
                return true;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    g32.closeFinally(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (IOException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendViewPagerScrollEnable(boolean z) {
        oy8.get("ImageSlideEnable").post(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setStyleFilterBtimapUI(String str) {
        for (j38 j38Var : this.n1) {
            if (t08.areEqual(j38Var.c.getTag(), str)) {
                j38Var.b.setImageDrawable(new BitmapDrawable(this.i1.get(str)));
            }
        }
    }

    private final void switchAdjustUI() {
        fkh fkhVar = this.N;
        fkh fkhVar2 = null;
        if (fkhVar == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar = null;
        }
        fkhVar.Z.setImageResource(R.drawable.ic_image_auto);
        fkh fkhVar3 = this.N;
        if (fkhVar3 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar3 = null;
        }
        fkhVar3.g1.setImageResource(R.drawable.ic_image_brightness);
        fkh fkhVar4 = this.N;
        if (fkhVar4 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar4 = null;
        }
        fkhVar4.h1.setImageResource(R.drawable.ic_image_contrast);
        fkh fkhVar5 = this.N;
        if (fkhVar5 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar5 = null;
        }
        fkhVar5.j1.setImageResource(R.drawable.ic_image_saturability);
        fkh fkhVar6 = this.N;
        if (fkhVar6 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar6 = null;
        }
        fkhVar6.k1.setImageResource(R.drawable.ic_image_acutance);
        fkh fkhVar7 = this.N;
        if (fkhVar7 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar7 = null;
        }
        fkhVar7.i1.setImageResource(R.drawable.ic_image_sensitometry);
        fkh fkhVar8 = this.N;
        if (fkhVar8 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar8 = null;
        }
        fkhVar8.S1.setTextColor(requireActivity().getColor(R.color.t_ecf3f3));
        fkh fkhVar9 = this.N;
        if (fkhVar9 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar9 = null;
        }
        fkhVar9.T1.setTextColor(requireActivity().getColor(R.color.t_ecf3f3));
        fkh fkhVar10 = this.N;
        if (fkhVar10 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar10 = null;
        }
        fkhVar10.U1.setTextColor(requireActivity().getColor(R.color.t_ecf3f3));
        fkh fkhVar11 = this.N;
        if (fkhVar11 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar11 = null;
        }
        fkhVar11.W1.setTextColor(requireActivity().getColor(R.color.t_ecf3f3));
        fkh fkhVar12 = this.N;
        if (fkhVar12 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar12 = null;
        }
        fkhVar12.X1.setTextColor(requireActivity().getColor(R.color.t_ecf3f3));
        fkh fkhVar13 = this.N;
        if (fkhVar13 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar13 = null;
        }
        fkhVar13.V1.setTextColor(requireActivity().getColor(R.color.t_ecf3f3));
        fkh fkhVar14 = this.N;
        if (fkhVar14 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar14 = null;
        }
        View view = fkhVar14.l2;
        t08.checkNotNullExpressionValue(view, "vAdjustAuto");
        view.setVisibility(8);
        fkh fkhVar15 = this.N;
        if (fkhVar15 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar15 = null;
        }
        View view2 = fkhVar15.m2;
        t08.checkNotNullExpressionValue(view2, "vAdjustBrightness");
        view2.setVisibility(8);
        fkh fkhVar16 = this.N;
        if (fkhVar16 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar16 = null;
        }
        View view3 = fkhVar16.n2;
        t08.checkNotNullExpressionValue(view3, "vAdjustContrast");
        view3.setVisibility(8);
        fkh fkhVar17 = this.N;
        if (fkhVar17 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar17 = null;
        }
        View view4 = fkhVar17.p2;
        t08.checkNotNullExpressionValue(view4, "vAdjustSaturation");
        view4.setVisibility(8);
        fkh fkhVar18 = this.N;
        if (fkhVar18 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar18 = null;
        }
        View view5 = fkhVar18.q2;
        t08.checkNotNullExpressionValue(view5, "vAdjustSharpness");
        view5.setVisibility(8);
        fkh fkhVar19 = this.N;
        if (fkhVar19 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar19 = null;
        }
        View view6 = fkhVar19.o2;
        t08.checkNotNullExpressionValue(view6, "vAdjustExposure");
        view6.setVisibility(8);
        fkh fkhVar20 = this.N;
        if (fkhVar20 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar20 = null;
        }
        fkhVar20.R1.setVisibility(0);
        fkh fkhVar21 = this.N;
        if (fkhVar21 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar21 = null;
        }
        fkhVar21.k2.setVisibility(0);
        switch (this.p1) {
            case -1:
                fkh fkhVar22 = this.N;
                if (fkhVar22 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                    fkhVar22 = null;
                }
                fkhVar22.R1.setVisibility(4);
                fkh fkhVar23 = this.N;
                if (fkhVar23 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                } else {
                    fkhVar2 = fkhVar23;
                }
                fkhVar2.k2.setVisibility(4);
                break;
            case 0:
                fkh fkhVar24 = this.N;
                if (fkhVar24 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                    fkhVar24 = null;
                }
                fkhVar24.Z.setImageResource(R.drawable.ic_image_auto_selected);
                fkh fkhVar25 = this.N;
                if (fkhVar25 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                    fkhVar25 = null;
                }
                fkhVar25.S1.setTextColor(requireActivity().getColor(R.color.t_ffd100));
                fkh fkhVar26 = this.N;
                if (fkhVar26 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                    fkhVar26 = null;
                }
                View view7 = fkhVar26.l2;
                t08.checkNotNullExpressionValue(view7, "vAdjustAuto");
                view7.setVisibility(0);
                fkh fkhVar27 = this.N;
                if (fkhVar27 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                    fkhVar27 = null;
                }
                fkhVar27.R1.setVisibility(4);
                fkh fkhVar28 = this.N;
                if (fkhVar28 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                } else {
                    fkhVar2 = fkhVar28;
                }
                fkhVar2.k2.setVisibility(4);
                break;
            case 1:
                fkh fkhVar29 = this.N;
                if (fkhVar29 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                    fkhVar29 = null;
                }
                fkhVar29.g1.setImageResource(R.drawable.ic_image_brightness_selected);
                fkh fkhVar30 = this.N;
                if (fkhVar30 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                    fkhVar30 = null;
                }
                fkhVar30.T1.setTextColor(requireActivity().getColor(R.color.t_ffd100));
                fkh fkhVar31 = this.N;
                if (fkhVar31 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                } else {
                    fkhVar2 = fkhVar31;
                }
                View view8 = fkhVar2.m2;
                t08.checkNotNullExpressionValue(view8, "vAdjustBrightness");
                view8.setVisibility(0);
                break;
            case 2:
                fkh fkhVar32 = this.N;
                if (fkhVar32 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                    fkhVar32 = null;
                }
                fkhVar32.h1.setImageResource(R.drawable.ic_image_contrast_selected);
                fkh fkhVar33 = this.N;
                if (fkhVar33 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                    fkhVar33 = null;
                }
                fkhVar33.U1.setTextColor(requireActivity().getColor(R.color.t_ffd100));
                fkh fkhVar34 = this.N;
                if (fkhVar34 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                } else {
                    fkhVar2 = fkhVar34;
                }
                View view9 = fkhVar2.n2;
                t08.checkNotNullExpressionValue(view9, "vAdjustContrast");
                view9.setVisibility(0);
                break;
            case 3:
                fkh fkhVar35 = this.N;
                if (fkhVar35 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                    fkhVar35 = null;
                }
                fkhVar35.j1.setImageResource(R.drawable.ic_image_saturability_selected);
                fkh fkhVar36 = this.N;
                if (fkhVar36 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                    fkhVar36 = null;
                }
                fkhVar36.W1.setTextColor(requireActivity().getColor(R.color.t_ffd100));
                fkh fkhVar37 = this.N;
                if (fkhVar37 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                } else {
                    fkhVar2 = fkhVar37;
                }
                View view10 = fkhVar2.p2;
                t08.checkNotNullExpressionValue(view10, "vAdjustSaturation");
                view10.setVisibility(0);
                break;
            case 4:
                fkh fkhVar38 = this.N;
                if (fkhVar38 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                    fkhVar38 = null;
                }
                fkhVar38.k1.setImageResource(R.drawable.ic_image_acutance_selected);
                fkh fkhVar39 = this.N;
                if (fkhVar39 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                    fkhVar39 = null;
                }
                fkhVar39.X1.setTextColor(requireActivity().getColor(R.color.t_ffd100));
                fkh fkhVar40 = this.N;
                if (fkhVar40 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                } else {
                    fkhVar2 = fkhVar40;
                }
                View view11 = fkhVar2.q2;
                t08.checkNotNullExpressionValue(view11, "vAdjustSharpness");
                view11.setVisibility(0);
                break;
            case 5:
                fkh fkhVar41 = this.N;
                if (fkhVar41 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                    fkhVar41 = null;
                }
                fkhVar41.i1.setImageResource(R.drawable.ic_image_sensitometry_selected);
                fkh fkhVar42 = this.N;
                if (fkhVar42 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                    fkhVar42 = null;
                }
                fkhVar42.V1.setTextColor(requireActivity().getColor(R.color.t_ffd100));
                fkh fkhVar43 = this.N;
                if (fkhVar43 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                } else {
                    fkhVar2 = fkhVar43;
                }
                View view12 = fkhVar2.o2;
                t08.checkNotNullExpressionValue(view12, "vAdjustExposure");
                view12.setVisibility(0);
                break;
        }
    }

    private final void switchFilterUI(String str) {
        if (!t08.areEqual(this.m1, str) || this.m1.length() == 0) {
            this.m1 = str;
            for (j38 j38Var : this.n1) {
                if (t08.areEqual(j38Var.c.getTag(), str)) {
                    j38Var.d.setBackgroundResource(R.drawable.border_ffffff_1_corner_12);
                    j38Var.e.setTextColor(requireActivity().getColor(R.color.t_ecf3f3));
                } else {
                    j38Var.d.setBackgroundResource(0);
                    j38Var.e.setTextColor(requireActivity().getColor(R.color.t_818588));
                }
            }
            ekh ekhVar = this.M;
            if (ekhVar == null) {
                t08.throwUninitializedPropertyAccessException("bindingPhoto");
                ekhVar = null;
            }
            ekhVar.c.setImageDrawable(new BitmapDrawable(this.i1.get(this.m1)));
        }
    }

    private final void switchRatioUI(AdvancedPhotoView.a aVar) {
        ekh ekhVar = this.M;
        fkh fkhVar = null;
        if (ekhVar == null) {
            t08.throwUninitializedPropertyAccessException("bindingPhoto");
            ekhVar = null;
        }
        CropOverlayView cropOverlayView = ekhVar.b;
        t08.checkNotNullExpressionValue(cropOverlayView, "covPhotoView");
        cropOverlayView.setVisibility(8);
        fkh fkhVar2 = this.N;
        if (fkhVar2 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar2 = null;
        }
        LinearLayout linearLayout = fkhVar2.P1;
        t08.checkNotNullExpressionValue(linearLayout, "llScaleOrientation");
        linearLayout.setVisibility(0);
        fkh fkhVar3 = this.N;
        if (fkhVar3 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar3 = null;
        }
        fkhVar3.a2.setTextColor(requireActivity().getColor(R.color.t_818588));
        fkh fkhVar4 = this.N;
        if (fkhVar4 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar4 = null;
        }
        fkhVar4.Y1.setTextColor(requireActivity().getColor(R.color.t_818588));
        fkh fkhVar5 = this.N;
        if (fkhVar5 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar5 = null;
        }
        fkhVar5.b2.setTextColor(requireActivity().getColor(R.color.t_818588));
        fkh fkhVar6 = this.N;
        if (fkhVar6 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar6 = null;
        }
        fkhVar6.g2.setTextColor(requireActivity().getColor(R.color.t_818588));
        fkh fkhVar7 = this.N;
        if (fkhVar7 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar7 = null;
        }
        fkhVar7.f2.setTextColor(requireActivity().getColor(R.color.t_818588));
        fkh fkhVar8 = this.N;
        if (fkhVar8 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar8 = null;
        }
        fkhVar8.h2.setTextColor(requireActivity().getColor(R.color.t_818588));
        fkh fkhVar9 = this.N;
        if (fkhVar9 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar9 = null;
        }
        fkhVar9.c2.setTextColor(requireActivity().getColor(R.color.t_818588));
        fkh fkhVar10 = this.N;
        if (fkhVar10 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar10 = null;
        }
        fkhVar10.d2.setTextColor(requireActivity().getColor(R.color.t_818588));
        fkh fkhVar11 = this.N;
        if (fkhVar11 == null) {
            t08.throwUninitializedPropertyAccessException("bindingOperation");
            fkhVar11 = null;
        }
        fkhVar11.e2.setTextColor(requireActivity().getColor(R.color.t_818588));
        switch (b.a[aVar.ordinal()]) {
            case 1:
                fkh fkhVar12 = this.N;
                if (fkhVar12 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                } else {
                    fkhVar = fkhVar12;
                }
                fkhVar.a2.setTextColor(requireActivity().getColor(R.color.t_ecf3f3));
                break;
            case 2:
                fkh fkhVar13 = this.N;
                if (fkhVar13 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                    fkhVar13 = null;
                }
                fkhVar13.Y1.setTextColor(requireActivity().getColor(R.color.t_ecf3f3));
                ekh ekhVar2 = this.M;
                if (ekhVar2 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingPhoto");
                    ekhVar2 = null;
                }
                CropOverlayView cropOverlayView2 = ekhVar2.b;
                t08.checkNotNullExpressionValue(cropOverlayView2, "covPhotoView");
                cropOverlayView2.setVisibility(0);
                fkh fkhVar14 = this.N;
                if (fkhVar14 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                } else {
                    fkhVar = fkhVar14;
                }
                LinearLayout linearLayout2 = fkhVar.P1;
                t08.checkNotNullExpressionValue(linearLayout2, "llScaleOrientation");
                linearLayout2.setVisibility(8);
                break;
            case 3:
                fkh fkhVar15 = this.N;
                if (fkhVar15 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                } else {
                    fkhVar = fkhVar15;
                }
                fkhVar.b2.setTextColor(requireActivity().getColor(R.color.t_ecf3f3));
                break;
            case 4:
                fkh fkhVar16 = this.N;
                if (fkhVar16 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                } else {
                    fkhVar = fkhVar16;
                }
                fkhVar.d2.setTextColor(requireActivity().getColor(R.color.t_ecf3f3));
                break;
            case 5:
                fkh fkhVar17 = this.N;
                if (fkhVar17 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                } else {
                    fkhVar = fkhVar17;
                }
                fkhVar.e2.setTextColor(requireActivity().getColor(R.color.t_ecf3f3));
                break;
            case 6:
                fkh fkhVar18 = this.N;
                if (fkhVar18 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                } else {
                    fkhVar = fkhVar18;
                }
                fkhVar.f2.setTextColor(requireActivity().getColor(R.color.t_ecf3f3));
                break;
            case 7:
                fkh fkhVar19 = this.N;
                if (fkhVar19 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                } else {
                    fkhVar = fkhVar19;
                }
                fkhVar.g2.setTextColor(requireActivity().getColor(R.color.t_ecf3f3));
                break;
            case 8:
                fkh fkhVar20 = this.N;
                if (fkhVar20 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                } else {
                    fkhVar = fkhVar20;
                }
                fkhVar.h2.setTextColor(requireActivity().getColor(R.color.t_ecf3f3));
                break;
            case 9:
                fkh fkhVar21 = this.N;
                if (fkhVar21 == null) {
                    t08.throwUninitializedPropertyAccessException("bindingOperation");
                } else {
                    fkhVar = fkhVar21;
                }
                fkhVar.c2.setTextColor(requireActivity().getColor(R.color.t_ecf3f3));
                break;
        }
    }

    @Override // com.eyevue.glassapp.view.photo.BaseMediaFragment
    public void f(int i) {
        super.f(i);
        if (i < 0 || i >= 100) {
            ((oi6) this.binding).e.setVisibility(8);
            ((oi6) this.binding).c.setVisibility(0);
        } else {
            ((oi6) this.binding).e.setVisibility(0);
            ((oi6) this.binding).c.setVisibility(8);
        }
        ((oi6) this.binding).L.setCurrent(i);
    }

    @Override // com.eyevue.glassapp.view.photo.BaseMediaFragment, com.watchfun.base.BaseFragment
    public void initView() {
        super.initView();
        initMListener();
        String str = this.b;
        t08.checkNotNullExpressionValue(str, "curFileUri");
        previewImage(str);
        T t = this.binding;
        t08.checkNotNull(t);
        ((oi6) t).H.setWatermarkResource(R.drawable.ic_watermask);
        T t2 = this.binding;
        t08.checkNotNull(t2);
        ((oi6) t2).H.setWatermarkVisible(true);
        of1.launch$default(ks8.getLifecycleScope(this), g84.getIO(), null, new g(null), 2, null);
    }

    @Override // com.watchfun.base.BaseFragment
    @dza
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public oi6 provideViewBinding(@k1b ViewGroup viewGroup) {
        oi6 oi6VarInflate = oi6.inflate(getLayoutInflater(), viewGroup, false);
        t08.checkNotNullExpressionValue(oi6VarInflate, "inflate(...)");
        return oi6VarInflate;
    }

    @Override // com.watchfun.base.BaseFragment
    public void loadData() {
    }

    @Override // com.eyevue.glassapp.view.photo.BaseMediaFragment, com.watchfun.base.BaseFragment, com.watchfun.base.LazyLoadFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // com.eyevue.glassapp.view.photo.BaseMediaFragment, com.watchfun.base.LazyLoadFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
    }

    @Override // com.eyevue.glassapp.view.photo.BaseMediaFragment, com.watchfun.base.BaseFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@dza View view, @k1b Bundle bundle) {
        t08.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Log.e("xtest", "ImageFragment的UI加载完毕,此时的图片地址：" + this.b);
    }

    @Override // com.eyevue.glassapp.view.photo.BaseMediaFragment
    public void setCurrentPosition(int i) {
        this.d = i;
    }

    @Override // com.eyevue.glassapp.view.photo.BaseMediaFragment
    public void updateMedia(@dza String str) {
        t08.checkNotNullParameter(str, "filePath");
        super.updateMedia(str);
        this.b = str;
        previewImage(str);
    }
}
