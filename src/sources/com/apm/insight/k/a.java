package com.apm.insight.k;

import com.apm.insight.l.p;
import com.apm.insight.l.q;
import com.apm.insight.runtime.u;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.Map;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static Runnable f1068a = new Runnable() { // from class: com.apm.insight.k.a.1
        @Override // java.lang.Runnable
        public void run() {
            u b2;
            Runnable runnable;
            long j2;
            if (p.b(com.apm.insight.i.g())) {
                a.i();
            }
            if (a.f1069b > 0) {
                if (com.apm.insight.l.a.b(com.apm.insight.i.g())) {
                    b2 = com.apm.insight.runtime.p.b();
                    runnable = a.f1068a;
                    j2 = MBInterstitialActivity.WEB_LOAD_TIME;
                } else {
                    b2 = com.apm.insight.runtime.p.b();
                    runnable = a.f1068a;
                    j2 = ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
                }
                b2.a(runnable, j2);
            }
        }
    };

    /* renamed from: b, reason: collision with root package name */
    private static int f1069b = 0;

    public static void a() {
        f1069b = 40;
        com.apm.insight.runtime.p.b().a(f1068a);
    }

    public static void b() {
        if (!k.b()) {
            k.c();
        }
        if (p.b(com.apm.insight.i.g()) && k.a(false)) {
            i();
        }
    }

    public static boolean c() {
        return false;
    }

    public static void d() {
    }

    private static byte[] h() {
        try {
            return e.a(com.apm.insight.i.i().getConfigUrl(), (Map<String, String>) null, com.apm.insight.entity.b.a().toString().getBytes());
        } catch (Throwable th) {
            q.a(th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0060, code lost:
    
        if (com.apm.insight.k.k.a() != false) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized void i() {
        /*
            java.lang.String r0 = "after fetchApmConfig net "
            java.lang.Class<com.apm.insight.k.a> r1 = com.apm.insight.k.a.class
            monitor-enter(r1)
            int r2 = com.apm.insight.k.a.f1069b     // Catch: java.lang.Throwable -> L65
            r3 = 1
            if (r2 <= 0) goto Ld
            int r2 = r2 - r3
            com.apm.insight.k.a.f1069b = r2     // Catch: java.lang.Throwable -> L65
        Ld:
            java.lang.String r2 = "try fetchApmConfig"
            com.apm.insight.l.q.a(r2)     // Catch: java.lang.Throwable -> L65
            android.content.Context r2 = com.apm.insight.i.g()     // Catch: java.lang.Throwable -> L65
            boolean r2 = com.apm.insight.l.a.b(r2)     // Catch: java.lang.Throwable -> L65
            r4 = 0
            if (r2 == 0) goto L59
            r2 = 0
            byte[] r5 = h()     // Catch: java.lang.Throwable -> L35
            if (r5 == 0) goto L3b
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L35
            java.lang.String r7 = new java.lang.String     // Catch: java.lang.Throwable -> L35
            r7.<init>(r5)     // Catch: java.lang.Throwable -> L35
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L35
            java.lang.String r5 = "data"
            org.json.JSONArray r2 = r6.optJSONArray(r5)     // Catch: java.lang.Throwable -> L35
            goto L3b
        L35:
            r5 = move-exception
            java.lang.String r6 = "npth"
            com.apm.insight.l.q.a(r6, r5)     // Catch: java.lang.Throwable -> L65
        L3b:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L65
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L65
            r5.append(r2)     // Catch: java.lang.Throwable -> L65
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Throwable -> L65
            com.apm.insight.l.q.a(r0)     // Catch: java.lang.Throwable -> L65
            if (r2 == 0) goto L52
            com.apm.insight.runtime.a.a(r2, r3)     // Catch: java.lang.Throwable -> L65
        L4f:
            com.apm.insight.k.a.f1069b = r4     // Catch: java.lang.Throwable -> L65
            goto L63
        L52:
            int r0 = com.apm.insight.k.a.f1069b     // Catch: java.lang.Throwable -> L65
            int r0 = r0 + (-10)
            com.apm.insight.k.a.f1069b = r0     // Catch: java.lang.Throwable -> L65
            goto L63
        L59:
            com.apm.insight.k.k.c()     // Catch: java.lang.Throwable -> L65
            boolean r0 = com.apm.insight.k.k.a()     // Catch: java.lang.Throwable -> L65
            if (r0 == 0) goto L63
            goto L4f
        L63:
            monitor-exit(r1)
            return
        L65:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.k.a.i():void");
    }
}
