package com.ironsource.mediationsdk;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.g;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.utils.IronSourceAES;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private final String f9829a;

    /* renamed from: b, reason: collision with root package name */
    private final String f9830b;

    /* renamed from: c, reason: collision with root package name */
    private final String f9831c;

    /* renamed from: d, reason: collision with root package name */
    private final String f9832d;

    /* renamed from: e, reason: collision with root package name */
    private i f9833e;

    /* renamed from: f, reason: collision with root package name */
    private IronSource.AD_UNIT f9834f;

    /* renamed from: g, reason: collision with root package name */
    private String f9835g;

    /* renamed from: h, reason: collision with root package name */
    private com.ironsource.mediationsdk.utils.d f9836h;

    /* renamed from: i, reason: collision with root package name */
    private e f9837i;

    /* renamed from: j, reason: collision with root package name */
    private ISBannerSize f9838j;

    public static class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        protected WeakReference<e> f9839a;

        /* renamed from: b, reason: collision with root package name */
        protected g.a f9840b;

        /* renamed from: c, reason: collision with root package name */
        protected int f9841c;

        /* renamed from: d, reason: collision with root package name */
        protected String f9842d;

        /* renamed from: e, reason: collision with root package name */
        protected long f9843e;

        /* renamed from: f, reason: collision with root package name */
        protected int f9844f;

        /* renamed from: h, reason: collision with root package name */
        private int f9846h;

        /* renamed from: k, reason: collision with root package name */
        private final URL f9849k;

        /* renamed from: l, reason: collision with root package name */
        private final JSONObject f9850l;

        /* renamed from: m, reason: collision with root package name */
        private final boolean f9851m;

        /* renamed from: n, reason: collision with root package name */
        private final int f9852n;

        /* renamed from: o, reason: collision with root package name */
        private final long f9853o;

        /* renamed from: p, reason: collision with root package name */
        private final boolean f9854p;

        /* renamed from: q, reason: collision with root package name */
        private final boolean f9855q;

        /* renamed from: g, reason: collision with root package name */
        protected String f9845g = "other";

        /* renamed from: i, reason: collision with root package name */
        protected String f9847i = "";

        /* renamed from: j, reason: collision with root package name */
        protected int f9848j = 0;

        public a(e eVar, URL url, JSONObject jSONObject, boolean z, int i2, long j2, boolean z2, boolean z3, int i3) {
            this.f9839a = new WeakReference<>(eVar);
            this.f9849k = url;
            this.f9850l = jSONObject;
            this.f9851m = z;
            this.f9852n = i2;
            this.f9853o = j2;
            this.f9854p = z2;
            this.f9855q = z3;
            this.f9846h = i3;
        }

        private String a() {
            return this.f9846h == 2 ? com.ironsource.mediationsdk.utils.f.b().d() : com.ironsource.mediationsdk.utils.f.b().c();
        }

        private String a(HttpURLConnection httpURLConnection) throws IOException {
            InputStreamReader inputStreamReader = new InputStreamReader(httpURLConnection.getInputStream());
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
            StringBuilder sb = new StringBuilder();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    bufferedReader.close();
                    inputStreamReader.close();
                    return sb.toString();
                }
                sb.append(readLine);
            }
        }

        private HttpURLConnection a(URL url, long j2) throws IOException {
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("Content-Type", "application/json; charset=utf-8");
            httpURLConnection.setReadTimeout((int) j2);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(true);
            return httpURLConnection;
        }

        private JSONObject a(String str, String str2) throws JSONException {
            String decode = IronSourceAES.decode(str, str2);
            if (TextUtils.isEmpty(decode)) {
                throw new JSONException("decryption error");
            }
            return new JSONObject(decode);
        }

        private void a(long j2, long j3) {
            long time = j2 - (new Date().getTime() - j3);
            if (time > 0) {
                SystemClock.sleep(time);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0071  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
        /* JADX WARN: Removed duplicated region for block: B:6:0x004f  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0064  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private void a(java.net.HttpURLConnection r9, org.json.JSONObject r10, boolean r11) throws java.lang.Exception {
            /*
                r8 = this;
                java.io.OutputStream r9 = r9.getOutputStream()
                java.io.OutputStreamWriter r0 = new java.io.OutputStreamWriter
                java.lang.String r1 = "UTF-8"
                r0.<init>(r9, r1)
                java.io.BufferedWriter r1 = new java.io.BufferedWriter
                r1.<init>(r0)
                int r2 = r8.f9846h
                r3 = 1
                r4 = 2
                if (r2 != r4) goto L43
                com.ironsource.mediationsdk.utils.f r2 = com.ironsource.mediationsdk.utils.f.b()     // Catch: org.json.JSONException -> L1f
                java.lang.String r2 = r2.a()     // Catch: org.json.JSONException -> L1f
                goto L45
            L1f:
                r2 = move-exception
                java.lang.String r5 = r2.getLocalizedMessage()
                r8.f9847i = r5
                r5 = 1015(0x3f7, float:1.422E-42)
                r8.f9848j = r5
                r8.f9846h = r3
                com.ironsource.mediationsdk.logger.IronLog r5 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                java.lang.String r7 = "get encrypted session key exception "
                r6.<init>(r7)
                java.lang.String r2 = r2.getMessage()
                r6.append(r2)
                java.lang.String r2 = r6.toString()
                r5.error(r2)
            L43:
                java.lang.String r2 = ""
            L45:
                java.lang.String r10 = r10.toString()
                java.lang.String r5 = r8.a()
                if (r11 == 0) goto L5b
                com.ironsource.mediationsdk.logger.IronLog r11 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
                java.lang.String r6 = "compressing and encrypting auction request"
                r11.verbose(r6)
                java.lang.String r10 = com.ironsource.mediationsdk.utils.IronSourceAES.compressAndEncrypt(r5, r10)
                goto L5f
            L5b:
                java.lang.String r10 = com.ironsource.mediationsdk.utils.IronSourceAES.encode(r5, r10)
            L5f:
                int r11 = r8.f9846h
                r5 = 0
                if (r11 != r4) goto L71
                java.lang.Object[] r11 = new java.lang.Object[r4]
                r11[r5] = r2
                r11[r3] = r10
                java.lang.String r10 = "{\"sk\" : \"%1$s\", \"ct\" : \"%2$s\"}"
                java.lang.String r10 = java.lang.String.format(r10, r11)
                goto L7b
            L71:
                java.lang.Object[] r11 = new java.lang.Object[r3]
                r11[r5] = r10
                java.lang.String r10 = "{\"request\" : \"%1$s\"}"
                java.lang.String r10 = java.lang.String.format(r10, r11)
            L7b:
                r1.write(r10)
                r1.flush()
                r1.close()
                r0.close()
                r9.close()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.h.a.a(java.net.HttpURLConnection, org.json.JSONObject, boolean):void");
        }

        private JSONObject b(String str, String str2) throws JSONException {
            IronLog.INTERNAL.verbose("decrypting and decompressing auction response");
            String decryptAndDecompress = IronSourceAES.decryptAndDecompress(str, str2);
            if (decryptAndDecompress != null) {
                return new JSONObject(decryptAndDecompress);
            }
            throw new JSONException("decompression error");
        }

        protected JSONObject a(JSONObject jSONObject, boolean z) throws JSONException {
            String a2 = a();
            String string = jSONObject.getString(this.f9846h == 2 ? ApsMetricsDataMap.APSMETRICS_FIELD_CONNECTIONTYPE : com.ironsource.mediationsdk.utils.n.Y1);
            return z ? b(a2, string) : a(a2, string);
        }

        protected void a(String str, boolean z, boolean z2) throws JSONException {
            if (TextUtils.isEmpty(str)) {
                throw new JSONException("empty response");
            }
            JSONObject jSONObject = new JSONObject(str);
            if (z) {
                jSONObject = a(jSONObject, z2);
            }
            g.a b2 = g.c().b(jSONObject);
            this.f9840b = b2;
            this.f9841c = b2.c();
            this.f9842d = this.f9840b.d();
        }

        protected void a(boolean z, e eVar, long j2) {
            if (z) {
                eVar.a(this.f9840b.h(), this.f9840b.a(), this.f9840b.e(), this.f9840b.f(), this.f9840b.b(), this.f9844f + 1, j2, this.f9848j, this.f9847i);
            } else {
                eVar.a(this.f9841c, this.f9842d, this.f9844f + 1, this.f9845g, j2);
            }
        }

        protected boolean b() {
            long time;
            int responseCode;
            String str;
            this.f9843e = new Date().getTime();
            try {
                this.f9846h = this.f9848j == 1015 ? 1 : this.f9846h;
                this.f9844f = 0;
                HttpURLConnection httpURLConnection = null;
                while (true) {
                    int i2 = this.f9844f;
                    int i3 = this.f9852n;
                    if (i2 >= i3) {
                        this.f9844f = i3 - 1;
                        this.f9845g = "trials_fail";
                        return false;
                    }
                    try {
                        time = new Date().getTime();
                        String str2 = "Auction Handler: auction trial " + (this.f9844f + 1) + " out of " + this.f9852n + " max trials";
                        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, str2, 0);
                        IronSourceUtils.sendAutomationLog(str2);
                        httpURLConnection = a(this.f9849k, this.f9853o);
                        a(httpURLConnection, this.f9850l, this.f9854p);
                        responseCode = httpURLConnection.getResponseCode();
                    } catch (SocketTimeoutException e2) {
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        this.f9841c = 1006;
                        this.f9842d = "Connection timed out";
                        IronLog.INTERNAL.error("Auction socket timeout exception " + e2.getMessage());
                    } catch (Throwable th) {
                        IronLog.INTERNAL.error("getting exception " + th);
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        this.f9841c = 1000;
                        this.f9842d = th.getMessage();
                        this.f9845g = "other";
                        return false;
                    }
                    if (responseCode == 200 || responseCode == 204) {
                        try {
                            a(a(httpURLConnection), this.f9851m, this.f9855q);
                            httpURLConnection.disconnect();
                            return true;
                        } catch (JSONException e3) {
                            if (e3.getMessage() != null && e3.getMessage().equalsIgnoreCase("decryption error")) {
                                this.f9841c = 1003;
                                str = "Auction decryption error";
                            } else if (e3.getMessage() == null || !e3.getMessage().equalsIgnoreCase("decompression error")) {
                                this.f9841c = 1002;
                                str = "Auction parsing error";
                            } else {
                                this.f9841c = 1008;
                                str = "Auction decompression error";
                            }
                            this.f9842d = str;
                            this.f9845g = "parsing";
                            IronLog.INTERNAL.error("Auction handle response exception " + e3.getMessage());
                            httpURLConnection.disconnect();
                            return false;
                        }
                    }
                    this.f9841c = 1001;
                    String str3 = "Auction response code not valid, error code response from server - " + responseCode;
                    this.f9842d = str3;
                    IronLog.INTERNAL.error(str3);
                    httpURLConnection.disconnect();
                    if (this.f9844f < this.f9852n - 1) {
                        a(this.f9853o, time);
                    }
                    this.f9844f++;
                }
            } catch (Exception e4) {
                this.f9841c = 1007;
                this.f9842d = e4.getMessage();
                this.f9844f = 0;
                this.f9845g = "other";
                IronLog.INTERNAL.error("Auction request exception " + e4.getMessage());
                return false;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean b2 = b();
            e eVar = this.f9839a.get();
            if (eVar == null) {
                return;
            }
            a(b2, eVar, new Date().getTime() - this.f9843e);
        }
    }

    @Deprecated
    public h(IronSource.AD_UNIT ad_unit, com.ironsource.mediationsdk.utils.d dVar, e eVar) {
        this.f9829a = "1";
        this.f9830b = "102";
        this.f9831c = "102";
        this.f9832d = "GenericNotifications";
        this.f9834f = ad_unit;
        this.f9836h = dVar;
        this.f9837i = eVar;
        this.f9835g = IronSourceUtils.getSessionId();
    }

    public h(i iVar) {
        this.f9829a = "1";
        this.f9830b = "102";
        this.f9831c = "102";
        this.f9832d = "GenericNotifications";
        this.f9833e = iVar;
    }

    private JSONObject a(Context context, Map<String, Object> map, List<String> list, k kVar, int i2, boolean z, IronSourceSegment ironSourceSegment) throws JSONException {
        new JSONObject();
        if (!g0.o().k().b().getApplicationConfigurations().j().f()) {
            JSONObject a2 = g.c().a(context, map, list, kVar, i2, this.f9835g, this.f9836h, this.f9838j, ironSourceSegment != null ? ironSourceSegment.toJson() : null, false, false);
            a2.put("adUnit", this.f9834f.toString());
            a2.put(g.k0, z ? "false" : com.ironsource.mediationsdk.metadata.a.f10009e);
            return a2;
        }
        o oVar = new o(this.f9834f);
        oVar.a(map);
        oVar.a(list);
        oVar.a(kVar);
        oVar.a(i2);
        oVar.a(this.f9838j);
        oVar.a(ironSourceSegment);
        oVar.b(z);
        return g.c().a(oVar);
    }

    public void a(Context context, o oVar, e eVar) {
        try {
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(this.f9833e.a(context, oVar, eVar));
        } catch (Exception e2) {
            IronLog.INTERNAL.error("execute auction exception " + e2.getMessage());
            if (eVar != null) {
                eVar.a(1000, e2.getMessage(), 0, "other", 0L);
            }
        }
    }

    @Deprecated
    public void a(Context context, Map<String, Object> map, List<String> list, k kVar, int i2, IronSourceSegment ironSourceSegment) {
        try {
            boolean isEncryptedResponse = IronSourceUtils.isEncryptedResponse();
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new a(this.f9837i, new URL(this.f9836h.a(false)), a(context, map, list, kVar, i2, isEncryptedResponse, ironSourceSegment), isEncryptedResponse, this.f9836h.g(), this.f9836h.m(), this.f9836h.n(), this.f9836h.o(), this.f9836h.d()));
        } catch (Exception e2) {
            IronLog.INTERNAL.error("execute auction exception " + e2.getMessage());
            this.f9837i.a(1000, e2.getMessage(), 0, "other", 0L);
        }
    }

    @Deprecated
    public void a(Context context, Map<String, Object> map, List<String> list, k kVar, int i2, IronSourceSegment ironSourceSegment, ISBannerSize iSBannerSize) {
        this.f9838j = iSBannerSize;
        a(context, map, list, kVar, i2, ironSourceSegment);
    }

    public void a(p pVar, int i2, p pVar2) {
        Iterator<String> it = pVar.g().iterator();
        while (it.hasNext()) {
            g.c().a("reportLoadSuccess", pVar.c(), g.c().a(it.next(), i2, pVar, "", "", ""));
        }
        if (pVar2 != null) {
            Iterator<String> it2 = pVar2.g().iterator();
            while (it2.hasNext()) {
                g.c().a("reportLoadSuccess", "GenericNotifications", g.c().a(it2.next(), i2, pVar, "", "102", ""));
            }
        }
    }

    public void a(p pVar, int i2, p pVar2, String str) {
        Iterator<String> it = pVar.b().iterator();
        while (it.hasNext()) {
            g.c().a("reportImpression", pVar.c(), g.c().a(it.next(), i2, pVar, "", "", str));
        }
        if (pVar2 != null) {
            Iterator<String> it2 = pVar2.b().iterator();
            while (it2.hasNext()) {
                g.c().a("reportImpression", "GenericNotifications", g.c().a(it2.next(), i2, pVar, "", "102", str));
            }
        }
    }

    public void a(ArrayList<String> arrayList, ConcurrentHashMap<String, p> concurrentHashMap, int i2, p pVar, p pVar2) {
        int i3 = pVar2.i();
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (!next.equals(pVar2.c())) {
                p pVar3 = concurrentHashMap.get(next);
                int i4 = pVar3.i();
                String h2 = pVar3.h();
                String str = i4 < i3 ? "1" : "102";
                IronLog.INTERNAL.verbose("instance=" + pVar3.c() + ", instancePriceOrder= " + i4 + ", loseReasonCode=" + str + ", winnerInstance=" + pVar2.c() + ", winnerInstancePriceOrder=" + i3);
                Iterator<String> it2 = pVar3.f().iterator();
                while (it2.hasNext()) {
                    g.c().a("reportAuctionLose", pVar3.c(), g.c().a(it2.next(), i2, pVar2, h2, str, ""));
                }
            }
        }
        if (pVar != null) {
            Iterator<String> it3 = pVar.f().iterator();
            while (it3.hasNext()) {
                g.c().a("reportAuctionLose", "GenericNotifications", g.c().a(it3.next(), i2, pVar2, "", "102", ""));
            }
        }
    }

    public void a(CopyOnWriteArrayList<x0> copyOnWriteArrayList, ConcurrentHashMap<String, p> concurrentHashMap, int i2, p pVar, p pVar2) {
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<x0> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().c());
        }
        a(arrayList, concurrentHashMap, i2, pVar, pVar2);
    }

    public boolean a() {
        return this.f9833e.a();
    }
}
