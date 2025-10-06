package com.ironsource.mediationsdk.server;

import android.util.Log;
import com.ironsource.mediationsdk.logger.C7066e;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import org.json.JSONObject;

/* renamed from: com.ironsource.mediationsdk.server.b */
/* loaded from: classes3.dex */
public class C7118b {

    /* renamed from: com.ironsource.mediationsdk.server.b$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f16568a;

        /* renamed from: b */
        final /* synthetic */ boolean f16569b;

        /* renamed from: c */
        final /* synthetic */ int f16570c;

        a(String str, boolean z, int i2) {
            this.f16568a = str;
            this.f16569b = z;
            this.f16570c = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7118b.m22382c(this.f16568a, this.f16569b, this.f16570c);
        }
    }

    /* renamed from: b */
    public static void m22381b(String str, boolean z, int i2) {
        Thread thread = new Thread(new a(str, z, i2), "callAsyncRequestURL");
        thread.setUncaughtExceptionHandler(new C7066e());
        thread.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m22382c(String str, boolean z, int i2) {
        try {
            new JSONObject(HttpFunctions.getStringFromURL(ServerURL.getRequestURL(str, z, i2)));
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.NETWORK, "callRequestURL(reqUrl:" + str + ", hit:" + z + ")", 1);
        } catch (Throwable th) {
            StringBuilder sb = new StringBuilder("callRequestURL(reqUrl:");
            if (str == null) {
                str = "null";
            }
            sb.append(str);
            sb.append(", hit:");
            sb.append(z);
            sb.append(")");
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.NETWORK, sb.toString() + ", e:" + Log.getStackTraceString(th), 0);
        }
    }
}
