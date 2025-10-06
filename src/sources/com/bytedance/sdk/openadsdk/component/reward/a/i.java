package com.bytedance.sdk.openadsdk.component.reward.a;

import android.R;
import android.app.Activity;
import android.os.Build;
import android.util.Log;
import android.view.View;
import com.bytedance.sdk.component.utils.x;
import com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.ad;

/* compiled from: RewardFullScreenManager.java */
/* loaded from: classes2.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    protected int f5298a;

    /* renamed from: b, reason: collision with root package name */
    private final com.bytedance.sdk.openadsdk.component.reward.a.a f5299b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f5300c = true;

    /* renamed from: d, reason: collision with root package name */
    private a f5301d;

    public i(com.bytedance.sdk.openadsdk.component.reward.a.a aVar) {
        this.f5298a = 0;
        this.f5299b = aVar;
        c();
        try {
            this.f5298a = ad.c(aVar.V, ad.a());
            aVar.V.requestWindowFeature(1);
            aVar.V.getWindow().addFlags(16777344);
            if (aVar.f5225j == 2 || !ad.c((Activity) aVar.V)) {
                aVar.V.getWindow().addFlags(1024);
            }
        } catch (Throwable th) {
            Log.e("TTAD.RFSM", "init: ", th);
        }
    }

    public void a(x xVar) {
        if (xVar == null) {
            return;
        }
        xVar.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.i.1
            @Override // java.lang.Runnable
            public void run() {
                View findViewById;
                try {
                    View decorView = i.this.f5299b.V.getWindow().getDecorView();
                    if (decorView == null || (findViewById = decorView.findViewById(R.id.statusBarBackground)) == null) {
                        return;
                    }
                    findViewById.setVisibility(8);
                } catch (Exception unused) {
                }
            }
        }, 300L);
    }

    private void c() {
        com.bytedance.sdk.openadsdk.component.reward.a.a aVar = this.f5299b;
        aVar.f5226k = aVar.f5216a.al();
        if (26 == Build.VERSION.SDK_INT) {
            if (this.f5299b.V.getResources().getConfiguration().orientation == 1) {
                this.f5299b.f5225j = 1;
                return;
            } else {
                this.f5299b.f5225j = 2;
                return;
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.a.a aVar2 = this.f5299b;
        aVar2.f5225j = aVar2.f5216a.ak();
    }

    public void a(boolean z) {
        float min;
        float max;
        int max2;
        int i2;
        int i3;
        if (Build.VERSION.SDK_INT != 26) {
            if (Build.VERSION.SDK_INT == 27) {
                try {
                    d();
                } catch (Throwable unused) {
                }
            } else {
                d();
            }
        }
        float e2 = e();
        float f2 = f();
        if (this.f5299b.f5225j == 2) {
            min = Math.max(e2, f2);
            max = Math.min(e2, f2);
        } else {
            min = Math.min(e2, f2);
            max = Math.max(e2, f2);
        }
        TTBaseVideoActivity tTBaseVideoActivity = this.f5299b.V;
        int c2 = ad.c(tTBaseVideoActivity, ad.a());
        if (this.f5299b.f5225j != 2) {
            if (ad.c((Activity) tTBaseVideoActivity)) {
                max -= c2;
            }
        } else if (ad.c((Activity) tTBaseVideoActivity)) {
            min -= c2;
        }
        if (z) {
            this.f5299b.f5227l = (int) min;
            this.f5299b.f5228m = (int) max;
            return;
        }
        int i4 = 20;
        if (this.f5299b.f5225j != 2) {
            if (this.f5299b.f5226k != 0.0f && this.f5299b.f5226k != 100.0f) {
                float f3 = 20;
                i2 = (int) Math.max((max - (((min - f3) - f3) / this.f5299b.f5226k)) / 2.0f, 0.0f);
                i3 = i2;
                max2 = 20;
            }
            i4 = 0;
            max2 = 0;
            i2 = 0;
            i3 = 0;
        } else {
            if (this.f5299b.f5226k != 0.0f && this.f5299b.f5226k != 100.0f) {
                float f4 = 20;
                max2 = (int) Math.max((min - (((max - f4) - f4) * this.f5299b.f5226k)) / 2.0f, 0.0f);
                i4 = max2;
                i2 = 20;
                i3 = 20;
            }
            i4 = 0;
            max2 = 0;
            i2 = 0;
            i3 = 0;
        }
        float f5 = i4;
        float f6 = max2;
        this.f5299b.f5227l = (int) ((min - f5) - f6);
        float f7 = i2;
        float f8 = i3;
        this.f5299b.f5228m = (int) ((max - f7) - f8);
        tTBaseVideoActivity.getWindow().getDecorView().setPadding(ad.b(tTBaseVideoActivity, f5), ad.b(tTBaseVideoActivity, f7), ad.b(tTBaseVideoActivity, f6), ad.b(tTBaseVideoActivity, f8));
    }

    public void b(x xVar) {
        try {
            final boolean z = true;
            final boolean z2 = this.f5300c && o.d().K() == 1;
            if (!this.f5300c || !ad.c((Activity) this.f5299b.V)) {
                z = false;
            }
            if (z || z2) {
                if (this.f5301d == null) {
                    this.f5301d = new a() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.i.2

                        /* renamed from: a, reason: collision with root package name */
                        boolean f5303a;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super();
                        }

                        /* JADX WARN: Removed duplicated region for block: B:17:0x00e9 A[Catch: all -> 0x010c, TryCatch #0 {all -> 0x010c, blocks: (B:2:0x0000, B:4:0x000b, B:6:0x001f, B:7:0x006a, B:9:0x0088, B:11:0x0097, B:13:0x00ab, B:14:0x00af, B:15:0x00e3, B:17:0x00e9, B:18:0x00ee, B:20:0x00fc, B:24:0x00b2, B:26:0x00bc, B:28:0x00d0, B:30:0x00d4, B:31:0x00da, B:33:0x00de, B:34:0x0102, B:36:0x0106, B:39:0x0045), top: B:1:0x0000 }] */
                        /* JADX WARN: Removed duplicated region for block: B:20:0x00fc A[Catch: all -> 0x010c, TryCatch #0 {all -> 0x010c, blocks: (B:2:0x0000, B:4:0x000b, B:6:0x001f, B:7:0x006a, B:9:0x0088, B:11:0x0097, B:13:0x00ab, B:14:0x00af, B:15:0x00e3, B:17:0x00e9, B:18:0x00ee, B:20:0x00fc, B:24:0x00b2, B:26:0x00bc, B:28:0x00d0, B:30:0x00d4, B:31:0x00da, B:33:0x00de, B:34:0x0102, B:36:0x0106, B:39:0x0045), top: B:1:0x0000 }] */
                        /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
                        @Override // com.bytedance.sdk.openadsdk.component.reward.a.i.a
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        void a(int r7, int r8) {
                            /*
                                Method dump skipped, instructions count: 269
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.a.i.AnonymousClass2.a(int, int):void");
                        }
                    };
                }
                this.f5299b.V.getWindow().getDecorView().addOnLayoutChangeListener(this.f5301d);
            }
            this.f5300c = false;
        } catch (Exception unused) {
        }
    }

    public float[] a(int i2) {
        TTBaseVideoActivity tTBaseVideoActivity = this.f5299b.V;
        View decorView = tTBaseVideoActivity.getWindow().getDecorView();
        float[] fArr = {decorView.getWidth() - (decorView.getPaddingLeft() * 2), decorView.getHeight() - (decorView.getPaddingTop() * 2)};
        fArr[0] = ad.c(tTBaseVideoActivity, fArr[0]);
        float c2 = ad.c(tTBaseVideoActivity, fArr[1]);
        fArr[1] = c2;
        if (fArr[0] < 10.0f || c2 < 10.0f) {
            com.bytedance.sdk.component.utils.l.b("TTAD.RFSM", "get root view size error, so run backup");
            fArr = b(this.f5298a);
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

    public void a() {
        ad.a((Activity) this.f5299b.V);
        this.f5299b.V.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.i.3
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public void onSystemUiVisibilityChange(int i2) {
                if (i2 == 0) {
                    try {
                        if (i.this.f5299b.V.isFinishing()) {
                            return;
                        }
                        i.this.f5299b.V.getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.i.3.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ad.a((Activity) i.this.f5299b.V);
                            }
                        }, 2500L);
                    } catch (Exception e2) {
                        com.bytedance.sdk.component.utils.l.e("TTAD.RFSM", e2.getMessage());
                    }
                }
            }
        });
    }

    private float[] b(int i2) {
        float f2 = f();
        float e2 = e();
        if ((this.f5299b.f5225j == 1) != (f2 > e2)) {
            float f3 = f2 + e2;
            e2 = f3 - e2;
            f2 = f3 - e2;
        }
        if (this.f5299b.f5225j == 1) {
            f2 -= i2;
        } else {
            e2 -= i2;
        }
        return new float[]{e2, f2};
    }

    private void d() {
        if (this.f5299b.f5225j == 2) {
            if (this.f5299b.f5229n) {
                this.f5299b.V.setRequestedOrientation(8);
                return;
            } else {
                this.f5299b.V.setRequestedOrientation(0);
                return;
            }
        }
        this.f5299b.V.setRequestedOrientation(1);
    }

    private float e() {
        return ad.c(this.f5299b.V, ad.j(this.f5299b.V));
    }

    private float f() {
        return ad.c(this.f5299b.V, ad.i(this.f5299b.V));
    }

    public void b() {
        if (this.f5301d != null) {
            this.f5299b.V.getWindow().getDecorView().removeOnLayoutChangeListener(this.f5301d);
            this.f5301d = null;
        }
    }

    /* compiled from: RewardFullScreenManager.java */
    private static abstract class a implements View.OnLayoutChangeListener {

        /* renamed from: a, reason: collision with root package name */
        private int f5309a;

        /* renamed from: b, reason: collision with root package name */
        private int f5310b;

        abstract void a(int i2, int i3);

        private a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
            int i10 = i4 - i2;
            int i11 = i5 - i3;
            if (i10 == this.f5309a && i11 == this.f5310b) {
                return;
            }
            this.f5309a = i10;
            this.f5310b = i11;
            a(i10, i11);
        }
    }
}
