package com.applovin.impl.mediation.debugger.p088ui.p090b;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.database.DataSetObserver;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.impl.adview.C1479a;
import com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a;
import com.applovin.impl.mediation.debugger.p088ui.p090b.C1616b;
import com.applovin.impl.mediation.debugger.p088ui.p090b.p091a.C1614a;
import com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d;
import com.applovin.impl.mediation.debugger.p088ui.p093d.C1619a;
import com.applovin.impl.mediation.debugger.p088ui.p093d.C1621c;
import com.applovin.impl.privacy.p098a.C1649d;
import com.applovin.impl.sdk.C1678a;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.C1793b;
import com.applovin.impl.sdk.utils.C1810s;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxDebuggerAdUnitsListActivity;
import com.applovin.mediation.MaxDebuggerDetailActivity;
import com.applovin.mediation.MaxDebuggerTcfConsentStatusesListActivity;
import com.applovin.mediation.MaxDebuggerTcfInfoListActivity;
import com.applovin.mediation.MaxDebuggerTestLiveNetworkActivity;
import com.applovin.mediation.MaxDebuggerTestModeNetworkActivity;
import com.applovin.sdk.C1872R;

/* renamed from: com.applovin.impl.mediation.debugger.ui.b.a */
/* loaded from: classes.dex */
public class ActivityC1613a extends AbstractActivityC1606a {
    private FrameLayout akw;
    private ListView akx;
    private C1616b aoa;
    private DataSetObserver aqL;
    private C1479a aqM;

