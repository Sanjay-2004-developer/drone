package com.bytedance.sdk.openadsdk.multipro.aidl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.IBinderPool;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.multipro.aidl.a.d;
import com.bytedance.sdk.openadsdk.multipro.aidl.a.e;
import com.bytedance.sdk.openadsdk.multipro.aidl.a.f;
import com.bytedance.sdk.openadsdk.multipro.aidl.a.g;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.ac;

/* compiled from: BinderPool.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: b, reason: collision with root package name */
    private static final a f7544b = new a();

    /* renamed from: a, reason: collision with root package name */
    private IBinderPool f7545a;

    /* renamed from: c, reason: collision with root package name */
    private b f7546c;

    /* renamed from: d, reason: collision with root package name */
    private long f7547d = 0;

    /* renamed from: e, reason: collision with root package name */
    private final ServiceConnection f7548e = new ServiceConnection() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.a.2
        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            l.c("TTAD.BinderPool", "BinderPool......onServiceDisconnected");
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
            aa.a(new h("onServiceConnected") { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.a.2.1
                @Override // java.lang.Runnable
                public void run() {
                    a.this.f7545a = IBinderPool.Stub.asInterface(iBinder);
                    try {
                        a.this.f7545a.asBinder().linkToDeath(a.this.f7549f, 0);
                    } catch (RemoteException e2) {
                        l.c("TTAD.BinderPool", "onServiceConnected throws :", e2);
                    }
                    l.b("TTAD.BinderPool", "onServiceConnected - binderService consume time ：" + (System.currentTimeMillis() - a.this.f7547d));
                    if (a.this.f7546c != null) {
                        a.this.f7546c.onServiceConnected();
                    }
                }
            }, 5);
        }
    };

    /* renamed from: f, reason: collision with root package name */
    private final IBinder.DeathRecipient f7549f = new IBinder.DeathRecipient() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.a.3
        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            aa.a(new h("binderDied") { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.a.3.1
                @Override // java.lang.Runnable
                public void run() {
                    l.d("TTAD.BinderPool", "binder died.");
                    a.this.f7545a.asBinder().unlinkToDeath(a.this.f7549f, 0);
                    a.this.f7545a = null;
                    a.this.d();
                }
            }, 5);
        }
    };

    private a() {
        d();
    }

    public static a a() {
        return f7544b;
    }

    public void b() {
        try {
            Context a2 = o.a();
            a2.startService(new Intent(a2, (Class<?>) BinderPoolService.class));
        } catch (Exception unused) {
        }
    }

    public void c() {
        try {
            Context a2 = o.a();
            a2.bindService(new Intent(a2, (Class<?>) BinderPoolService.class), this.f7548e, 1);
            this.f7547d = System.currentTimeMillis();
        } catch (Throwable unused) {
        }
    }

    public void a(b bVar) {
        this.f7546c = bVar;
        if (this.f7545a != null) {
            aa.a(new h("onServiceConnected2") { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.a.1
                @Override // java.lang.Runnable
                public void run() {
                    if (a.this.f7546c != null) {
                        a.this.f7546c.onServiceConnected();
                    }
                }
            }, 5);
        }
    }

    public IBinder a(int i2) {
        try {
            if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
                try {
                    IBinderPool iBinderPool = this.f7545a;
                    if (iBinderPool != null) {
                        return iBinderPool.queryBinder(i2);
                    }
                    return null;
                } catch (RemoteException e2) {
                    l.e("TTAD.BinderPool", e2.getMessage());
                    ac.h("queryBinder error");
                    return null;
                }
            }
            if (i2 == 0) {
                return g.a();
            }
            if (i2 == 1) {
                return e.a();
            }
            if (i2 == 5) {
                return f.b();
            }
            if (i2 == 6) {
                return d.a();
            }
            if (i2 != 7) {
                return null;
            }
            return com.bytedance.sdk.openadsdk.multipro.aidl.a.b.a();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            l.c("TTAD.BinderPool", "BinderPool......connectBinderPoolService");
            c();
        }
    }
}
