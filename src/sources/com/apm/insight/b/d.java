package com.apm.insight.b;

import android.app.ActivityManager;
import android.content.Context;
import android.os.FileObserver;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.apm.insight.l.r;
import com.apm.insight.l.v;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private static String f842a = null;

    /* renamed from: b, reason: collision with root package name */
    private static long f843b = -1;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f844c = false;

    /* renamed from: d, reason: collision with root package name */
    private static FileObserver f845d;

    /* renamed from: e, reason: collision with root package name */
    private static ActivityManager.ProcessErrorStateInfo f846e;

    static String a(Context context, int i2) {
        if (r.a(256)) {
            f844c = false;
            return "TEST_ANR_INFO";
        }
        if (SystemClock.uptimeMillis() - f843b < DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) {
            return null;
        }
        try {
            ActivityManager.ProcessErrorStateInfo a2 = com.apm.insight.l.a.a(context, i2);
            if (a2 != null && Process.myPid() == a2.pid) {
                ActivityManager.ProcessErrorStateInfo processErrorStateInfo = f846e;
                if (processErrorStateInfo != null && a.a(processErrorStateInfo, a2)) {
                    return null;
                }
                f846e = a2;
                f842a = null;
                f843b = SystemClock.uptimeMillis();
                f844c = false;
                return a.a(a2);
            }
        } catch (Throwable unused) {
        }
        String str = f842a;
        if (str == null) {
            return null;
        }
        f844c = true;
        f842a = null;
        f843b = SystemClock.uptimeMillis();
        return str;
    }

    public static JSONObject a(boolean z) {
        try {
            StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("thread_number", 1);
            jSONObject.put("mainStackFromTrace", v.a(stackTrace));
            return jSONObject;
        } catch (Throwable th) {
            com.apm.insight.c.a().a("NPTH_CATCH", th);
            return null;
        }
    }

    public static void a(final String str, final com.apm.insight.f fVar) {
        FileObserver fileObserver = f845d;
        if (fileObserver != null) {
            fileObserver.stopWatching();
        }
        FileObserver fileObserver2 = new FileObserver(str, 136) { // from class: com.apm.insight.b.d.1
            @Override // android.os.FileObserver
            public void onEvent(int i2, String str2) {
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                try {
                    String unused = d.f842a = fVar.a(str, str2);
                } catch (Throwable th) {
                    com.apm.insight.c.a().a("NPTH_CATCH", th);
                }
            }
        };
        f845d = fileObserver2;
        fileObserver2.startWatching();
    }

    public static boolean a() {
        return f844c;
    }

    public static void b() {
        f846e = null;
    }
}
