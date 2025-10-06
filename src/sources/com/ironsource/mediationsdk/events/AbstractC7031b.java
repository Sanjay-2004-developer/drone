package com.ironsource.mediationsdk.events;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.Base64;
import com.ironsource.environment.globaldata.C6894a;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.eventsmodule.C6923a;
import com.ironsource.eventsmodule.C6924b;
import com.ironsource.eventsmodule.InterfaceC6927e;
import com.ironsource.eventsmodule.InterfaceC6928f;
import com.ironsource.eventsmodule.RunnableC6925c;
import com.ironsource.mediationsdk.C7044g0;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.events.InterfaceC7032c;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.C7092w;
import com.ironsource.mediationsdk.sdk.C7109d;
import com.ironsource.mediationsdk.utils.C7146h;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import p005b.C0628b;

/* renamed from: com.ironsource.mediationsdk.events.b */
/* loaded from: classes3.dex */
public abstract class AbstractC7031b implements InterfaceC6927e {

    /* renamed from: A */
    private int[] f15668A;

    /* renamed from: B */
    private int[] f15669B;

    /* renamed from: C */
    private int[] f15670C;

    /* renamed from: G */
    int f15674G;

    /* renamed from: H */
    String f15675H;

    /* renamed from: I */
    String f15676I;

    /* renamed from: J */
    Set<Integer> f15677J;

    /* renamed from: K */
    private f f15678K;

    /* renamed from: L */
    private IronSourceSegment f15679L;

    /* renamed from: M */
    private C7092w f15680M;

    /* renamed from: N */
    private ISErrorListener f15681N;

    /* renamed from: l */
    private boolean f15694l;

    /* renamed from: p */
    private C6923a f15698p;

    /* renamed from: q */
    private AbstractC7030a f15699q;

    /* renamed from: r */
    private ArrayList<C6924b> f15700r;

    /* renamed from: t */
    private int f15702t;

    /* renamed from: u */
    private String f15703u;

    /* renamed from: v */
    private Context f15704v;

    /* renamed from: z */
    private int[] f15708z;

    /* renamed from: a */
    final int f15683a = 1;

    /* renamed from: b */
    final int f15684b = 100;

    /* renamed from: c */
    final int f15685c = 5000;

    /* renamed from: d */
    final int f15686d = 90000;

    /* renamed from: e */
    final int f15687e = 1024;

    /* renamed from: f */
    final int f15688f = 5;

    /* renamed from: g */
    final String f15689g = "supersonic_sdk.db";

    /* renamed from: h */
    final String f15690h = IronSourceConstants.EVENTS_PROVIDER;

    /* renamed from: i */
    final String f15691i = "placement";

    /* renamed from: j */
    private final String f15692j = C6894a.f14684r0;

    /* renamed from: k */
    private final String f15693k = "mt";

    /* renamed from: m */
    private boolean f15695m = false;

    /* renamed from: n */
    private boolean f15696n = false;

    /* renamed from: o */
    private int f15697o = -1;

    /* renamed from: s */
    private boolean f15701s = true;

    /* renamed from: w */
    private int f15705w = 100;

    /* renamed from: x */
    private int f15706x = 5000;

    /* renamed from: y */
    private int f15707y = 1;

    /* renamed from: D */
    private Map<String, String> f15671D = new HashMap();

    /* renamed from: E */
    private Map<String, String> f15672E = new HashMap();

    /* renamed from: F */
    private String f15673F = "";

    /* renamed from: O */
    private final Object f15682O = new Object();

