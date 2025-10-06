package com.bytedance.sdk.openadsdk.component.reward.p237a;

import android.R;
import android.app.Activity;
import android.os.Build;
import android.util.Log;
import android.view.View;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.HandlerC2540x;
import com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.utils.C3165ad;

/* compiled from: RewardFullScreenManager.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.a.i */
/* loaded from: classes2.dex */
public class C2792i {

    /* renamed from: a */
    protected int f10187a;

    /* renamed from: b */
    private final C2784a f10188b;

    /* renamed from: c */
    private boolean f10189c = true;

    /* renamed from: d */
    private a f10190d;

    public C2792i(C2784a c2784a) {
        this.f10187a = 0;
        this.f10188b = c2784a;
        m14826c();
        try {
            this.f10187a = C3165ad.m18383c(c2784a.f10090V, C3165ad.m18347a());
            c2784a.f10090V.requestWindowFeature(1);
            c2784a.f10090V.getWindow().addFlags(16777344);
            if (c2784a.f10103j == 2 || !C3165ad.m18385c((Activity) c2784a.f10090V)) {
                c2784a.f10090V.getWindow().addFlags(1024);
            }
        } catch (Throwable th) {
            Log.e("TTAD.RFSM", "init: ", th);
        }
    }

    /* renamed from: a */
    public void m14831a(HandlerC2540x handlerC2540x) {
        if (handlerC2540x == null) {
            return;
        }
        handlerC2540x.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.i.1
            @Override // java.lang.Runnable
            public void run() {
                View findViewById;
                try {
                    View decorView = C2792i.this.f10188b.f10090V.getWindow().getDecorView();
                    if (decorView == null || (findViewById = decorView.findViewById(R.id.statusBarBackground)) == null) {
                        return;
                    }
                    findViewById.setVisibility(8);
                } catch (Exception unused) {
                }
            }
        }, 300L);
    }

    /* renamed from: c */
    private void m14826c() {
        C2784a c2784a = this.f10188b;
        c2784a.f10104k = c2784a.f10094a.mo16312al();
        if (26 == Build.VERSION.SDK_INT) {
            if (this.f10188b.f10090V.getResources().getConfiguration().orientation == 1) {
                this.f10188b.f10103j = 1;
                return;
            } else {
                this.f10188b.f10103j = 2;
                return;
            }
        }
        C2784a c2784a2 = this.f10188b;
        c2784a2.f10103j = c2784a2.f10094a.mo16311ak();
    }

    /* renamed from: a */
    public void m14832a(boolean z) {
        float min;
        float max;
        int max2;
        int i2;
        int i3;
        if (Build.VERSION.SDK_INT != 26) {
            if (Build.VERSION.SDK_INT == 27) {
                try {
                    m14827d();
                } catch (Throwable unused) {
                }
            } else {
                m14827d();
            }
        }
        float m14828e = m14828e();
        float m14829f = m14829f();
        if (this.f10188b.f10103j == 2) {
            min = Math.max(m14828e, m14829f);
            max = Math.min(m14828e, m14829f);
        } else {
            min = Math.min(m14828e, m14829f);
            max = Math.max(m14828e, m14829f);
        }
        TTBaseVideoActivity tTBaseVideoActivity = this.f10188b.f10090V;
        int m18383c = C3165ad.m18383c(tTBaseVideoActivity, C3165ad.m18347a());
        if (this.f10188b.f10103j != 2) {
            if (C3165ad.m18385c((Activity) tTBaseVideoActivity)) {
                max -= m18383c;
            }
        } else if (C3165ad.m18385c((Activity) tTBaseVideoActivity)) {
            min -= m18383c;
        }
        if (z) {
            this.f10188b.f10105l = (int) min;
            this.f10188b.f10106m = (int) max;
            return;
        }
        int i4 = 20;
        if (this.f10188b.f10103j != 2) {
            if (this.f10188b.f10104k != 0.0f && this.f10188b.f10104k != 100.0f) {
                float f2 = 20;
                i2 = (int) Math.max((max - (((min - f2) - f2) / this.f10188b.f10104k)) / 2.0f, 0.0f);
                i3 = i2;
                max2 = 20;
            }
            i4 = 0;
            max2 = 0;
            i2 = 0;
            i3 = 0;
        } else {
            if (this.f10188b.f10104k != 0.0f && this.f10188b.f10104k != 100.0f) {
                float f3 = 20;
                max2 = (int) Math.max((min - (((max - f3) - f3) * this.f10188b.f10104k)) / 2.0f, 0.0f);
                i4 = max2;
                i2 = 20;
                i3 = 20;
            }
            i4 = 0;
            max2 = 0;
            i2 = 0;
            i3 = 0;
        }
        float f4 = i4;
        float f5 = max2;
        this.f10188b.f10105l = (int) ((min - f4) - f5);
        float f6 = i2;
        float f7 = i3;
        this.f10188b.f10106m = (int) ((max - f6) - f7);
        tTBaseVideoActivity.getWindow().getDecorView().setPadding(C3165ad.m18372b(tTBaseVideoActivity, f4), C3165ad.m18372b(tTBaseVideoActivity, f6), C3165ad.m18372b(tTBaseVideoActivity, f5), C3165ad.m18372b(tTBaseVideoActivity, f7));
    }

    /* renamed from: b */
    public void m14835b(HandlerC2540x handlerC2540x) {
        try {
            final boolean z = true;
            final boolean z2 = this.f10189c && C2985o.m16727d().mo16843K() == 1;
            if (!this.f10189c || !C3165ad.m18385c((Activity) this.f10188b.f10090V)) {
                z = false;
            }
            if (z || z2) {
                if (this.f10190d == null) {
                    this.f10190d = new a() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.i.2

                        /* renamed from: a */
                        boolean f10192a;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super();
                        }

                        /* JADX WARN: Removed duplicated region for block: B:17:0x00e9 A[Catch: all -> 0x010c, TryCatch #0 {all -> 0x010c, blocks: (B:2:0x0000, B:4:0x000b, B:6:0x001f, B:7:0x006a, B:9:0x0088, B:11:0x0097, B:13:0x00ab, B:14:0x00af, B:15:0x00e3, B:17:0x00e9, B:18:0x00ee, B:20:0x00fc, B:24:0x00b2, B:26:0x00bc, B:28:0x00d0, B:30:0x00d4, B:31:0x00da, B:33:0x00de, B:34:0x0102, B:36:0x0106, B:39:0x0045), top: B:1:0x0000 }] */
                        /* JADX WARN: Removed duplicated region for block: B:20:0x00fc A[Catch: all -> 0x010c, TryCatch #0 {all -> 0x010c, blocks: (B:2:0x0000, B:4:0x000b, B:6:0x001f, B:7:0x006a, B:9:0x0088, B:11:0x0097, B:13:0x00ab, B:14:0x00af, B:15:0x00e3, B:17:0x00e9, B:18:0x00ee, B:20:0x00fc, B:24:0x00b2, B:26:0x00bc, B:28:0x00d0, B:30:0x00d4, B:31:0x00da, B:33:0x00de, B:34:0x0102, B:36:0x0106, B:39:0x0045), top: B:1:0x0000 }] */
                        /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
                        @Override // com.bytedance.sdk.openadsdk.component.reward.p237a.C2792i.a
                        /* renamed from: a */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        void mo14836a(int r7, int r8) {
                            /*
                                Method dump skipped, instructions count: 269
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.p237a.C2792i.AnonymousClass2.mo14836a(int, int):void");
                        }
                    };
                }
                this.f10188b.f10090V.getWindow().getDecorView().addOnLayoutChangeListener(this.f10190d);
            }
            this.f10189c = false;
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public float[] m14833a(int i2) {
        TTBaseVideoActivity tTBaseVideoActivity = this.f10188b.f10090V;
        View decorView = tTBaseVideoActivity.getWindow().getDecorView();
        float[] fArr = {decorView.getWidth() - (decorView.getPaddingLeft() * 2), decorView.getHeight() - (decorView.getPaddingTop() * 2)};
        fArr[0] = C3165ad.m18383c(tTBaseVideoActivity, fArr[0]);
        float m18383c = C3165ad.m18383c(tTBaseVideoActivity, fArr[1]);
        fArr[1] = m18383c;
        if (fArr[0] < 10.0f || m18383c < 10.0f) {
            C2528l.m13477b("TTAD.RFSM", "get root view size error, so run backup");
            fArr = m14825b(this.f10187a);
        }
        if (Build.VERSION.SDK_INT != 26 && Build.VERSION.SDK_INT != 27 && tTBaseVideoActivity.getResources() != null && tTBaseVideoActivity.getResources().getConfiguration() != null) {
            if ((tTBaseVideoActivity.getResources().getConfiguration().orientation == 2 ? 2 : 1) != i2) {
                if (i2 == 2) {
                    float f2 = fArr[0];
                    float f3 = fArr[1];
                    if (f2 < f3) {
                        fArr[1] = f2;
                        fArr[0] = f3;
                    }
                } else {
                    float f4 = fArr[0];
                    float f5 = fArr[1];
                    if (f4 > f5) {
                        fArr[1] = f4;
                        fArr[0] = f5;
                    }
                }
            }
        }
        return fArr;
    }

    /* renamed from: a */
    public void m14830a() {
        C3165ad.m18354a((Activity) this.f10188b.f10090V);
        this.f10188b.f10090V.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.i.3
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public void onSystemUiVisibilityChange(int i2) {
                if (i2 == 0) {
                    try {
                        if (C2792i.this.f10188b.f10090V.isFinishing()) {
                            return;
                        }
                        C2792i.this.f10188b.f10090V.getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.i.3.1
                            @Override // java.lang.Runnable
                            public void run() {
                                C3165ad.m18354a((Activity) C2792i.this.f10188b.f10090V);
                            }
                        }, 2500L);
                    } catch (Exception e2) {
                        C2528l.m13490e("TTAD.RFSM", e2.getMessage());
                    }
                }
            }
        });
    }

    /* renamed from: b */
    private float[] m14825b(int i2) {
        float m14829f = m14829f();
        float m14828e = m14828e();
        if ((this.f10188b.f10103j == 1) != (m14829f > m14828e)) {
            float f2 = m14829f + m14828e;
            m14828e = f2 - m14828e;
            m14829f = f2 - m14828e;
        }
        if (this.f10188b.f10103j == 1) {
            m14829f -= i2;
        } else {
            m14828e -= i2;
        }
        return new float[]{m14828e, m14829f};
    }

    /* renamed from: d */
    private void m14827d() {
        if (this.f10188b.f10103j == 2) {
            if (this.f10188b.f10107n) {
                this.f10188b.f10090V.setRequestedOrientation(8);
                return;
            } else {
                this.f10188b.f10090V.setRequestedOrientation(0);
                return;
            }
        }
        this.f10188b.f10090V.setRequestedOrientation(1);
    }

    /* renamed from: e */
    private float m14828e() {
        return C3165ad.m18383c(this.f10188b.f10090V, C3165ad.m18397j(this.f10188b.f10090V));
    }

    /* renamed from: f */
    private float m14829f() {
        return C3165ad.m18383c(this.f10188b.f10090V, C3165ad.m18396i(this.f10188b.f10090V));
    }

    /* renamed from: b */
    public void m14834b() {
        if (this.f10190d != null) {
            this.f10188b.f10090V.getWindow().getDecorView().removeOnLayoutChangeListener(this.f10190d);
            this.f10190d = null;
        }
    }

    /* compiled from: RewardFullScreenManager.java */
    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.a.i$a */
    private static abstract class a implements View.OnLayoutChangeListener {

        /* renamed from: a */
        private int f10198a;

        /* renamed from: b */
        private int f10199b;

        /* renamed from: a */
        abstract void mo14836a(int i2, int i3);

        private a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
            int i10 = i4 - i2;
            int i11 = i5 - i3;
            if (i10 == this.f10198a && i11 == this.f10199b) {
                return;
            }
            this.f10198a = i10;
            this.f10199b = i11;
            mo14836a(i10, i11);
        }
    }
}
