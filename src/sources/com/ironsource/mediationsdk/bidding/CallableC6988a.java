package com.ironsource.mediationsdk.bidding;

import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.C7143e;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;

/* renamed from: com.ironsource.mediationsdk.bidding.a */
/* loaded from: classes3.dex */
public class CallableC6988a implements Callable<C6992e> {

    /* renamed from: a */
    private final int f15356a;

    /* renamed from: b */
    private final String f15357b;

    /* renamed from: c */
    private final AdData f15358c;

    /* renamed from: d */
    private final InterfaceC6990c f15359d;

    /* renamed from: e */
    private final InterfaceC6989b f15360e;

    /* renamed from: f */
    private final NetworkSettings f15361f;

    /* renamed from: com.ironsource.mediationsdk.bidding.a$a */
    class a implements BiddingDataCallback {

        /* renamed from: a */
        final /* synthetic */ C7143e f15362a;

        /* renamed from: b */
        final /* synthetic */ BlockingQueue f15363b;

        a(C7143e c7143e, BlockingQueue blockingQueue) {
            this.f15362a = c7143e;
            this.f15363b = blockingQueue;
        }

        @Override // com.ironsource.mediationsdk.bidding.BiddingDataCallback
        public void onFailure(String str) {
            this.f15363b.add(new C6992e(CallableC6988a.this.m21181d(), CallableC6988a.this.m21180c(), null, C7143e.m22607a(this.f15362a), str));
        }

        @Override // com.ironsource.mediationsdk.bidding.BiddingDataCallback
        public void onSuccess(Map<String, Object> map) {
            this.f15363b.add(new C6992e(CallableC6988a.this.m21181d(), CallableC6988a.this.m21180c(), map, C7143e.m22607a(this.f15362a), null));
        }
    }

    public CallableC6988a(int i2, String str, AdData adData, InterfaceC6990c interfaceC6990c, InterfaceC6989b interfaceC6989b, NetworkSettings networkSettings) {
        this.f15356a = i2;
        this.f15357b = str;
        this.f15358c = adData;
        this.f15359d = interfaceC6990c;
        this.f15360e = interfaceC6989b;
        this.f15361f = networkSettings;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x006b, code lost:
    
        if (r2 == null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x006d, code lost:
    
        r2.mo20986a(r0);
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
    public com.ironsource.mediationsdk.bidding.C6992e call() throws java.lang.Exception {
        /*
            r4 = this;
            com.ironsource.mediationsdk.utils.e r0 = new com.ironsource.mediationsdk.utils.e
            r0.<init>()
            com.ironsource.mediationsdk.logger.IronLog r1 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r4.m21180c()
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
            com.ironsource.mediationsdk.bidding.c r0 = r4.m21179b()     // Catch: java.lang.NoClassDefFoundError -> L34 java.lang.Exception -> L51
            com.ironsource.mediationsdk.adunit.adapter.utility.AdData r3 = r4.f15358c     // Catch: java.lang.NoClassDefFoundError -> L34 java.lang.Exception -> L51
            r0.mo21183a(r3, r2)     // Catch: java.lang.NoClassDefFoundError -> L34 java.lang.Exception -> L51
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
            com.ironsource.mediationsdk.bidding.b r2 = r4.f15360e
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
            com.ironsource.mediationsdk.bidding.b r2 = r4.f15360e
            if (r2 == 0) goto L70
        L6d:
            r2.mo20986a(r0)
        L70:
            com.ironsource.mediationsdk.bidding.b r0 = r4.f15360e
            if (r0 == 0) goto L79
            com.ironsource.mediationsdk.model.NetworkSettings r2 = r4.f15361f
            r0.mo20983a(r2)
        L79:
            java.lang.Object r0 = r1.take()
            com.ironsource.mediationsdk.bidding.e r0 = (com.ironsource.mediationsdk.bidding.C6992e) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.bidding.CallableC6988a.call():com.ironsource.mediationsdk.bidding.e");
    }

    /* renamed from: b */
    public InterfaceC6990c m21179b() {
        return this.f15359d;
    }

    /* renamed from: c */
    public String m21180c() {
        return this.f15357b;
    }

    /* renamed from: d */
    public int m21181d() {
        return this.f15356a;
    }
}