    @Override // com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a
    protected C1760n getSdk() {
        C1616b c1616b = this.aoa;
        if (c1616b != null) {
            return c1616b.getSdk();
        }
        return null;
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("MAX Mediation Debugger");
        setContentView(C1872R.layout.mediation_debugger_list_view);
        this.akw = (FrameLayout) findViewById(R.id.content);
        ListView listView = (ListView) findViewById(C1872R.id.listView);
        this.akx = listView;
        listView.setAdapter((ListAdapter) this.aoa);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(C1872R.menu.mediation_debugger_activity_menu, menu);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (C1872R.id.action_share == menuItem.getItemId()) {
            m7926we();
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        C1616b c1616b = this.aoa;
        if (c1616b == null || c1616b.isInitialized()) {
            return;
        }
        m7927wf();
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        C1616b c1616b = this.aoa;
        if (c1616b != null) {
            c1616b.unregisterDataSetObserver(this.aqL);
            this.aoa.m8035a(null);
        }
    }

    public void setListAdapter(C1616b c1616b, final C1678a c1678a) {
        DataSetObserver dataSetObserver;
        C1616b c1616b2 = this.aoa;
        if (c1616b2 != null && (dataSetObserver = this.aqL) != null) {
            c1616b2.unregisterDataSetObserver(dataSetObserver);
        }
        this.aoa = c1616b;
        this.aqL = new DataSetObserver() { // from class: com.applovin.impl.mediation.debugger.ui.b.a.1
            @Override // android.database.DataSetObserver
            public void onChanged() {
                ActivityC1613a.this.m7928wg();
                ActivityC1613a activityC1613a = ActivityC1613a.this;
                activityC1613a.m7925w(activityC1613a);
            }
        };
        m7925w(this);
        this.aoa.registerDataSetObserver(this.aqL);
        this.aoa.m8035a(new AbstractViewOnClickListenerC1622d.a() { // from class: com.applovin.impl.mediation.debugger.ui.b.a.2
            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d.a
            public void onClick(C1619a c1619a, final C1621c c1621c) {
                int m8003wP = c1619a.m8003wP();
                if (m8003wP == C1616b.e.APP_INFO.ordinal()) {
                    AbstractC1812u.m9920a(c1621c.m8016wk(), c1621c.m8011vQ(), ActivityC1613a.this);
                    return;
                }
                if (m8003wP == C1616b.e.MAX.ordinal()) {
                    C1760n sdk = ActivityC1613a.this.aoa.getSdk();
                    if (sdk.m9149Cl().isEnabled()) {
                        int m8004wQ = c1619a.m8004wQ();
                        if (sdk.m9149Cl().m8275zX() == C1649d.a.TERMS) {
                            m8004wQ++;
                        }
                        if (m8004wQ == C1616b.c.PRIVACY_POLICY_URL.ordinal()) {
                            if (sdk.m9149Cl().getPrivacyPolicyUri() != null) {
                                C1810s.m9858a(sdk.m9149Cl().getPrivacyPolicyUri(), C1760n.getApplicationContext(), sdk);
                                return;
                            } else {
                                AbstractC1812u.m9920a("Missing Privacy Policy URL", "You cannot use the AppLovin SDK's consent flow without defining a Privacy Policy URL", ActivityC1613a.this);
                                return;
                            }
                        }
                        if (m8004wQ == C1616b.c.TERMS_OF_SERVICE_URL.ordinal()) {
                            if (sdk.m9149Cl().getTermsOfServiceUri() != null) {
                                C1810s.m9858a(sdk.m9149Cl().getTermsOfServiceUri(), C1760n.getApplicationContext(), sdk);
                                return;
                            }
                            return;
                        }
                    }
                    AbstractC1812u.m9920a(c1621c.m8016wk(), c1621c.m8011vQ(), ActivityC1613a.this);
                    return;
                }
                if (m8003wP == C1616b.e.PRIVACY.ordinal()) {
                    if (c1619a.m8004wQ() == C1616b.d.CMP.ordinal()) {
                        if (StringUtils.isValidString(ActivityC1613a.this.aoa.getSdk().m9150Cm().m8329Am())) {
                            C1793b.m9618a(ActivityC1613a.this, MaxDebuggerTcfInfoListActivity.class, c1678a, new C1793b.a<MaxDebuggerTcfInfoListActivity>() { // from class: com.applovin.impl.mediation.debugger.ui.b.a.2.1
                                @Override // com.applovin.impl.sdk.utils.C1793b.a
                                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                                public void onActivityCreated(MaxDebuggerTcfInfoListActivity maxDebuggerTcfInfoListActivity) {
                                    maxDebuggerTcfInfoListActivity.initialize(ActivityC1613a.this.aoa.getSdk());
                                }
                            });
                            return;
                        } else {
                            AbstractC1812u.m9920a("", c1621c.m8011vQ(), ActivityC1613a.this);
                            return;
                        }
                    }
                    if (c1619a.m8004wQ() == C1616b.d.NETWORK_CONSENT_STATUSES.ordinal()) {
                        C1793b.m9618a(ActivityC1613a.this, MaxDebuggerTcfConsentStatusesListActivity.class, c1678a, new C1793b.a<MaxDebuggerTcfConsentStatusesListActivity>() { // from class: com.applovin.impl.mediation.debugger.ui.b.a.2.2
                            @Override // com.applovin.impl.sdk.utils.C1793b.a
                            /* renamed from: a, reason: merged with bridge method [inline-methods] */
                            public void onActivityCreated(MaxDebuggerTcfConsentStatusesListActivity maxDebuggerTcfConsentStatusesListActivity) {
                                maxDebuggerTcfConsentStatusesListActivity.initialize(ActivityC1613a.this.aoa.getSdk());
                            }
                        });
                        return;
                    }
                    return;
                }
                if (m8003wP == C1616b.e.ADS.ordinal()) {
                    if (c1619a.m8004wQ() == C1616b.a.AD_UNITS.ordinal()) {
                        if (ActivityC1613a.this.aoa.m7975wi().size() > 0) {
                            C1793b.m9618a(ActivityC1613a.this, MaxDebuggerAdUnitsListActivity.class, c1678a, new C1793b.a<MaxDebuggerAdUnitsListActivity>() { // from class: com.applovin.impl.mediation.debugger.ui.b.a.2.3
                                @Override // com.applovin.impl.sdk.utils.C1793b.a
                                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                                public void onActivityCreated(MaxDebuggerAdUnitsListActivity maxDebuggerAdUnitsListActivity) {
                                    maxDebuggerAdUnitsListActivity.initialize(ActivityC1613a.this.aoa.m7975wi(), false, ActivityC1613a.this.aoa.getSdk());
                                }
                            });
                            return;
                        } else {
                            AbstractC1812u.m9920a("No live ad units", "Please setup or enable your MAX ad units on https://applovin.com.", ActivityC1613a.this);
                            return;
                        }
                    }
                    if (c1619a.m8004wQ() == C1616b.a.SELECT_LIVE_NETWORKS.ordinal()) {
                        if (ActivityC1613a.this.aoa.m7978wl().size() > 0 || ActivityC1613a.this.aoa.m7979wm().size() > 0) {
                            if (ActivityC1613a.this.aoa.getSdk().m9133CE().isEnabled()) {
                                AbstractC1812u.m9920a("Restart Required", c1621c.m8011vQ(), ActivityC1613a.this);
                                return;
                            } else {
                                C1793b.m9618a(ActivityC1613a.this, MaxDebuggerTestLiveNetworkActivity.class, c1678a, new C1793b.a<MaxDebuggerTestLiveNetworkActivity>() { // from class: com.applovin.impl.mediation.debugger.ui.b.a.2.4
                                    @Override // com.applovin.impl.sdk.utils.C1793b.a
                                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                                    public void onActivityCreated(MaxDebuggerTestLiveNetworkActivity maxDebuggerTestLiveNetworkActivity) {
                                        maxDebuggerTestLiveNetworkActivity.initialize(ActivityC1613a.this.aoa.m7978wl(), ActivityC1613a.this.aoa.m7979wm(), ActivityC1613a.this.aoa.getSdk());
                                    }
                                });
                                return;
                            }
                        }
                        AbstractC1812u.m9920a("Complete Integrations", "Please complete integrations in order to access this.", ActivityC1613a.this);
                        return;
                    }
                    if (c1619a.m8004wQ() == C1616b.a.SELECT_TEST_MODE_NETWORKS.ordinal()) {
                        if (ActivityC1613a.this.aoa.getSdk().m9133CE().isEnabled()) {
                            if (ActivityC1613a.this.aoa.m7980wn().size() > 0) {
                                C1793b.m9618a(ActivityC1613a.this, MaxDebuggerTestModeNetworkActivity.class, c1678a, new C1793b.a<MaxDebuggerTestModeNetworkActivity>() { // from class: com.applovin.impl.mediation.debugger.ui.b.a.2.5
                                    @Override // com.applovin.impl.sdk.utils.C1793b.a
                                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                                    public void onActivityCreated(MaxDebuggerTestModeNetworkActivity maxDebuggerTestModeNetworkActivity) {
                                        maxDebuggerTestModeNetworkActivity.initialize(ActivityC1613a.this.aoa.m7980wn(), ActivityC1613a.this.aoa.getSdk());
                                    }
                                });
                                return;
                            } else {
                                AbstractC1812u.m9920a("Complete Integrations", "Please complete integrations in order to access this.", ActivityC1613a.this);
                                return;
                            }
                        }
                        ActivityC1613a.this.getSdk().m9133CE().m8093xl();
                        AbstractC1812u.m9920a("Restart Required", c1621c.m8011vQ(), ActivityC1613a.this);
                        return;
                    }
                    if (c1619a.m8004wQ() == C1616b.a.INITIALIZATION_AD_UNITS.ordinal()) {
                        C1793b.m9618a(ActivityC1613a.this, MaxDebuggerAdUnitsListActivity.class, c1678a, new C1793b.a<MaxDebuggerAdUnitsListActivity>() { // from class: com.applovin.impl.mediation.debugger.ui.b.a.2.6
                            @Override // com.applovin.impl.sdk.utils.C1793b.a
                            /* renamed from: a, reason: merged with bridge method [inline-methods] */
                            public void onActivityCreated(MaxDebuggerAdUnitsListActivity maxDebuggerAdUnitsListActivity) {
                                maxDebuggerAdUnitsListActivity.initialize(ActivityC1613a.this.aoa.m7976wj(), true, ActivityC1613a.this.aoa.getSdk());
                            }
                        });
                        return;
                    }
                    return;
                }
                if ((m8003wP == C1616b.e.INCOMPLETE_NETWORKS.ordinal() || m8003wP == C1616b.e.COMPLETED_NETWORKS.ordinal()) && (c1621c instanceof C1614a)) {
                    C1793b.m9618a(ActivityC1613a.this, MaxDebuggerDetailActivity.class, c1678a, new C1793b.a<MaxDebuggerDetailActivity>() { // from class: com.applovin.impl.mediation.debugger.ui.b.a.2.7
                        @Override // com.applovin.impl.sdk.utils.C1793b.a
                        /* renamed from: a, reason: merged with bridge method [inline-methods] */
                        public void onActivityCreated(MaxDebuggerDetailActivity maxDebuggerDetailActivity) {
                            maxDebuggerDetailActivity.initialize(((C1614a) c1621c).m7941wA());
                        }
                    });
                }
            }
        });
    }

    /* renamed from: we */
    private void m7926we() {
        String m7981wo = this.aoa.m7981wo();
        if (TextUtils.isEmpty(m7981wo)) {
            return;
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", m7981wo);
        intent.putExtra("android.intent.extra.TITLE", "Mediation Debugger logs");
        intent.putExtra("android.intent.extra.SUBJECT", "MAX Mediation Debugger logs");
        startActivity(Intent.createChooser(intent, null));
    }

    /* renamed from: wf */
    private void m7927wf() {
        m7928wg();
        C1479a c1479a = new C1479a(this, 50, R.attr.progressBarStyleLarge);
        this.aqM = c1479a;
        c1479a.setColor(-3355444);
        this.akw.addView(this.aqM, new FrameLayout.LayoutParams(-1, -1, 17));
        this.akw.bringChildToFront(this.aqM);
        this.aqM.m6766qN();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: wg */
    public void m7928wg() {
        C1479a c1479a = this.aqM;
        if (c1479a != null) {
            c1479a.m6767qO();
            this.akw.removeView(this.aqM);
            this.aqM = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w */
    public void m7925w(final Context context) {
        if (!StringUtils.isValidString(this.aoa.m7973vQ()) || this.aoa.m7974wh()) {
            return;
        }
        this.aoa.m7972az(true);
        runOnUiThread(new Runnable() { // from class: com.applovin.impl.mediation.debugger.ui.b.a$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ActivityC1613a.this.m7929x(context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x */
    public /* synthetic */ void m7929x(Context context) {
        AbstractC1812u.m9920a(this.aoa.m7977wk(), this.aoa.m7973vQ(), context);
    }
}
