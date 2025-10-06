package com.applovin.impl.mediation.debugger.p088ui.p089a;

import android.app.Activity;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.core.view.ViewCompat;
import com.applovin.impl.mediation.debugger.p083b.p084a.C1592a;
import com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a;
import com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d;
import com.applovin.impl.mediation.debugger.p088ui.p093d.C1619a;
import com.applovin.impl.mediation.debugger.p088ui.p093d.C1621c;
import com.applovin.impl.mediation.debugger.p088ui.p093d.C1623e;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.utils.C1793b;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxDebuggerAdUnitDetailActivity;
import com.applovin.mediation.MaxDebuggerAdUnitWaterfallsListActivity;
import com.applovin.sdk.C1872R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.applovin.impl.mediation.debugger.ui.a.d */
/* loaded from: classes.dex */
public class ActivityC1610d extends AbstractActivityC1606a {
    private ListView akx;
    private List<C1621c> aqC;
    private boolean aqD;
    private AbstractViewOnClickListenerC1622d aqw;
    private C1760n sdk;

    public void initialize(final List<C1592a> list, boolean z, final C1760n c1760n) {
        this.aqD = z;
        this.sdk = c1760n;
        this.aqC = m7918r(list);
        AbstractViewOnClickListenerC1622d abstractViewOnClickListenerC1622d = new AbstractViewOnClickListenerC1622d(this) { // from class: com.applovin.impl.mediation.debugger.ui.a.d.1
            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
            /* renamed from: tM */
            protected int mo6758tM() {
                return 1;
            }

            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
            /* renamed from: gg */
            protected int mo6752gg(int i2) {
                return list.size();
            }

            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
            /* renamed from: gh */
            protected C1621c mo6753gh(int i2) {
                return new C1623e("");
            }

            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
            /* renamed from: gi */
            protected List<C1621c> mo6754gi(int i2) {
                return ActivityC1610d.this.aqC;
            }
        };
        this.aqw = abstractViewOnClickListenerC1622d;
        abstractViewOnClickListenerC1622d.m8035a(new AbstractViewOnClickListenerC1622d.a() { // from class: com.applovin.impl.mediation.debugger.ui.a.d$$ExternalSyntheticLambda2
            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d.a
            public final void onClick(C1619a c1619a, C1621c c1621c) {
                ActivityC1610d.this.m7917a(list, c1760n, c1619a, c1621c);
            }
        });
        this.aqw.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m7917a(List list, final C1760n c1760n, C1619a c1619a, C1621c c1621c) {
        final C1592a c1592a = (C1592a) list.get(c1619a.m8004wQ());
        if (c1592a.m7785uH().size() == 1) {
            C1793b.m9618a(this, MaxDebuggerAdUnitDetailActivity.class, c1760n.m9104BM(), new C1793b.a() { // from class: com.applovin.impl.mediation.debugger.ui.a.d$$ExternalSyntheticLambda0
                @Override // com.applovin.impl.sdk.utils.C1793b.a
                public final void onActivityCreated(Activity activity) {
                    ((MaxDebuggerAdUnitDetailActivity) activity).initialize(C1592a.this, null, null, c1760n);
                }
            });
        } else {
            C1793b.m9618a(this, MaxDebuggerAdUnitWaterfallsListActivity.class, c1760n.m9104BM(), new C1793b.a() { // from class: com.applovin.impl.mediation.debugger.ui.a.d$$ExternalSyntheticLambda1
                @Override // com.applovin.impl.sdk.utils.C1793b.a
                public final void onActivityCreated(Activity activity) {
                    ((MaxDebuggerAdUnitWaterfallsListActivity) activity).initialize(C1592a.this, c1760n);
                }
            });
        }
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a
    protected C1760n getSdk() {
        return this.sdk;
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle((this.aqD ? "Selective Init " : "").concat("Ad Units"));
        setContentView(C1872R.layout.mediation_debugger_list_view);
        ListView listView = (ListView) findViewById(C1872R.id.listView);
        this.akx = listView;
        listView.setAdapter((ListAdapter) this.aqw);
    }

    /* renamed from: r */
    private List<C1621c> m7918r(List<C1592a> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (C1592a c1592a : list) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringUtils.createListItemDetailSubSpannedString("ID\t\t\t\t\t\t", -7829368));
            spannableStringBuilder.append((CharSequence) StringUtils.createListItemDetailSpannedString(c1592a.m7782mQ(), ViewCompat.MEASURED_STATE_MASK));
            spannableStringBuilder.append((CharSequence) new SpannedString("\n"));
            spannableStringBuilder.append((CharSequence) StringUtils.createListItemDetailSubSpannedString("FORMAT  ", -7829368));
            spannableStringBuilder.append((CharSequence) StringUtils.createListItemDetailSpannedString(c1592a.m7783tG(), ViewCompat.MEASURED_STATE_MASK));
            arrayList.add(C1621c.m8009a(C1621c.b.DETAIL).m8017a(StringUtils.createSpannedString(c1592a.getName(), ViewCompat.MEASURED_STATE_MASK, 18, 1)).m8020b(new SpannedString(spannableStringBuilder)).m8030y(this).m8018aF(true).m8029wX());
        }
        return arrayList;
    }
}
