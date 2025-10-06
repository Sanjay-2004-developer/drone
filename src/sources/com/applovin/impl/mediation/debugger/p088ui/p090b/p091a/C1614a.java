package com.applovin.impl.mediation.debugger.p088ui.p090b.p091a;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.applovin.impl.mediation.debugger.p083b.p086c.C1601b;
import com.applovin.impl.mediation.debugger.p088ui.p093d.C1621c;
import com.applovin.impl.sdk.utils.C1798g;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.C1872R;

/* renamed from: com.applovin.impl.mediation.debugger.ui.b.a.a */
/* loaded from: classes.dex */
public class C1614a extends C1621c {

    /* renamed from: E */
    private final Context f5598E;
    private final C1601b arV;

    public C1614a(C1601b c1601b, Context context) {
        super(C1621c.b.DETAIL);
        this.arV = c1601b;
        this.f5598E = context;
        this.asv = m7937wC();
        this.asw = m7938wD();
    }

    /* renamed from: wA */
    public C1601b m7941wA() {
        return this.arV;
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.C1621c
    public boolean isEnabled() {
        return this.arV.m7840vl() != C1601b.a.MISSING;
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.C1621c
    /* renamed from: wB */
    public int mo7942wB() {
        int m7852vx = this.arV.m7852vx();
        return m7852vx > 0 ? m7852vx : C1872R.drawable.applovin_ic_mediation_placeholder;
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.C1621c
    /* renamed from: tO */
    public int mo6749tO() {
        return isEnabled() ? C1872R.drawable.applovin_ic_disclosure_arrow : super.mo7942wB();
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.C1621c
    /* renamed from: tP */
    public int mo6750tP() {
        return C1798g.m9647a(C1872R.color.applovin_sdk_disclosureButtonColor, this.f5598E);
    }

    /* renamed from: wC */
    private SpannedString m7937wC() {
        return StringUtils.createSpannedString(this.arV.getDisplayName(), isEnabled() ? ViewCompat.MEASURED_STATE_MASK : -7829368, 18, 1);
    }

    /* renamed from: wD */
    private SpannedString m7938wD() {
        if (!isEnabled()) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) m7939wE());
        spannableStringBuilder.append((CharSequence) new SpannableString("\n"));
        spannableStringBuilder.append((CharSequence) m7940wF());
        if (this.arV.m7840vl() == C1601b.a.INVALID_INTEGRATION) {
            spannableStringBuilder.append((CharSequence) new SpannableString("\n"));
            spannableStringBuilder.append((CharSequence) StringUtils.createListItemDetailSpannedString("Invalid Integration", -65536));
        }
        return new SpannedString(spannableStringBuilder);
    }

    /* renamed from: wE */
    private SpannedString m7939wE() {
        if (this.arV.m7843vo()) {
            if (TextUtils.isEmpty(this.arV.getSdkVersion())) {
                return StringUtils.createListItemDetailSpannedString(this.arV.m7844vp() ? "Retrieving SDK Version..." : "SDK Found", ViewCompat.MEASURED_STATE_MASK);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringUtils.createListItemDetailSubSpannedString("SDK\t\t\t\t\t  ", -7829368));
            spannableStringBuilder.append((CharSequence) StringUtils.createListItemDetailSpannedString(this.arV.getSdkVersion(), ViewCompat.MEASURED_STATE_MASK));
            return new SpannedString(spannableStringBuilder);
        }
        return StringUtils.createListItemDetailSpannedString("SDK Missing", -65536);
    }

    /* renamed from: wF */
    private SpannedString m7940wF() {
        if (this.arV.m7844vp()) {
            if (!TextUtils.isEmpty(this.arV.getAdapterVersion())) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringUtils.createListItemDetailSubSpannedString("ADAPTER  ", -7829368));
                spannableStringBuilder.append((CharSequence) StringUtils.createListItemDetailSpannedString(this.arV.getAdapterVersion(), ViewCompat.MEASURED_STATE_MASK));
                if (this.arV.m7845vq()) {
                    spannableStringBuilder.append((CharSequence) StringUtils.createListItemDetailSubSpannedString("  LATEST  ", Color.rgb(255, 127, 0)));
                    spannableStringBuilder.append((CharSequence) StringUtils.createListItemDetailSpannedString(this.arV.m7847vs(), ViewCompat.MEASURED_STATE_MASK));
                }
                return new SpannedString(spannableStringBuilder);
            }
            return StringUtils.createListItemDetailSpannedString("Adapter Found", ViewCompat.MEASURED_STATE_MASK);
        }
        return StringUtils.createListItemDetailSpannedString("Adapter Missing", -65536);
    }

    public String toString() {
        return "MediatedNetworkListItemViewModel{text=" + ((Object) this.asv) + ", detailText=" + ((Object) this.asw) + ", network=" + this.arV + "}";
    }
}
