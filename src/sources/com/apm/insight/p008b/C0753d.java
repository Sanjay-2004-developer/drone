package com.apm.insight.p008b;

import android.app.ActivityManager;
import android.content.Context;
import android.os.FileObserver;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.apm.insight.C0761c;
import com.apm.insight.InterfaceC0777f;
import com.apm.insight.p020l.C0812a;
import com.apm.insight.p020l.C0829r;
import com.apm.insight.p020l.C0833v;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import org.json.JSONObject;

/* renamed from: com.apm.insight.b.d */
/* loaded from: classes.dex */
public class C0753d {

    /* renamed from: a */
    private static String f1003a = null;

    /* renamed from: b */
    private static long f1004b = -1;

    /* renamed from: c */
    private static boolean f1005c = false;

    /* renamed from: d */
    private static FileObserver f1006d;

    /* renamed from: e */
    private static ActivityManager.ProcessErrorStateInfo f1007e;

    /* renamed from: a */
    static String m1196a(Context context, int i2) {
        if (C0829r.m1784a(256)) {
            f1005c = false;
            return "TEST_ANR_INFO";
        }
        if (SystemClock.uptimeMillis() - f1004b < DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) {
            return null;
        }
        try {
            ActivityManager.ProcessErrorStateInfo m1623a = C0812a.m1623a(context, i2);
            if (m1623a != null && Process.myPid() == m1623a.pid) {
                ActivityManager.ProcessErrorStateInfo processErrorStateInfo = f1007e;
                if (processErrorStateInfo != null && C0750a.m1161a(processErrorStateInfo, m1623a)) {
                    return null;
                }
                f1007e = m1623a;
                f1003a = null;
                f1004b = SystemClock.uptimeMillis();
                f1005c = false;
                return C0750a.m1160a(m1623a);
            }
        } catch (Throwable unused) {
        }
        String str = f1003a;
        if (str == null) {
            return null;
        }
        f1005c = true;
        f1003a = null;
        f1004b = SystemClock.uptimeMillis();
        return str;
    }

    /* renamed from: a */
    public static JSONObject m1198a(boolean z) {
        try {
            StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("thread_number", 1);
            jSONObject.put("mainStackFromTrace", C0833v.m1808a(stackTrace));
            return jSONObject;
        } catch (Throwable th) {
            C0761c.m1259a().m1267a("NPTH_CATCH", th);
            return null;
        }
    }

    /* renamed from: a */
    public static void m1199a(final String str, final InterfaceC0777f interfaceC0777f) {
        FileObserver fileObserver = f1006d;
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
                    String unused = C0753d.f1003a = interfaceC0777f.m1380a(str, str2);
                } catch (Throwable th) {
                    C0761c.m1259a().m1267a("NPTH_CATCH", th);
                }
            }
        };
        f1006d = fileObserver2;
        fileObserver2.startWatching();
    }

    /* renamed from: a */
    public static boolean m1200a() {
        return f1005c;
    }

    /* renamed from: b */
    public static void m1201b() {
        f1007e = null;
    }
}
