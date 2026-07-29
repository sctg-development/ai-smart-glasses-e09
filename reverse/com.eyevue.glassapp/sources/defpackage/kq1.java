package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
@smd(17)
public class kq1 extends mq1 {

    public class a implements ftd.a {
        public a() {
        }

        @Override // ftd.a
        public void drawRoundRect(Canvas canvas, RectF rectF, float f, Paint paint) {
            canvas.drawRoundRect(rectF, f, f, paint);
        }
    }

    @Override // defpackage.mq1, defpackage.pq1
    public void initStatic() {
        ftd.s = new a();
    }
}
