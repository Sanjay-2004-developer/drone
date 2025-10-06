package com.mbridge.msdk.click;

import android.net.Uri;
import android.text.TextUtils;
import com.amazon.device.ads.DtbConstants;
import com.google.common.net.HttpHeaders;
import com.mbridge.msdk.click.entity.C7366a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPInputStream;
import org.json.JSONObject;

/* compiled from: SocketSpider.java */
/* renamed from: com.mbridge.msdk.click.k */
/* loaded from: classes3.dex */
public final class C7373k {

    /* renamed from: a */
    private static volatile AtomicInteger f19244a = new AtomicInteger(1);

    /* renamed from: b */
    private C7353e f19245b;

    /* renamed from: c */
    private String f19246c;

    /* renamed from: d */
    private int f19247d = 9377;

    public C7373k() {
        C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
        this.f19245b = m24393b;
        if (m24393b == null) {
            this.f19245b = C7354f.m24384a().m24392b();
        }
    }

    /* renamed from: a */
    public final C7366a m24583a(String str, CampaignEx campaignEx, boolean z, boolean z2) {
        C7366a c7366a = new C7366a();
        c7366a.f19207g = str;
        if (TextUtils.isEmpty(str)) {
            c7366a.f19208h = "request url can not null.";
            return c7366a;
        }
        String replace = str.replace(" ", "%20");
        JSONObject m24582b = m24582b(replace, campaignEx, z, z2);
        if (m24582b.length() == 0) {
            c7366a.f19208h = "request content generation failed.";
            return c7366a;
        }
        if (TextUtils.isEmpty(m24582b.optString("uri"))) {
            c7366a.f19208h = "request url parse error.";
            return c7366a;
        }
        if (campaignEx != null) {
            int trackingTcpPort = campaignEx.getTrackingTcpPort();
            if (trackingTcpPort == 0) {
                trackingTcpPort = 9377;
            }
            this.f19247d = trackingTcpPort;
        }
        if (TextUtils.isEmpty(this.f19246c)) {
            c7366a.f19208h = "request url parse error.";
            return c7366a;
        }
        return m24580a(replace, m24582b.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x01d9 A[Catch: Exception -> 0x01e2, TRY_ENTER, TryCatch #9 {Exception -> 0x01e2, blocks: (B:75:0x01ac, B:77:0x01b1, B:96:0x01d9, B:98:0x01de), top: B:2:0x0013 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.mbridge.msdk.click.entity.C7366a m24580a(java.lang.String r17, java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 513
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.click.C7373k.m24580a(java.lang.String, java.lang.String):com.mbridge.msdk.click.entity.a");
    }

    /* renamed from: b */
    private JSONObject m24582b(String str, CampaignEx campaignEx, boolean z, boolean z2) {
        JSONObject jSONObject = new JSONObject();
        try {
            Uri parse = Uri.parse(str);
            if (parse != null) {
                String host = parse.getHost();
                String path = parse.getPath();
                String encodedQuery = parse.getEncodedQuery();
                this.f19246c = host;
                jSONObject.put("uri", DtbConstants.HTTPS + host + path);
                jSONObject.put("data", encodedQuery);
            }
        } catch (Throwable th) {
            C7712aa.m26198d("SocketSpider", th.getMessage());
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (!z && !z2) {
                jSONObject2.put("User-Agent", C7748w.m26445l());
            }
            if (campaignEx != null) {
                if (z && campaignEx.getcUA() == 1) {
                    jSONObject2.put("User-Agent", C7748w.m26445l());
                }
                if (z2 && campaignEx.getImpUA() == 1) {
                    jSONObject2.put("User-Agent", C7748w.m26445l());
                }
            } else {
                jSONObject2.put("User-Agent", C7748w.m26445l());
            }
            jSONObject2.put(HttpHeaders.ACCEPT_ENCODING, "gzip");
            if (this.f19245b.m24262V() && !TextUtils.isEmpty(str)) {
                jSONObject2.put("referer", str);
            }
            jSONObject.put("header", jSONObject2);
        } catch (Throwable th2) {
            C7712aa.m26198d("SocketSpider", th2.getMessage());
        }
        return jSONObject;
    }

    /* renamed from: a */
    private String m24581a(byte[] bArr) throws IOException {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
        byte[] bArr2 = new byte[1024];
        while (true) {
            int read = gZIPInputStream.read(bArr2, 0, 1024);
            if (read > 0) {
                byteArrayOutputStream.write(bArr2, 0, read);
            } else {
                gZIPInputStream.close();
                byteArrayInputStream.close();
                byteArrayOutputStream.flush();
                byteArrayOutputStream.close();
                return byteArrayOutputStream.toString();
            }
        }
    }
}
