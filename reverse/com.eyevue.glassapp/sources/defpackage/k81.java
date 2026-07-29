package defpackage;

import android.R;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.viewpager.widget.ViewPager;
import com.mylhyl.circledialog.params.AdParams;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class k81 extends RelativeLayout implements dh, ViewPager.j {
    public AdParams a;
    public qi7 b;
    public ViewPager c;
    public LinearLayout d;
    public List<View> e;
    public List<String> f;
    public okb m;

    public class b extends lub {

        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (k81.this.m != null) {
                    k81.this.m.onItemClick(view, k81.this.c.getCurrentItem() % k81.this.e.size());
                }
            }
        }

        private b() {
        }

        @Override // defpackage.lub
        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        }

        @Override // defpackage.lub
        public int getCount() {
            if (k81.this.e == null) {
                return 0;
            }
            return k81.this.e.size();
        }

        @Override // defpackage.lub
        public int getItemPosition(Object obj) {
            return -2;
        }

        @Override // defpackage.lub
        public Object instantiateItem(ViewGroup viewGroup, int i) {
            if (k81.this.e == null || k81.this.e.get(i) == null) {
                return null;
            }
            int size = i % k81.this.e.size();
            View view = (View) k81.this.e.get(size);
            view.setOnClickListener(new a());
            if (k81.this.f != null && !k81.this.f.isEmpty() && k81.this.b != null) {
                k81.this.b.loadImage(k81.this.getContext(), (ImageView) view, (String) k81.this.f.get(size));
            }
            ViewParent parent = view.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(view);
            }
            viewGroup.addView(view);
            return view;
        }

        @Override // defpackage.lub
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }
    }

    public k81(Context context, AdParams adParams, qi7 qi7Var) {
        super(context);
        this.a = adParams;
        this.b = qi7Var;
        init();
    }

    private void init() {
        initViewPager();
        initIndicator();
    }

    private void initIndicator() {
        if (this.a.c) {
            LinearLayout linearLayout = this.d;
            if (linearLayout != null) {
                linearLayout.removeAllViews();
            }
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            this.d = linearLayout2;
            linearLayout2.setOrientation(0);
            this.d.setGravity(16);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, 80);
            layoutParams.addRule(14);
            layoutParams.addRule(8, R.id.list);
            this.d.setLayoutParams(layoutParams);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            int iDp2px = com.mylhyl.circledialog.a.dp2px(getContext(), this.a.e);
            layoutParams2.setMargins(iDp2px, 0, iDp2px, 0);
            for (int i = 0; i < this.e.size(); i++) {
                ImageView imageView = new ImageView(getContext());
                imageView.setSelected(true);
                imageView.setLayoutParams(layoutParams2);
                int i2 = this.a.d;
                if (i2 != 0) {
                    imageView.setImageResource(i2);
                } else {
                    imageView.setImageDrawable(new bf1.a(-1, 20));
                }
                this.d.addView(imageView);
            }
            addView(this.d);
            pageSelectedToPoint(0);
        }
    }

    private void initViewPager() {
        dyh dyhVar = new dyh(getContext());
        this.c = dyhVar;
        dyhVar.setId(R.id.list);
        this.e = new ArrayList();
        AdParams adParams = this.a;
        int i = 0;
        if (adParams.b != null) {
            this.f = new ArrayList();
            String[] strArr = this.a.b;
            int length = strArr.length;
            while (i < length) {
                String str = strArr[i];
                ImageView imageView = new ImageView(getContext());
                imageView.setAdjustViewBounds(true);
                this.e.add(imageView);
                this.f.add(str);
                i++;
            }
        } else {
            int[] iArr = adParams.a;
            if (iArr != null) {
                int length2 = iArr.length;
                while (i < length2) {
                    int i2 = iArr[i];
                    ImageView imageView2 = new ImageView(getContext());
                    imageView2.setAdjustViewBounds(true);
                    imageView2.setImageResource(i2);
                    this.e.add(imageView2);
                    i++;
                }
            }
        }
        this.c.setAdapter(new b());
        this.c.addOnPageChangeListener(this);
        this.c.setOverScrollMode(2);
        addView(this.c);
    }

    private void pageSelectedToPoint(int i) {
        LinearLayout linearLayout;
        if (!this.a.c || (linearLayout = this.d) == null) {
            return;
        }
        int childCount = linearLayout.getChildCount();
        int i2 = 0;
        while (i2 < childCount) {
            View childAt = this.d.getChildAt(i2);
            childAt.setSelected(i2 == i);
            childAt.requestLayout();
            i2++;
        }
    }

    @Override // defpackage.dh
    public View getView() {
        return this;
    }

    @Override // androidx.viewpager.widget.ViewPager.j
    public void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.j
    public void onPageScrolled(int i, float f, int i2) {
    }

    @Override // androidx.viewpager.widget.ViewPager.j
    public void onPageSelected(int i) {
        pageSelectedToPoint(i % this.e.size());
    }

    @Override // defpackage.dh
    public void regOnImageClickListener(okb okbVar) {
        this.m = okbVar;
    }
}
