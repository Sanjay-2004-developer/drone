package com.facebook.ads.redexgen.p284X;

import android.view.View;
import android.widget.RelativeLayout;

/* renamed from: com.facebook.ads.redexgen.X.5I */
/* loaded from: assets/audience_network.dex */
public class ViewOnLongClickListenerC36335I implements View.OnLongClickListener {
    public final /* synthetic */ C36345J A00;

    public ViewOnLongClickListenerC36335I(C36345J c36345j) {
        this.A00 = c36345j;
    }

    public /* synthetic */ ViewOnLongClickListenerC36335I(C36345J c36345j, C36305F c36305f) {
        this(c36345j);
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        C4702NJ c4702nj;
        RelativeLayout relativeLayout;
        C4702NJ c4702nj2;
        RelativeLayout relativeLayout2;
        RelativeLayout relativeLayout3;
        C4702NJ c4702nj3;
        C4702NJ c4702nj4;
        c4702nj = this.A00.A0A;
        if (c4702nj != null) {
            relativeLayout = this.A00.A06;
            if (relativeLayout != null) {
                c4702nj2 = this.A00.A0A;
                relativeLayout2 = this.A00.A06;
                int width = relativeLayout2.getWidth();
                relativeLayout3 = this.A00.A06;
                c4702nj2.setBounds(0, 0, width, relativeLayout3.getHeight());
                c4702nj3 = this.A00.A0A;
                c4702nj4 = this.A00.A0A;
                c4702nj3.A0D(!c4702nj4.A0E());
            }
        }
        return true;
    }
}
