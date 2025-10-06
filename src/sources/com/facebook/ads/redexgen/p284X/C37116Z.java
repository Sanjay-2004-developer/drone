package com.facebook.ads.redexgen.p284X;

import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;

/* renamed from: com.facebook.ads.redexgen.X.6Z */
/* loaded from: assets/audience_network.dex */
public final class C37116Z extends AbstractC4840PX {
    public static String[] A01 = {"4h8fvEACfo1aNbNL", "KiY64Fil", "L", "TPcthrsJz3ToBiwYAQ4xewU", "cWfSExW1cmjdZd3Ek8eXqqhjC3VFU", "NINEnIjXlG8iO8hrf55I2V2lHb1VufX", "CO", "8GF4DU4RrtKBXlYvExHV9F2Nh74lSozH"};
    public final AbstractC38228a<C4634MD> A00;

    public C37116Z(C5371YA c5371ya) {
        this(c5371ya, null);
    }

    public C37116Z(C5371YA c5371ya, AttributeSet attributeSet) {
        this(c5371ya, attributeSet, 0);
    }

    public C37116Z(C5371YA c5371ya, AttributeSet attributeSet, int i2) {
        super(c5371ya, attributeSet, i2);
        this.A00 = new C4476Jc(this);
        int applyDimension = (int) TypedValue.applyDimension(1, 40.0f, getResources().getDisplayMetrics());
        ProgressBar progressBar = new ProgressBar(getContext());
        progressBar.setIndeterminate(true);
        progressBar.getIndeterminateDrawable().setColorFilter(-1, PorterDuff.Mode.SRC_IN);
        RelativeLayout.LayoutParams spinnerParams = new RelativeLayout.LayoutParams(applyDimension, applyDimension);
        spinnerParams.addRule(13);
        addView(progressBar, spinnerParams);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4840PX
    public final void A07() {
        super.A07();
        setVisibility(0);
        if (getVideoView() != null) {
            C4964RX videoView = getVideoView();
            String[] strArr = A01;
            if (strArr[2].length() == strArr[5].length()) {
                throw new RuntimeException();
            }
            A01[7] = "LLc1CvKTLQ71W60sfu5S1t2gX7MmeGtJ";
            videoView.getEventBus().A05(this.A00);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4840PX
    public final void A08() {
        if (getVideoView() != null) {
            C38218Z<AbstractC38228a, C38208Y> eventBus = getVideoView().getEventBus();
            AbstractC38228a<C4634MD> abstractC38228a = this.A00;
            String[] strArr = A01;
            if (strArr[2].length() == strArr[5].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[3] = "4Zu3PRCBzV1MZjgNBq7KORh";
            strArr2[1] = "VnRIjxfO";
            eventBus.A06(abstractC38228a);
        }
        setVisibility(8);
        super.A08();
    }
}
