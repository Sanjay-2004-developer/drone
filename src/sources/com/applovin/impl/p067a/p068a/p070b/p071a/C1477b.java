package com.applovin.impl.p067a.p068a.p070b.p071a;

import android.app.Activity;
import android.content.Context;
import com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d;
import com.applovin.impl.mediation.debugger.p088ui.p093d.C1621c;
import com.applovin.impl.mediation.debugger.p088ui.p093d.C1623e;
import com.applovin.impl.p067a.p068a.p069a.C1474a;
import com.applovin.impl.p067a.p068a.p070b.p071a.p072a.C1476a;
import com.applovin.impl.sdk.C1760n;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.applovin.impl.a.a.b.a.b */
/* loaded from: classes.dex */
public class C1477b extends AbstractViewOnClickListenerC1622d {
    private List<C1474a> akC;
    private final AtomicBoolean akD;
    private List<C1621c> akE;
    private C1760n sdk;

    /* renamed from: com.applovin.impl.a.a.b.a.b$a */
    public enum a {
        RECENT_ADS,
        COUNT
    }

    public C1477b(Context context) {
        super(context);
        this.akD = new AtomicBoolean();
        this.akE = new ArrayList();
    }

    /* renamed from: tJ */
    public void m6755tJ() {
        this.akD.compareAndSet(true, false);
    }

    /* renamed from: tK */
    public boolean m6756tK() {
        return this.akE.size() == 0;
    }

    public C1760n getSdk() {
        return this.sdk;
    }

    /* renamed from: tL */
    public List<C1474a> m6757tL() {
        return this.akC;
    }

    public void initialize(List<C1474a> list, C1760n c1760n) {
        Activity m9134CF;
        this.sdk = c1760n;
        this.akC = list;
        if (!(this.f5604E instanceof Activity) && (m9134CF = c1760n.m9134CF()) != null) {
            this.f5604E = m9134CF;
        }
        if (list != null && this.akD.compareAndSet(false, true)) {
            this.akE = m6751n(this.akC);
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.a.a.b.a.b$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C1477b.this.notifyDataSetChanged();
            }
        });
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
    /* renamed from: tM */
    protected int mo6758tM() {
        return a.COUNT.ordinal();
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
    /* renamed from: gg */
    protected int mo6752gg(int i2) {
        return this.akE.size();
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
    /* renamed from: gh */
    protected C1621c mo6753gh(int i2) {
        return new C1623e("RECENT ADS");
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
    /* renamed from: gi */
    protected List<C1621c> mo6754gi(int i2) {
        return this.akE;
    }

    /* renamed from: n */
    private List<C1621c> m6751n(List<C1474a> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<C1474a> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C1476a(it.next(), this.f5604E));
        }
        return arrayList;
    }

    public String toString() {
        return "CreativeDebuggerListAdapter{isInitialized=" + this.akD.get() + "}";
    }
}