    /* renamed from: com.ironsource.mediationsdk.events.b$a */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC7031b.this.m21414a();
        }
    }

    /* renamed from: com.ironsource.mediationsdk.events.b$b */
    class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C6924b f15710a;

        /* renamed from: b */
        final /* synthetic */ IronSource.AD_UNIT f15711b;

        b(C6924b c6924b, IronSource.AD_UNIT ad_unit) {
            this.f15710a = c6924b;
            this.f15711b = ad_unit;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f15710a.m20690a("eventSessionId", AbstractC7031b.this.f15703u);
            String connectionType = IronSourceUtils.getConnectionType(AbstractC7031b.this.f15704v);
            if (AbstractC7031b.this.mo21469g(this.f15710a)) {
                this.f15710a.m20690a("connectionType", connectionType);
            }
            if (AbstractC7031b.this.m21426a(connectionType, this.f15710a)) {
                C6924b c6924b = this.f15710a;
                c6924b.m20689a(AbstractC7031b.this.m21428b(c6924b));
            }
            int m21410a = AbstractC7031b.this.m21410a(this.f15710a.m20692c(), this.f15711b);
            if (m21410a != e.NOT_SUPPORTED.m21475a()) {
                this.f15710a.m20690a("adUnit", Integer.valueOf(m21410a));
            }
            AbstractC7031b.this.m21415a(this.f15710a, "reason");
            AbstractC7031b.this.m21415a(this.f15710a, IronSourceConstants.EVENTS_EXT1);
            if (!AbstractC7031b.this.f15672E.isEmpty()) {
                for (Map.Entry entry : AbstractC7031b.this.f15672E.entrySet()) {
                    if (!this.f15710a.m20691b().has((String) entry.getKey()) && entry.getKey() != "eventId" && entry.getKey() != "timestamp") {
                        this.f15710a.m20690a((String) entry.getKey(), entry.getValue());
                    }
                }
            }
            if (AbstractC7031b.this.m21444i(this.f15710a)) {
                if (AbstractC7031b.this.mo21471h(this.f15710a) && !AbstractC7031b.this.m21436e(this.f15710a)) {
                    this.f15710a.m20690a("sessionDepth", Integer.valueOf(AbstractC7031b.this.mo21460c(this.f15710a)));
                }
                if (AbstractC7031b.this.mo21472j(this.f15710a)) {
                    AbstractC7031b.this.mo21468f(this.f15710a);
                } else if (!TextUtils.isEmpty(AbstractC7031b.this.mo21465e(this.f15710a.m20692c())) && AbstractC7031b.this.mo21473k(this.f15710a)) {
                    C6924b c6924b2 = this.f15710a;
                    c6924b2.m20690a("placement", AbstractC7031b.this.mo21465e(c6924b2.m20692c()));
                }
                long firstSessionTimestamp = IronSourceUtils.getFirstSessionTimestamp(AbstractC7031b.this.f15704v);
                if (firstSessionTimestamp != -1) {
                    this.f15710a.m20690a(IronSourceConstants.FIRST_SESSION_TIMESTAMP, Long.valueOf(firstSessionTimestamp));
                }
                IronLog.EVENT.verbose(this.f15710a.toString());
                AbstractC7031b.this.f15700r.add(this.f15710a);
                AbstractC7031b.m21435d(AbstractC7031b.this);
            }
            AbstractC7031b abstractC7031b = AbstractC7031b.this;
            boolean m21420a = abstractC7031b.m21427a(abstractC7031b.f15669B) ? AbstractC7031b.this.m21420a(this.f15710a.m20692c(), AbstractC7031b.this.f15669B) : AbstractC7031b.this.mo21464d(this.f15710a);
            if (!AbstractC7031b.this.f15695m && m21420a) {
                AbstractC7031b.this.f15695m = true;
            }
            if (AbstractC7031b.this.f15698p != null) {
                if (AbstractC7031b.this.m21441g()) {
                    AbstractC7031b.this.m21438f();
                    return;
                }
                AbstractC7031b abstractC7031b2 = AbstractC7031b.this;
                if (abstractC7031b2.m21432b((ArrayList<C6924b>) abstractC7031b2.f15700r) || m21420a) {
                    AbstractC7031b.this.m21414a();
                }
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.events.b$c */
    class c implements InterfaceC6928f {

        /* renamed from: com.ironsource.mediationsdk.events.b$c$a */
        class a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ boolean f15714a;

            /* renamed from: b */
            final /* synthetic */ ArrayList f15715b;

            a(boolean z, ArrayList arrayList) {
                this.f15714a = z;
                this.f15715b = arrayList;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (this.f15714a) {
                        ArrayList<C6924b> mo20685a = AbstractC7031b.this.f15698p.mo20685a(AbstractC7031b.this.f15676I);
                        AbstractC7031b.this.f15702t = mo20685a.size() + AbstractC7031b.this.f15700r.size();
                    } else {
                        IronLog.INTERNAL.error("Failed to send events. Saving them back to storage.");
                        AbstractC7031b.this.mo21455a(this.f15715b);
                    }
                } catch (Exception e2) {
                    if (AbstractC7031b.this.f15681N != null) {
                        AbstractC7031b.this.f15681N.onError(new IllegalStateException("Error on sending data ", e2));
                    }
                }
                c.this.m21474a(this.f15715b);
            }
        }

        c() {
        }

        /* renamed from: a */
        public void m21474a(ArrayList<C6924b> arrayList) {
            if (arrayList != null) {
                try {
                    arrayList.clear();
                } catch (Exception e2) {
                    IronLog.INTERNAL.error("clearData exception: " + e2.getMessage());
                }
            }
        }

        @Override // com.ironsource.eventsmodule.InterfaceC6928f
        /* renamed from: a */
        public synchronized void mo20708a(ArrayList<C6924b> arrayList, boolean z) {
            AbstractC7031b.this.f15678K.m21477a(new a(z, arrayList));
        }
    }

    /* renamed from: com.ironsource.mediationsdk.events.b$d */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC7031b.this.m21438f();
        }
    }

    /* renamed from: com.ironsource.mediationsdk.events.b$e */
    public enum e {
        NOT_SUPPORTED(-1),
        OFFERWALL(1),
        INTERSTITIAL(2),
        REWARDED_VIDEO(3),
        NATIVE_AD(4),
        BANNER(8);


        /* renamed from: a */
        private int f15725a;

        e(int i2) {
            this.f15725a = i2;
        }

        /* renamed from: a */
        public int m21475a() {
            return this.f15725a;
        }
    }

    /* renamed from: com.ironsource.mediationsdk.events.b$f */
    private class f extends HandlerThread {

        /* renamed from: a */
        private Handler f15726a;

        f(String str) {
            super(str);
        }

        /* renamed from: a */
        void m21476a() {
            this.f15726a = new Handler(getLooper());
        }

        /* renamed from: a */
        void m21477a(Runnable runnable) {
            this.f15726a.post(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int m21410a(int i2, IronSource.AD_UNIT ad_unit) {
        e eVar;
        int m21475a = e.NOT_SUPPORTED.m21475a();
        if (ad_unit == IronSource.AD_UNIT.OFFERWALL || i2 == 15 || (i2 >= 300 && i2 < 400)) {
            eVar = e.OFFERWALL;
        } else if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO || ((i2 >= 1000 && i2 < 2000) || (i2 >= 91000 && i2 < 92000))) {
            eVar = e.REWARDED_VIDEO;
        } else if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL || ((i2 >= 2000 && i2 < 3000) || (i2 >= 92000 && i2 < 93000))) {
            eVar = e.INTERSTITIAL;
        } else if (ad_unit == IronSource.AD_UNIT.BANNER || ((i2 >= 3000 && i2 < 4000) || (i2 >= 93000 && i2 < 94000))) {
            eVar = e.BANNER;
        } else {
            if (ad_unit != IronSource.AD_UNIT.NATIVE_AD && ((i2 < 4000 || i2 >= 5000) && (i2 < 94000 || i2 >= 95000))) {
                return m21475a;
            }
            eVar = e.NATIVE_AD;
        }
        return eVar.m21475a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m21414a() {
        synchronized (this.f15682O) {
            this.f15698p.mo20686a(this.f15700r, this.f15676I);
            this.f15700r.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m21415a(C6924b c6924b, String str) {
        m21416a(c6924b, str, 1024);
    }

    /* renamed from: a */
    private void m21416a(C6924b c6924b, String str, int i2) {
        JSONObject m20691b = c6924b.m20691b();
        if (m20691b == null || !m20691b.has(str)) {
            return;
        }
        try {
            String optString = m20691b.optString(str, null);
            if (optString != null) {
                c6924b.m20690a(str, optString.substring(0, Math.min(optString.length(), i2)));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    private void m21419a(JSONObject jSONObject) {
        try {
            IronSourceSegment ironSourceSegment = this.f15679L;
            if (ironSourceSegment != null) {
                if (ironSourceSegment.getAge() > 0) {
                    jSONObject.put(IronSourceSegment.AGE, this.f15679L.getAge());
                }
                if (!TextUtils.isEmpty(this.f15679L.getGender())) {
                    jSONObject.put(IronSourceSegment.GENDER, this.f15679L.getGender());
                }
                if (this.f15679L.getLevel() > 0) {
                    jSONObject.put(IronSourceSegment.LEVEL, this.f15679L.getLevel());
                }
                if (this.f15679L.getIsPaying() != null) {
                    jSONObject.put(IronSourceSegment.PAYING, this.f15679L.getIsPaying().get());
                }
                if (this.f15679L.getIapt() > 0.0d) {
                    jSONObject.put(IronSourceSegment.IAPT, this.f15679L.getIapt());
                }
                if (this.f15679L.getUcd() > 0) {
                    jSONObject.put(IronSourceSegment.USER_CREATION_DATE, this.f15679L.getUcd());
                }
            }
            C7092w c7092w = this.f15680M;
            if (c7092w != null) {
                String m22104b = c7092w.m22104b();
                if (!TextUtils.isEmpty(m22104b)) {
                    jSONObject.put("segmentId", m22104b);
                }
                JSONObject m22103a = this.f15680M.m22103a();
                Iterator<String> keys = m22103a.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    jSONObject.put(next, m22103a.get(next));
                }
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m21420a(int i2, int[] iArr) {
        if (!m21427a(iArr)) {
            return false;
        }
        for (int i3 : iArr) {
            if (i2 == i3) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized boolean m21426a(String str, C6924b c6924b) {
        if (str.equalsIgnoreCase("none")) {
            return m21427a(this.f15670C) ? m21420a(c6924b.m20692c(), this.f15670C) : this.f15677J.contains(Integer.valueOf(c6924b.m20692c()));
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m21427a(int[] iArr) {
        return iArr != null && iArr.length > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public synchronized int m21428b(C6924b c6924b) {
        return c6924b.m20692c() + 90000;
    }

    /* renamed from: b */
    private void m21430b(String str) {
        AbstractC7030a abstractC7030a = this.f15699q;
        if (abstractC7030a == null || !abstractC7030a.mo21409c().equals(str)) {
            this.f15699q = C7033d.m21480a(str, this.f15674G);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public boolean m21432b(ArrayList<C6924b> arrayList) {
        return arrayList != null && arrayList.size() >= this.f15707y;
    }

    /* renamed from: d */
    static /* synthetic */ int m21435d(AbstractC7031b abstractC7031b) {
        int i2 = abstractC7031b.f15702t;
        abstractC7031b.f15702t = i2 + 1;
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public boolean m21436e(C6924b c6924b) {
        JSONObject m20691b = c6924b.m20691b();
        if (m20691b == null) {
            return false;
        }
        return m20691b.has("sessionDepth");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m21438f() {
        ArrayList<C6924b> mo20685a;
        try {
            this.f15695m = false;
            ArrayList<C6924b> arrayList = new ArrayList<>();
            try {
                synchronized (this.f15682O) {
                    mo20685a = this.f15698p.mo20685a(this.f15676I);
                    this.f15698p.mo20687b(this.f15676I);
                }
                InterfaceC7032c.c cVar = new InterfaceC7032c.c(new InterfaceC7032c.a(mo20685a, this.f15700r), this.f15706x);
                this.f15698p.mo20686a(cVar.m21478a(), this.f15676I);
                arrayList.addAll(cVar.m21479b());
            } catch (Throwable th) {
                IronLog.INTERNAL.error("CombinedEventList exception: " + th.getMessage());
                ISErrorListener iSErrorListener = this.f15681N;
                if (iSErrorListener != null) {
                    iSErrorListener.onError(new IllegalStateException("Combined event exception: ", th));
                }
                arrayList.clear();
                arrayList.addAll(this.f15700r);
            }
            if (arrayList.size() > 0) {
                this.f15700r.clear();
                this.f15702t = 0;
                JSONObject m22364b = C7109d.m22360a().m22364b();
                try {
                    m21419a(m22364b);
                    String m21458b = m21458b();
                    if (!TextUtils.isEmpty(m21458b)) {
                        m22364b.put(C6894a.f14684r0, m21458b);
                    }
                    String m21683r = C7044g0.m21602o().m21683r();
                    if (!TextUtils.isEmpty(m21683r)) {
                        m22364b.put("mt", m21683r);
                    }
                    Map<String, String> m21461c = m21461c();
                    if (!m21461c.isEmpty()) {
                        for (Map.Entry<String, String> entry : m21461c.entrySet()) {
                            if (!m22364b.has(entry.getKey())) {
                                m22364b.put(entry.getKey(), entry.getValue());
                            }
                        }
                    }
                    JSONObject m47a = new C0628b().m47a();
                    Iterator<String> keys = m47a.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        m22364b.put(next, m47a.get(next));
                    }
                } catch (Throwable th2) {
                    IronLog.INTERNAL.error("Exception while building the event general properties: " + th2.getMessage());
                }
                String mo21404a = this.f15699q.mo21404a(arrayList, m22364b);
                if (TextUtils.isEmpty(mo21404a)) {
                    IronLog.INTERNAL.error("Failed to parse events.");
                    ISErrorListener iSErrorListener2 = this.f15681N;
                    if (iSErrorListener2 != null) {
                        iSErrorListener2.onError(new IllegalStateException("Event parse failed"));
                        return;
                    }
                    return;
                }
                if (this.f15696n) {
                    try {
                        mo21404a = Base64.encodeToString(C7146h.m22636a(mo21404a, this.f15697o), 0);
                    } catch (Exception e2) {
                        ISErrorListener iSErrorListener3 = this.f15681N;
                        if (iSErrorListener3 != null) {
                            iSErrorListener3.onError(new IllegalStateException("Error on compression: ", e2));
                        }
                    }
                }
                IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new RunnableC6925c(new c(), mo21404a, this.f15699q.m21408b(), arrayList));
            }
        } catch (Throwable th3) {
            IronLog.INTERNAL.error("Send event exception: " + th3.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public boolean m21441g() {
        return (this.f15702t >= this.f15705w || this.f15695m) && this.f15694l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public boolean m21444i(C6924b c6924b) {
        if (c6924b == null) {
            return false;
        }
        if (m21427a(this.f15708z)) {
            return true ^ m21420a(c6924b.m20692c(), this.f15708z);
        }
        if (m21427a(this.f15668A)) {
            return m21420a(c6924b.m20692c(), this.f15668A);
        }
        return true;
    }

    @Override // com.ironsource.eventsmodule.InterfaceC6927e
    /* renamed from: a */
    public void mo20695a(int i2) {
        if (i2 > 0) {
            this.f15706x = i2;
        }
    }

    /* renamed from: a */
    public synchronized void m21449a(Context context, IronSourceSegment ironSourceSegment) {
        String defaultEventsFormatterType = IronSourceUtils.getDefaultEventsFormatterType(context, this.f15676I, this.f15675H);
        this.f15675H = defaultEventsFormatterType;
        m21430b(defaultEventsFormatterType);
        this.f15699q.m21407a(IronSourceUtils.getDefaultEventsURL(context, this.f15676I, null));
        this.f15698p = C6923a.m20684a(context, "supersonic_sdk.db", 5);
        this.f15678K.m21477a(new a());
        this.f15708z = IronSourceUtils.getDefaultOptOutEvents(context, this.f15676I);
        this.f15668A = IronSourceUtils.getDefaultOptInEvents(context, this.f15676I);
        this.f15669B = IronSourceUtils.getDefaultTriggerEvents(context, this.f15676I);
        this.f15670C = IronSourceUtils.getDefaultNonConnectivityEvents(context, this.f15676I);
        this.f15679L = ironSourceSegment;
        this.f15704v = context;
    }

    @Override // com.ironsource.eventsmodule.InterfaceC6927e
    /* renamed from: a */
    public synchronized void mo20696a(C6924b c6924b) {
        m21450a(c6924b, (IronSource.AD_UNIT) null);
    }

    /* renamed from: a */
    public synchronized void m21450a(C6924b c6924b, IronSource.AD_UNIT ad_unit) {
        if (c6924b != null) {
            if (this.f15701s) {
                this.f15678K.m21477a(new b(c6924b, ad_unit));
            }
        }
    }

    /* renamed from: a */
    public void m21451a(IronSourceSegment ironSourceSegment) {
        this.f15679L = ironSourceSegment;
    }

    /* renamed from: a */
    public void m21452a(ISErrorListener iSErrorListener) {
        this.f15681N = iSErrorListener;
    }

    /* renamed from: a */
    public synchronized void m21453a(C7092w c7092w) {
        this.f15680M = c7092w;
    }

    /* renamed from: a */
    public void m21454a(String str) {
        this.f15673F = str;
    }

    @Override // com.ironsource.eventsmodule.InterfaceC6927e
    /* renamed from: a */
    public void mo20697a(String str, Context context) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f15675H = str;
        IronSourceUtils.saveDefaultEventsFormatterType(context, this.f15676I, str);
        m21430b(str);
    }

    /* renamed from: a */
    protected void mo21455a(ArrayList<C6924b> arrayList) {
        if (arrayList != null) {
            synchronized (this.f15682O) {
                this.f15698p.mo20686a(arrayList, this.f15676I);
                this.f15702t = this.f15698p.mo20685a(this.f15676I).size() + this.f15700r.size();
            }
        }
    }

    /* renamed from: a */
    public void m21456a(Map<String, String> map) {
        this.f15671D.putAll(map);
    }

    /* renamed from: a */
    public void m21457a(Map<String, Object> map, int i2, String str) {
        map.put(IronSourceConstants.AUCTION_TRIALS, Integer.valueOf(i2));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        map.put(IronSourceConstants.AUCTION_FALLBACK, str);
    }

    @Override // com.ironsource.eventsmodule.InterfaceC6927e
    /* renamed from: a */
    public void mo20698a(boolean z) {
        this.f15696n = z;
    }

    @Override // com.ironsource.eventsmodule.InterfaceC6927e
    /* renamed from: a */
    public void mo20699a(int[] iArr, Context context) {
        this.f15668A = iArr;
        IronSourceUtils.saveDefaultOptInEvents(context, this.f15676I, iArr);
    }

    /* renamed from: b */
    public String m21458b() {
        return this.f15673F;
    }

    @Override // com.ironsource.eventsmodule.InterfaceC6927e
    /* renamed from: b */
    public void mo20700b(int i2) {
        if (i2 > 0) {
            this.f15705w = i2;
        }
    }

    @Override // com.ironsource.eventsmodule.InterfaceC6927e
    /* renamed from: b */
    public void mo20701b(String str, Context context) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        AbstractC7030a abstractC7030a = this.f15699q;
        if (abstractC7030a != null) {
            abstractC7030a.m21407a(str);
        }
        IronSourceUtils.saveDefaultEventsURL(context, this.f15676I, str);
    }

    /* renamed from: b */
    public void m21459b(Map<String, String> map) {
        this.f15672E.putAll(map);
    }

    @Override // com.ironsource.eventsmodule.InterfaceC6927e
    /* renamed from: b */
    public void mo20702b(boolean z) {
        this.f15701s = z;
    }

    @Override // com.ironsource.eventsmodule.InterfaceC6927e
    /* renamed from: b */
    public void mo20703b(int[] iArr, Context context) {
        this.f15669B = iArr;
        IronSourceUtils.saveDefaultTriggerEvents(context, this.f15676I, iArr);
    }

    /* renamed from: c */
    protected abstract int mo21460c(C6924b c6924b);

    /* renamed from: c */
    public Map<String, String> m21461c() {
        return this.f15671D;
    }

    @Override // com.ironsource.eventsmodule.InterfaceC6927e
    /* renamed from: c */
    public void mo20704c(int i2) {
        if (i2 > 0) {
            this.f15707y = i2;
        }
    }

    /* renamed from: c */
    public void m21462c(boolean z) {
        this.f15694l = z;
    }

    @Override // com.ironsource.eventsmodule.InterfaceC6927e
    /* renamed from: c */
    public void mo20705c(int[] iArr, Context context) {
        this.f15708z = iArr;
        IronSourceUtils.saveDefaultOptOutEvents(context, this.f15676I, iArr);
    }

    /* renamed from: d */
    abstract void mo21463d();

    @Override // com.ironsource.eventsmodule.InterfaceC6927e
    /* renamed from: d */
    public void mo20706d(int i2) {
        this.f15697o = i2;
    }

    @Override // com.ironsource.eventsmodule.InterfaceC6927e
    /* renamed from: d */
    public void mo20707d(int[] iArr, Context context) {
        this.f15670C = iArr;
        IronSourceUtils.saveDefaultNonConnectivityEvents(context, this.f15676I, iArr);
    }

    /* renamed from: d */
    protected abstract boolean mo21464d(C6924b c6924b);

    /* renamed from: e */
    protected abstract String mo21465e(int i2);

    /* renamed from: e */
    void m21466e() {
        this.f15700r = new ArrayList<>();
        this.f15702t = 0;
        this.f15699q = C7033d.m21480a(this.f15675H, this.f15674G);
        f fVar = new f(this.f15676I + "EventThread");
        this.f15678K = fVar;
        fVar.start();
        this.f15678K.m21476a();
        this.f15703u = IronSourceUtils.getSessionId();
        this.f15677J = new HashSet();
        mo21463d();
    }

    /* renamed from: f */
    protected int m21467f(int i2) {
        return m21410a(i2, (IronSource.AD_UNIT) null);
    }

    /* renamed from: f */
    protected abstract void mo21468f(C6924b c6924b);

    /* renamed from: g */
    protected boolean mo21469g(C6924b c6924b) {
        return (c6924b.m20692c() == 40 || c6924b.m20692c() == 41 || c6924b.m20692c() == 50 || c6924b.m20692c() == 51 || c6924b.m20692c() == 52) ? false : true;
    }

    /* renamed from: h */
    public void m21470h() {
        this.f15678K.m21477a(new d());
    }

    /* renamed from: h */
    protected boolean mo21471h(C6924b c6924b) {
        return (c6924b.m20692c() == 14 || c6924b.m20692c() == 114 || c6924b.m20692c() == 514 || c6924b.m20692c() == 140 || c6924b.m20692c() == 40 || c6924b.m20692c() == 41 || c6924b.m20692c() == 50 || c6924b.m20692c() == 51 || c6924b.m20692c() == 52) ? false : true;
    }

    /* renamed from: j */
    protected abstract boolean mo21472j(C6924b c6924b);

    /* renamed from: k */
    protected abstract boolean mo21473k(C6924b c6924b);
}
