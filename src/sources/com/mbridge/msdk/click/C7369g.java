package com.mbridge.msdk.click;

import android.text.TextUtils;
import android.webkit.URLUtil;
import com.google.common.net.HttpHeaders;
import com.mbridge.msdk.click.entity.C7366a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import java.net.HttpURLConnection;
import java.net.URL;

/* compiled from: JavaHttpSpider.java */
/* renamed from: com.mbridge.msdk.click.g */
/* loaded from: classes3.dex */
public class C7369g {

    /* renamed from: a */
    private static final String f19222a = "g";

    /* renamed from: b */
    private C7353e f19223b;

    /* renamed from: c */
    private String f19224c;

    /* renamed from: d */
    private boolean f19225d = true;

    /* renamed from: e */
    private final int f19226e = 3145728;

    /* renamed from: f */
    private C7366a f19227f;

    public C7369g() {
        C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
        this.f19223b = m24393b;
        if (m24393b == null) {
            this.f19223b = C7354f.m24384a().m24392b();
        }
    }

    /* renamed from: a */
    public final C7366a m24562a(String str, boolean z, boolean z2, CampaignEx campaignEx) {
        HttpURLConnection httpURLConnection = null;
        if (!URLUtil.isNetworkUrl(str)) {
            return null;
        }
        String replace = str.replace(" ", "%20");
        this.f19227f = new C7366a();
        try {
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(replace).openConnection();
            try {
                httpURLConnection2.setRequestMethod("GET");
                if ((!z && !z2) || campaignEx == null) {
                    httpURLConnection2.setRequestProperty("User-Agent", C7748w.m26445l());
                }
                if (z && campaignEx != null && campaignEx.getcUA() == 1) {
                    httpURLConnection2.setRequestProperty("User-Agent", C7748w.m26445l());
                }
                if (z2 && campaignEx != null && campaignEx.getImpUA() == 1) {
                    httpURLConnection2.setRequestProperty("User-Agent", C7748w.m26445l());
                }
                httpURLConnection2.setRequestProperty(HttpHeaders.ACCEPT_ENCODING, "gzip");
                if (this.f19223b.m24262V() && !TextUtils.isEmpty(this.f19224c)) {
                    httpURLConnection2.setRequestProperty("referer", this.f19224c);
                }
                httpURLConnection2.setConnectTimeout(60000);
                httpURLConnection2.setReadTimeout(60000);
                httpURLConnection2.setInstanceFollowRedirects(false);
                httpURLConnection2.connect();
                this.f19227f.f19201a = httpURLConnection2.getHeaderField(HttpHeaders.LOCATION);
                this.f19227f.f19204d = httpURLConnection2.getHeaderField(HttpHeaders.REFERER);
                this.f19227f.f19206f = httpURLConnection2.getResponseCode();
                this.f19227f.f19202b = httpURLConnection2.getContentType();
                this.f19227f.f19205e = httpURLConnection2.getContentLength();
                this.f19227f.f19203c = httpURLConnection2.getContentEncoding();
                boolean equalsIgnoreCase = "gzip".equalsIgnoreCase(this.f19227f.f19203c);
                if (this.f19227f.f19206f == 200 && this.f19225d && this.f19227f.f19205e > 0 && this.f19227f.f19205e < 3145728 && !TextUtils.isEmpty(replace)) {
                    try {
                        String m24561a = m24561a(httpURLConnection2.getInputStream(), equalsIgnoreCase);
                        if (!TextUtils.isEmpty(m24561a)) {
                            byte[] bytes = m24561a.getBytes();
                            if (bytes.length > 0 && bytes.length < 3145728) {
                                this.f19227f.f19207g = m24561a.trim();
                            }
                        }
                    } catch (Throwable th) {
                        C7712aa.m26198d(f19222a, th.getMessage());
                    }
                }
                this.f19224c = replace;
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                return this.f19227f;
            } catch (Throwable th2) {
                th = th2;
                httpURLConnection = httpURLConnection2;
                try {
                    this.f19227f.f19208h = th.getMessage();
                    return this.f19227f;
                } finally {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004b A[Catch: Exception -> 0x004f, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x004f, blocks: (B:32:0x0022, B:12:0x004b), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0060 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0033 A[Catch: all -> 0x002c, TryCatch #5 {all -> 0x002c, blocks: (B:39:0x0008, B:4:0x000e, B:7:0x002f, B:9:0x0033, B:10:0x0040), top: B:38:0x0008 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String m24561a(java.io.InputStream r4, boolean r5) {
        /*
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
            if (r5 == 0) goto Le
            java.util.zip.GZIPInputStream r5 = new java.util.zip.GZIPInputStream     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            r4 = r5
        Le:
            java.io.BufferedReader r5 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            r5.<init>(r2)     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
        L18:
            java.lang.String r4 = r5.readLine()     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L29
            if (r4 == 0) goto L22
            r0.append(r4)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L29
            goto L18
        L22:
            r5.close()     // Catch: java.lang.Exception -> L4f
            goto L59
        L26:
            r4 = move-exception
            r1 = r5
            goto L5e
        L29:
            r4 = move-exception
            r1 = r5
            goto L2f
        L2c:
            r4 = move-exception
            goto L5e
        L2e:
            r4 = move-exception
        L2f:
            com.mbridge.msdk.click.entity.a r5 = r3.f19227f     // Catch: java.lang.Throwable -> L2c
            if (r5 != 0) goto L40
            com.mbridge.msdk.click.entity.a r5 = new com.mbridge.msdk.click.entity.a     // Catch: java.lang.Throwable -> L2c
            r5.<init>()     // Catch: java.lang.Throwable -> L2c
            r3.f19227f = r5     // Catch: java.lang.Throwable -> L2c
            java.lang.String r2 = r4.getMessage()     // Catch: java.lang.Throwable -> L2c
            r5.f19208h = r2     // Catch: java.lang.Throwable -> L2c
        L40:
            java.lang.String r5 = com.mbridge.msdk.click.C7369g.f19222a     // Catch: java.lang.Throwable -> L2c
            java.lang.String r4 = r4.getMessage()     // Catch: java.lang.Throwable -> L2c
            com.mbridge.msdk.foundation.tools.C7712aa.m26198d(r5, r4)     // Catch: java.lang.Throwable -> L2c
            if (r1 == 0) goto L59
            r1.close()     // Catch: java.lang.Exception -> L4f
            goto L59
        L4f:
            r4 = move-exception
            java.lang.String r5 = com.mbridge.msdk.click.C7369g.f19222a
            java.lang.String r4 = r4.getMessage()
            com.mbridge.msdk.foundation.tools.C7712aa.m26198d(r5, r4)
        L59:
            java.lang.String r4 = r0.toString()
            return r4
        L5e:
            if (r1 == 0) goto L6e
            r1.close()     // Catch: java.lang.Exception -> L64
            goto L6e
        L64:
            r5 = move-exception
            java.lang.String r0 = com.mbridge.msdk.click.C7369g.f19222a
            java.lang.String r5 = r5.getMessage()
            com.mbridge.msdk.foundation.tools.C7712aa.m26198d(r0, r5)
        L6e:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.click.C7369g.m24561a(java.io.InputStream, boolean):java.lang.String");
    }
}
