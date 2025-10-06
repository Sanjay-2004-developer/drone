package com.mbridge.msdk.mbnative.e;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.y;
import com.mbridge.msdk.mbnative.controller.NativeController;
import com.mbridge.msdk.mbnative.controller.b;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.NativeListener;
import java.util.List;
import java.util.Map;

/* compiled from: NativeProvider.java */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private NativeController f14846a;

    /* renamed from: b, reason: collision with root package name */
    private Handler f14847b = new Handler(Looper.getMainLooper());

    /* renamed from: c, reason: collision with root package name */
    private com.mbridge.msdk.mbnative.c.a f14848c;

    /* renamed from: d, reason: collision with root package name */
    private NativeListener.NativeTrackingListener f14849d;

    public final void a(com.mbridge.msdk.mbnative.c.a aVar) {
        this.f14848c = aVar;
    }

    public final void a(NativeListener.NativeTrackingListener nativeTrackingListener) {
        this.f14849d = nativeTrackingListener;
    }

    public a() {
    }

    public a(com.mbridge.msdk.mbnative.c.a aVar, NativeListener.NativeTrackingListener nativeTrackingListener) {
        this.f14848c = aVar;
        this.f14849d = nativeTrackingListener;
    }

    public final void a(Context context, Resources resources, Map<String, Object> map) {
        this.f14846a = new NativeController(this.f14848c, this.f14849d, map, context);
    }

    public final void a() {
        a(0, "");
    }

    public final void a(String str) {
        a(0, str);
    }

    public final void b() {
        a(1, "");
    }

    public final void d() {
        try {
            this.f14846a.a();
        } catch (Exception unused) {
            aa.d("NativeProvider", "release failed");
        }
    }

    public final void a(View view, List<View> list, Campaign campaign) {
        NativeController nativeController = this.f14846a;
        if (nativeController == null) {
            return;
        }
        nativeController.a(campaign, view, list);
    }

    public final void a(View view, Campaign campaign) {
        aa.b("NativeProvider", "native provider registerView");
        NativeController nativeController = this.f14846a;
        if (nativeController == null) {
            return;
        }
        nativeController.a(campaign, view);
    }

    public final void b(View view, Campaign campaign) {
        aa.b("NativeProvider", "native provider unregisterView");
        NativeController nativeController = this.f14846a;
        if (nativeController == null) {
            return;
        }
        nativeController.b(campaign, view);
    }

    public final void b(View view, List<View> list, Campaign campaign) {
        aa.b("NativeProvider", "native provider unregisterView");
        NativeController nativeController = this.f14846a;
        if (nativeController == null) {
            return;
        }
        nativeController.b(campaign, view, list);
    }

    public static void preload(Map<String, Object> map, int i2) {
        aa.b("NativeProvider", "native provider preload");
        new b().a(map, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        this.f14848c.onAdLoadError("current request is loading");
        this.f14848c.c();
    }

    private void a(int i2, String str) {
        if (this.f14846a != null) {
            com.mbridge.msdk.mbnative.c.a aVar = this.f14848c;
            if (aVar != null && aVar.b()) {
                if (af.b()) {
                    g();
                    return;
                } else {
                    this.f14847b.post(new Runnable() { // from class: com.mbridge.msdk.mbnative.e.a.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            a.this.g();
                        }
                    });
                    return;
                }
            }
            com.mbridge.msdk.mbnative.c.a aVar2 = this.f14848c;
            if (aVar2 != null) {
                aVar2.c();
            }
            this.f14846a.a(i2, str);
        }
    }

    public final String e() {
        NativeController nativeController = this.f14846a;
        return nativeController != null ? nativeController.b() : "";
    }

    public final String f() {
        NativeController nativeController = this.f14846a;
        return nativeController != null ? nativeController.c() : "";
    }

    public final void c() {
        try {
            y.a();
        } catch (Exception unused) {
            aa.d("NativeProvider", "clear cache failed");
        }
    }
}
