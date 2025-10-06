package sg.bigo.ads.common.p466g;

import android.content.Context;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.common.C9022a;
import sg.bigo.ads.common.p465f.C9060c;

/* renamed from: sg.bigo.ads.common.g.a */
/* loaded from: classes4.dex */
public final class C9062a {
    /* renamed from: a */
    public static C9022a m30463a(final Context context, long j2) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final C9022a[] c9022aArr = new C9022a[1];
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        C9060c.m30439a(0, new Runnable() { // from class: sg.bigo.ads.common.g.a.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    Object invoke = Class.forName("com.huawei.hms.ads.identifier.AdvertisingIdClient").getDeclaredMethod("getAdvertisingIdInfo", Context.class).invoke(null, context);
                    String obj = invoke.getClass().getDeclaredMethod("getId", new Class[0]).invoke(invoke, new Object[0]).toString();
                    Boolean bool = (Boolean) invoke.getClass().getDeclaredMethod("isLimitAdTrackingEnabled", new Class[0]).invoke(invoke, new Object[0]);
                    if (obj != null && bool != null) {
                        c9022aArr[0] = new C9022a(obj, bool.booleanValue());
                    }
                } catch (Exception unused) {
                    atomicBoolean.set(false);
                }
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await(j2, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
        }
        if (atomicBoolean.get()) {
            return c9022aArr[0];
        }
        throw new C9063b();
    }
}
