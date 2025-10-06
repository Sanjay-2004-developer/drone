package com.applovin.impl.mediation.debugger.p088ui.p094e;

import android.os.Bundle;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.core.view.ViewCompat;
import com.amazon.aps.shared.util.APSSharedUtil;
import com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a;
import com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d;
import com.applovin.impl.mediation.debugger.p088ui.p093d.C1619a;
import com.applovin.impl.mediation.debugger.p088ui.p093d.C1621c;
import com.applovin.impl.mediation.debugger.p088ui.p093d.C1623e;
import com.applovin.impl.privacy.p099b.C1658c;
import com.applovin.impl.privacy.p099b.C1659d;
import com.applovin.impl.privacy.p099b.SharedPreferencesOnSharedPreferenceChangeListenerC1657b;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.p103c.C1711d;
import com.applovin.impl.sdk.utils.C1793b;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxDebuggerCmpNetworksListActivity;
import com.applovin.mediation.MaxDebuggerTcfStringActivity;
import com.applovin.sdk.C1872R;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

/* renamed from: com.applovin.impl.mediation.debugger.ui.e.c */
/* loaded from: classes.dex */
public class ActivityC1626c extends AbstractActivityC1606a {
    private AbstractViewOnClickListenerC1622d aqw;
    private final Set<String> atf = new TreeSet();
    private final Set<String> atg = new TreeSet();
    private final Set<String> ath = new TreeSet();
    private final Set<String> ati = new TreeSet();
    private final Set<String> atj = new TreeSet();
    private C1760n sdk;

    /* renamed from: com.applovin.impl.mediation.debugger.ui.e.c$a */
    private enum a {
        CMP_SDK_ID,
        CMP_SDK_VERSION,
        INSTRUCTIONS,
        MISSING_NETWORKS
    }

    /* renamed from: com.applovin.impl.mediation.debugger.ui.e.c$b */
    private enum b {
        GDPR_APPLIES,
        TC_STRING,
        AC_STRING
    }

    /* renamed from: com.applovin.impl.mediation.debugger.ui.e.c$c */
    private enum c {
        IAB_TCF_PARAMETERS,
        CMP_CONFIGURATION
    }

    public void initialize(final C1760n c1760n) {
        this.sdk = c1760n;
        final SharedPreferencesOnSharedPreferenceChangeListenerC1657b m9150Cm = c1760n.m9150Cm();
        m8042A(m9150Cm.m8335Au());
        AbstractViewOnClickListenerC1622d abstractViewOnClickListenerC1622d = new AbstractViewOnClickListenerC1622d(this) { // from class: com.applovin.impl.mediation.debugger.ui.e.c.1
            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
            /* renamed from: tM */
            protected int mo6758tM() {
                return c.values().length;
            }

            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
            /* renamed from: gg */
            protected int mo6752gg(int i2) {
                if (i2 == c.IAB_TCF_PARAMETERS.ordinal()) {
                    return b.values().length;
                }
                return a.values().length;
            }

            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
            /* renamed from: gh */
            protected C1621c mo6753gh(int i2) {
                if (i2 == c.IAB_TCF_PARAMETERS.ordinal()) {
                    return new C1623e("IAB TCF Parameters");
                }
                return new C1623e("CMP CONFIGURATION");
            }

            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
            /* renamed from: gi */
            protected List<C1621c> mo6754gi(int i2) {
                return i2 == c.IAB_TCF_PARAMETERS.ordinal() ? ActivityC1626c.this.m8052xb() : ActivityC1626c.this.m8053xc();
            }
        };
        this.aqw = abstractViewOnClickListenerC1622d;
        abstractViewOnClickListenerC1622d.m8035a(new AbstractViewOnClickListenerC1622d.a() { // from class: com.applovin.impl.mediation.debugger.ui.e.c.2
            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d.a
            public void onClick(C1619a c1619a, C1621c c1621c) {
                final String name;
                final String m8334At;
                if (c1619a.m8003wP() == c.IAB_TCF_PARAMETERS.ordinal()) {
                    if (c1619a.m8004wQ() == b.TC_STRING.ordinal()) {
                        name = C1711d.aRx.getName();
                        m8334At = m9150Cm.m8333As();
                    } else {
                        name = C1711d.aRy.getName();
                        m8334At = m9150Cm.m8334At();
                    }
                    C1793b.m9618a(ActivityC1626c.this, MaxDebuggerTcfStringActivity.class, c1760n.m9104BM(), new C1793b.a<MaxDebuggerTcfStringActivity>() { // from class: com.applovin.impl.mediation.debugger.ui.e.c.2.1
                        @Override // com.applovin.impl.sdk.utils.C1793b.a
                        /* renamed from: a, reason: merged with bridge method [inline-methods] */
                        public void onActivityCreated(MaxDebuggerTcfStringActivity maxDebuggerTcfStringActivity) {
                            maxDebuggerTcfStringActivity.initialize(name, m8334At, c1760n);
                        }
                    });
                    return;
                }
                C1793b.m9618a(ActivityC1626c.this, MaxDebuggerCmpNetworksListActivity.class, c1760n.m9104BM(), new C1793b.a<MaxDebuggerCmpNetworksListActivity>() { // from class: com.applovin.impl.mediation.debugger.ui.e.c.2.2
                    @Override // com.applovin.impl.sdk.utils.C1793b.a
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void onActivityCreated(MaxDebuggerCmpNetworksListActivity maxDebuggerCmpNetworksListActivity) {
                        maxDebuggerCmpNetworksListActivity.initialize(ActivityC1626c.this.ath, ActivityC1626c.this.ati, ActivityC1626c.this.atf, ActivityC1626c.this.atg, ActivityC1626c.this.atj, c1760n);
                    }
                });
            }
        });
        this.aqw.notifyDataSetChanged();
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a
    protected C1760n getSdk() {
        return this.sdk;
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1872R.layout.mediation_debugger_list_view);
        setTitle("CMP (Consent Management Platform)");
        ((ListView) findViewById(C1872R.id.listView)).setAdapter((ListAdapter) this.aqw);
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        AbstractViewOnClickListenerC1622d abstractViewOnClickListenerC1622d = this.aqw;
        if (abstractViewOnClickListenerC1622d != null) {
            abstractViewOnClickListenerC1622d.m8035a(null);
        }
    }

