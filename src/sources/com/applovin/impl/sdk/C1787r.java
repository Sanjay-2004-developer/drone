package com.applovin.impl.sdk;

import android.os.Build;
import com.applovin.impl.mediation.p077b.AbstractC1561a;
import com.applovin.impl.sdk.p101ad.AbstractC1694e;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdk;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.UnsupportedEncodingException;
import java.lang.Thread;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* renamed from: com.applovin.impl.sdk.r */
/* loaded from: classes.dex */
public class C1787r {
    private static final int aEA = (int) TimeUnit.SECONDS.toMillis(30);
    private final ExecutorService aEB;
    private final Map<a, Long> aEC = Collections.synchronizedMap(new HashMap());
    protected final C1820x logger;
    protected final C1760n sdk;

    /* renamed from: com.applovin.impl.sdk.r$a */
    public enum a {
        ANR("anr"),
        BLACK_VIEW("black_view"),
        CRASH("crash"),
        TASK_EXCEPTION("task_exception"),
        CAUGHT_EXCEPTION("caught_exception"),
        WEB_VIEW_ERROR("web_view_error"),
        INTEGRATION_ERROR("integration_error"),
        TEMPLATE_ERROR("template_error"),
        FILE_ERROR("file_error"),
        NETWORK_ERROR("network_error");


        /* renamed from: Jn */
        private final String f5633Jn;

        a(String str) {
            this.f5633Jn = str;
        }

        /* renamed from: tU */
        public String m9564tU() {
            return this.f5633Jn;
        }
    }

