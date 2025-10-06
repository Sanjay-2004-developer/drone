package com.pgl.ssdk;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.google.common.net.HttpHeaders;
import com.vungle.ads.internal.ui.AdActivity;
import java.net.HttpURLConnection;
import java.util.Locale;

/* loaded from: classes4.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    private String f17100a;

    /* renamed from: c, reason: collision with root package name */
    private int f17102c;

    /* renamed from: d, reason: collision with root package name */
    private int f17103d;

    /* renamed from: e, reason: collision with root package name */
    private byte[] f17104e;

    /* renamed from: l, reason: collision with root package name */
    private HandlerThread f17111l;

    /* renamed from: m, reason: collision with root package name */
    private Handler f17112m;

    /* renamed from: b, reason: collision with root package name */
    public String f17101b = "";

    /* renamed from: f, reason: collision with root package name */
    private int f17105f = -1;

    /* renamed from: g, reason: collision with root package name */
    private byte[] f17106g = null;

    /* renamed from: h, reason: collision with root package name */
    private int f17107h = 10000;

    /* renamed from: i, reason: collision with root package name */
    private int f17108i = 2;

    /* renamed from: j, reason: collision with root package name */
    private int f17109j = 0;

    /* renamed from: k, reason: collision with root package name */
    private boolean f17110k = false;

    /* renamed from: n, reason: collision with root package name */
    private boolean f17113n = false;

    /* renamed from: o, reason: collision with root package name */
    private HttpURLConnection f17114o = null;

    public l(Context context, String str) {
        this.f17100a = (str == null || str.length() <= 0) ? "" : str;
    }

    private void a(int i2) {
        HttpURLConnection httpURLConnection;
        StringBuilder sb;
        String str;
        String str2 = i2 != 1 ? i2 != 2 ? "" : "application/octet-stream" : "application/json; charset=utf-8";
        if (str2.length() > 0) {
            this.f17114o.addRequestProperty("Content-Type", str2);
        }
        this.f17114o.addRequestProperty(HttpHeaders.COOKIE, "sessionid=" + this.f17100a);
        try {
            String language = Locale.getDefault().getLanguage();
            if (language.equalsIgnoreCase("zh")) {
                httpURLConnection = this.f17114o;
                sb = new StringBuilder();
                sb.append(Locale.getDefault().toString());
                sb.append(",");
                sb.append(language);
                str = ";q=0.9";
            } else {
                httpURLConnection = this.f17114o;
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

    static /* synthetic */ int b(l lVar) {
        int i2 = lVar.f17109j;
        lVar.f17109j = i2 + 1;
        return i2;
    }

    public void a(int i2, int i3, byte[] bArr) {
        if (this.f17110k) {
            return;
        }
        this.f17102c = i2;
        this.f17103d = i3;
        this.f17104e = bArr;
        this.f17110k = true;
        this.f17109j = 0;
        HandlerThread handlerThread = new HandlerThread(AdActivity.REQUEST_KEY_EXTRA);
        this.f17111l = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(this.f17111l.getLooper(), new k(this));
        this.f17112m = handler;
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
    
        r3 = r8.f17105f;
        r5 = r8.f17106g;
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
    
        if (((java.lang.Integer) com.pgl.ssdk.ces.a.meta(223, null, r5)).intValue() != 0) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e4, code lost:
    
        com.pgl.ssdk.ces.e.f17059l = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e7, code lost:
    
        com.pgl.ssdk.ces.e.f17059l = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ea, code lost:
    
        com.pgl.ssdk.ces.e.f17059l = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00c2, code lost:
    
        r3.disconnect();
        r8.f17114o = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00b0, code lost:
    
        if (r3 == null) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00c0, code lost:
    
        if (r3 == null) goto L49;
     */
    /* JADX WARN: Finally extract failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a() {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.l.a():boolean");
    }
}
