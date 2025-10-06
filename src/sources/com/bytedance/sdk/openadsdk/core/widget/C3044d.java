package com.bytedance.sdk.openadsdk.core.widget;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.utils.C3165ad;

/* compiled from: VideoOnTouchLayout.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.widget.d */
/* loaded from: classes2.dex */
public class C3044d {

    /* renamed from: a */
    private final a f12385a;

    /* renamed from: d */
    private float f12388d;

    /* renamed from: e */
    private float f12389e;

    /* renamed from: f */
    private int f12390f;

    /* renamed from: g */
    private int f12391g;

    /* renamed from: k */
    private boolean f12395k;

    /* renamed from: b */
    private final boolean f12386b = false;

    /* renamed from: c */
    private boolean f12387c = false;

    /* renamed from: h */
    private boolean f12392h = true;

    /* renamed from: i */
    private boolean f12393i = false;

    /* renamed from: j */
    private final View.OnTouchListener f12394j = new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.d.1
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (C3044d.this.f12385a.mo17409w()) {
                return !C3044d.this.f12387c;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int action = motionEvent.getAction();
            if (action == 0) {
                C3044d c3044d = C3044d.this;
                c3044d.f12395k = c3044d.m17478a(motionEvent);
                C3044d.this.f12388d = x;
                C3044d.this.f12389e = y;
                C3044d.this.f12390f = (int) x;
                C3044d.this.f12391g = (int) y;
                C3044d.this.f12392h = true;
                if (C3044d.this.f12385a != null && C3044d.this.f12387c) {
                    C3044d.this.f12385a.mo17361a(view, true);
                }
            } else if (action == 1) {
                if (Math.abs(x - C3044d.this.f12390f) > 20.0f || Math.abs(y - C3044d.this.f12391g) > 20.0f) {
                    C3044d.this.f12392h = false;
                }
                C3044d.this.f12392h = true;
                C3044d.this.f12393i = false;
                C3044d.this.f12388d = 0.0f;
                C3044d.this.f12389e = 0.0f;
                C3044d.this.f12390f = 0;
                if (C3044d.this.f12385a != null) {
                    C3044d.this.f12385a.mo17361a(view, C3044d.this.f12392h);
                }
                C3044d.this.f12395k = false;
            } else if (action == 3) {
                C3044d.this.f12395k = false;
            }
            return !C3044d.this.f12387c;
        }
    };

    /* compiled from: VideoOnTouchLayout.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.widget.d$a */
    public interface a {
        /* renamed from: a */
        void mo17361a(View view, boolean z);

        /* renamed from: w */
        boolean mo17409w();
    }

    public C3044d(a aVar) {
        this.f12385a = aVar;
    }

    /* renamed from: a */
    public void m17489a(View view) {
        if (view != null) {
            view.setOnTouchListener(this.f12394j);
        }
    }

    /* renamed from: a */
    public void m17490a(boolean z) {
        this.f12387c = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m17478a(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0) {
            return false;
        }
        int m18382c = C3165ad.m18382c(C2985o.m16723a().getApplicationContext());
        int m18387d = C3165ad.m18387d(C2985o.m16723a().getApplicationContext());
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        float f2 = m18382c;
        if (rawX > f2 * 0.01f && rawX < f2 * 0.99f) {
            float f3 = m18387d;
            if (rawY > 0.01f * f3 && rawY < f3 * 0.99f) {
                return false;
            }
        }
        return true;
    }
}
