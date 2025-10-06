package com.applovin.impl.mediation.debugger.p088ui.p089a;

import android.content.Context;
import android.text.SpannedString;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.applovin.impl.mediation.debugger.p083b.p084a.C1592a;
import com.applovin.impl.mediation.debugger.p083b.p084a.C1593b;
import com.applovin.impl.mediation.debugger.p083b.p084a.C1595d;
import com.applovin.impl.mediation.debugger.p083b.p084a.C1596e;
import com.applovin.impl.mediation.debugger.p088ui.p090b.p091a.C1614a;
import com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d;
import com.applovin.impl.mediation.debugger.p088ui.p093d.C1621c;
import com.applovin.impl.mediation.debugger.p088ui.p093d.C1623e;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.applovin.impl.mediation.debugger.ui.a.b */
/* loaded from: classes.dex */
class C1608b extends AbstractViewOnClickListenerC1622d {
    private final C1592a apU;
    private final C1596e apV;
    private final C1593b aql;
    private final List<C1621c> aqm;
    private final List<C1621c> aqn;
    private final List<C1621c> aqo;
    private final String title;

    /* renamed from: com.applovin.impl.mediation.debugger.ui.a.b$a */
    enum a {
        INFO,
        BIDDERS,
        WATERFALL,
        COUNT
    }

    C1608b(C1592a c1592a, C1593b c1593b, C1596e c1596e, Context context) {
        super(context);
        this.apU = c1592a;
        this.apV = c1596e;
        this.aql = c1593b != null ? c1593b : c1592a.m7784uG();
        this.title = c1593b != null ? c1593b.getName() : c1592a.getName();
        this.aqm = m7889vW();
        this.aqn = m7890vX();
        this.aqo = m7891vY();
        notifyDataSetChanged();
    }

    public String getTitle() {
        return this.title;
    }

    /* renamed from: vV */
    public C1593b m7896vV() {
        return this.aql;
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
    /* renamed from: tM */
    protected int mo6758tM() {
        return a.COUNT.ordinal();
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
    /* renamed from: gg */
    protected int mo6752gg(int i2) {
        if (i2 == a.INFO.ordinal()) {
            return this.aqm.size();
        }
        if (i2 == a.BIDDERS.ordinal()) {
            return this.aqn.size();
        }
        return this.aqo.size();
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
    /* renamed from: gh */
    protected C1621c mo6753gh(int i2) {
        if (i2 == a.INFO.ordinal()) {
            return new C1623e("INFO");
        }
        if (i2 == a.BIDDERS.ordinal()) {
            return new C1623e("BIDDERS");
        }
        return new C1623e("WATERFALL");
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
    /* renamed from: gi */
    protected List<C1621c> mo6754gi(int i2) {
        if (i2 == a.INFO.ordinal()) {
            return this.aqm;
        }
        if (i2 == a.BIDDERS.ordinal()) {
            return this.aqn;
        }
        return this.aqo;
    }

    /* renamed from: vW */
    private List<C1621c> m7889vW() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(m7892vZ());
        arrayList.add(m7893wa());
        if (this.aql.m7789uJ() != null) {
            arrayList.add(m7894wb());
        }
        if (this.apV != null) {
            arrayList.add(m7895wc());
        }
        return arrayList;
    }

    /* renamed from: vX */
    private List<C1621c> m7890vX() {
        C1596e c1596e = this.apV;
        if (c1596e != null && !c1596e.m7801uT()) {
            return new ArrayList();
        }
        List<C1596e> m7791uL = this.aql.m7791uL();
        ArrayList arrayList = new ArrayList(m7791uL.size());
        for (C1596e c1596e2 : m7791uL) {
            C1596e c1596e3 = this.apV;
            if (c1596e3 == null || c1596e3.m7799uR().getName().equals(c1596e2.m7799uR().getName())) {
                arrayList.add(new b(c1596e2, c1596e2.m7800uS() != null ? c1596e2.m7800uS().m7797mQ() : "", this.apV == null));
            }
        }
        return arrayList;
    }

    /* renamed from: vY */
    private List<C1621c> m7891vY() {
        C1596e c1596e = this.apV;
        if (c1596e != null && c1596e.m7801uT()) {
            return new ArrayList();
        }
        List<C1596e> m7792uM = this.aql.m7792uM();
        ArrayList arrayList = new ArrayList(m7792uM.size());
        for (C1596e c1596e2 : m7792uM) {
            C1596e c1596e3 = this.apV;
            if (c1596e3 == null || c1596e3.m7799uR().getName().equals(c1596e2.m7799uR().getName())) {
                arrayList.add(new b(c1596e2, null, this.apV == null));
                for (C1595d c1595d : c1596e2.m7802uU()) {
                    arrayList.add(C1621c.m8010wW().m8021bO(c1595d.m7797mQ()).m8022bP(c1595d.m7798uQ()).m8019aG(true).m8029wX());
                }
            }
        }
        return arrayList;
    }

    /* renamed from: vZ */
    private C1621c m7892vZ() {
        return C1621c.m8010wW().m8021bO("ID").m8022bP(this.apU.m7782mQ()).m8029wX();
    }

    /* renamed from: wa */
    private C1621c m7893wa() {
        return C1621c.m8010wW().m8021bO("Ad Format").m8022bP(this.apU.m7783tG()).m8029wX();
    }

    /* renamed from: wb */
    private C1621c m7894wb() {
        return C1621c.m8010wW().m8021bO("AB Test Experiment Name").m8022bP(m7896vV().m7789uJ()).m8029wX();
    }

    /* renamed from: wc */
    private C1621c m7895wc() {
        return C1621c.m8010wW().m8021bO("Selected Network").m8022bP(this.apV.m7799uR().getDisplayName()).m8029wX();
    }

    /* renamed from: com.applovin.impl.mediation.debugger.ui.a.b$b */
    class b extends C1614a {
        private final C1596e aqu;

        @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.C1621c
        /* renamed from: vP */
        public int mo7897vP() {
            return -12303292;
        }

        b(C1596e c1596e, String str, boolean z) {
            super(c1596e.m7799uR().m7796uP(), C1608b.this.f5604E);
            this.aqu = c1596e;
            this.asv = StringUtils.createSpannedString(c1596e.m7799uR().getDisplayName(), ViewCompat.MEASURED_STATE_MASK, 18, 1);
            this.asw = !TextUtils.isEmpty(str) ? new SpannedString(str) : null;
            this.f5602iV = z;
        }

        /* renamed from: wd */
        public C1596e m7898wd() {
            return this.aqu;
        }

        @Override // com.applovin.impl.mediation.debugger.p088ui.p090b.p091a.C1614a, com.applovin.impl.mediation.debugger.p088ui.p093d.C1621c
        public boolean isEnabled() {
            return this.f5602iV;
        }
    }
}
