package com.facebook.ads.redexgen.p284X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Q1 */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC4870Q1 implements View.OnClickListener {
    public final /* synthetic */ C36906E A00;

    public ViewOnClickListenerC4870Q1(C36906E c36906e) {
        this.A00 = c36906e;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C4964RX videoView;
        C4427In c4427In;
        C5371YA c5371ya;
        C4964RX videoView2;
        C4964RX videoView3;
        C4964RX videoView4;
        C4427In c4427In2;
        if (C4499K0.A02(this)) {
        }
        try {
            videoView = this.A00.getVideoView();
            if (videoView != null) {
                c4427In = this.A00.A02;
                if (c4427In != null) {
                    c4427In2 = this.A00.A02;
                    c4427In2.A04(EnumC4426Im.A0p, null);
                }
                c5371ya = this.A00.A01;
                c5371ya.A0E().A31();
                int[] iArr = C4871Q2.A00;
                videoView2 = this.A00.getVideoView();
                switch (iArr[videoView2.getState().ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                        videoView3 = this.A00.getVideoView();
                        videoView3.A0b(EnumC4852Pj.A04, 12);
                        break;
                    case 5:
                        videoView4 = this.A00.getVideoView();
                        videoView4.A0e(true, 8);
                        break;
                }
            }
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
