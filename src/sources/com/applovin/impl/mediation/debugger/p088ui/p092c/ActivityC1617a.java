package com.applovin.impl.mediation.debugger.p088ui.p092c;

import android.os.Bundle;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.impl.mediation.debugger.p083b.p086c.C1601b;
import com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a;
import com.applovin.impl.mediation.debugger.p088ui.p092c.C1618b;
import com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d;
import com.applovin.impl.mediation.debugger.p088ui.p093d.C1619a;
import com.applovin.impl.mediation.debugger.p088ui.p093d.C1621c;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.C1793b;
import com.applovin.mediation.MaxDebuggerMultiAdActivity;
import com.applovin.sdk.C1872R;

/* renamed from: com.applovin.impl.mediation.debugger.ui.c.a */
/* loaded from: classes.dex */
public class ActivityC1617a extends AbstractActivityC1606a {
    private ListView akx;
    private C1618b arY;

    public ActivityC1617a() {
        this.communicatorTopics.add("adapter_initialization_status");
        this.communicatorTopics.add("network_sdk_version_updated");
    }

    public void initialize(final C1601b c1601b) {
        setTitle(c1601b.getDisplayName());
        C1618b c1618b = new C1618b(c1601b, this);
        this.arY = c1618b;
        c1618b.m8035a(new AbstractViewOnClickListenerC1622d.a() { // from class: com.applovin.impl.mediation.debugger.ui.c.a.1
            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d.a
            public void onClick(C1619a c1619a, C1621c c1621c) {
                if (c1619a.m8003wP() == C1618b.a.TEST_ADS.ordinal()) {
                    C1760n sdk = c1601b.getSdk();
                    C1601b.b m7842vn = c1601b.m7842vn();
                    if (ActivityC1617a.this.arY.m8000a(c1619a)) {
                        if (C1601b.b.READY == m7842vn) {
                            C1793b.m9618a(ActivityC1617a.this, MaxDebuggerMultiAdActivity.class, sdk.m9104BM(), new C1793b.a<MaxDebuggerMultiAdActivity>() { // from class: com.applovin.impl.mediation.debugger.ui.c.a.1.1
                                @Override // com.applovin.impl.sdk.utils.C1793b.a
                                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                                public void onActivityCreated(MaxDebuggerMultiAdActivity maxDebuggerMultiAdActivity) {
                                    maxDebuggerMultiAdActivity.initialize(c1601b);
                                }
                            });
                            return;
                        } else if (C1601b.b.DISABLED == m7842vn) {
                            sdk.m9133CE().m8093xl();
                            AbstractC1812u.m9920a(c1621c.m8016wk(), c1621c.m8011vQ(), ActivityC1617a.this);
                            return;
                        } else {
                            AbstractC1812u.m9920a(c1621c.m8016wk(), c1621c.m8011vQ(), ActivityC1617a.this);
                            return;
                        }
                    }
                    AbstractC1812u.m9920a(c1621c.m8016wk(), c1621c.m8011vQ(), ActivityC1617a.this);
                    return;
                }
                AbstractC1812u.m9920a(c1621c.m8016wk(), c1621c.m8011vQ(), ActivityC1617a.this);
            }
        });
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1872R.layout.mediation_debugger_list_view);
        ListView listView = (ListView) findViewById(C1872R.id.listView);
        this.akx = listView;
        listView.setAdapter((ListAdapter) this.arY);
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a
    protected C1760n getSdk() {
        C1618b c1618b = this.arY;
        if (c1618b != null) {
            return c1618b.m8001wA().getSdk();
        }
        return null;
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a, com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if (this.arY.m8001wA().m7848vt().equals(appLovinCommunicatorMessage.getMessageData().getString("adapter_class", ""))) {
            this.arY.m8002wI();
            this.arY.m8037wZ();
        }
    }
}
