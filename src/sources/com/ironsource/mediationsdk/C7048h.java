package com.ironsource.mediationsdk;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.C7043g;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.metadata.C7069a;
import com.ironsource.mediationsdk.utils.C7142d;
import com.ironsource.mediationsdk.utils.C7144f;
import com.ironsource.mediationsdk.utils.C7152n;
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

/* renamed from: com.ironsource.mediationsdk.h */
/* loaded from: classes3.dex */
public class C7048h {

    /* renamed from: a */
    private final String f15929a;

    /* renamed from: b */
    private final String f15930b;

    /* renamed from: c */
    private final String f15931c;

    /* renamed from: d */
    private final String f15932d;

    /* renamed from: e */
    private C7050i f15933e;

    /* renamed from: f */
    private IronSource.AD_UNIT f15934f;

    /* renamed from: g */
    private String f15935g;

    /* renamed from: h */
    private C7142d f15936h;

    /* renamed from: i */
    private InterfaceC7027e f15937i;

    /* renamed from: j */
    private ISBannerSize f15938j;

    /* renamed from: com.ironsource.mediationsdk.h$a */
    public static class a implements Runnable {

        /* renamed from: a */
        protected WeakReference<InterfaceC7027e> f15939a;

        /* renamed from: b */
        protected C7043g.a f15940b;

        /* renamed from: c */
        protected int f15941c;

        /* renamed from: d */
        protected String f15942d;

        /* renamed from: e */
        protected long f15943e;

        /* renamed from: f */
        protected int f15944f;

        /* renamed from: h */
        private int f15946h;

        /* renamed from: k */
        private final URL f15949k;

        /* renamed from: l */
        private final JSONObject f15950l;

        /* renamed from: m */
        private final boolean f15951m;

        /* renamed from: n */
        private final int f15952n;

        /* renamed from: o */
        private final long f15953o;

        /* renamed from: p */
        private final boolean f15954p;

        /* renamed from: q */
        private final boolean f15955q;

        /* renamed from: g */
        protected String f15945g = "other";

        /* renamed from: i */
        protected String f15947i = "";

        /* renamed from: j */
        protected int f15948j = 0;

        public a(InterfaceC7027e interfaceC7027e, URL url, JSONObject jSONObject, boolean z, int i2, long j2, boolean z2, boolean z3, int i3) {
            this.f15939a = new WeakReference<>(interfaceC7027e);
            this.f15949k = url;
            this.f15950l = jSONObject;
            this.f15951m = z;
            this.f15952n = i2;
            this.f15953o = j2;
            this.f15954p = z2;
            this.f15955q = z3;
            this.f15946h = i3;
        }

        /* renamed from: a */
        private String m21724a() {
            return this.f15946h == 2 ? C7144f.m22609b().m22612d() : C7144f.m22609b().m22611c();
        }

