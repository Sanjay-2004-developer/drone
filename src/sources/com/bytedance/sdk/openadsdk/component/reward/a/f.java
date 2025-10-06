package com.bytedance.sdk.openadsdk.component.reward.a;

import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.b.c;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.constants.a;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: RewardFullExpressManager.java */
/* loaded from: classes2.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private final a f5248a;

    public f(a aVar) {
        this.f5248a = aVar;
    }

    public void a(float[] fArr, final com.bytedance.sdk.openadsdk.core.video.c.b bVar, final com.bytedance.sdk.openadsdk.component.reward.b.b bVar2) {
        FrameLayout.LayoutParams layoutParams;
        com.bytedance.sdk.component.utils.l.b("TTAD.RFExpressM", "initExpressView() called with: size = [" + Arrays.toString(fArr) + a.i.f11176e);
        this.f5248a.J.a(new AdSlot.Builder().setCodeId(String.valueOf(this.f5248a.f5216a.aZ())).setExpressViewAcceptedSize(fArr[0], fArr[1]).build());
        if (this.f5248a.R != null && this.f5248a.J != null) {
            this.f5248a.R.a(this.f5248a.J.a());
        }
        this.f5248a.J.a(new com.bytedance.sdk.openadsdk.core.nativeexpress.l() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.f.1
            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.l
            public void a(boolean z) {
                if (f.this.f5248a.f5219d != z) {
                    f.this.f5248a.R.e();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.l
            public void a() {
                f.this.f5248a.R.d();
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.l
            public void b() {
                if (f.this.f5248a.T == null || f.this.f5248a.T.j() == null) {
                    return;
                }
                f.this.f5248a.T.j().performClick();
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.l
            public void a(int i2) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        f.this.f5248a.G.y();
                        return;
                    }
                    if (i2 == 3) {
                        f.this.f5248a.G.a(bVar);
                        return;
                    } else if (i2 == 4) {
                        f.this.f5248a.G.l();
                        return;
                    } else if (i2 != 5) {
                        return;
                    }
                }
                if (f.this.f5248a.G.b() || f.this.f5248a.G.d()) {
                    return;
                }
                bVar.a(0L, false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.l
            public long c() {
                return f.this.f5248a.G.h();
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.l
            public int d() {
                if (f.this.f5248a.J.c()) {
                    return 4;
                }
                if (f.this.f5248a.J.d()) {
                    return 5;
                }
                if (f.this.f5248a.G.e()) {
                    return 1;
                }
                if (f.this.f5248a.G.b()) {
                    return 2;
                }
                f.this.f5248a.G.d();
                return 3;
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.l
            public void e() {
                f.this.f5248a.N.a(bVar2);
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.l
            public void b(int i2) {
                f.this.f5248a.f5223h = i2;
            }
        });
        this.f5248a.J.a(new PAGBannerAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.f.2
            @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener
            public void onAdDismissed() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener
            public void onAdShow(View view, int i2) {
            }

            @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener
            public void onAdClicked(View view, int i2) {
                if (f.this.f5248a == null || f.this.f5248a.f5216a == null || !f.this.f5248a.f5216a.av()) {
                    return;
                }
                bVar.onRewardBarClick(view);
            }

            @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener
            public void onRenderFail(View view, String str, int i2) {
                if (!f.this.f5248a.f5216a.bd()) {
                    f.this.f5248a.Q.a(true);
                    f.this.f5248a.Q.e();
                }
                com.bytedance.sdk.component.utils.l.b("TTAD.RFExpressM", "onRenderFail、、、code:" + i2);
                f.this.f5248a.J.e().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.f.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        bVar2.a(false, false, false, 90);
                    }
                });
                f.this.f5248a.T.m();
            }

            @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener
            public void onRenderSuccess(View view, float f2, float f3) {
                if (t.k(f.this.f5248a.f5216a)) {
                    return;
                }
                if (!f.this.f5248a.f5216a.bd()) {
                    if (!f.this.f5248a.J.h()) {
                        f.this.f5248a.G.e(true);
                    } else {
                        bVar2.a(true);
                        f.this.f5248a.G.e(false);
                    }
                    f.this.f5248a.T.b(8);
                    f.this.f5248a.Q.a(true);
                    f.this.f5248a.Q.e();
                    if (f.this.f5248a.J.h()) {
                        f.this.f5248a.J.b().setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                        bVar2.a(f.this.f5248a.T.f());
                    } else if (f.this.f5248a.f5216a.K() != null && bVar2.a()) {
                        f.this.f5248a.f5224i = true;
                    }
                }
                bVar2.z();
                if (bVar2 instanceof com.bytedance.sdk.openadsdk.component.reward.b.e) {
                    com.bytedance.sdk.openadsdk.component.reward.b.e.a(f.this.f5248a.f5216a, f.this.f5248a.J.h(), f.this.f5248a.f5222g);
                    if (!f.this.f5248a.J.h()) {
                        f.this.f5248a.V.g();
                    }
                }
                f.this.f5248a.T.m();
            }
        });
        com.bytedance.sdk.openadsdk.core.nativeexpress.g gVar = new com.bytedance.sdk.openadsdk.core.nativeexpress.g(this.f5248a.V, this.f5248a.f5216a, this.f5248a.f5222g, ac.a(this.f5248a.f5222g)) { // from class: com.bytedance.sdk.openadsdk.component.reward.a.f.3
            @Override // com.bytedance.sdk.openadsdk.core.b.b, com.bytedance.sdk.openadsdk.core.b.c
            public void a(View view, float f2, float f3, float f4, float f5, SparseArray<c.a> sparseArray, boolean z) {
                super.a(view, f2, f3, f4, f5, sparseArray, z);
                bVar.onRewardBarClick(view);
            }
        };
        HashMap hashMap = new HashMap();
        if (t.k(this.f5248a.f5216a)) {
            hashMap.put("click_scence", 3);
        } else {
            hashMap.put("click_scence", 1);
        }
        gVar.a(hashMap);
        com.bytedance.sdk.openadsdk.core.nativeexpress.f fVar = new com.bytedance.sdk.openadsdk.core.nativeexpress.f(this.f5248a.V, this.f5248a.f5216a, this.f5248a.f5222g, ac.a(this.f5248a.f5222g)) { // from class: com.bytedance.sdk.openadsdk.component.reward.a.f.4
            @Override // com.bytedance.sdk.openadsdk.core.b.a, com.bytedance.sdk.openadsdk.core.b.b, com.bytedance.sdk.openadsdk.core.b.c
            public void a(View view, float f2, float f3, float f4, float f5, SparseArray<c.a> sparseArray, boolean z) {
                HashMap hashMap2 = new HashMap();
                hashMap2.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(f.this.f5248a.G.g()));
                a(hashMap2);
                super.a(view, f2, f3, f4, f5, sparseArray, z);
                if (a(view, z)) {
                    bVar.onRewardBarClick(view);
                }
            }
        };
        HashMap hashMap2 = new HashMap();
        if (t.k(this.f5248a.f5216a)) {
            hashMap2.put("click_scence", 3);
        } else {
            hashMap2.put("click_scence", 1);
        }
        fVar.a(hashMap2);
        this.f5248a.J.a(gVar, fVar);
        if (this.f5248a.f5216a.bd()) {
            layoutParams = new FrameLayout.LayoutParams(-1, -1);
        } else {
            layoutParams = new FrameLayout.LayoutParams(-2, -2);
        }
        layoutParams.gravity = 17;
        this.f5248a.T.f().addView(this.f5248a.J.a(), layoutParams);
        if (!this.f5248a.J.h()) {
            bVar2.a(false);
        }
        this.f5248a.J.k();
    }
}
