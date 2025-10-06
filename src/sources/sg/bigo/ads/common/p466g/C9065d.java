package sg.bigo.ads.common.p466g;

import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import java.util.concurrent.TimeUnit;
import sg.bigo.ads.common.C9022a;

/* renamed from: sg.bigo.ads.common.g.d */
/* loaded from: classes4.dex */
final class C9065d {

    /* renamed from: a */
    private final Context f26283a;

    /* renamed from: b */
    private final long f26284b;

    private C9065d(Context context, long j2) {
        this.f26283a = context;
        this.f26284b = j2;
    }

    /* renamed from: a */
    private synchronized C9022a m30465a() {
        InterfaceC9067f m30471a;
        ServiceConnectionC9066e m30467a = m30467a(this.f26283a);
        if (m30467a == null) {
            throw new C9063b();
        }
        m30471a = m30467a.m30471a(this.f26284b, TimeUnit.MILLISECONDS);
        if (m30471a == null) {
            m30467a.m30472a();
            throw new C9063b();
        }
        return new C9022a(m30471a.mo30473a(), m30471a.mo30474b());
    }

    /* renamed from: a */
    public static C9022a m30466a(Context context, long j2) {
        try {
            return new C9065d(context, j2).m30465a();
        } catch (RemoteException unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static ServiceConnectionC9066e m30467a(Context context) {
        boolean bindService;
        ServiceConnectionC9066e m30468a = ServiceConnectionC9066e.m30468a(context);
        if (!m30468a.f26287a.isEmpty()) {
            return m30468a;
        }
        Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
        intent.setPackage("com.huawei.hwid");
        try {
            m30468a.f26288b = true;
            bindService = context.bindService(intent, m30468a, 1);
        } catch (Exception unused) {
        } catch (Throwable th) {
            m30468a.m30472a();
            throw th;
        }
        if (bindService) {
            if (!bindService) {
                m30468a.m30472a();
            }
            return m30468a;
        }
        if (bindService) {
            return null;
        }
        m30468a.m30472a();
        return null;
    }
}