    /* renamed from: A */
    private void m8042A(List<C1658c> list) {
        for (C1658c c1658c : list) {
            if (c1658c.m8338Av() == C1658c.a.TCF_VENDOR) {
                if (Boolean.TRUE.equals(c1658c.m8341Ay())) {
                    this.atf.add(c1658c.m8340Ax());
                } else {
                    this.ath.add(c1658c.m8340Ax());
                }
            } else if (c1658c.m8338Av() == C1658c.a.ATP_NETWORK) {
                if (C1659d.m8348ct(this.sdk.m9150Cm().m8334At())) {
                    if (Boolean.TRUE.equals(c1658c.m8341Ay())) {
                        this.atg.add(c1658c.m8340Ax());
                    } else {
                        this.ati.add(c1658c.m8340Ax());
                    }
                } else {
                    this.atj.add(c1658c.getDisplayName());
                }
            } else {
                this.atj.add(c1658c.getDisplayName());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: xb */
    public List<C1621c> m8052xb() {
        ArrayList arrayList = new ArrayList(b.values().length);
        Integer m8332Ar = this.sdk.m9150Cm().m8332Ar();
        String m8333As = this.sdk.m9150Cm().m8333As();
        String m8334At = this.sdk.m9150Cm().m8334At();
        arrayList.add(m8043a(C1711d.aRw.getName(), m8332Ar));
        arrayList.add(m8044a(C1711d.aRx.getName(), m8333As, !C1659d.m8346cr(m8333As)));
        arrayList.add(m8044a(C1711d.aRy.getName(), m8334At, false));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: xc */
    public List<C1621c> m8053xc() {
        String str;
        ArrayList arrayList = new ArrayList(b.values().length);
        Integer m8330Ap = this.sdk.m9150Cm().m8330Ap();
        Integer m8331Aq = this.sdk.m9150Cm().m8331Aq();
        int size = this.ath.size() + this.ati.size();
        arrayList.add(m8043a(C1711d.aRu.getName(), m8330Ap));
        arrayList.add(m8043a(C1711d.aRv.getName(), m8331Aq));
        arrayList.add(C1621c.m8009a(C1621c.b.DETAIL).m8021bO("To check which of your integrated networks are missing from your CMP, first make sure that you have granted consent to all networks through your CMP flow. Then add the following networks to your CMP network list.").m8029wX());
        C1621c.a m8021bO = C1621c.m8009a(C1621c.b.RIGHT_DETAIL).m8021bO("Configured CMP Networks");
        if (size > 0) {
            str = "Missing " + size + " network(s)";
        } else {
            str = "";
        }
        arrayList.add(m8021bO.m8022bP(str).m8027gm(size > 0 ? -65536 : ViewCompat.MEASURED_STATE_MASK).m8030y(this).m8018aF(true).m8029wX());
        return arrayList;
    }

    /* renamed from: a */
    private C1621c m8043a(String str, Integer num) {
        return C1621c.m8009a(C1621c.b.RIGHT_DETAIL).m8021bO(str).m8022bP(num != null ? num.toString() : "No value set").m8027gm(num != null ? ViewCompat.MEASURED_STATE_MASK : -65536).m8029wX();
    }

    /* renamed from: a */
    private C1621c m8044a(String str, String str2, boolean z) {
        boolean isValidString = StringUtils.isValidString(str2);
        if (isValidString && str2.length() > 35) {
            str2 = str2.substring(0, 35) + APSSharedUtil.TRUNCATE_SEPARATOR;
        }
        C1621c.a m8021bO = C1621c.m8009a(C1621c.b.DETAIL).m8021bO(str);
        if (!isValidString) {
            str2 = "No value set";
        }
        C1621c.a m8018aF = m8021bO.m8022bP(str2).m8027gm(z ? -65536 : ViewCompat.MEASURED_STATE_MASK).m8018aF(isValidString);
        if (isValidString) {
            m8018aF.m8030y(this);
        }
        return m8018aF.m8029wX();
    }
}
