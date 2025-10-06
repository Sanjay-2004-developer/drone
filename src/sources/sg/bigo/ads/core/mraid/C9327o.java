package sg.bigo.ads.core.mraid;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* renamed from: sg.bigo.ads.core.mraid.o */
/* loaded from: classes4.dex */
public final class C9327o extends GestureDetector {

    /* renamed from: a */
    a f27767a;

    /* renamed from: b */
    private long f27768b;

    /* renamed from: sg.bigo.ads.core.mraid.o$a */
    static class a extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a */
        boolean f27769a = false;

        a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            this.f27769a = true;
            return super.onSingleTapUp(motionEvent);
        }
    }

    public C9327o(Context context) {
        this(context, new a());
    }

    private C9327o(Context context, a aVar) {
        super(context, aVar);
        this.f27768b = -1L;
        this.f27767a = aVar;
        setIsLongpressEnabled(false);
    }

    /* renamed from: a */
    public final boolean m31508a() {
        return System.currentTimeMillis() - this.f27768b <= 3000;
    }

    @Override // android.view.GestureDetector
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            this.f27767a.f27769a = false;
            this.f27768b = System.currentTimeMillis();
        }
        return super.onTouchEvent(motionEvent);
    }
}
