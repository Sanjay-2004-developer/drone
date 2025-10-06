package com.applovin.impl.mediation.debugger.p088ui.p089a;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.core.view.ViewCompat;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.applovin.impl.mediation.debugger.p083b.p084a.C1592a;
import com.applovin.impl.mediation.debugger.p083b.p084a.C1593b;
import com.applovin.impl.mediation.debugger.p083b.p084a.C1597f;
import com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a;
import com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d;
import com.applovin.impl.mediation.debugger.p088ui.p093d.C1619a;
import com.applovin.impl.mediation.debugger.p088ui.p093d.C1621c;
import com.applovin.impl.mediation.debugger.p088ui.p093d.C1623e;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.utils.C1793b;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxDebuggerAdUnitDetailActivity;
import com.applovin.mediation.MaxDebuggerWaterfallKeywordsActivity;
import com.applovin.sdk.C1872R;
import com.google.common.net.HttpHeaders;
import com.mbridge.msdk.p312c.C7354f;
import java.util.ArrayList;
import java.util.List;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* renamed from: com.applovin.impl.mediation.debugger.ui.a.c */
/* loaded from: classes.dex */
public class ActivityC1609c extends AbstractActivityC1606a {
    private C1592a apU;
    private AbstractViewOnClickListenerC1622d aqw;
    private C1760n sdk;

    /* renamed from: com.applovin.impl.mediation.debugger.ui.a.c$a */
    public enum a {
        TARGETED_WATERFALL,
        OTHER_WATERFALLS
    }

