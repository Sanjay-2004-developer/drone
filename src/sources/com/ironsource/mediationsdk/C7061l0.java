package com.ironsource.mediationsdk;

import android.text.TextUtils;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.ironsource.mediationsdk.l0 */
/* loaded from: classes3.dex */
public class C7061l0 {

    /* renamed from: i */
    private static final String f16081i = "WaterfallLifeCycleHolder";

    /* renamed from: d */
    private C7057j0 f16085d;

    /* renamed from: e */
    private final List<String> f16086e;

    /* renamed from: f */
    private final int f16087f;

    /* renamed from: a */
    ConcurrentHashMap<String, CopyOnWriteArrayList<C7057j0>> f16082a = new ConcurrentHashMap<>();

    /* renamed from: b */
    private String f16083b = "";

    /* renamed from: c */
    private String f16084c = "";

    /* renamed from: g */
    private final Timer f16088g = new Timer();

    /* renamed from: h */
    ConcurrentHashMap<String, AdInfo> f16089h = new ConcurrentHashMap<>();

    /* renamed from: com.ironsource.mediationsdk.l0$a */
    class a extends TimerTask {

        /* renamed from: a */
        final /* synthetic */ String f16090a;

        a(String str) {
            this.f16090a = str;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.verbose("removing waterfall with id " + this.f16090a + " from memory");
                C7061l0.this.f16082a.remove(this.f16090a);
                ironLog.verbose("waterfall size is currently " + C7061l0.this.f16082a.size());
                ironLog.verbose("removing adInfo with id " + this.f16090a + " from memory");
                C7061l0.this.f16089h.remove(this.f16090a);
                ironLog.verbose("adInfo size is currently " + C7061l0.this.f16089h.size());
            } finally {
                cancel();
            }
        }
    }

    public C7061l0(List<String> list, int i2) {
        this.f16086e = list;
        this.f16087f = i2;
    }

    /* renamed from: b */
    private void m21850b() {
        Iterator<C7057j0> it = m21857c().iterator();
        while (it.hasNext()) {
            C7057j0 next = it.next();
            if (!next.equals(this.f16085d)) {
                next.mo22406q();
            }
        }
    }

    /* renamed from: a */
    public AdInfo m21851a(String str) {
        if (this.f16089h.containsKey(str)) {
            return this.f16089h.get(str);
        }
        return null;
    }

    /* renamed from: a */
    public synchronized void m21852a(C7057j0 c7057j0) {
        IronLog.INTERNAL.verbose();
        C7057j0 c7057j02 = this.f16085d;
        if (c7057j02 != null && !c7057j02.equals(c7057j0)) {
            this.f16085d.mo22406q();
        }
        this.f16085d = c7057j0;
    }

    /* renamed from: a */
    public void m21853a(String str, ImpressionData impressionData) {
        if (TextUtils.isEmpty(str) || impressionData == null) {
            return;
        }
        this.f16089h.put(str, new AdInfo(impressionData));
    }

    /* renamed from: a */
    public void m21854a(CopyOnWriteArrayList<C7057j0> copyOnWriteArrayList, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("updating new waterfall with id " + str);
        m21850b();
        this.f16082a.put(str, copyOnWriteArrayList);
        if (!TextUtils.isEmpty(this.f16084c)) {
            if (m21861g()) {
                ironLog.verbose("ad from previous waterfall " + this.f16084c + " is still showing - the current waterfall " + this.f16083b + " will be deleted instead");
                String str2 = this.f16083b;
                this.f16083b = this.f16084c;
                this.f16084c = str2;
            }
            this.f16088g.schedule(new a(this.f16084c), this.f16087f);
        }
        this.f16084c = this.f16083b;
        this.f16083b = str;
    }

    /* renamed from: a */
    public boolean m21855a() {
        return this.f16082a.size() > 5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0041, code lost:
    
        if (r5.f16086e.contains(r6.m22777j()) == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0051, code lost:
    
        if (r5.f16085d.m22777j().equals(r6.m22777j()) == false) goto L23;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean m21856b(com.ironsource.mediationsdk.C7057j0 r6) {
        /*
            r5 = this;
            monitor-enter(r5)
            com.ironsource.mediationsdk.logger.IronLog r0 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL     // Catch: java.lang.Throwable -> L74
            r0.verbose()     // Catch: java.lang.Throwable -> L74
            r1 = 1
            if (r6 == 0) goto L53
            boolean r2 = r6.m22780o()     // Catch: java.lang.Throwable -> L74
            if (r2 == 0) goto L10
            goto L53
        L10:
            com.ironsource.mediationsdk.j0 r2 = r5.f16085d     // Catch: java.lang.Throwable -> L74
            r3 = 0
            if (r2 != 0) goto L16
            goto L54
        L16:
            com.ironsource.mediationsdk.LoadWhileShowSupportState r2 = r6.m21828w()     // Catch: java.lang.Throwable -> L74
            com.ironsource.mediationsdk.LoadWhileShowSupportState r4 = com.ironsource.mediationsdk.LoadWhileShowSupportState.LOAD_WHILE_SHOW_BY_NETWORK     // Catch: java.lang.Throwable -> L74
            if (r2 != r4) goto L2f
            com.ironsource.mediationsdk.j0 r2 = r5.f16085d     // Catch: java.lang.Throwable -> L74
            java.lang.String r2 = r2.mo21080c()     // Catch: java.lang.Throwable -> L74
            java.lang.String r4 = r6.mo21080c()     // Catch: java.lang.Throwable -> L74
            boolean r2 = r2.equals(r4)     // Catch: java.lang.Throwable -> L74
            if (r2 == 0) goto L2f
            goto L53
        L2f:
            com.ironsource.mediationsdk.LoadWhileShowSupportState r2 = r6.m21828w()     // Catch: java.lang.Throwable -> L74
            com.ironsource.mediationsdk.LoadWhileShowSupportState r4 = com.ironsource.mediationsdk.LoadWhileShowSupportState.NONE     // Catch: java.lang.Throwable -> L74
            if (r2 == r4) goto L43
            java.util.List<java.lang.String> r2 = r5.f16086e     // Catch: java.lang.Throwable -> L74
            java.lang.String r4 = r6.m22777j()     // Catch: java.lang.Throwable -> L74
            boolean r2 = r2.contains(r4)     // Catch: java.lang.Throwable -> L74
            if (r2 == 0) goto L54
        L43:
            com.ironsource.mediationsdk.j0 r2 = r5.f16085d     // Catch: java.lang.Throwable -> L74
            java.lang.String r2 = r2.m22777j()     // Catch: java.lang.Throwable -> L74
            java.lang.String r4 = r6.m22777j()     // Catch: java.lang.Throwable -> L74
            boolean r2 = r2.equals(r4)     // Catch: java.lang.Throwable -> L74
            if (r2 == 0) goto L54
        L53:
            r3 = 1
        L54:
            if (r3 == 0) goto L70
            if (r6 == 0) goto L70
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L74
            r2.<init>()     // Catch: java.lang.Throwable -> L74
            java.lang.String r6 = r6.mo21080c()     // Catch: java.lang.Throwable -> L74
            r2.append(r6)     // Catch: java.lang.Throwable -> L74
            java.lang.String r6 = " will not be added to the auction request"
            r2.append(r6)     // Catch: java.lang.Throwable -> L74
            java.lang.String r6 = r2.toString()     // Catch: java.lang.Throwable -> L74
            r0.verbose(r6)     // Catch: java.lang.Throwable -> L74
        L70:
            r6 = r3 ^ 1
            monitor-exit(r5)
            return r6
        L74:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.C7061l0.m21856b(com.ironsource.mediationsdk.j0):boolean");
    }

    /* renamed from: c */
    public CopyOnWriteArrayList<C7057j0> m21857c() {
        CopyOnWriteArrayList<C7057j0> copyOnWriteArrayList = this.f16082a.get(this.f16083b);
        return copyOnWriteArrayList == null ? new CopyOnWriteArrayList<>() : copyOnWriteArrayList;
    }

    /* renamed from: d */
    public String m21858d() {
        return this.f16083b;
    }

    /* renamed from: e */
    public int m21859e() {
        return this.f16082a.size();
    }

    /* renamed from: f */
    public C7057j0 m21860f() {
        return this.f16085d;
    }

    /* renamed from: g */
    public synchronized boolean m21861g() {
        boolean z;
        C7057j0 c7057j0 = this.f16085d;
        if (c7057j0 != null) {
            z = c7057j0.m21827u().equals(this.f16084c);
        }
        return z;
    }
}