        /* renamed from: a */
        private String m21725a(HttpURLConnection httpURLConnection) throws IOException {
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

        /* renamed from: a */
        private HttpURLConnection m21726a(URL url, long j2) throws IOException {
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("Content-Type", "application/json; charset=utf-8");
            httpURLConnection.setReadTimeout((int) j2);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(true);
            return httpURLConnection;
        }

        /* renamed from: a */
        private JSONObject m21727a(String str, String str2) throws JSONException {
            String decode = IronSourceAES.decode(str, str2);
            if (TextUtils.isEmpty(decode)) {
                throw new JSONException("decryption error");
            }
            return new JSONObject(decode);
        }

        /* renamed from: a */
        private void m21728a(long j2, long j3) {
            long time = j2 - (new Date().getTime() - j3);
            if (time > 0) {
                SystemClock.sleep(time);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0071  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
        /* JADX WARN: Removed duplicated region for block: B:6:0x004f  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0064  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private void m21729a(java.net.HttpURLConnection r9, org.json.JSONObject r10, boolean r11) throws java.lang.Exception {
            /*
                r8 = this;
                java.io.OutputStream r9 = r9.getOutputStream()
                java.io.OutputStreamWriter r0 = new java.io.OutputStreamWriter
                java.lang.String r1 = "UTF-8"
                r0.<init>(r9, r1)
                java.io.BufferedWriter r1 = new java.io.BufferedWriter
                r1.<init>(r0)
                int r2 = r8.f15946h
                r3 = 1
                r4 = 2
                if (r2 != r4) goto L43
                com.ironsource.mediationsdk.utils.f r2 = com.ironsource.mediationsdk.utils.C7144f.m22609b()     // Catch: org.json.JSONException -> L1f
                java.lang.String r2 = r2.m22610a()     // Catch: org.json.JSONException -> L1f
                goto L45
            L1f:
                r2 = move-exception
                java.lang.String r5 = r2.getLocalizedMessage()
                r8.f15947i = r5
                r5 = 1015(0x3f7, float:1.422E-42)
                r8.f15948j = r5
                r8.f15946h = r3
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
                java.lang.String r5 = r8.m21724a()
                if (r11 == 0) goto L5b
                com.ironsource.mediationsdk.logger.IronLog r11 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
                java.lang.String r6 = "compressing and encrypting auction request"
                r11.verbose(r6)
                java.lang.String r10 = com.ironsource.mediationsdk.utils.IronSourceAES.compressAndEncrypt(r5, r10)
                goto L5f
            L5b:
                java.lang.String r10 = com.ironsource.mediationsdk.utils.IronSourceAES.encode(r5, r10)
            L5f:
                int r11 = r8.f15946h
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
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.C7048h.a.m21729a(java.net.HttpURLConnection, org.json.JSONObject, boolean):void");
        }

        /* renamed from: b */
        private JSONObject m21730b(String str, String str2) throws JSONException {
            IronLog.INTERNAL.verbose("decrypting and decompressing auction response");
            String decryptAndDecompress = IronSourceAES.decryptAndDecompress(str, str2);
            if (decryptAndDecompress != null) {
                return new JSONObject(decryptAndDecompress);
            }
            throw new JSONException("decompression error");
        }

        /* renamed from: a */
        protected JSONObject m21731a(JSONObject jSONObject, boolean z) throws JSONException {
            String m21724a = m21724a();
            String string = jSONObject.getString(this.f15946h == 2 ? ApsMetricsDataMap.APSMETRICS_FIELD_CONNECTIONTYPE : C7152n.f16851Y1);
            return z ? m21730b(m21724a, string) : m21727a(m21724a, string);
        }

        /* renamed from: a */
        protected void m21732a(String str, boolean z, boolean z2) throws JSONException {
            if (TextUtils.isEmpty(str)) {
                throw new JSONException("empty response");
            }
            JSONObject jSONObject = new JSONObject(str);
            if (z) {
                jSONObject = m21731a(jSONObject, z2);
            }
            C7043g.a m21515b = C7043g.m21499c().m21515b(jSONObject);
            this.f15940b = m21515b;
            this.f15941c = m21515b.m21529c();
            this.f15942d = this.f15940b.m21530d();
        }

        /* renamed from: a */
        protected void mo21135a(boolean z, InterfaceC7027e interfaceC7027e, long j2) {
            if (z) {
                interfaceC7027e.mo20987a(this.f15940b.m21534h(), this.f15940b.m21527a(), this.f15940b.m21531e(), this.f15940b.m21532f(), this.f15940b.m21528b(), this.f15944f + 1, j2, this.f15948j, this.f15947i);
            } else {
                interfaceC7027e.mo20975a(this.f15941c, this.f15942d, this.f15944f + 1, this.f15945g, j2);
            }
        }

        /* renamed from: b */
        protected boolean m21733b() {
            long time;
            int responseCode;
            String str;
            this.f15943e = new Date().getTime();
            try {
                this.f15946h = this.f15948j == 1015 ? 1 : this.f15946h;
                this.f15944f = 0;
                HttpURLConnection httpURLConnection = null;
                while (true) {
                    int i2 = this.f15944f;
                    int i3 = this.f15952n;
                    if (i2 >= i3) {
                        this.f15944f = i3 - 1;
                        this.f15945g = "trials_fail";
                        return false;
                    }
                    try {
                        time = new Date().getTime();
                        String str2 = "Auction Handler: auction trial " + (this.f15944f + 1) + " out of " + this.f15952n + " max trials";
                        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, str2, 0);
                        IronSourceUtils.sendAutomationLog(str2);
                        httpURLConnection = m21726a(this.f15949k, this.f15953o);
                        m21729a(httpURLConnection, this.f15950l, this.f15954p);
                        responseCode = httpURLConnection.getResponseCode();
                    } catch (SocketTimeoutException e2) {
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        this.f15941c = 1006;
                        this.f15942d = "Connection timed out";
                        IronLog.INTERNAL.error("Auction socket timeout exception " + e2.getMessage());
                    } catch (Throwable th) {
                        IronLog.INTERNAL.error("getting exception " + th);
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        this.f15941c = 1000;
                        this.f15942d = th.getMessage();
                        this.f15945g = "other";
                        return false;
                    }
                    if (responseCode == 200 || responseCode == 204) {
                        try {
                            m21732a(m21725a(httpURLConnection), this.f15951m, this.f15955q);
                            httpURLConnection.disconnect();
                            return true;
                        } catch (JSONException e3) {
                            if (e3.getMessage() != null && e3.getMessage().equalsIgnoreCase("decryption error")) {
                                this.f15941c = 1003;
                                str = "Auction decryption error";
                            } else if (e3.getMessage() == null || !e3.getMessage().equalsIgnoreCase("decompression error")) {
                                this.f15941c = 1002;
                                str = "Auction parsing error";
                            } else {
                                this.f15941c = 1008;
                                str = "Auction decompression error";
                            }
                            this.f15942d = str;
                            this.f15945g = "parsing";
                            IronLog.INTERNAL.error("Auction handle response exception " + e3.getMessage());
                            httpURLConnection.disconnect();
                            return false;
                        }
                    }
                    this.f15941c = 1001;
                    String str3 = "Auction response code not valid, error code response from server - " + responseCode;
                    this.f15942d = str3;
                    IronLog.INTERNAL.error(str3);
                    httpURLConnection.disconnect();
                    if (this.f15944f < this.f15952n - 1) {
                        m21728a(this.f15953o, time);
                    }
                    this.f15944f++;
                }
            } catch (Exception e4) {
                this.f15941c = 1007;
                this.f15942d = e4.getMessage();
                this.f15944f = 0;
                this.f15945g = "other";
                IronLog.INTERNAL.error("Auction request exception " + e4.getMessage());
                return false;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean m21733b = m21733b();
            InterfaceC7027e interfaceC7027e = this.f15939a.get();
            if (interfaceC7027e == null) {
                return;
            }
            mo21135a(m21733b, interfaceC7027e, new Date().getTime() - this.f15943e);
        }
    }

    @Deprecated
    public C7048h(IronSource.AD_UNIT ad_unit, C7142d c7142d, InterfaceC7027e interfaceC7027e) {
        this.f15929a = "1";
        this.f15930b = "102";
        this.f15931c = "102";
        this.f15932d = "GenericNotifications";
        this.f15934f = ad_unit;
        this.f15936h = c7142d;
        this.f15937i = interfaceC7027e;
        this.f15935g = IronSourceUtils.getSessionId();
    }

    public C7048h(C7050i c7050i) {
        this.f15929a = "1";
        this.f15930b = "102";
        this.f15931c = "102";
        this.f15932d = "GenericNotifications";
        this.f15933e = c7050i;
    }

    /* renamed from: a */
    private JSONObject m21715a(Context context, Map<String, Object> map, List<String> list, C7058k c7058k, int i2, boolean z, IronSourceSegment ironSourceSegment) throws JSONException {
        new JSONObject();
        if (!C7044g0.m21602o().m21677k().m22708b().getApplicationConfigurations().m21905j().m22731f()) {
            JSONObject m21508a = C7043g.m21499c().m21508a(context, map, list, c7058k, i2, this.f15935g, this.f15936h, this.f15938j, ironSourceSegment != null ? ironSourceSegment.toJson() : null, false, false);
            m21508a.put("adUnit", this.f15934f.toString());
            m21508a.put(C7043g.f15814k0, z ? "false" : C7069a.f16126e);
            return m21508a;
        }
        C7096o c7096o = new C7096o(this.f15934f);
        c7096o.m22180a(map);
        c7096o.m22179a(list);
        c7096o.m22176a(c7058k);
        c7096o.m22173a(i2);
        c7096o.m22174a(this.f15938j);
        c7096o.m22175a(ironSourceSegment);
        c7096o.m22184b(z);
        return C7043g.m21499c().m21509a(c7096o);
    }

    /* renamed from: a */
    public void m21716a(Context context, C7096o c7096o, InterfaceC7027e interfaceC7027e) {
        try {
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(this.f15933e.mo21742a(context, c7096o, interfaceC7027e));
        } catch (Exception e2) {
            IronLog.INTERNAL.error("execute auction exception " + e2.getMessage());
            if (interfaceC7027e != null) {
                interfaceC7027e.mo20975a(1000, e2.getMessage(), 0, "other", 0L);
            }
        }
    }

    @Deprecated
    /* renamed from: a */
    public void m21717a(Context context, Map<String, Object> map, List<String> list, C7058k c7058k, int i2, IronSourceSegment ironSourceSegment) {
        try {
            boolean isEncryptedResponse = IronSourceUtils.isEncryptedResponse();
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new a(this.f15937i, new URL(this.f15936h.m22590a(false)), m21715a(context, map, list, c7058k, i2, isEncryptedResponse, ironSourceSegment), isEncryptedResponse, this.f15936h.m22597g(), this.f15936h.m22603m(), this.f15936h.m22604n(), this.f15936h.m22605o(), this.f15936h.m22594d()));
        } catch (Exception e2) {
            IronLog.INTERNAL.error("execute auction exception " + e2.getMessage());
            this.f15937i.mo20975a(1000, e2.getMessage(), 0, "other", 0L);
        }
    }

    @Deprecated
    /* renamed from: a */
    public void m21718a(Context context, Map<String, Object> map, List<String> list, C7058k c7058k, int i2, IronSourceSegment ironSourceSegment, ISBannerSize iSBannerSize) {
        this.f15938j = iSBannerSize;
        m21717a(context, map, list, c7058k, i2, ironSourceSegment);
    }

    /* renamed from: a */
    public void m21719a(C7098p c7098p, int i2, C7098p c7098p2) {
        Iterator<String> it = c7098p.m22212g().iterator();
        while (it.hasNext()) {
            C7043g.m21499c().m21512a("reportLoadSuccess", c7098p.m22208c(), C7043g.m21499c().m21503a(it.next(), i2, c7098p, "", "", ""));
        }
        if (c7098p2 != null) {
            Iterator<String> it2 = c7098p2.m22212g().iterator();
            while (it2.hasNext()) {
                C7043g.m21499c().m21512a("reportLoadSuccess", "GenericNotifications", C7043g.m21499c().m21503a(it2.next(), i2, c7098p, "", "102", ""));
            }
        }
    }

    /* renamed from: a */
    public void m21720a(C7098p c7098p, int i2, C7098p c7098p2, String str) {
        Iterator<String> it = c7098p.m22207b().iterator();
        while (it.hasNext()) {
            C7043g.m21499c().m21512a("reportImpression", c7098p.m22208c(), C7043g.m21499c().m21503a(it.next(), i2, c7098p, "", "", str));
        }
        if (c7098p2 != null) {
            Iterator<String> it2 = c7098p2.m22207b().iterator();
            while (it2.hasNext()) {
                C7043g.m21499c().m21512a("reportImpression", "GenericNotifications", C7043g.m21499c().m21503a(it2.next(), i2, c7098p, "", "102", str));
            }
        }
    }

    /* renamed from: a */
    public void m21721a(ArrayList<String> arrayList, ConcurrentHashMap<String, C7098p> concurrentHashMap, int i2, C7098p c7098p, C7098p c7098p2) {
        int m22214i = c7098p2.m22214i();
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (!next.equals(c7098p2.m22208c())) {
                C7098p c7098p3 = concurrentHashMap.get(next);
                int m22214i2 = c7098p3.m22214i();
                String m22213h = c7098p3.m22213h();
                String str = m22214i2 < m22214i ? "1" : "102";
                IronLog.INTERNAL.verbose("instance=" + c7098p3.m22208c() + ", instancePriceOrder= " + m22214i2 + ", loseReasonCode=" + str + ", winnerInstance=" + c7098p2.m22208c() + ", winnerInstancePriceOrder=" + m22214i);
                Iterator<String> it2 = c7098p3.m22211f().iterator();
                while (it2.hasNext()) {
                    C7043g.m21499c().m21512a("reportAuctionLose", c7098p3.m22208c(), C7043g.m21499c().m21503a(it2.next(), i2, c7098p2, m22213h, str, ""));
                }
            }
        }
        if (c7098p != null) {
            Iterator<String> it3 = c7098p.m22211f().iterator();
            while (it3.hasNext()) {
                C7043g.m21499c().m21512a("reportAuctionLose", "GenericNotifications", C7043g.m21499c().m21503a(it3.next(), i2, c7098p2, "", "102", ""));
            }
        }
    }

    /* renamed from: a */
    public void m21722a(CopyOnWriteArrayList<AbstractC7161x0> copyOnWriteArrayList, ConcurrentHashMap<String, C7098p> concurrentHashMap, int i2, C7098p c7098p, C7098p c7098p2) {
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<AbstractC7161x0> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().mo21080c());
        }
        m21721a(arrayList, concurrentHashMap, i2, c7098p, c7098p2);
    }

    /* renamed from: a */
    public boolean m21723a() {
        return this.f15933e.mo21743a();
    }
}
