package com.bytedance.sdk.openadsdk.component;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import com.applovin.impl.adview.activity.FullscreenAdService;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.utils.b;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.s;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.r;
import com.bytedance.sdk.openadsdk.utils.w;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PAGAppOpenAdImpl.java */
/* loaded from: classes2.dex */
public class d extends PAGAppOpenAd {

    /* renamed from: a, reason: collision with root package name */
    private final Context f5120a;

    /* renamed from: b, reason: collision with root package name */
    private final q f5121b;

    /* renamed from: c, reason: collision with root package name */
    private final AdSlot f5122c;

    /* renamed from: d, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.apiImpl.c.b f5123d;

    /* renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f5124e = new AtomicBoolean(false);

    /* renamed from: f, reason: collision with root package name */
    private final String f5125f = r.a();

    /* renamed from: g, reason: collision with root package name */
    private final boolean f5126g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f5127h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f5128i;

    public d(Context context, q qVar, boolean z, AdSlot adSlot) {
        this.f5120a = context;
        this.f5121b = qVar;
        this.f5126g = z;
        this.f5122c = adSlot;
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void setAdInteractionListener(PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener) {
        this.f5123d = new e(pAGAppOpenAdInteractionListener);
        a();
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void setAdInteractionCallback(PAGAppOpenAdInteractionCallback pAGAppOpenAdInteractionCallback) {
        this.f5123d = new e(pAGAppOpenAdInteractionCallback);
        a();
    }

    private void a() {
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            aa.c(new h("AppOpenAd_registerMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.component.d.1
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.multipro.aidl.a a2 = com.bytedance.sdk.openadsdk.multipro.aidl.a.a();
                    if (d.this.f5123d != null) {
                        l.b("MultiProcess", "start registerAppOpenListener ! ");
                        IListenerManager asInterface = com.bytedance.sdk.openadsdk.multipro.aidl.a.b.asInterface(a2.a(7));
                        if (asInterface != null) {
                            try {
                                asInterface.registerAppOpenAdListener(d.this.f5125f, new com.bytedance.sdk.openadsdk.multipro.aidl.b.a(d.this.f5123d));
                                d.this.f5123d = null;
                                l.b("MultiProcess", "end registerAppOpenAdListener ! ");
                            } catch (RemoteException e2) {
                                l.e("TTAppOpenAdImpl", e2.getMessage());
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
        if (this.f5124e.getAndSet(true)) {
            return;
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            l.e("TTAppOpenAdImpl", "showTTAppOpenAd error: not main looper");
            throw new IllegalStateException("Cannot be called in a child thread ---- TTAppOpenAdImpl.showAppOpenAd");
        }
        Context context = activity != null ? activity : this.f5120a;
        if (context == null) {
            context = o.a();
        }
        try {
            i2 = activity.getWindowManager().getDefaultDisplay().getRotation();
        } catch (Exception unused) {
            i2 = 0;
        }
        Intent intent = new Intent(context, (Class<?>) TTAppOpenAdActivity.class);
        intent.putExtra("orientation_angle", i2);
        intent.putExtra(FullscreenAdService.DATA_KEY_AD_SOURCE, this.f5126g ? 1 : 2);
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            intent.putExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA, this.f5121b.ao().toString());
            intent.putExtra(TTAdConstant.MULTI_PROCESS_META_MD5, this.f5125f);
        } else {
            s.a().f();
            s.a().a(this.f5121b);
            s.a().a(this.f5123d);
            this.f5123d = null;
        }
        intent.putExtra("start_show_time", SystemClock.elapsedRealtime());
        com.bytedance.sdk.component.utils.b.a(context, intent, new b.a() { // from class: com.bytedance.sdk.openadsdk.component.d.2
            @Override // com.bytedance.sdk.component.utils.b.a
            public void a() {
                l.b("TTAppOpenAdImpl", "app open ad startActivitySuccess");
            }

            @Override // com.bytedance.sdk.component.utils.b.a
            public void a(Throwable th) {
                l.b("TTAppOpenAdImpl", "app open ad startActivityFail");
            }
        });
        if (this.f5122c != null) {
            try {
                if (com.bytedance.sdk.openadsdk.core.settings.o.aj().x(this.f5122c.getCodeId()) == 1) {
                    f a2 = f.a(this.f5120a);
                    a2.g(Integer.parseInt(this.f5122c.getCodeId()));
                    a2.a(this.f5122c);
                }
            } catch (Throwable unused2) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d2) {
        if (this.f5127h) {
            return;
        }
        w.a(this.f5121b, d2);
        this.f5127h = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d2, String str, String str2) {
        if (this.f5128i) {
            return;
        }
        w.a(this.f5121b, d2, str, str2);
        this.f5128i = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        q qVar = this.f5121b;
        if (qVar != null) {
            return qVar.ai();
        }
        return null;
    }
}
