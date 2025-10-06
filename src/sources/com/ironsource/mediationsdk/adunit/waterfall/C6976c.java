package com.ironsource.mediationsdk.adunit.waterfall;

import android.text.TextUtils;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterSettingsInterface;
import com.ironsource.mediationsdk.adunit.smash.bases.AbstractC6970c;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import p432k.C8747a;

/* renamed from: com.ironsource.mediationsdk.adunit.waterfall.c */
/* loaded from: classes3.dex */
public class C6976c<Smash extends AbstractC6970c<?>> {

    /* renamed from: d */
    private AbstractC6970c<?> f15291d;

    /* renamed from: e */
    private final List<String> f15292e;

    /* renamed from: f */
    private final int f15293f;

    /* renamed from: h */
    InterfaceC6977d f15295h;

    /* renamed from: a */
    ConcurrentHashMap<String, CopyOnWriteArrayList<Smash>> f15288a = new ConcurrentHashMap<>();

    /* renamed from: b */
    private String f15289b = "";

    /* renamed from: c */
    private String f15290c = "";

    /* renamed from: g */
    private final Timer f15294g = new Timer();

    /* renamed from: i */
    private final int f15296i = 5;

    /* renamed from: com.ironsource.mediationsdk.adunit.waterfall.c$a */
    class a extends TimerTask {

        /* renamed from: a */
        final /* synthetic */ String f15297a;

