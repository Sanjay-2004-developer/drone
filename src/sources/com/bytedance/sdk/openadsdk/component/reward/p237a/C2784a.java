package com.bytedance.sdk.openadsdk.component.reward.p237a;

import android.content.Context;
import com.bytedance.sdk.component.utils.HandlerC2540x;
import com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.common.C2758f;
import com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b;
import com.bytedance.sdk.openadsdk.component.reward.view.C2840c;
import com.bytedance.sdk.openadsdk.component.reward.view.C2841d;
import com.bytedance.sdk.openadsdk.component.reward.view.C2842e;
import com.bytedance.sdk.openadsdk.component.reward.view.RewardFullBaseLayout;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2942o;
import com.bytedance.sdk.openadsdk.core.settings.C3004o;
import com.bytedance.sdk.openadsdk.p263i.C3089h;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RewardFullContext.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.a.a */
/* loaded from: classes2.dex */
public class C2784a {

    /* renamed from: G */
    public final C2795l f10075G;

    /* renamed from: H */
    public final C2787d f10076H;

    /* renamed from: I */
    public final C2790g f10077I;

    /* renamed from: J */
    public final C2840c f10078J;

    /* renamed from: K */
    public final C2792i f10079K;

    /* renamed from: L */
    public final C2791h f10080L;

    /* renamed from: M */
    public final C2789f f10081M;

    /* renamed from: N */
    public final C2786c f10082N;

    /* renamed from: O */
    public final C3089h f10083O;

    /* renamed from: P */
    public C2758f f10084P;

    /* renamed from: Q */
    public final C2796m f10085Q;

    /* renamed from: R */
    public final C2793j f10086R;

    /* renamed from: S */
    public final C2788e f10087S;

    /* renamed from: T */
    public final C2842e f10088T;

    /* renamed from: U */
    public final RewardFullBaseLayout f10089U;

    /* renamed from: V */
    public final TTBaseVideoActivity f10090V;

    /* renamed from: W */
    public final Context f10091W;

    /* renamed from: X */
    public final HandlerC2540x f10092X;

    /* renamed from: Y */
    public AbstractC2800b f10093Y;

    /* renamed from: a */
    public final AbstractC2944q f10094a;

    /* renamed from: b */
    public final boolean f10095b;

    /* renamed from: c */
    public String f10096c;

    /* renamed from: d */
    public boolean f10097d;

    /* renamed from: f */
    public final boolean f10099f;

    /* renamed from: g */
    public final String f10100g;

    /* renamed from: h */
    public int f10101h;

    /* renamed from: i */
    public boolean f10102i;

    /* renamed from: k */
    public float f10104k;

    /* renamed from: l */
    public int f10105l;

    /* renamed from: m */
    public int f10106m;

    /* renamed from: n */
    public boolean f10107n;

    /* renamed from: o */
    public final int f10108o;

    /* renamed from: p */
    public boolean f10109p;

    /* renamed from: q */
    public boolean f10110q;

    /* renamed from: s */
    public final boolean f10112s;

    /* renamed from: e */
    public boolean f10098e = false;

    /* renamed from: j */
    public int f10103j = 1;

    /* renamed from: r */
    public long f10111r = 0;

    /* renamed from: t */
    public int f10113t = 0;

    /* renamed from: u */
    public final AtomicBoolean f10114u = new AtomicBoolean(false);

    /* renamed from: v */
    public final AtomicBoolean f10115v = new AtomicBoolean(false);

    /* renamed from: w */
    public final AtomicBoolean f10116w = new AtomicBoolean(false);

    /* renamed from: x */
    public final AtomicBoolean f10117x = new AtomicBoolean(false);

    /* renamed from: y */
    public final AtomicBoolean f10118y = new AtomicBoolean(false);

    /* renamed from: z */
    public final AtomicBoolean f10119z = new AtomicBoolean(false);

    /* renamed from: A */
    public final AtomicBoolean f10069A = new AtomicBoolean(false);

    /* renamed from: B */
    public final AtomicBoolean f10070B = new AtomicBoolean(false);

    /* renamed from: C */
    public final AtomicBoolean f10071C = new AtomicBoolean(false);

    /* renamed from: D */
    public final AtomicBoolean f10072D = new AtomicBoolean(false);

    /* renamed from: E */
    public final AtomicBoolean f10073E = new AtomicBoolean(false);

    /* renamed from: F */
    public final AtomicBoolean f10074F = new AtomicBoolean(false);

    public C2784a(TTBaseVideoActivity tTBaseVideoActivity, HandlerC2540x handlerC2540x, AbstractC2944q abstractC2944q) {
        this.f10090V = tTBaseVideoActivity;
        Context applicationContext = tTBaseVideoActivity.getApplicationContext();
        this.f10091W = applicationContext;
        this.f10094a = abstractC2944q;
        this.f10100g = tTBaseVideoActivity.f8924a;
        this.f10092X = handlerC2540x;
        this.f10099f = tTBaseVideoActivity.mo13768o();
        this.f10112s = C2942o.m16162h(abstractC2944q);
        int mo16300aZ = abstractC2944q.mo16300aZ();
        this.f10108o = mo16300aZ;
        this.f10097d = C2985o.m16727d().mo16908p(String.valueOf(mo16300aZ));
        this.f10095b = C3004o.m16961aj().mo16902m(String.valueOf(mo16300aZ));
        this.f10079K = new C2792i(this);
        this.f10088T = tTBaseVideoActivity.mo13769p() ? new C2842e(this) : new C2841d(this);
        this.f10089U = new RewardFullBaseLayout(tTBaseVideoActivity);
        this.f10075G = new C2795l(this);
        this.f10076H = new C2787d(this);
        this.f10077I = new C2790g(this);
        this.f10078J = new C2840c(this);
        this.f10085Q = new C2796m(this);
        this.f10086R = new C2793j(this);
        this.f10087S = new C2788e(this);
        this.f10080L = new C2791h(this);
        this.f10081M = new C2789f(this);
        this.f10082N = new C2786c(this);
        this.f10083O = new C3089h(applicationContext);
    }

    /* renamed from: a */
    public void m14716a(boolean z) {
        this.f10109p = z;
        this.f10086R.m14850d(z);
    }
}
