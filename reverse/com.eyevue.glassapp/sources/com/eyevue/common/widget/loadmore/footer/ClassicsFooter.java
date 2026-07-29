package com.eyevue.common.widget.loadmore.footer;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.eyevue.common.R;
import defpackage.c80;
import defpackage.ced;
import defpackage.fed;
import defpackage.ged;
import defpackage.kya;
import defpackage.m92;
import defpackage.obf;
import defpackage.owc;
import defpackage.p5f;

/* JADX INFO: loaded from: classes4.dex */
public class ClassicsFooter extends ClassicsAbstract<ClassicsFooter> implements ced {
    public static String q1;
    public static String r1;
    public static String s1;
    public static String t1;
    public static String u1;
    public static String v1;
    public static String w1;
    public String i1;
    public String j1;
    public String k1;
    public String l1;
    public String m1;
    public String n1;
    public String o1;
    public boolean p1;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ged.values().length];
            a = iArr;
            try {
                iArr[ged.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ged.PullUpToLoad.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ged.Loading.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ged.LoadReleased.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[ged.ReleaseToLoad.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[ged.Refreshing.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public ClassicsFooter(Context context) {
        this(context, null);
    }

    @Override // com.eyevue.common.widget.loadmore.footer.ClassicsAbstract, com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.zdd
    public int onFinish(@kya fed layout, boolean success) {
        super.onFinish(layout, success);
        if (this.p1) {
            return 0;
        }
        this.d.setText(success ? this.m1 : this.n1);
        return this.N;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.wnb
    public void onStateChanged(@kya fed refreshLayout, @kya ged oldState, @kya ged newState) {
        ImageView imageView = this.e;
        if (this.p1) {
            return;
        }
        switch (a.a[newState.ordinal()]) {
            case 1:
                imageView.setVisibility(0);
                break;
            case 2:
                break;
            case 3:
            case 4:
                imageView.setVisibility(8);
                this.d.setText(this.k1);
                return;
            case 5:
                this.d.setText(this.j1);
                imageView.animate().rotation(0.0f);
                return;
            case 6:
                this.d.setText(this.l1);
                imageView.setVisibility(8);
                return;
            default:
                return;
        }
        this.d.setText(this.i1);
        imageView.animate().rotation(180.0f);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.ced
    public boolean setNoMoreData(boolean noMoreData) {
        if (this.p1 == noMoreData) {
            return true;
        }
        this.p1 = noMoreData;
        ImageView imageView = this.e;
        if (noMoreData) {
            this.d.setText(this.o1);
            imageView.setVisibility(8);
            return true;
        }
        this.d.setText(this.i1);
        imageView.setVisibility(0);
        return true;
    }

    @Override // com.eyevue.common.widget.loadmore.footer.ClassicsAbstract, com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.zdd
    @Deprecated
    public void setPrimaryColors(@m92 int... colors) {
        if (this.b == obf.f) {
            super.setPrimaryColors(colors);
        }
    }

    public ClassicsFooter(Context context, AttributeSet attrs) {
        super(context, attrs, 0);
        this.p1 = false;
        View.inflate(context, R.layout.srl_classics_footer, this);
        ImageView imageView = (ImageView) findViewById(R.id.srl_classics_arrow);
        this.e = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.srl_classics_progress);
        this.f = imageView2;
        this.d = (TextView) findViewById(R.id.srl_classics_title);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.ClassicsFooter);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ClassicsFooter_srlDrawableMarginRight, p5f.dp2px(20.0f));
        layoutParams2.rightMargin = dimensionPixelSize;
        layoutParams.rightMargin = dimensionPixelSize;
        layoutParams.width = typedArrayObtainStyledAttributes.getLayoutDimension(R.styleable.ClassicsFooter_srlDrawableArrowSize, layoutParams.width);
        layoutParams.height = typedArrayObtainStyledAttributes.getLayoutDimension(R.styleable.ClassicsFooter_srlDrawableArrowSize, layoutParams.height);
        layoutParams2.width = typedArrayObtainStyledAttributes.getLayoutDimension(R.styleable.ClassicsFooter_srlDrawableProgressSize, layoutParams2.width);
        layoutParams2.height = typedArrayObtainStyledAttributes.getLayoutDimension(R.styleable.ClassicsFooter_srlDrawableProgressSize, layoutParams2.height);
        layoutParams.width = typedArrayObtainStyledAttributes.getLayoutDimension(R.styleable.ClassicsFooter_srlDrawableSize, layoutParams.width);
        layoutParams.height = typedArrayObtainStyledAttributes.getLayoutDimension(R.styleable.ClassicsFooter_srlDrawableSize, layoutParams.height);
        layoutParams2.width = typedArrayObtainStyledAttributes.getLayoutDimension(R.styleable.ClassicsFooter_srlDrawableSize, layoutParams2.width);
        layoutParams2.height = typedArrayObtainStyledAttributes.getLayoutDimension(R.styleable.ClassicsFooter_srlDrawableSize, layoutParams2.height);
        this.N = typedArrayObtainStyledAttributes.getInt(R.styleable.ClassicsFooter_srlFinishDuration, this.N);
        this.b = obf.i[typedArrayObtainStyledAttributes.getInt(R.styleable.ClassicsFooter_srlClassicsSpinnerStyle, this.b.a)];
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.ClassicsFooter_srlDrawableArrow)) {
            this.e.setImageDrawable(typedArrayObtainStyledAttributes.getDrawable(R.styleable.ClassicsFooter_srlDrawableArrow));
        } else if (this.e.getDrawable() == null) {
            c80 c80Var = new c80();
            this.C = c80Var;
            c80Var.setColor(-10066330);
            this.e.setImageDrawable(this.C);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.ClassicsFooter_srlDrawableProgress)) {
            this.f.setImageDrawable(typedArrayObtainStyledAttributes.getDrawable(R.styleable.ClassicsFooter_srlDrawableProgress));
        } else if (this.f.getDrawable() == null) {
            owc owcVar = new owc();
            this.F = owcVar;
            owcVar.setColor(-10066330);
            this.f.setImageDrawable(this.F);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.ClassicsFooter_srlTextSizeTitle)) {
            this.d.setTextSize(0, typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ClassicsFooter_srlTextSizeTitle, p5f.dp2px(16.0f)));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.ClassicsFooter_srlPrimaryColor)) {
            super.setPrimaryColor(typedArrayObtainStyledAttributes.getColor(R.styleable.ClassicsFooter_srlPrimaryColor, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.ClassicsFooter_srlAccentColor)) {
            super.setAccentColor(typedArrayObtainStyledAttributes.getColor(R.styleable.ClassicsFooter_srlAccentColor, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.ClassicsFooter_srlTextPulling)) {
            this.i1 = typedArrayObtainStyledAttributes.getString(R.styleable.ClassicsFooter_srlTextPulling);
        } else {
            String str = q1;
            if (str != null) {
                this.i1 = str;
            } else {
                this.i1 = context.getString(R.string.eyevue_srl_footer_pulling);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.ClassicsFooter_srlTextRelease)) {
            this.j1 = typedArrayObtainStyledAttributes.getString(R.styleable.ClassicsFooter_srlTextRelease);
        } else {
            String str2 = r1;
            if (str2 != null) {
                this.j1 = str2;
            } else {
                this.j1 = context.getString(R.string.eyevue_srl_footer_release);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.ClassicsFooter_srlTextLoading)) {
            this.k1 = typedArrayObtainStyledAttributes.getString(R.styleable.ClassicsFooter_srlTextLoading);
        } else {
            String str3 = s1;
            if (str3 != null) {
                this.k1 = str3;
            } else {
                this.k1 = context.getString(R.string.eyevue_srl_footer_loading);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.ClassicsFooter_srlTextRefreshing)) {
            this.l1 = typedArrayObtainStyledAttributes.getString(R.styleable.ClassicsFooter_srlTextRefreshing);
        } else {
            String str4 = t1;
            if (str4 != null) {
                this.l1 = str4;
            } else {
                this.l1 = context.getString(R.string.eyevue_srl_footer_refreshing);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.ClassicsFooter_srlTextFinish)) {
            this.m1 = typedArrayObtainStyledAttributes.getString(R.styleable.ClassicsFooter_srlTextFinish);
        } else {
            String str5 = u1;
            if (str5 != null) {
                this.m1 = str5;
            } else {
                this.m1 = context.getString(R.string.eyevue_srl_footer_finish);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.ClassicsFooter_srlTextFailed)) {
            this.n1 = typedArrayObtainStyledAttributes.getString(R.styleable.ClassicsFooter_srlTextFailed);
        } else {
            String str6 = v1;
            if (str6 != null) {
                this.n1 = str6;
            } else {
                this.n1 = context.getString(R.string.eyevue_srl_footer_failed);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.ClassicsFooter_srlTextNothing)) {
            this.o1 = typedArrayObtainStyledAttributes.getString(R.styleable.ClassicsFooter_srlTextNothing);
        } else {
            String str7 = w1;
            if (str7 != null) {
                this.o1 = str7;
            } else {
                this.o1 = context.getString(R.string.eyevue_srl_footer_nothing);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        imageView2.animate().setInterpolator(null);
        this.d.setText(isInEditMode() ? this.k1 : this.i1);
        if (isInEditMode()) {
            imageView.setVisibility(8);
        } else {
            imageView2.setVisibility(8);
        }
    }
}
