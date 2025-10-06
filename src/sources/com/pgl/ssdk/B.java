package com.pgl.ssdk;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.vungle.ads.internal.ui.AdActivity;

/* loaded from: classes4.dex */
public class B implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final D f17046a;

    /* renamed from: b, reason: collision with root package name */
    private final Context f17047b;

    /* renamed from: c, reason: collision with root package name */
    private A f17048c;

    B(Context context, D d2) {
        this.f17046a = d2;
        this.f17047b = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        byte[] bArr;
        String.valueOf(System.currentTimeMillis());
        int i2 = j.f17098a;
        String str = i2 != 0 ? i2 != 1 ? "" : "https://ssdk-va.pangle.io/ssdk/sd/token" : "https://ssdk-sg.pangle.io/ssdk/sd/token";
        try {
            bArr = (byte[]) com.pgl.ssdk.ces.a.meta(301, this.f17047b, null);
        } catch (Throwable unused) {
            y.f17128a = IronSourceError.ERROR_CODE_NO_CONFIGURATION_AVAILABLE;
        }
        if (bArr != null && bArr.length > 0) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            A a2 = new A(AdActivity.REQUEST_KEY_EXTRA, this.f17047b, str + "?os=android&app_id=" + y.f17129b + "&did=" + com.pgl.ssdk.ces.e.b() + "&app_ver=" + C1368a.a(this.f17047b) + "&platform=android&ver=1.0.0.3.overseas-rc.4&mode=1", bArr);
            this.f17048c = a2;
            a2.start();
            this.f17048c.f17044g = new Handler(this.f17048c.getLooper(), this.f17048c.f17045h);
            this.f17048c.f17044g.sendEmptyMessage(1);
            D d2 = this.f17046a;
            if (d2 != null) {
                d2.a(y.a());
                return;
            }
            return;
        }
        y.f17128a = IronSourceError.ERROR_CODE_NO_CONFIGURATION_AVAILABLE;
    }
}
