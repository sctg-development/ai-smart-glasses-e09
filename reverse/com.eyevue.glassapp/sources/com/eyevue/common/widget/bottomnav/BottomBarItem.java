package com.eyevue.common.widget.bottomnav;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.eyevue.common.R;
import defpackage.f9h;
import defpackage.kya;
import defpackage.l1b;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class BottomBarItem extends LinearLayout {
    public int C;
    public int F;
    public boolean H;
    public Drawable L;
    public int M;
    public int N;
    public int Q;
    public Context a;
    public Drawable b;
    public Drawable c;
    public String d;
    public boolean e;
    public int f;
    public int g1;
    public int h1;
    public int i1;
    public Drawable j1;
    public int k1;
    public int l1;
    public int m;
    public Drawable m1;
    public Drawable n1;
    public String o1;
    public boolean p1;
    public ImageView q1;
    public LottieAnimationView r1;
    public TextView s1;
    public TextView t1;
    public TextView u1;
    public TextView v1;

    public static final class a {
        public final Context a;
        public Drawable b;
        public Drawable c;
        public String d;
        public int f;
        public int i;
        public boolean j;
        public Drawable k;
        public int l;
        public int m;
        public int n;
        public int o;
        public Drawable r;
        public int s;
        public Drawable u;
        public Drawable v;
        public String w;
        public boolean e = false;
        public int g = getColor(R.color.base_tab_text_99999);
        public int h = getColor(R.color.base_common_red);
        public int q = getColor(R.color.base_common_white);
        public int p = 99;
        public int t = getColor(R.color.base_common_white);

        public a(Context context) {
            this.a = context;
            this.f = f9h.sp2px(context, 12.0f);
            this.o = f9h.sp2px(context, 10.0f);
            this.s = f9h.sp2px(context, 6.0f);
        }

        private int getColor(int colorId) {
            return this.a.getResources().getColor(colorId);
        }

        public BottomBarItem create(Drawable normalIcon, Drawable selectedIcon, String text) {
            this.b = normalIcon;
            this.c = selectedIcon;
            this.d = text;
            return new BottomBarItem(this.a).create(this);
        }

        public a iconHeight(int iconHeight) {
            this.m = iconHeight;
            return this;
        }

        public a iconWidth(int iconWidth) {
            this.l = iconWidth;
            return this;
        }

        public a itemPadding(int itemPadding) {
            this.n = itemPadding;
            return this;
        }

        public a lottieJson(String lottieJson) {
            this.w = lottieJson;
            return this;
        }

        public a marginTop(int marginTop) {
            this.i = marginTop;
            return this;
        }

        public a msgTextBg(Drawable msgTextBg) {
            this.u = msgTextBg;
            return this;
        }

        public a msgTextColor(int msgTextColor) {
            this.t = getColor(msgTextColor);
            return this;
        }

        public a msgTextSize(int msgTextSize) {
            this.s = f9h.sp2px(this.a, msgTextSize);
            return this;
        }

        public a normalIcon(Drawable normalIcon) {
            this.b = normalIcon;
            return this;
        }

        public a notifyPointBg(Drawable notifyPointBg) {
            this.v = notifyPointBg;
            return this;
        }

        public a openTouchBg(boolean openTouchBg) {
            this.j = openTouchBg;
            return this;
        }

        public a selectedIcon(Drawable selectedIcon) {
            this.c = selectedIcon;
            return this;
        }

        public a title(int titleId) {
            this.d = this.a.getString(titleId);
            return this;
        }

        public a titleNormalColor(int titleNormalColor) {
            this.g = getColor(titleNormalColor);
            return this;
        }

        public a titleSelectedColor(int titleSelectedColor) {
            this.h = getColor(titleSelectedColor);
            return this;
        }

        public a titleTextBold(boolean titleTextBold) {
            this.e = titleTextBold;
            return this;
        }

        public a titleTextSize(int titleTextSize) {
            this.f = f9h.sp2px(this.a, titleTextSize);
            return this;
        }

        public a touchDrawable(Drawable touchDrawable) {
            this.k = touchDrawable;
            return this;
        }

        public a unreadNumThreshold(int unreadNumThreshold) {
            this.p = unreadNumThreshold;
            return this;
        }

        public a unreadTextBg(Drawable unreadTextBg) {
            this.r = unreadTextBg;
            return this;
        }

        public a unreadTextColor(int unreadTextColor) {
            this.q = getColor(unreadTextColor);
            return this;
        }

        public a unreadTextSize(int unreadTextSize) {
            this.o = f9h.sp2px(this.a, unreadTextSize);
            return this;
        }

        public a title(String title) {
            this.d = title;
            return this;
        }

        public BottomBarItem create(int normalIconId, int selectedIconId, String text) {
            return create(f9h.getDrawable(this.a, normalIconId), f9h.getDrawable(this.a, selectedIconId), text);
        }
    }

    public BottomBarItem(Context context) {
        super(context);
        this.e = false;
        this.f = 12;
        this.F = 0;
        this.H = false;
        this.g1 = 10;
        this.h1 = 99;
        this.k1 = 6;
    }

    private void checkValues() {
        boolean z = this.p1;
        if (!z && this.b == null) {
            throw new IllegalStateException("You have not set the normal icon");
        }
        if (!z && this.c == null) {
            throw new IllegalStateException("You have not set the selected icon");
        }
        if (this.H && this.L == null) {
            throw new IllegalStateException("Touch effect is turned on, but touchDrawable is not specified");
        }
        if (this.j1 == null) {
            this.j1 = getResources().getDrawable(R.drawable.base_shape_unread, null);
        }
        if (this.m1 == null) {
            this.m1 = getResources().getDrawable(R.drawable.base_shape_msg, null);
        }
        if (this.n1 == null) {
            this.n1 = getResources().getDrawable(R.drawable.base_shape_notify_point, null);
        }
    }

    private void init() {
        int i;
        setOrientation(1);
        setGravity(17);
        View viewInitView = initView();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.q1.getLayoutParams();
        int i2 = this.M;
        if (i2 != 0 && (i = this.N) != 0) {
            layoutParams.width = i2;
            layoutParams.height = i;
        }
        if (this.p1) {
            this.r1.setLayoutParams(layoutParams);
            this.r1.setAnimation(this.o1);
            this.r1.setRepeatCount(0);
        } else {
            this.q1.setImageDrawable(this.b);
            this.q1.setLayoutParams(layoutParams);
        }
        this.v1.setTextSize(0, this.f);
        this.v1.getPaint().setFakeBoldText(this.e);
        this.s1.setTextSize(0, this.g1);
        this.s1.setTextColor(this.i1);
        this.s1.setBackground(this.j1);
        this.u1.setTextSize(0, this.k1);
        this.u1.setTextColor(this.l1);
        this.u1.setBackground(this.m1);
        this.t1.setBackground(this.n1);
        this.v1.setTextColor(this.m);
        this.v1.setText(this.d);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.v1.getLayoutParams();
        layoutParams2.topMargin = this.F;
        this.v1.setLayoutParams(layoutParams2);
        if (this.H) {
            setBackground(this.L);
        }
        addView(viewInitView);
    }

    private void initAttrs(TypedArray ta) {
        this.b = ta.getDrawable(R.styleable.BottomBarItem_iconNormal);
        this.c = ta.getDrawable(R.styleable.BottomBarItem_iconSelected);
        this.d = ta.getString(R.styleable.BottomBarItem_itemText);
        this.e = ta.getBoolean(R.styleable.BottomBarItem_itemTextBold, this.e);
        this.f = ta.getDimensionPixelSize(R.styleable.BottomBarItem_itemTextSize, f9h.sp2px(this.a, this.f));
        this.m = ta.getColor(R.styleable.BottomBarItem_textColorNormal, f9h.getColor(this.a, R.color.base_tab_text_normal_color));
        this.C = ta.getColor(R.styleable.BottomBarItem_textColorSelected, f9h.getColor(this.a, R.color.base_tab_text_selected_color));
        this.F = ta.getDimensionPixelSize(R.styleable.BottomBarItem_itemMarginTop, f9h.dip2Px(this.a, this.F));
        this.H = ta.getBoolean(R.styleable.BottomBarItem_openTouchBg, this.H);
        this.L = ta.getDrawable(R.styleable.BottomBarItem_touchDrawable);
        this.M = ta.getDimensionPixelSize(R.styleable.BottomBarItem_iconWidth, 0);
        this.N = ta.getDimensionPixelSize(R.styleable.BottomBarItem_iconHeight, 0);
        this.Q = ta.getDimensionPixelSize(R.styleable.BottomBarItem_itemPadding, 0);
        this.g1 = ta.getDimensionPixelSize(R.styleable.BottomBarItem_unreadTextSize, f9h.sp2px(this.a, this.g1));
        this.i1 = ta.getColor(R.styleable.BottomBarItem_unreadTextColor, f9h.getColor(this.a, R.color.base_common_white));
        this.j1 = ta.getDrawable(R.styleable.BottomBarItem_unreadTextBg);
        this.k1 = ta.getDimensionPixelSize(R.styleable.BottomBarItem_msgTextSize, f9h.sp2px(this.a, this.k1));
        this.l1 = ta.getColor(R.styleable.BottomBarItem_msgTextColor, f9h.getColor(this.a, R.color.base_common_white));
        this.m1 = ta.getDrawable(R.styleable.BottomBarItem_msgTextBg);
        this.n1 = ta.getDrawable(R.styleable.BottomBarItem_notifyPointBg);
        this.h1 = ta.getInteger(R.styleable.BottomBarItem_unreadThreshold, this.h1);
        String string = ta.getString(R.styleable.BottomBarItem_lottieJson);
        this.o1 = string;
        this.p1 = !TextUtils.isEmpty(string);
    }

    @kya
    private View initView() {
        View viewInflate = View.inflate(this.a, R.layout.base_item_bottom_bar, null);
        int i = this.Q;
        if (i != 0) {
            viewInflate.setPadding(i, i, i, i);
        }
        this.q1 = (ImageView) viewInflate.findViewById(R.id.iv_icon);
        this.r1 = (LottieAnimationView) viewInflate.findViewById(R.id.lottieView);
        this.s1 = (TextView) viewInflate.findViewById(R.id.tv_unred_num);
        this.u1 = (TextView) viewInflate.findViewById(R.id.tv_msg);
        this.t1 = (TextView) viewInflate.findViewById(R.id.tv_point);
        this.v1 = (TextView) viewInflate.findViewById(R.id.tv_text);
        this.q1.setVisibility(this.p1 ? 8 : 0);
        this.r1.setVisibility(this.p1 ? 0 : 8);
        return viewInflate;
    }

    private void setTvVisible(TextView tv) {
        this.s1.setVisibility(8);
        this.u1.setVisibility(8);
        this.t1.setVisibility(8);
        tv.setVisibility(0);
    }

    public BottomBarItem create(a builder) {
        this.a = builder.a;
        this.b = builder.b;
        this.c = builder.c;
        this.d = builder.d;
        this.e = builder.e;
        this.f = builder.f;
        this.m = builder.g;
        this.C = builder.h;
        this.F = builder.i;
        this.H = builder.j;
        this.L = builder.k;
        this.M = builder.l;
        this.N = builder.m;
        this.Q = builder.n;
        this.g1 = builder.o;
        this.i1 = builder.q;
        this.j1 = builder.r;
        this.h1 = builder.p;
        this.k1 = builder.s;
        this.l1 = builder.t;
        this.m1 = builder.u;
        this.n1 = builder.v;
        this.o1 = builder.w;
        checkValues();
        init();
        return this;
    }

    public ImageView getImageView() {
        return this.q1;
    }

    public TextView getTextView() {
        return this.v1;
    }

    public int getUnreadNumThreshold() {
        return this.h1;
    }

    public void hideMsg() {
        this.u1.setVisibility(8);
    }

    public void hideNotify() {
        this.t1.setVisibility(8);
    }

    public void refreshTab(boolean isSelected) {
        setSelected(isSelected);
        refreshTab();
    }

    public void setMsg(String msg) {
        setTvVisible(this.u1);
        this.u1.setText(msg);
    }

    public void setNormalIcon(Drawable normalIcon) {
        this.b = normalIcon;
        refreshTab();
    }

    public void setSelectedIcon(Drawable selectedIcon) {
        this.c = selectedIcon;
        refreshTab();
    }

    public void setUnreadNum(int unreadNum) {
        setTvVisible(this.s1);
        if (unreadNum <= 0) {
            this.s1.setVisibility(8);
            return;
        }
        int i = this.h1;
        if (unreadNum <= i) {
            this.s1.setText(String.valueOf(unreadNum));
        } else {
            this.s1.setText(String.format(Locale.CHINA, "%d+", Integer.valueOf(i)));
        }
    }

    public void setUnreadNumThreshold(int unreadNumThreshold) {
        this.h1 = unreadNumThreshold;
    }

    public void showNotify() {
        setTvVisible(this.t1);
    }

    public void refreshTab() {
        if (this.p1) {
            if (isSelected()) {
                this.r1.playAnimation();
            } else {
                this.r1.cancelAnimation();
                this.r1.setProgress(0.0f);
            }
        } else {
            this.q1.setImageDrawable(isSelected() ? this.c : this.b);
        }
        this.v1.setTextColor(isSelected() ? this.C : this.m);
    }

    public void setNormalIcon(int resId) {
        setNormalIcon(f9h.getDrawable(this.a, resId));
    }

    public void setSelectedIcon(int resId) {
        setSelectedIcon(f9h.getDrawable(this.a, resId));
    }

    public BottomBarItem(Context context, @l1b AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public BottomBarItem(Context context, @l1b AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.e = false;
        this.f = 12;
        this.F = 0;
        this.H = false;
        this.g1 = 10;
        this.h1 = 99;
        this.k1 = 6;
        this.a = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.BottomBarItem);
        initAttrs(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        checkValues();
        init();
    }
}
