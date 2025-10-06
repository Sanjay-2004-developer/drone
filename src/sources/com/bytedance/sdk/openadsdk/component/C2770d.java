package com.bytedance.sdk.openadsdk.component;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import com.applovin.impl.adview.activity.FullscreenAdService;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2518b;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.apiImpl.p219c.InterfaceC2673b;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.C2989s;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.settings.C3004o;
import com.bytedance.sdk.openadsdk.multipro.C3136b;
import com.bytedance.sdk.openadsdk.multipro.aidl.C3122a;
import com.bytedance.sdk.openadsdk.multipro.aidl.p273a.BinderC3124b;
import com.bytedance.sdk.openadsdk.multipro.aidl.p274b.BinderC3131a;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import com.bytedance.sdk.openadsdk.utils.C3183r;
import com.bytedance.sdk.openadsdk.utils.C3188w;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PAGAppOpenAdImpl.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.d */
/* loaded from: classes2.dex */
public class C2770d extends PAGAppOpenAd {

    /* renamed from: a */
    private final Context f9973a;

    /* renamed from: b */
    private final AbstractC2944q f9974b;

    /* renamed from: c */
    private final AdSlot f9975c;

    /* renamed from: d */
    private InterfaceC2673b f9976d;

    /* renamed from: e */
    private final AtomicBoolean f9977e = new AtomicBoolean(false);

    /* renamed from: f */
    private final String f9978f = C3183r.m18451a();

    /* renamed from: g */
    private final boolean f9979g;

    /* renamed from: h */
    private boolean f9980h;

    /* renamed from: i */
    private boolean f9981i;

    public C2770d(Context context, AbstractC2944q abstractC2944q, boolean z, AdSlot adSlot) {
        this.f9973a = context;
        this.f9974b = abstractC2944q;
        this.f9979g = z;
        this.f9975c = adSlot;
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void setAdInteractionListener(PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener) {
        this.f9976d = new C2772e(pAGAppOpenAdInteractionListener);
        m14607a();
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void setAdInteractionCallback(PAGAppOpenAdInteractionCallback pAGAppOpenAdInteractionCallback) {
        this.f9976d = new C2772e(pAGAppOpenAdInteractionCallback);
        m14607a();
    }

    /* renamed from: a */
    private void m14607a() {
        if (C3136b.m18071c()) {
            C3162aa.m18259c(new AbstractRunnableC2513h("AppOpenAd_registerMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.component.d.1
                @Override // java.lang.Runnable
                public void run() {
                    C3122a m18038a = C3122a.m18038a();
                    if (C2770d.this.f9976d != null) {
                        C2528l.m13477b("MultiProcess", "start registerAppOpenListener ! ");
                        IListenerManager asInterface = BinderC3124b.asInterface(m18038a.m18045a(7));
                        if (asInterface != null) {
                            try {
                                asInterface.registerAppOpenAdListener(C2770d.this.f9978f, new BinderC3131a(C2770d.this.f9976d));
                                C2770d.this.f9976d = null;
                                C2528l.m13477b("MultiProcess", "end registerAppOpenAdListener ! ");
                            } catch (RemoteException e2) {
                                C2528l.m13490e("TTAppOpenAdImpl", e2.getMessage());
                            }
                        }
                    }
                }
            }, 5);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void show(Activity activity) {
        int i2;
        if (activity != null && activity.isFinishing()) {
            activity = null;
        }
        if (this.f9977e.getAndSet(true)) {
            return;
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            C2528l.m13490e("TTAppOpenAdImpl", "showTTAppOpenAd error: not main looper");
            throw new IllegalStateException("Cannot be called in a child thread ---- TTAppOpenAdImpl.showAppOpenAd");
        }
        Context context = activity != null ? activity : this.f9973a;
        if (context == null) {
            context = C2985o.m16723a();
        }
        try {
            i2 = activity.getWindowManager().getDefaultDisplay().getRotation();
        } catch (Exception unused) {
            i2 = 0;
        }
        Intent intent = new Intent(context, (Class<?>) TTAppOpenAdActivity.class);
        intent.putExtra("orientation_angle", i2);
        intent.putExtra(FullscreenAdService.DATA_KEY_AD_SOURCE, this.f9979g ? 1 : 2);
        if (C3136b.m18071c()) {
            intent.putExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA, this.f9974b.mo16315ao().toString());
            intent.putExtra(TTAdConstant.MULTI_PROCESS_META_MD5, this.f9978f);
        } else {
            C2989s.m16792a().m16802f();
            C2989s.m16792a().m16797a(this.f9974b);
            C2989s.m16792a().m16794a(this.f9976d);
            this.f9976d = null;
        }
        intent.putExtra("start_show_time", SystemClock.elapsedRealtime());
        C2518b.m13432a(context, intent, new C2518b.a() { // from class: com.bytedance.sdk.openadsdk.component.d.2
            @Override // com.bytedance.sdk.component.utils.C2518b.a
            /* renamed from: a */
            public void mo13433a() {
                C2528l.m13477b("TTAppOpenAdImpl", "app open ad startActivitySuccess");
            }

            @Override // com.bytedance.sdk.component.utils.C2518b.a
            /* renamed from: a */
            public void mo13434a(Throwable th) {
                C2528l.m13477b("TTAppOpenAdImpl", "app open ad startActivityFail");
            }
        });
        if (this.f9975c != null) {
            try {
                if (C3004o.m16961aj().mo16924x(this.f9975c.getCodeId()) == 1) {
                    C2775f m14628a = C2775f.m14628a(this.f9973a);
                    m14628a.m14655g(Integer.parseInt(this.f9975c.getCodeId()));
                    m14628a.m14642a(this.f9975c);
                }
            } catch (Throwable unused2) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d2) {
        if (this.f9980h) {
            return;
        }
        C3188w.m18489a(this.f9974b, d2);
        this.f9980h = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d2, String str, String str2) {
        if (this.f9981i) {
            return;
        }
        C3188w.m18490a(this.f9974b, d2, str, str2);
        this.f9981i = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        AbstractC2944q abstractC2944q = this.f9974b;
        if (abstractC2944q != null) {
            return abstractC2944q.mo16309ai();
        }
        return null;
    }
}
