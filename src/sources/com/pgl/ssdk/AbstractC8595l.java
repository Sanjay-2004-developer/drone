package com.pgl.ssdk;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.google.common.net.HttpHeaders;
import com.vungle.ads.internal.p424ui.AdActivity;
import java.net.HttpURLConnection;
import java.util.Locale;

/* renamed from: com.pgl.ssdk.l */
/* loaded from: classes4.dex */
public abstract class AbstractC8595l {

    /* renamed from: a */
    private String f24670a;

    /* renamed from: c */
    private int f24672c;

    /* renamed from: d */
    private int f24673d;

    /* renamed from: e */
    private byte[] f24674e;

    /* renamed from: l */
    private HandlerThread f24681l;

    /* renamed from: m */
    private Handler f24682m;

    /* renamed from: b */
    public String f24671b = "";

    /* renamed from: f */
    private int f24675f = -1;

    /* renamed from: g */
    private byte[] f24676g = null;

    /* renamed from: h */
    private int f24677h = 10000;

    /* renamed from: i */
    private int f24678i = 2;

    /* renamed from: j */
    private int f24679j = 0;

    /* renamed from: k */
    private boolean f24680k = false;

    /* renamed from: n */
    private boolean f24683n = false;

    /* renamed from: o */
    private HttpURLConnection f24684o = null;

    public AbstractC8595l(Context context, String str) {
        this.f24670a = (str == null || str.length() <= 0) ? "" : str;
    }

    /* renamed from: a */
    private void m29073a(int i2) {
        HttpURLConnection httpURLConnection;
        StringBuilder sb;
        String str;
        String str2 = i2 != 1 ? i2 != 2 ? "" : "application/octet-stream" : "application/json; charset=utf-8";
        if (str2.length() > 0) {
            this.f24684o.addRequestProperty("Content-Type", str2);
        }
        this.f24684o.addRequestProperty(HttpHeaders.COOKIE, "sessionid=" + this.f24670a);
        try {
            String language = Locale.getDefault().getLanguage();
            if (language.equalsIgnoreCase("zh")) {
                httpURLConnection = this.f24684o;
                sb = new StringBuilder();
                sb.append(Locale.getDefault().toString());
                sb.append(",");
                sb.append(language);
                str = ";q=0.9";
            } else {
                httpURLConnection = this.f24684o;
                sb = new StringBuilder();
                sb.append(Locale.getDefault().toString());
                sb.append(",");
                sb.append(language);
                str = ";q=0.9,en-US;q=0.6,en;q=0.4";
            }
            sb.append(str);
            httpURLConnection.addRequestProperty(HttpHeaders.ACCEPT_LANGUAGE, sb.toString());
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    static /* synthetic */ int m29076b(AbstractC8595l abstractC8595l) {
        int i2 = abstractC8595l.f24679j;
        abstractC8595l.f24679j = i2 + 1;
        return i2;
    }

    /* renamed from: a */
    public void m29082a(int i2, int i3, byte[] bArr) {
        if (this.f24680k) {
            return;
        }
        this.f24672c = i2;
        this.f24673d = i3;
        this.f24674e = bArr;
        this.f24680k = true;
        this.f24679j = 0;
        HandlerThread handlerThread = new HandlerThread(AdActivity.REQUEST_KEY_EXTRA);
        this.f24681l = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(this.f24681l.getLooper(), new C8594k(this));
        this.f24682m = handler;
        handler.sendEmptyMessage(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b6, code lost:
    
        if (r3 != null) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c7, code lost:
    
        if (r4 == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c9, code lost:
    
        r3 = r8.f24675f;
        r5 = r8.f24676g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00cf, code lost:
    
        if (r3 != 200) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00d1, code lost:
    
        if (r5 == null) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d4, code lost:
    
        if (r5.length <= 0) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00e2, code lost:
    
        if (((java.lang.Integer) com.pgl.ssdk.ces.C8581a.meta(223, null, r5)).intValue() != 0) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e4, code lost:
    
        com.pgl.ssdk.ces.C8585e.f24629l = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e7, code lost:
    
        com.pgl.ssdk.ces.C8585e.f24629l = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ea, code lost:
    
        com.pgl.ssdk.ces.C8585e.f24629l = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00c2, code lost:
    
        r3.disconnect();
        r8.f24684o = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00b0, code lost:
    
        if (r3 == null) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00c0, code lost:
    
        if (r3 == null) goto L49;
     */
    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m29074a() {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.AbstractC8595l.m29074a():boolean");
    }
}