    public void initialize(final C1592a c1592a, final C1760n c1760n) {
        this.apU = c1592a;
        this.sdk = c1760n;
        AbstractViewOnClickListenerC1622d abstractViewOnClickListenerC1622d = new AbstractViewOnClickListenerC1622d(this) { // from class: com.applovin.impl.mediation.debugger.ui.a.c.1
            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
            /* renamed from: tM */
            protected int mo6758tM() {
                return c1592a.m7785uH().size();
            }

            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
            /* renamed from: gg */
            protected int mo6752gg(int i2) {
                C1593b c1593b = c1592a.m7785uH().get(i2);
                int i3 = c1593b.m7789uJ() != null ? 1 : 0;
                C1597f m7790uK = c1593b.m7790uK();
                int i4 = (m7790uK.m7805uX() == null || m7790uK.m7806uY() == null) ? 2 : 3;
                if (m7790uK.m7807uZ() != null) {
                    i4++;
                }
                if (m7790uK.getKeywords() != null) {
                    i4++;
                }
                return i3 + 1 + i4;
            }

            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
            /* renamed from: gh */
            protected C1621c mo6753gh(int i2) {
                if (i2 == a.TARGETED_WATERFALL.ordinal()) {
                    return new C1623e("TARGETED WATERFALL FOR CURRENT DEVICE");
                }
                if (i2 == a.OTHER_WATERFALLS.ordinal()) {
                    return new C1623e("OTHER WATERFALLS");
                }
                return new C1623e("");
            }

            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
            /* renamed from: gi */
            protected List<C1621c> mo6754gi(int i2) {
                ArrayList arrayList = new ArrayList();
                C1593b c1593b = c1592a.m7785uH().get(i2);
                arrayList.add(ActivityC1609c.this.m7907bJ(c1593b.getName()));
                if (c1593b.m7789uJ() != null) {
                    arrayList.add(ActivityC1609c.this.m7913u("AB Test Experiment Name", c1593b.m7789uJ()));
                }
                C1597f m7790uK = c1593b.m7790uK();
                ActivityC1609c activityC1609c = ActivityC1609c.this;
                arrayList.add(activityC1609c.m7913u("Device ID Targeting", activityC1609c.m7908bK(m7790uK.m7803uV())));
                ActivityC1609c activityC1609c2 = ActivityC1609c.this;
                arrayList.add(activityC1609c2.m7913u("Device Type Targeting", activityC1609c2.m7909bL(m7790uK.m7804uW())));
                if (m7790uK.m7807uZ() != null) {
                    ActivityC1609c activityC1609c3 = ActivityC1609c.this;
                    arrayList.add(activityC1609c3.m7913u("Gender", activityC1609c3.m7911p(m7790uK.m7807uZ())));
                }
                if (m7790uK.m7805uX() != null && m7790uK.m7806uY() != null) {
                    arrayList.add(ActivityC1609c.this.m7913u(HttpHeaders.AGE, m7790uK.m7805uX() + "-" + m7790uK.m7806uY()));
                }
                if (m7790uK.getKeywords() != null) {
                    arrayList.add(ActivityC1609c.this.m7912q(m7790uK.getKeywords()));
                }
                return arrayList;
            }
        };
        this.aqw = abstractViewOnClickListenerC1622d;
        abstractViewOnClickListenerC1622d.m8035a(new AbstractViewOnClickListenerC1622d.a() { // from class: com.applovin.impl.mediation.debugger.ui.a.c$$ExternalSyntheticLambda2
            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d.a
            public final void onClick(C1619a c1619a, C1621c c1621c) {
                ActivityC1609c.this.m7904a(c1760n, c1592a, c1619a, c1621c);
            }
        });
        this.aqw.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m7904a(final C1760n c1760n, final C1592a c1592a, final C1619a c1619a, C1621c c1621c) {
        if (c1619a.m8004wQ() == 0) {
            C1793b.m9618a(this, MaxDebuggerAdUnitDetailActivity.class, c1760n.m9104BM(), new C1793b.a() { // from class: com.applovin.impl.mediation.debugger.ui.a.c$$ExternalSyntheticLambda0
                @Override // com.applovin.impl.sdk.utils.C1793b.a
                public final void onActivityCreated(Activity activity) {
                    ActivityC1609c.m7902a(C1592a.this, c1619a, c1760n, (MaxDebuggerAdUnitDetailActivity) activity);
                }
            });
        } else if (c1621c.mo8014wU().toString().equals("Keywords")) {
            C1793b.m9618a(this, MaxDebuggerWaterfallKeywordsActivity.class, c1760n.m9104BM(), new C1793b.a() { // from class: com.applovin.impl.mediation.debugger.ui.a.c$$ExternalSyntheticLambda1
                @Override // com.applovin.impl.sdk.utils.C1793b.a
                public final void onActivityCreated(Activity activity) {
                    ActivityC1609c.m7903a(C1592a.this, c1619a, c1760n, (MaxDebuggerWaterfallKeywordsActivity) activity);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m7902a(C1592a c1592a, C1619a c1619a, C1760n c1760n, MaxDebuggerAdUnitDetailActivity maxDebuggerAdUnitDetailActivity) {
        maxDebuggerAdUnitDetailActivity.initialize(c1592a, c1592a.m7785uH().get(c1619a.m8003wP()), null, c1760n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m7903a(C1592a c1592a, C1619a c1619a, C1760n c1760n, MaxDebuggerWaterfallKeywordsActivity maxDebuggerWaterfallKeywordsActivity) {
        C1593b c1593b = c1592a.m7785uH().get(c1619a.m8003wP());
        maxDebuggerWaterfallKeywordsActivity.initialize(c1593b.getName(), c1593b.m7790uK().getKeywords(), c1760n);
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a
    protected C1760n getSdk() {
        return this.sdk;
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1872R.layout.mediation_debugger_list_view);
        setTitle(this.apU.getName());
        ListView listView = (ListView) findViewById(C1872R.id.listView);
        listView.setAdapter((ListAdapter) this.aqw);
        listView.setDividerHeight(0);
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        AbstractViewOnClickListenerC1622d abstractViewOnClickListenerC1622d = this.aqw;
        if (abstractViewOnClickListenerC1622d != null) {
            abstractViewOnClickListenerC1622d.m8035a(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bJ */
    public C1621c m7907bJ(String str) {
        return C1621c.m8009a(C1621c.b.RIGHT_DETAIL).m8017a(StringUtils.createSpannedString(str, ViewCompat.MEASURED_STATE_MASK, 18, 1)).m8030y(this).m8018aF(true).m8029wX();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public C1621c m7913u(String str, String str2) {
        return C1621c.m8009a(C1621c.b.RIGHT_DETAIL).m8021bO(str).m8022bP(str2).m8029wX();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bK */
    public String m7908bK(String str) {
        return str.equals("idfa") ? "IDFA Only" : str.equals("dnt") ? "No IDFA Only" : "All";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bL */
    public String m7909bL(String str) {
        return str.equals("phone") ? "Phones" : str.equals("tablet") ? "Tablets" : "All";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public String m7911p(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (str.equals(ApsMetricsDataMap.APSMETRICS_FIELD_METRICS)) {
                arrayList.add("Male");
            } else if (str.equals(C7354f.f19060a)) {
                arrayList.add("Female");
            } else {
                arrayList.add("Unknown");
            }
        }
        return UByte$$ExternalSyntheticBackport0.m29342m(", ", arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public C1621c m7912q(List<String> list) {
        return C1621c.m8009a(C1621c.b.DETAIL).m8021bO("Keywords").m8020b(StringUtils.createSpannedString(list.size() + " keyword group(s)", -7829368, 14)).m8030y(this).m8018aF(true).m8029wX();
    }
}
