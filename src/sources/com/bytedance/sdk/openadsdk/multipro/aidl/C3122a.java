package com.bytedance.sdk.openadsdk.multipro.aidl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.IBinderPool;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.multipro.C3136b;
import com.bytedance.sdk.openadsdk.multipro.aidl.p273a.BinderC3124b;
import com.bytedance.sdk.openadsdk.multipro.aidl.p273a.BinderC3126d;
import com.bytedance.sdk.openadsdk.multipro.aidl.p273a.BinderC3127e;
import com.bytedance.sdk.openadsdk.multipro.aidl.p273a.BinderC3128f;
import com.bytedance.sdk.openadsdk.multipro.aidl.p273a.BinderC3129g;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import com.bytedance.sdk.openadsdk.utils.C3164ac;

/* compiled from: BinderPool.java */
/* renamed from: com.bytedance.sdk.openadsdk.multipro.aidl.a */
/* loaded from: classes2.dex */
public class C3122a {

    /* renamed from: b */
    private static final C3122a f12912b = new C3122a();

    /* renamed from: a */
    private IBinderPool f12913a;

    /* renamed from: c */
    private InterfaceC3130b f12914c;

    /* renamed from: d */
    private long f12915d = 0;

    /* renamed from: e */
    private final ServiceConnection f12916e = new ServiceConnection() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.a.2
        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            C2528l.m13482c("TTAD.BinderPool", "BinderPool......onServiceDisconnected");
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
            C3162aa.m18252a(new AbstractRunnableC2513h("onServiceConnected") { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.a.2.1
                @Override // java.lang.Runnable
                public void run() {
                    C3122a.this.f12913a = IBinderPool.Stub.asInterface(iBinder);
                    try {
                        C3122a.this.f12913a.asBinder().linkToDeath(C3122a.this.f12917f, 0);
                    } catch (RemoteException e2) {
                        C2528l.m13483c("TTAD.BinderPool", "onServiceConnected throws :", e2);
                    }
                    C2528l.m13477b("TTAD.BinderPool", "onServiceConnected - binderService consume time ：" + (System.currentTimeMillis() - C3122a.this.f12915d));
                    if (C3122a.this.f12914c != null) {
                        C3122a.this.f12914c.onServiceConnected();
                    }
                }
            }, 5);
        }
    };

    /* renamed from: f */
    private final IBinder.DeathRecipient f12917f = new IBinder.DeathRecipient() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.a.3
        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            C3162aa.m18252a(new AbstractRunnableC2513h("binderDied") { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.a.3.1
                @Override // java.lang.Runnable
                public void run() {
                    C2528l.m13486d("TTAD.BinderPool", "binder died.");
                    C3122a.this.f12913a.asBinder().unlinkToDeath(C3122a.this.f12917f, 0);
                    C3122a.this.f12913a = null;
                    C3122a.this.m18043d();
                }
            }, 5);
        }
    };

    private C3122a() {
        m18043d();
    }

    /* renamed from: a */
    public static C3122a m18038a() {
        return f12912b;
    }

    /* renamed from: b */
    public void m18047b() {
        try {
            Context m16723a = C2985o.m16723a();
            m16723a.startService(new Intent(m16723a, (Class<?>) BinderPoolService.class));
        } catch (Exception unused) {
        }
    }

    /* renamed from: c */
    public void m18048c() {
        try {
            Context m16723a = C2985o.m16723a();
            m16723a.bindService(new Intent(m16723a, (Class<?>) BinderPoolService.class), this.f12916e, 1);
            this.f12915d = System.currentTimeMillis();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public void m18046a(InterfaceC3130b interfaceC3130b) {
        this.f12914c = interfaceC3130b;
        if (this.f12913a != null) {
            C3162aa.m18252a(new AbstractRunnableC2513h("onServiceConnected2") { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.a.1
                @Override // java.lang.Runnable
                public void run() {
                    if (C3122a.this.f12914c != null) {
                        C3122a.this.f12914c.onServiceConnected();
                    }
                }
            }, 5);
        }
    }

    /* renamed from: a */
    public IBinder m18045a(int i2) {
        try {
            if (C3136b.m18071c()) {
                try {
                    IBinderPool iBinderPool = this.f12913a;
                    if (iBinderPool != null) {
                        return iBinderPool.queryBinder(i2);
                    }
                    return null;
                } catch (RemoteException e2) {
                    C2528l.m13490e("TTAD.BinderPool", e2.getMessage());
                    C3164ac.m18316h("queryBinder error");
                    return null;
                }
            }
            if (i2 == 0) {
                return BinderC3129g.m18057a();
            }
            if (i2 == 1) {
                return BinderC3127e.m18054a();
            }
            if (i2 == 5) {
                return BinderC3128f.m18056b();
            }
            if (i2 == 6) {
                return BinderC3126d.m18052a();
            }
            if (i2 != 7) {
                return null;
            }
            return BinderC3124b.m18049a();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m18043d() {
        if (C3136b.m18071c()) {
            C2528l.m13482c("TTAD.BinderPool", "BinderPool......connectBinderPoolService");
            m18048c();
        }
    }
}
