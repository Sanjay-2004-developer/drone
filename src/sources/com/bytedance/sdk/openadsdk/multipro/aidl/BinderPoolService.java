package com.bytedance.sdk.openadsdk.multipro.aidl;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import com.bytedance.sdk.component.utils.C2524h;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.IBinderPool;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.settings.C3004o;
import com.bytedance.sdk.openadsdk.multipro.aidl.p273a.BinderC3124b;
import com.bytedance.sdk.openadsdk.multipro.aidl.p273a.BinderC3125c;
import com.bytedance.sdk.openadsdk.multipro.aidl.p273a.BinderC3126d;
import com.bytedance.sdk.openadsdk.multipro.aidl.p273a.BinderC3127e;
import com.bytedance.sdk.openadsdk.multipro.aidl.p273a.BinderC3128f;
import com.bytedance.sdk.openadsdk.multipro.aidl.p273a.BinderC3129g;

/* loaded from: classes2.dex */
public class BinderPoolService extends Service {

    /* renamed from: a */
    public static volatile boolean f12908a;

    /* renamed from: c */
    private static boolean f12909c;

    /* renamed from: b */
    private final Binder f12910b = new BinderC3121a();

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        C2528l.m13477b("TTAD.BinderPoolService", "BinderPoolService has been created ! ");
        C2985o.m16724a(getApplicationContext());
        f12908a = true;
        if (!f12909c) {
            C2524h.m13460b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService.1
                @Override // java.lang.Runnable
                public void run() {
                    C3004o.m16961aj().mo16865a(BinderPoolService.this.getApplicationContext());
                }
            });
        }
        f12909c = true;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        C2528l.m13477b("TTAD.BinderPoolService", "BinderPoolService onBind ! ");
        return this.f12910b;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        C2528l.m13477b("TTAD.BinderPoolService", "BinderPoolService is destroy ! ");
    }

    /* renamed from: com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService$a */
    public static class BinderC3121a extends IBinderPool.Stub {
        @Override // com.bytedance.sdk.openadsdk.IBinderPool
        public IBinder queryBinder(int i2) throws RemoteException {
            C2528l.m13482c("MultiProcess", "queryBinder...........binderCode=" + i2);
            if (i2 == 0) {
                return BinderC3129g.m18057a();
            }
            if (i2 == 1) {
                return BinderC3127e.m18054a();
            }
            if (i2 == 4) {
                return BinderC3125c.m18051a();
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
        }
    }
}
