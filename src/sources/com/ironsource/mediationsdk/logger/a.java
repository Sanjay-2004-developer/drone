package com.ironsource.mediationsdk.logger;

import android.os.Looper;
import android.util.Log;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.sdk.constants.a;

/* loaded from: classes3.dex */
public class a extends IronSourceLogger {

    /* renamed from: c, reason: collision with root package name */
    public static final String f9985c = "console";

    /* renamed from: d, reason: collision with root package name */
    public static final String f9986d = "ironSourceSDK: ";

    private a() {
        super(f9985c);
    }

    public a(int i2) {
        super(f9985c, i2);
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
            Log.v(f9986d + ironSourceTag, sb2 + sb4 + str);
            return;
        }
        if (i2 == 1) {
            Log.i(f9986d + ironSourceTag, str);
        } else if (i2 == 2) {
            Log.w(f9986d + ironSourceTag, str);
        } else {
            if (i2 != 3) {
                return;
            }
            Log.e(f9986d + ironSourceTag, str);
        }
    }

    @Override // com.ironsource.mediationsdk.logger.IronSourceLogger
    public void logException(IronSourceLogger.IronSourceTag ironSourceTag, String str, Throwable th) {
        log(ironSourceTag, str + ":stacktrace[" + Log.getStackTraceString(th) + a.i.f11176e, 3);
    }
}
