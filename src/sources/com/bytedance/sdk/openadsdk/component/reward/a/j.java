package com.bytedance.sdk.openadsdk.component.reward.a;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.component.reward.top.TopProxyLayout;
import com.bytedance.sdk.openadsdk.utils.ad;

/* compiled from: RewardFullTopProxyManager.java */
/* loaded from: classes2.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    TopProxyLayout f5311a;

    /* renamed from: b, reason: collision with root package name */
    com.bytedance.sdk.component.adexpress.dynamic.d f5312b;

    /* renamed from: c, reason: collision with root package name */
    private final Activity f5313c;

    /* renamed from: d, reason: collision with root package name */
    private final a f5314d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f5315e = false;

    public j(a aVar) {
        this.f5313c = aVar.V;
        this.f5314d = aVar;
    }

    public void a() {
        if (this.f5315e) {
            return;
        }
        this.f5315e = true;
        TopProxyLayout topProxyLayout = (TopProxyLayout) this.f5313c.findViewById(com.bytedance.sdk.openadsdk.utils.i.bj);
        this.f5311a = topProxyLayout;
        if (topProxyLayout != null) {
            topProxyLayout.a(this.f5314d.f5221f, this.f5314d.f5216a);
            if (this.f5314d.f5216a.at()) {
                a(false);
            } else {
                a(this.f5314d.f5216a.an());
            }
        }
    }

    public void a(boolean z) {
        TopProxyLayout topProxyLayout = this.f5311a;
        if (topProxyLayout != null) {
            topProxyLayout.setShowDislike(z);
        }
    }

    public void b(boolean z) {
        TopProxyLayout topProxyLayout = this.f5311a;
        if (topProxyLayout != null) {
            topProxyLayout.setSoundMute(z);
        }
        com.bytedance.sdk.component.adexpress.dynamic.d dVar = this.f5312b;
        if (dVar != null) {
            dVar.setSoundMute(z);
        }
    }

    public void c(boolean z) {
        TopProxyLayout topProxyLayout = this.f5311a;
        if (topProxyLayout != null) {
            topProxyLayout.setShowSound(z);
        }
    }

    public void d(boolean z) {
        TopProxyLayout topProxyLayout = this.f5311a;
        if (topProxyLayout != null) {
            topProxyLayout.setShowSkip(z);
        }
    }

    public void a(String str, CharSequence charSequence) {
        TopProxyLayout topProxyLayout = this.f5311a;
        if (topProxyLayout != null) {
            topProxyLayout.a(String.valueOf(str), charSequence);
        }
    }

    public void a(CharSequence charSequence) {
        TopProxyLayout topProxyLayout = this.f5311a;
        if (topProxyLayout != null) {
            topProxyLayout.setSkipText(charSequence);
        }
    }

    public void b() {
        TopProxyLayout topProxyLayout = this.f5311a;
        if (topProxyLayout != null) {
            topProxyLayout.d();
        }
    }

    public void e(boolean z) {
        TopProxyLayout topProxyLayout = this.f5311a;
        if (topProxyLayout != null) {
            topProxyLayout.setSkipEnable(z);
        }
    }

    public void c() {
        TopProxyLayout topProxyLayout = this.f5311a;
        if (topProxyLayout != null) {
            topProxyLayout.e();
        }
    }

    public void d() {
        TopProxyLayout topProxyLayout = this.f5311a;
        if (topProxyLayout != null) {
            topProxyLayout.a();
        }
    }

    public void e() {
        TopProxyLayout topProxyLayout = this.f5311a;
        if (topProxyLayout != null) {
            topProxyLayout.b();
        }
    }

    public void f() {
        TopProxyLayout topProxyLayout = this.f5311a;
        if (topProxyLayout != null) {
            topProxyLayout.c();
        }
    }

    public void a(com.bytedance.sdk.openadsdk.component.reward.top.b bVar) {
        TopProxyLayout topProxyLayout = this.f5311a;
        if (topProxyLayout != null) {
            topProxyLayout.setListener(bVar);
        }
    }

    public void a(com.bytedance.sdk.component.adexpress.dynamic.d dVar) {
        this.f5312b = dVar;
    }

    public void a(int i2) {
        TopProxyLayout topProxyLayout = this.f5311a;
        if (topProxyLayout == null || !(topProxyLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) this.f5311a.getLayoutParams()).topMargin = i2 - ad.b(this.f5313c, 20.0f);
    }

    public void b(int i2) {
        View findViewById;
        TopProxyLayout topProxyLayout = this.f5311a;
        if (topProxyLayout == null || topProxyLayout.getITopLayout() == null || i2 == 0 || (findViewById = this.f5311a.getITopLayout().findViewById(520093713)) == null || !(findViewById.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) || findViewById.getWidth() <= 0 || findViewById.getVisibility() != 0) {
            return;
        }
        int[] iArr = new int[2];
        findViewById.getLocationOnScreen(iArr);
        int width = i2 - (iArr[0] + findViewById.getWidth());
        if (width < ad.b(this.f5313c, 16.0f)) {
            ((ViewGroup.MarginLayoutParams) findViewById.getLayoutParams()).rightMargin += ad.b(this.f5313c, 16.0f) - width;
            findViewById.requestLayout();
        }
    }
}
