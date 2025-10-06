package com.facebook.ads.redexgen.p284X;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;

/* renamed from: com.facebook.ads.redexgen.X.Ls */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC4613Ls extends LinearLayout {
    public static int A00 = (int) (C4553Ku.A02 * 56.0f);

    public abstract void A04();

    public abstract void A05();

    public abstract void A06(C33921M c33921m, boolean z);

    public abstract boolean A07();

    public abstract View getDetailsContainer();

    public abstract int getToolbarActionMode();

    public abstract int getToolbarHeight();

    public abstract InterfaceC4612Lr getToolbarListener();

    public abstract void setAdReportingVisible(boolean z);

    public abstract void setCTAClickListener(View.OnClickListener onClickListener);

    public abstract void setCTAClickListener(ViewOnClickListenerC5058T3 viewOnClickListenerC5058T3);

    public abstract void setFullscreen(boolean z);

    public abstract void setPageDetails(C34031X c34031x, String str, int i2, C34091d c34091d);

    public abstract void setPageDetailsVisible(boolean z);

    public abstract void setProgress(float f2);

    public abstract void setProgressClickListener(View.OnClickListener onClickListener);

    public abstract void setProgressImage(EnumC4598Ld enumC4598Ld);

    public abstract void setProgressImmediate(float f2);

    public abstract void setProgressSpinnerInvisible(boolean z);

    public abstract void setToolbarActionMessage(String str);

    public abstract void setToolbarActionMode(int i2);

    public abstract void setToolbarListener(InterfaceC4612Lr interfaceC4612Lr);

    public AbstractC4613Ls(Context context) {
        super(context);
    }
}