    public C1787r(final C1760n c1760n) {
        this.sdk = c1760n;
        this.logger = c1760n.m9105BN();
        this.aEB = Executors.newFixedThreadPool(1, new ThreadFactory() { // from class: com.applovin.impl.sdk.r.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable, "AppLovinSdk:error_reporter");
                thread.setDaemon(true);
                thread.setPriority(((Integer) c1760n.m9165a(C1709b.aQK)).intValue());
                thread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.applovin.impl.sdk.r.1.1
                    @Override // java.lang.Thread.UncaughtExceptionHandler
                    public void uncaughtException(Thread thread2, Throwable th) {
                        c1760n.m9105BN();
                        if (C1820x.m10022Fn()) {
                            c1760n.m9105BN().m10032c("ErrorReporter", "Caught unhandled exception", th);
                        }
                    }
                });
                return thread;
            }
        });
    }

    /* renamed from: g */
    public void m9563g(String str, Throwable th) {
        m9562d(str, null, th);
    }

    /* renamed from: d */
    public void m9562d(String str, String str2, Throwable th) {
        HashMap hashMap = new HashMap(3);
        hashMap.put("source", str);
        hashMap.put("details", StringUtils.emptyIfNull(str2));
        hashMap.put("top_main_method", th.toString());
        m9559a(a.CAUGHT_EXCEPTION, hashMap);
    }

    /* renamed from: b */
    public void m9561b(String str, String str2, int i2) {
        if (i2 < 400) {
            return;
        }
        HashMap hashMap = new HashMap(3);
        hashMap.put("source", str2);
        hashMap.put("details", StringUtils.emptyIfNull(str));
        hashMap.put("top_main_method", String.valueOf(i2));
        m9559a(a.NETWORK_ERROR, hashMap);
    }

    /* renamed from: a */
    public void m9558a(a aVar, String str, String str2) {
        HashMap hashMap = new HashMap(2);
        hashMap.put("source", str);
        hashMap.put("details", StringUtils.emptyIfNull(str2));
        m9559a(aVar, hashMap);
    }

    /* renamed from: a */
    public void m9559a(a aVar, Map<String, String> map) {
        m9560a(aVar, map, 0L);
    }

    /* renamed from: a */
    public void m9560a(final a aVar, final Map<String, String> map, long j2) {
        if (m9551a(aVar, j2)) {
            return;
        }
        try {
            if (AbstractC1812u.m9882Lx()) {
                this.aEB.execute(new Runnable() { // from class: com.applovin.impl.sdk.r$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1787r.this.m9555d(aVar, map);
                    }
                });
            } else {
                m9555d(aVar, map);
            }
        } catch (Throwable th) {
            if (C1820x.m10022Fn()) {
                this.logger.m10031b("ErrorReporter", "Failed to report " + aVar.m9564tU(), th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void m9555d(a aVar, Map<String, String> map) {
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("ErrorReporter", "Reporting " + aVar.m9564tU() + " error...");
        }
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) m9553c(aVar, map).openConnection();
            int i2 = aEA;
            httpURLConnection.setConnectTimeout(i2);
            httpURLConnection.setReadTimeout(i2);
            httpURLConnection.setDefaultUseCaches(false);
            httpURLConnection.setAllowUserInteraction(false);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.setDoOutput(false);
            httpURLConnection.setRequestMethod("POST");
            int responseCode = httpURLConnection.getResponseCode();
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("ErrorReporter", aVar.m9564tU() + " reported with code " + responseCode);
            }
            this.aEC.put(aVar, Long.valueOf(System.currentTimeMillis()));
        } catch (Throwable th) {
            if (C1820x.m10022Fn()) {
                this.logger.m10031b("ErrorReporter", "Failed to report " + aVar.m9564tU(), th);
            }
        }
    }

    /* renamed from: c */
    private URL m9553c(a aVar, Map<String, String> map) throws MalformedURLException, UnsupportedEncodingException {
        StringBuilder sb = new StringBuilder("https://ms.applovin.com/1.0/sdk/error?");
        Iterator<Map.Entry<String, String>> it = m9554d(aVar.m9564tU(), map).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            String encode = URLEncoder.encode(next.getKey(), C7963C.UTF8_NAME);
            String encode2 = URLEncoder.encode(next.getValue(), C7963C.UTF8_NAME);
            sb.append(encode);
            sb.append(C7198a.i.f17663b);
            sb.append(encode2);
            if (it.hasNext()) {
                sb.append(C7198a.i.f17665c);
            }
        }
        return new URL(sb.toString());
    }

    /* renamed from: d */
    private Map<String, String> m9554d(String str, Map<String, String> map) {
        HashMap hashMap = new HashMap();
        hashMap.put("type", str);
        if (this.sdk.m9112BV() != null) {
            hashMap.put("platform", this.sdk.m9111BU().m9507Ed());
        } else {
            hashMap.put("platform", this.sdk.m9110BS().m9440CX());
        }
        hashMap.put("applovin_random_token", this.sdk.m9094BB());
        hashMap.put("compass_random_token", this.sdk.m9093BA());
        hashMap.put("model", Build.MODEL);
        hashMap.put("brand", Build.MANUFACTURER);
        hashMap.put("brand_name", Build.BRAND);
        hashMap.put("hardware", Build.HARDWARE);
        hashMap.put("revision", Build.DEVICE);
        hashMap.put("os", Build.VERSION.RELEASE);
        hashMap.put("api_level", String.valueOf(Build.VERSION.SDK_INT));
        hashMap.put("sdk_version", String.valueOf(AppLovinSdk.VERSION));
        hashMap.put("aei", String.valueOf(this.sdk.m9165a(C1709b.aKC)));
        hashMap.put("mei", String.valueOf(this.sdk.m9165a(C1709b.aKD)));
        m9556i(hashMap);
        m9557j(hashMap);
        if (map != null) {
            hashMap.putAll(map);
        }
        return hashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m9556i(java.util.Map<java.lang.String, java.lang.String> r6) {
        /*
            r5 = this;
            java.lang.String r0 = ""
            r1 = 0
            android.content.Context r2 = com.applovin.impl.sdk.C1760n.getApplicationContext()     // Catch: java.lang.Throwable -> L18
            android.content.pm.PackageManager r2 = r2.getPackageManager()     // Catch: java.lang.Throwable -> L18
            android.content.Context r3 = com.applovin.impl.sdk.C1760n.getApplicationContext()     // Catch: java.lang.Throwable -> L18
            java.lang.String r3 = r3.getPackageName()     // Catch: java.lang.Throwable -> L18
            android.content.pm.PackageInfo r2 = r2.getPackageInfo(r3, r1)     // Catch: java.lang.Throwable -> L19
            goto L1a
        L18:
            r3 = r0
        L19:
            r2 = 0
        L1a:
            java.lang.String r4 = "package_name"
            r6.put(r4, r3)
            if (r2 == 0) goto L23
            java.lang.String r0 = r2.versionName
        L23:
            java.lang.String r3 = "app_version"
            r6.put(r3, r0)
            if (r2 == 0) goto L2c
            int r1 = r2.versionCode
        L2c:
            java.lang.String r0 = java.lang.String.valueOf(r1)
            java.lang.String r1 = "app_version_code"
            r6.put(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.C1787r.m9556i(java.util.Map):void");
    }

    /* renamed from: j */
    private void m9557j(Map<String, String> map) {
        Object m9603Fd = this.sdk.m9143Cf().m9603Fd();
        if (m9603Fd instanceof AbstractC1694e) {
            map.put("fs_ad_network", "AppLovin");
            map.put("fs_ad_creative_id", Long.toString(((AbstractC1694e) m9603Fd).getAdIdNumber()));
        } else if (m9603Fd instanceof AbstractC1561a) {
            AbstractC1561a abstractC1561a = (AbstractC1561a) m9603Fd;
            map.put("fs_ad_network", abstractC1561a.getNetworkName());
            map.put("fs_ad_creative_id", abstractC1561a.getCreativeId());
        } else {
            map.put("fs_ad_network", "None");
            map.put("fs_ad_creative_id", "None");
        }
    }

    /* renamed from: a */
    private boolean m9551a(a aVar, long j2) {
        Long l2 = this.aEC.get(aVar);
        return System.currentTimeMillis() - (l2 != null ? l2.longValue() : -1L) < j2;
    }
}