        a(String str) {
            this.f15297a = str;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.verbose("removing waterfall with id " + this.f15297a + " from memory");
                C6976c.this.f15288a.remove(this.f15297a);
                ironLog.verbose("waterfall size is currently " + C6976c.this.f15288a.size());
                ironLog.verbose("removing adInfo with id " + this.f15297a + " from memory");
            } finally {
                cancel();
            }
        }
    }

    public C6976c(List<String> list, int i2, InterfaceC6977d interfaceC6977d) {
        this.f15292e = list;
        this.f15293f = i2;
        this.f15295h = interfaceC6977d;
    }

    /* renamed from: a */
    private void m21106a() {
        for (Smash smash : m21113b()) {
            if (!smash.equals(this.f15291d)) {
                smash.m21072L();
            }
        }
    }

    /* renamed from: e */
    private synchronized boolean m21107e() {
        boolean z;
        AbstractC6970c<?> abstractC6970c = this.f15291d;
        if (abstractC6970c != null && abstractC6970c.m21070B()) {
            z = this.f15291d.m21085h().equals(this.f15290c);
        }
        return z;
    }

    /* renamed from: f */
    private synchronized void m21108f() {
        AbstractC6970c<?> abstractC6970c = this.f15291d;
        if (abstractC6970c != null) {
            abstractC6970c.m21072L();
        }
    }

    /* renamed from: a */
    public synchronized void m21109a(AbstractC6970c<?> abstractC6970c) {
        IronLog.INTERNAL.verbose();
        AbstractC6970c<?> abstractC6970c2 = this.f15291d;
        if (abstractC6970c2 != null && !abstractC6970c2.equals(abstractC6970c)) {
            m21108f();
        }
        this.f15291d = abstractC6970c;
    }

    /* renamed from: a */
    public void m21110a(C8747a.a aVar, CopyOnWriteArrayList<Smash> copyOnWriteArrayList, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("updating new waterfall with id " + str);
        m21106a();
        if (aVar == C8747a.a.AUTOMATIC_LOAD_WHILE_SHOW) {
            this.f15288a.put(str, copyOnWriteArrayList);
            if (!TextUtils.isEmpty(this.f15290c)) {
                if (m21107e()) {
                    ironLog.verbose("ad from previous waterfall " + this.f15290c + " is still showing - the current waterfall " + this.f15289b + " will be deleted instead");
                    String str2 = this.f15289b;
                    this.f15289b = this.f15290c;
                    this.f15290c = str2;
                }
                this.f15294g.schedule(new a(this.f15290c), this.f15293f);
            }
        } else {
            this.f15288a.clear();
            this.f15288a.put(str, copyOnWriteArrayList);
        }
        this.f15290c = this.f15289b;
        this.f15289b = str;
        if (this.f15288a.size() > 5) {
            this.f15295h.mo20974a(this.f15288a.size());
        }
    }

    /* renamed from: a */
    public boolean m21111a(AdapterBaseInterface adapterBaseInterface, IronSource.AD_UNIT ad_unit, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        if (ContextProvider.getInstance().getCurrentActiveActivity() != null || !(adapterBaseInterface instanceof AdapterSettingsInterface) || !((AdapterSettingsInterface) adapterBaseInterface).isUsingActivityBeforeImpression(ad_unit)) {
            return false;
        }
        ironLog.verbose(str + " - is using activity before impression and activity is null");
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0034, code lost:
    
        if (r0.f15292e.contains(r3) == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0040, code lost:
    
        if (r0.f15291d.m21091n().equals(r3) == false) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0045 A[Catch: all -> 0x005d, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:8:0x0045, B:13:0x0008, B:16:0x000e, B:18:0x0012, B:21:0x0019, B:23:0x001d, B:26:0x002a, B:28:0x002e, B:30:0x0036), top: B:2:0x0001 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean m21112a(p432k.C8747a.a r1, java.lang.String r2, java.lang.String r3, com.ironsource.mediationsdk.LoadWhileShowSupportState r4, com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface r5, com.ironsource.mediationsdk.IronSource.AD_UNIT r6) {
        /*
            r0 = this;
            monitor-enter(r0)
            boolean r5 = r0.m21111a(r5, r6, r2)     // Catch: java.lang.Throwable -> L5d
            if (r5 == 0) goto L8
            goto L42
        L8:
            k.a$a r5 = p432k.C8747a.a.AUTOMATIC_LOAD_WHILE_SHOW     // Catch: java.lang.Throwable -> L5d
            r6 = 1
            if (r1 == r5) goto Le
            goto L43
        Le:
            com.ironsource.mediationsdk.adunit.smash.bases.c<?> r1 = r0.f15291d     // Catch: java.lang.Throwable -> L5d
            if (r1 == 0) goto L43
            boolean r1 = r1.m21070B()     // Catch: java.lang.Throwable -> L5d
            if (r1 != 0) goto L19
            goto L43
        L19:
            com.ironsource.mediationsdk.LoadWhileShowSupportState r1 = com.ironsource.mediationsdk.LoadWhileShowSupportState.LOAD_WHILE_SHOW_BY_NETWORK     // Catch: java.lang.Throwable -> L5d
            if (r4 != r1) goto L2a
            com.ironsource.mediationsdk.adunit.smash.bases.c<?> r1 = r0.f15291d     // Catch: java.lang.Throwable -> L5d
            java.lang.String r1 = r1.mo21080c()     // Catch: java.lang.Throwable -> L5d
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Throwable -> L5d
            if (r1 == 0) goto L2a
            goto L42
        L2a:
            com.ironsource.mediationsdk.LoadWhileShowSupportState r1 = com.ironsource.mediationsdk.LoadWhileShowSupportState.NONE     // Catch: java.lang.Throwable -> L5d
            if (r4 == r1) goto L36
            java.util.List<java.lang.String> r1 = r0.f15292e     // Catch: java.lang.Throwable -> L5d
            boolean r1 = r1.contains(r3)     // Catch: java.lang.Throwable -> L5d
            if (r1 == 0) goto L43
        L36:
            com.ironsource.mediationsdk.adunit.smash.bases.c<?> r1 = r0.f15291d     // Catch: java.lang.Throwable -> L5d
            java.lang.String r1 = r1.m21091n()     // Catch: java.lang.Throwable -> L5d
            boolean r1 = r1.equals(r3)     // Catch: java.lang.Throwable -> L5d
            if (r1 == 0) goto L43
        L42:
            r6 = 0
        L43:
            if (r6 != 0) goto L5b
            com.ironsource.mediationsdk.logger.IronLog r1 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL     // Catch: java.lang.Throwable -> L5d
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5d
            r3.<init>()     // Catch: java.lang.Throwable -> L5d
            r3.append(r2)     // Catch: java.lang.Throwable -> L5d
            java.lang.String r2 = " will not be added to the auction request"
            r3.append(r2)     // Catch: java.lang.Throwable -> L5d
            java.lang.String r2 = r3.toString()     // Catch: java.lang.Throwable -> L5d
            r1.verbose(r2)     // Catch: java.lang.Throwable -> L5d
        L5b:
            monitor-exit(r0)
            return r6
        L5d:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.adunit.waterfall.C6976c.m21112a(k.a$a, java.lang.String, java.lang.String, com.ironsource.mediationsdk.LoadWhileShowSupportState, com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface, com.ironsource.mediationsdk.IronSource$AD_UNIT):boolean");
    }

    /* renamed from: b */
    public List<Smash> m21113b() {
        CopyOnWriteArrayList<Smash> copyOnWriteArrayList = this.f15288a.get(this.f15289b);
        return copyOnWriteArrayList == null ? new CopyOnWriteArrayList() : copyOnWriteArrayList;
    }

    /* renamed from: c */
    public String m21114c() {
        return this.f15289b;
    }

    /* renamed from: d */
    public AbstractC6970c<?> m21115d() {
        return this.f15291d;
    }
}
