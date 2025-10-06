package com.apm.insight.p019k;

import com.apm.insight.C0790i;
import com.apm.insight.entity.C0773b;
import com.apm.insight.p020l.C0812a;
import com.apm.insight.p020l.C0827p;
import com.apm.insight.p020l.C0828q;
import com.apm.insight.runtime.C0872p;
import com.apm.insight.runtime.C0877u;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.Map;

/* renamed from: com.apm.insight.k.a */
/* loaded from: classes.dex */
public class C0799a {

    /* renamed from: a */
    private static Runnable f1231a = new Runnable() { // from class: com.apm.insight.k.a.1
        @Override // java.lang.Runnable
        public void run() {
            C0877u m2145b;
            Runnable runnable;
            long j2;
            if (C0827p.m1770b(C0790i.m1486g())) {
                C0799a.m1523i();
            }
            if (C0799a.f1232b > 0) {
                if (C0812a.m1631b(C0790i.m1486g())) {
                    m2145b = C0872p.m2145b();
                    runnable = C0799a.f1231a;
                    j2 = MBInterstitialActivity.WEB_LOAD_TIME;
                } else {
                    m2145b = C0872p.m2145b();
                    runnable = C0799a.f1231a;
                    j2 = ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
                }
                m2145b.m2197a(runnable, j2);
            }
        }
    };

    /* renamed from: b */
    private static int f1232b = 0;

    /* renamed from: a */
    public static void m1515a() {
        f1232b = 40;
        C0872p.m2145b().m2196a(f1231a);
    }

    /* renamed from: b */
    public static void m1516b() {
        if (!C0809k.m1612b()) {
            C0809k.m1613c();
        }
        if (C0827p.m1770b(C0790i.m1486g()) && C0809k.m1611a(false)) {
            m1523i();
        }
    }

    /* renamed from: c */
    public static boolean m1517c() {
        return false;
    }

    /* renamed from: d */
    public static void m1518d() {
    }

    /* renamed from: h */
    private static byte[] m1522h() {
        try {
            return C0803e.m1570a(C0790i.m1488i().getConfigUrl(), (Map<String, String>) null, C0773b.m1346a().toString().getBytes());
        } catch (Throwable th) {
            C0828q.m1777a(th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0060, code lost:
    
        if (com.apm.insight.p019k.C0809k.m1610a() != false) goto L20;
     */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized void m1523i() {
        /*
            java.lang.String r0 = "after fetchApmConfig net "
            java.lang.Class<com.apm.insight.k.a> r1 = com.apm.insight.p019k.C0799a.class
            monitor-enter(r1)
            int r2 = com.apm.insight.p019k.C0799a.f1232b     // Catch: java.lang.Throwable -> L65
            r3 = 1
            if (r2 <= 0) goto Ld
            int r2 = r2 - r3
            com.apm.insight.p019k.C0799a.f1232b = r2     // Catch: java.lang.Throwable -> L65
        Ld:
            java.lang.String r2 = "try fetchApmConfig"
            com.apm.insight.p020l.C0828q.m1772a(r2)     // Catch: java.lang.Throwable -> L65
            android.content.Context r2 = com.apm.insight.C0790i.m1486g()     // Catch: java.lang.Throwable -> L65
            boolean r2 = com.apm.insight.p020l.C0812a.m1631b(r2)     // Catch: java.lang.Throwable -> L65
            r4 = 0
            if (r2 == 0) goto L59
            r2 = 0
            byte[] r5 = m1522h()     // Catch: java.lang.Throwable -> L35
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
            com.apm.insight.p020l.C0828q.m1776a(r6, r5)     // Catch: java.lang.Throwable -> L65
        L3b:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L65
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L65
            r5.append(r2)     // Catch: java.lang.Throwable -> L65
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Throwable -> L65
            com.apm.insight.p020l.C0828q.m1772a(r0)     // Catch: java.lang.Throwable -> L65
            if (r2 == 0) goto L52
            com.apm.insight.runtime.C0845a.m1938a(r2, r3)     // Catch: java.lang.Throwable -> L65
        L4f:
            com.apm.insight.p019k.C0799a.f1232b = r4     // Catch: java.lang.Throwable -> L65
            goto L63
        L52:
            int r0 = com.apm.insight.p019k.C0799a.f1232b     // Catch: java.lang.Throwable -> L65
            int r0 = r0 + (-10)
            com.apm.insight.p019k.C0799a.f1232b = r0     // Catch: java.lang.Throwable -> L65
            goto L63
        L59:
            com.apm.insight.p019k.C0809k.m1613c()     // Catch: java.lang.Throwable -> L65
            boolean r0 = com.apm.insight.p019k.C0809k.m1610a()     // Catch: java.lang.Throwable -> L65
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
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.p019k.C0799a.m1523i():void");
    }
}
