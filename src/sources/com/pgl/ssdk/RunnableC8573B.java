package com.pgl.ssdk;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.pgl.ssdk.ces.C8581a;
import com.pgl.ssdk.ces.C8585e;
import com.vungle.ads.internal.p424ui.AdActivity;

/* renamed from: com.pgl.ssdk.B */
/* loaded from: classes4.dex */
public class RunnableC8573B implements Runnable {

    /* renamed from: a */
    private final InterfaceC8575D f24616a;

    /* renamed from: b */
    private final Context f24617b;

    /* renamed from: c */
    private HandlerThreadC8572A f24618c;

    RunnableC8573B(Context context, InterfaceC8575D interfaceC8575D) {
        this.f24616a = interfaceC8575D;
        this.f24617b = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        byte[] bArr;
        String.valueOf(System.currentTimeMillis());
        int i2 = C8593j.f24668a;
        String str = i2 != 0 ? i2 != 1 ? "" : "https://ssdk-va.pangle.io/ssdk/sd/token" : "https://ssdk-sg.pangle.io/ssdk/sd/token";
        try {
            bArr = (byte[]) C8581a.meta(301, this.f24617b, null);
        } catch (Throwable unused) {
            C8608y.f24698a = IronSourceError.ERROR_CODE_NO_CONFIGURATION_AVAILABLE;
        }
        if (bArr != null && bArr.length > 0) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            HandlerThreadC8572A handlerThreadC8572A = new HandlerThreadC8572A(AdActivity.REQUEST_KEY_EXTRA, this.f24617b, str + "?os=android&app_id=" + C8608y.f24699b + "&did=" + C8585e.m29043b() + "&app_ver=" + C8577a.m29032a(this.f24617b) + "&platform=android&ver=1.0.0.3.overseas-rc.4&mode=1", bArr);
            this.f24618c = handlerThreadC8572A;
            handlerThreadC8572A.start();
            this.f24618c.f24614g = new Handler(this.f24618c.getLooper(), this.f24618c.f24615h);
            this.f24618c.f24614g.sendEmptyMessage(1);
            InterfaceC8575D interfaceC8575D = this.f24616a;
            if (interfaceC8575D != null) {
                interfaceC8575D.mo29030a(C8608y.m29097a());
                return;
            }
            return;
        }
        C8608y.f24698a = IronSourceError.ERROR_CODE_NO_CONFIGURATION_AVAILABLE;
    }
}
