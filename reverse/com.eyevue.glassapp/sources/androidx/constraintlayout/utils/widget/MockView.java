package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.R;

/* JADX INFO: loaded from: classes.dex */
public class MockView extends View {
    public int C;
    public int F;
    public int H;
    public int L;
    public Paint a;
    public Paint b;
    public Paint c;
    public boolean d;
    public boolean e;
    public String f;
    public Rect m;

    public MockView(Context context) {
        super(context);
        this.a = new Paint();
        this.b = new Paint();
        this.c = new Paint();
        this.d = true;
        this.e = true;
        this.f = null;
        this.m = new Rect();
        this.C = Color.argb(255, 0, 0, 0);
        this.F = Color.argb(255, 200, 200, 200);
        this.H = Color.argb(255, 50, 50, 50);
        this.L = 4;
        init(context, null);
    }

    private void init(Context context, AttributeSet attrs) {
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.MockView);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.MockView_mock_label) {
                    this.f = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == R.styleable.MockView_mock_showDiagonals) {
                    this.d = typedArrayObtainStyledAttributes.getBoolean(index, this.d);
                } else if (index == R.styleable.MockView_mock_diagonalsColor) {
                    this.C = typedArrayObtainStyledAttributes.getColor(index, this.C);
                } else if (index == R.styleable.MockView_mock_labelBackgroundColor) {
                    this.H = typedArrayObtainStyledAttributes.getColor(index, this.H);
                } else if (index == R.styleable.MockView_mock_labelColor) {
                    this.F = typedArrayObtainStyledAttributes.getColor(index, this.F);
                } else if (index == R.styleable.MockView_mock_showLabel) {
                    this.e = typedArrayObtainStyledAttributes.getBoolean(index, this.e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.f == null) {
            try {
                this.f = context.getResources().getResourceEntryName(getId());
            } catch (Exception unused) {
            }
        }
        this.a.setColor(this.C);
        this.a.setAntiAlias(true);
        this.b.setColor(this.F);
        this.b.setAntiAlias(true);
        this.c.setColor(this.H);
        this.L = Math.round(this.L * (getResources().getDisplayMetrics().xdpi / 160.0f));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.d) {
            width--;
            height--;
            float f = width;
            float f2 = height;
            canvas.drawLine(0.0f, 0.0f, f, f2, this.a);
            canvas.drawLine(0.0f, f2, f, 0.0f, this.a);
            canvas.drawLine(0.0f, 0.0f, f, 0.0f, this.a);
            canvas.drawLine(f, 0.0f, f, f2, this.a);
            canvas.drawLine(f, f2, 0.0f, f2, this.a);
            canvas.drawLine(0.0f, f2, 0.0f, 0.0f, this.a);
        }
        String str = this.f;
        if (str == null || !this.e) {
            return;
        }
        this.b.getTextBounds(str, 0, str.length(), this.m);
        float fWidth = (width - this.m.width()) / 2.0f;
        float fHeight = ((height - this.m.height()) / 2.0f) + this.m.height();
        this.m.offset((int) fWidth, (int) fHeight);
        Rect rect = this.m;
        int i = rect.left;
        int i2 = this.L;
        rect.set(i - i2, rect.top - i2, rect.right + i2, rect.bottom + i2);
        canvas.drawRect(this.m, this.c);
        canvas.drawText(this.f, fWidth, fHeight, this.b);
    }

    public MockView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.a = new Paint();
        this.b = new Paint();
        this.c = new Paint();
        this.d = true;
        this.e = true;
        this.f = null;
        this.m = new Rect();
        this.C = Color.argb(255, 0, 0, 0);
        this.F = Color.argb(255, 200, 200, 200);
        this.H = Color.argb(255, 50, 50, 50);
        this.L = 4;
        init(context, attrs);
    }

    public MockView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.a = new Paint();
        this.b = new Paint();
        this.c = new Paint();
        this.d = true;
        this.e = true;
        this.f = null;
        this.m = new Rect();
        this.C = Color.argb(255, 0, 0, 0);
        this.F = Color.argb(255, 200, 200, 200);
        this.H = Color.argb(255, 50, 50, 50);
        this.L = 4;
        init(context, attrs);
    }
}
