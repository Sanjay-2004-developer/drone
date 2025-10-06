package com.bytedance.sdk.openadsdk.core.widget;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.ad;

/* compiled from: VideoOnTouchLayout.java */
/* loaded from: classes2.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private final a f7130a;

    /* renamed from: d, reason: collision with root package name */
    private float f7133d;

    /* renamed from: e, reason: collision with root package name */
    private float f7134e;

    /* renamed from: f, reason: collision with root package name */
    private int f7135f;

    /* renamed from: g, reason: collision with root package name */
    private int f7136g;

    /* renamed from: k, reason: collision with root package name */
    private boolean f7140k;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f7131b = false;

    /* renamed from: c, reason: collision with root package name */
    private boolean f7132c = false;

    /* renamed from: h, reason: collision with root package name */
    private boolean f7137h = true;

    /* renamed from: i, reason: collision with root package name */
    private boolean f7138i = false;

    /* renamed from: j, reason: collision with root package name */
    private final View.OnTouchListener f7139j = new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.d.1
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (d.this.f7130a.w()) {
                return !d.this.f7132c;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int action = motionEvent.getAction();
            if (action == 0) {
                d dVar = d.this;
                dVar.f7140k = dVar.a(motionEvent);
                d.this.f7133d = x;
                d.this.f7134e = y;
                d.this.f7135f = (int) x;
                d.this.f7136g = (int) y;
                d.this.f7137h = true;
                if (d.this.f7130a != null && d.this.f7132c) {
                    d.this.f7130a.a(view, true);
                }
            } else if (action == 1) {
                if (Math.abs(x - d.this.f7135f) > 20.0f || Math.abs(y - d.this.f7136g) > 20.0f) {
                    d.this.f7137h = false;
                }
                d.this.f7137h = true;
                d.this.f7138i = false;
                d.this.f7133d = 0.0f;
                d.this.f7134e = 0.0f;
                d.this.f7135f = 0;
                if (d.this.f7130a != null) {
                    d.this.f7130a.a(view, d.this.f7137h);
                }
                d.this.f7140k = false;
            } else if (action == 3) {
                d.this.f7140k = false;
            }
            return !d.this.f7132c;
        }
    };

    /* compiled from: VideoOnTouchLayout.java */
    public interface a {
        void a(View view, boolean z);

        boolean w();
    }

    public d(a aVar) {
        this.f7130a = aVar;
    }

    public void a(View view) {
        if (view != null) {
            view.setOnTouchListener(this.f7139j);
        }
    }

    public void a(boolean z) {
        this.f7132c = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0) {
            return false;
        }
        int c2 = ad.c(o.a().getApplicationContext());
        int d2 = ad.d(o.a().getApplicationContext());
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        float f2 = c2;
        if (rawX > f2 * 0.01f && rawX < f2 * 0.99f) {
            float f3 = d2;
            if (rawY > 0.01f * f3 && rawY < f3 * 0.99f) {
                return false;
            }
        }
        return true;
    }
}
