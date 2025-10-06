package com.ironsource.mediationsdk.bidding;

import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public class a implements Callable<e> {

    /* renamed from: a, reason: collision with root package name */
    private final int f9393a;

    /* renamed from: b, reason: collision with root package name */
    private final String f9394b;

    /* renamed from: c, reason: collision with root package name */
    private final AdData f9395c;

    /* renamed from: d, reason: collision with root package name */
    private final c f9396d;

    /* renamed from: e, reason: collision with root package name */
    private final b f9397e;

    /* renamed from: f, reason: collision with root package name */
    private final NetworkSettings f9398f;

    /* renamed from: com.ironsource.mediationsdk.bidding.a$a, reason: collision with other inner class name */
    class C0226a implements BiddingDataCallback {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.ironsource.mediationsdk.utils.e f9399a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ BlockingQueue f9400b;

        C0226a(com.ironsource.mediationsdk.utils.e eVar, BlockingQueue blockingQueue) {
            this.f9399a = eVar;
            this.f9400b = blockingQueue;
        }

        @Override // com.ironsource.mediationsdk.bidding.BiddingDataCallback
        public void onFailure(String str) {
            this.f9400b.add(new e(a.this.d(), a.this.c(), null, com.ironsource.mediationsdk.utils.e.a(this.f9399a), str));
        }

        @Override // com.ironsource.mediationsdk.bidding.BiddingDataCallback
        public void onSuccess(Map<String, Object> map) {
            this.f9400b.add(new e(a.this.d(), a.this.c(), map, com.ironsource.mediationsdk.utils.e.a(this.f9399a), null));
        }
    }

    public a(int i2, String str, AdData adData, c cVar, b bVar, NetworkSettings networkSettings) {
        this.f9393a = i2;
        this.f9394b = str;
        this.f9395c = adData;
        this.f9396d = cVar;
        this.f9397e = bVar;
        this.f9398f = networkSettings;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x006b, code lost:
    
        if (r2 == null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x006d, code lost:
    
        r2.a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004e, code lost:
    
        if (r2 == null) goto L13;
     */
    @Override // java.util.concurrent.Callable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.ironsource.mediationsdk.bidding.e call() throws java.lang.Exception {
        /*
            r4 = this;
            com.ironsource.mediationsdk.utils.e r0 = new com.ironsource.mediationsdk.utils.e
            r0.<init>()
            com.ironsource.mediationsdk.logger.IronLog r1 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r4.c()
            r2.append(r3)
            java.lang.String r3 = " fetching bidding data"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.verbose(r2)
            java.util.concurrent.ArrayBlockingQueue r1 = new java.util.concurrent.ArrayBlockingQueue
            r2 = 1
            r1.<init>(r2)
            com.ironsource.mediationsdk.bidding.a$a r2 = new com.ironsource.mediationsdk.bidding.a$a
            r2.<init>(r0, r1)
            com.ironsource.mediationsdk.bidding.c r0 = r4.b()     // Catch: java.lang.NoClassDefFoundError -> L34 java.lang.Exception -> L51
            com.ironsource.mediationsdk.adunit.adapter.utility.AdData r3 = r4.f9395c     // Catch: java.lang.NoClassDefFoundError -> L34 java.lang.Exception -> L51
            r0.a(r3, r2)     // Catch: java.lang.NoClassDefFoundError -> L34 java.lang.Exception -> L51
            goto L70
        L34:
            r0 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Error while calling collectBiddingData - "
            r2.<init>(r3)
            java.lang.String r0 = r0.getMessage()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            com.ironsource.mediationsdk.logger.IronLog r2 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
            r2.error(r0)
            com.ironsource.mediationsdk.bidding.b r2 = r4.f9397e
            if (r2 == 0) goto L70
            goto L6d
        L51:
            r0 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Exception while calling collectBiddingData - "
            r2.<init>(r3)
            java.lang.String r0 = r0.getMessage()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            com.ironsource.mediationsdk.logger.IronLog r2 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
            r2.error(r0)
            com.ironsource.mediationsdk.bidding.b r2 = r4.f9397e
            if (r2 == 0) goto L70
        L6d:
            r2.a(r0)
        L70:
            com.ironsource.mediationsdk.bidding.b r0 = r4.f9397e
            if (r0 == 0) goto L79
            com.ironsource.mediationsdk.model.NetworkSettings r2 = r4.f9398f
            r0.a(r2)
        L79:
            java.lang.Object r0 = r1.take()
            com.ironsource.mediationsdk.bidding.e r0 = (com.ironsource.mediationsdk.bidding.e) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.bidding.a.call():com.ironsource.mediationsdk.bidding.e");
    }

    public c b() {
        return this.f9396d;
    }

    public String c() {
        return this.f9394b;
    }

    public int d() {
        return this.f9393a;
    }
}
