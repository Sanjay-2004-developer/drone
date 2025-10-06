package sg.bigo.ads.common.g;

import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
final class d {

    /* renamed from: a, reason: collision with root package name */
    private final Context f18511a;

    /* renamed from: b, reason: collision with root package name */
    private final long f18512b;

    private d(Context context, long j2) {
        this.f18511a = context;
        this.f18512b = j2;
    }

    private synchronized sg.bigo.ads.common.a a() {
        f a2;
        e a3 = a(this.f18511a);
        if (a3 == null) {
            throw new b();
        }
        a2 = a3.a(this.f18512b, TimeUnit.MILLISECONDS);
        if (a2 == null) {
            a3.a();
            throw new b();
        }
        return new sg.bigo.ads.common.a(a2.a(), a2.b());
    }

    public static sg.bigo.ads.common.a a(Context context, long j2) {
        try {
            return new d(context, j2).a();
        } catch (RemoteException unused) {
            return null;
        }
    }

    private static e a(Context context) {
        boolean bindService;
        e a2 = e.a(context);
        if (!a2.f18515a.isEmpty()) {
            return a2;
        }
        Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
        intent.setPackage("com.huawei.hwid");
        try {
            a2.f18516b = true;
            bindService = context.bindService(intent, a2, 1);
        } catch (Exception unused) {
        } catch (Throwable th) {
            a2.a();
            throw th;
        }
        if (bindService) {
            if (!bindService) {
                a2.a();
            }
            return a2;
        }
        if (bindService) {
            return null;
        }
        a2.a();
        return null;
    }
}
