package com.ironsource.mediationsdk.logger;

import android.os.Looper;
import android.util.Log;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.sdk.constants.C7198a;

/* renamed from: com.ironsource.mediationsdk.logger.a */
/* loaded from: classes3.dex */
public class C7062a extends IronSourceLogger {

    /* renamed from: c */
    public static final String f16102c = "console";

    /* renamed from: d */
    public static final String f16103d = "ironSourceSDK: ";

    private C7062a() {
        super(f16102c);
    }

    public C7062a(int i2) {
        super(f16102c, i2);
    }

    @Override // com.ironsource.mediationsdk.logger.IronSourceLogger
    public void log(IronSourceLogger.IronSourceTag ironSourceTag, String str, int i2) {
        StringBuilder sb = new StringBuilder("UIThread: ");
        sb.append(Looper.getMainLooper() == Looper.myLooper());
        sb.append(" ");
        String sb2 = sb.toString();
        StringBuilder sb3 = new StringBuilder("Activity: ");
        sb3.append(ContextProvider.getInstance().getCurrentActiveActivity() != null ? Integer.valueOf(ContextProvider.getInstance().getCurrentActiveActivity().hashCode()) : Boolean.FALSE);
        sb3.append(" ");
        String sb4 = sb3.toString();
        if (i2 == 0) {
            Log.v(f16103d + ironSourceTag, sb2 + sb4 + str);
            return;
        }
        if (i2 == 1) {
            Log.i(f16103d + ironSourceTag, str);
        } else if (i2 == 2) {
            Log.w(f16103d + ironSourceTag, str);
        } else {
            if (i2 != 3) {
                return;
            }
            Log.e(f16103d + ironSourceTag, str);
        }
    }

    @Override // com.ironsource.mediationsdk.logger.IronSourceLogger
    public void logException(IronSourceLogger.IronSourceTag ironSourceTag, String str, Throwable th) {
        log(ironSourceTag, str + ":stacktrace[" + Log.getStackTraceString(th) + C7198a.i.f17669e, 3);
    }
}
