package defpackage;

import android.graphics.Point;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public class ch4 {
    public final View a;
    public final a b;
    public int c;
    public int d;
    public boolean e;
    public final View.OnLongClickListener f = new View.OnLongClickListener() { // from class: ah4
        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            return this.a.onLongClick(view);
        }
    };
    public final View.OnTouchListener g = new View.OnTouchListener() { // from class: bh4
        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            return this.a.onTouch(view, motionEvent);
        }
    };

    public interface a {
        boolean onDragStart(@kya View view, @kya ch4 ch4Var);
    }

    public ch4(@kya View view, @kya a aVar) {
        this.a = view;
        this.b = aVar;
    }

    public void attach() {
        this.a.setOnLongClickListener(this.f);
        this.a.setOnTouchListener(this.g);
    }

    public void detach() {
        this.a.setOnLongClickListener(null);
        this.a.setOnTouchListener(null);
    }

    public void getTouchPosition(@kya Point point) {
        point.set(this.c, this.d);
    }

    public boolean onLongClick(@kya View view) {
        if (this.e) {
            return true;
        }
        boolean zOnDragStart = this.b.onDragStart(view, this);
        this.e = zOnDragStart;
        return zOnDragStart;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0046  */
    public boolean onTouch(@kya View view, @kya MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.c = x;
            this.d = y;
        } else if (action == 1) {
            this.e = false;
        } else if (action != 2) {
            if (action == 3) {
                this.e = false;
            }
        } else if (dja.isFromSource(motionEvent, 8194) && (motionEvent.getButtonState() & 1) != 0 && !this.e && (this.c != x || this.d != y)) {
            this.c = x;
            this.d = y;
            boolean zOnDragStart = this.b.onDragStart(view, this);
            this.e = zOnDragStart;
            return zOnDragStart;
        }
        return false;
    }
}
