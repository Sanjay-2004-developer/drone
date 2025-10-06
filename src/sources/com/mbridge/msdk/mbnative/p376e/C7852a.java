package com.mbridge.msdk.mbnative.p376e;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7750y;
import com.mbridge.msdk.mbnative.controller.C7847b;
import com.mbridge.msdk.mbnative.controller.NativeController;
import com.mbridge.msdk.mbnative.p374c.C7826a;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.NativeListener;
import java.util.List;
import java.util.Map;

/* compiled from: NativeProvider.java */
/* renamed from: com.mbridge.msdk.mbnative.e.a */
/* loaded from: classes3.dex */
public class C7852a {

    /* renamed from: a */
    private NativeController f21832a;

    /* renamed from: b */
    private Handler f21833b = new Handler(Looper.getMainLooper());

    /* renamed from: c */
    private C7826a f21834c;

    /* renamed from: d */
    private NativeListener.NativeTrackingListener f21835d;

    /* renamed from: a */
    public final void m26991a(C7826a c7826a) {
        this.f21834c = c7826a;
    }

    /* renamed from: a */
    public final void m26992a(NativeListener.NativeTrackingListener nativeTrackingListener) {
        this.f21835d = nativeTrackingListener;
    }

    public C7852a() {
    }

    public C7852a(C7826a c7826a, NativeListener.NativeTrackingListener nativeTrackingListener) {
        this.f21834c = c7826a;
        this.f21835d = nativeTrackingListener;
    }

    /* renamed from: a */
    public final void m26988a(Context context, Resources resources, Map<String, Object> map) {
        this.f21832a = new NativeController(this.f21834c, this.f21835d, map, context);
    }

    /* renamed from: a */
    public final void m26987a() {
        m26984a(0, "");
    }

    /* renamed from: a */
    public final void m26993a(String str) {
        m26984a(0, str);
    }

    /* renamed from: b */
    public final void m26994b() {
        m26984a(1, "");
    }

    /* renamed from: d */
    public final void m26998d() {
        try {
            this.f21832a.m26903a();
        } catch (Exception unused) {
            C7712aa.m26198d("NativeProvider", "release failed");
        }
    }

    /* renamed from: a */
    public final void m26990a(View view, List<View> list, Campaign campaign) {
        NativeController nativeController = this.f21832a;
        if (nativeController == null) {
            return;
        }
        nativeController.m26906a(campaign, view, list);
    }

    /* renamed from: a */
    public final void m26989a(View view, Campaign campaign) {
        C7712aa.m26195b("NativeProvider", "native provider registerView");
        NativeController nativeController = this.f21832a;
        if (nativeController == null) {
            return;
        }
        nativeController.m26905a(campaign, view);
    }

    /* renamed from: b */
    public final void m26995b(View view, Campaign campaign) {
        C7712aa.m26195b("NativeProvider", "native provider unregisterView");
        NativeController nativeController = this.f21832a;
        if (nativeController == null) {
            return;
        }
        nativeController.m26909b(campaign, view);
    }

    /* renamed from: b */
    public final void m26996b(View view, List<View> list, Campaign campaign) {
        C7712aa.m26195b("NativeProvider", "native provider unregisterView");
        NativeController nativeController = this.f21832a;
        if (nativeController == null) {
            return;
        }
        nativeController.m26910b(campaign, view, list);
    }

    public static void preload(Map<String, Object> map, int i2) {
        C7712aa.m26195b("NativeProvider", "native provider preload");
        new C7847b().m26949a(map, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m26986g() {
        this.f21834c.onAdLoadError("current request is loading");
        this.f21834c.m26843c();
    }

    /* renamed from: a */
    private void m26984a(int i2, String str) {
        if (this.f21832a != null) {
            C7826a c7826a = this.f21834c;
            if (c7826a != null && c7826a.m26842b()) {
                if (C7717af.m26272b()) {
                    m26986g();
                    return;
                } else {
                    this.f21833b.post(new Runnable() { // from class: com.mbridge.msdk.mbnative.e.a.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            C7852a.this.m26986g();
                        }
                    });
                    return;
                }
            }
            C7826a c7826a2 = this.f21834c;
            if (c7826a2 != null) {
                c7826a2.m26843c();
            }
            this.f21832a.m26904a(i2, str);
        }
    }

    /* renamed from: e */
    public final String m26999e() {
        NativeController nativeController = this.f21832a;
        return nativeController != null ? nativeController.m26908b() : "";
    }

    /* renamed from: f */
    public final String m27000f() {
        NativeController nativeController = this.f21832a;
        return nativeController != null ? nativeController.m26911c() : "";
    }

    /* renamed from: c */
    public final void m26997c() {
        try {
            C7750y.m26477a();
        } catch (Exception unused) {
            C7712aa.m26198d("NativeProvider", "clear cache failed");
        }
    }
}
