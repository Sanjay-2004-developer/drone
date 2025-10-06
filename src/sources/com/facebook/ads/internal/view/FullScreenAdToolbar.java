package com.facebook.ads.internal.view;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.facebook.ads.redexgen.p284X.AbstractC4613Ls;
import com.facebook.ads.redexgen.p284X.C33921M;
import com.facebook.ads.redexgen.p284X.C34031X;
import com.facebook.ads.redexgen.p284X.C34091d;
import com.facebook.ads.redexgen.p284X.C4427In;
import com.facebook.ads.redexgen.p284X.C4553Ku;
import com.facebook.ads.redexgen.p284X.C4590LV;
import com.facebook.ads.redexgen.p284X.C4611Lq;
import com.facebook.ads.redexgen.p284X.C4635ME;
import com.facebook.ads.redexgen.p284X.C4738Nt;
import com.facebook.ads.redexgen.p284X.C4818PB;
import com.facebook.ads.redexgen.p284X.C5371YA;
import com.facebook.ads.redexgen.p284X.EnumC4598Ld;
import com.facebook.ads.redexgen.p284X.InterfaceC4612Lr;
import com.facebook.ads.redexgen.p284X.InterfaceC4614Lt;
import com.facebook.ads.redexgen.p284X.ViewOnClickListenerC4619Ly;
import com.facebook.ads.redexgen.p284X.ViewOnClickListenerC5058T3;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class FullScreenAdToolbar extends AbstractC4613Ls {
    public static byte[] A09;
    public static String[] A0A = {"elaUgpg", "xyZ5KhWZZkOCw26QnbyRE89VYXYHkT38", "j2Hg99bd5kkvFLrtwtqoGvtE7T", "FtK0h2Y990QReQxCoMrwn7Y", "09p430KvfvIa5D7TMMbG57be7BWhVuc0", "4K9Dg6G4rdQDm1ubILJxRl9GbBVTjarc", "MQsbPX4", "ODYsITK"};
    public static final int A0B;
    public static final int A0C;
    public static final int A0D;
    public static final int A0E;
    public static final int A0F;
    public C4611Lq A00;
    public InterfaceC4612Lr A01;
    public InterfaceC4612Lr A02;
    public boolean A03;
    public final RelativeLayout A04;
    public final C4427In A05;
    public final InterfaceC4614Lt A06;
    public final C4635ME A07;
    public final C4818PB A08;

    public static String A02(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A09, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 113);
        }
        return new String(copyOfRange);
    }

    public static void A03() {
        A09 = new byte[]{-26, 15, 18, 22, 8, -61, -28, 7, 56, 75, 86, 85, 88, 90, 6, 39, 74, 77, 72, 72, 69, 59, 58, 75};
    }

    static {
        A03();
        int i2 = (int) (C4553Ku.A02 * 10.0f);
        A0B = i2;
        int i3 = (int) (C4553Ku.A02 * 16.0f);
        A0F = i3;
        A0D = i3 - i2;
        A0E = (i3 * 2) - i2;
        A0C = (int) (C4553Ku.A02 * 4.0f);
    }

    public FullScreenAdToolbar(C5371YA c5371ya, InterfaceC4614Lt interfaceC4614Lt, C4427In c4427In, int i2) {
        super(c5371ya);
        this.A01 = null;
        this.A03 = true;
        this.A06 = interfaceC4614Lt;
        this.A05 = c4427In;
        setGravity(16);
        C4635ME c4635me = new C4635ME(c5371ya, i2);
        this.A07 = c4635me;
        c4635me.setContentDescription(A02(0, 8, 50));
        c4635me.setActionClickListener(new ViewOnClickListenerC4619Ly(this));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int i3 = A0D;
        layoutParams.setMargins(i3, i3, A0E, i3);
        addView(c4635me, layoutParams);
        RelativeLayout relativeLayout = new RelativeLayout(c5371ya);
        this.A04 = relativeLayout;
        LinearLayout.LayoutParams containerParams = new LinearLayout.LayoutParams(0, -2);
        containerParams.weight = 1.0f;
        C4818PB c4818pb = new C4818PB(c5371ya);
        this.A08 = c4818pb;
        C4590LV.A0G(1006, c4818pb);
        LinearLayout.LayoutParams toolbarActionViewParams = new LinearLayout.LayoutParams(-2, -2);
        toolbarActionViewParams.gravity = 17;
        c4818pb.setLayoutParams(toolbarActionViewParams);
        relativeLayout.addView(c4818pb);
        addView(relativeLayout, containerParams);
    }

    public FullScreenAdToolbar(C5371YA c5371ya, InterfaceC4614Lt interfaceC4614Lt, C4427In c4427In, int i2, int i3) {
        this(c5371ya, interfaceC4614Lt, c4427In, i2);
        A09(c5371ya, i3);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4613Ls
    public final void A04() {
        InterfaceC4612Lr interfaceC4612Lr = this.A01;
        if (interfaceC4612Lr != null) {
            this.A02 = interfaceC4612Lr;
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4613Ls
    public final void A05() {
        this.A01 = getToolbarListener();
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4613Ls
    public final void A06(C33921M c33921m, boolean z) {
        boolean z2 = this.A03;
        int A04 = c33921m.A04(z2);
        this.A08.A02(c33921m.A0A(z2), A04);
        this.A00.setIconColors(A04);
        this.A00.setContentDescription(A02(8, 9, 117));
        this.A07.A02(c33921m, z2, z);
        if (z2) {
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-1778384896, 0});
            gradientDrawable.setCornerRadius(0.0f);
            C4590LV.A0S(this, gradientDrawable);
            C4590LV.A0Q(this.A00, 0, ViewCompat.MEASURED_STATE_MASK, A0C);
            return;
        }
        C4590LV.A0M(this, 0);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4613Ls
    public final boolean A07() {
        return this.A07.A03();
    }

    public final void A08(C34031X c34031x, String str, int i2) {
        this.A07.setInitialUnskippableSeconds(i2);
        C4611Lq c4611Lq = this.A00;
        if (c4611Lq != null) {
            c4611Lq.setAdDetails(c34031x, str, this.A05, this.A06);
        }
    }

    public final void A09(C5371YA c5371ya, int i2) {
        C4611Lq c4611Lq = this.A00;
        if (c4611Lq != null) {
            C4590LV.A0J(c4611Lq);
            this.A00.removeAllViews();
        }
        this.A00 = new C4611Lq(c5371ya, i2);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        int i3 = A0F;
        layoutParams.setMargins(0, i3 / 2, i3 / 2, i3 / 2);
        addView(this.A00, layoutParams);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4613Ls
    public View getDetailsContainer() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4613Ls
    public int getToolbarActionMode() {
        return this.A07.getToolbarActionMode();
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4613Ls
    public int getToolbarHeight() {
        return AbstractC4613Ls.A00;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4613Ls
    public InterfaceC4612Lr getToolbarListener() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4613Ls
    public void setAdReportingVisible(boolean z) {
        this.A00.setVisibility(z ? 0 : 8);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4613Ls
    public void setCTAClickListener(View.OnClickListener onClickListener) {
        this.A08.setOnClickListener(onClickListener);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4613Ls
    public void setCTAClickListener(ViewOnClickListenerC5058T3 viewOnClickListenerC5058T3) {
        this.A08.setOnClickListener(C4738Nt.A03(viewOnClickListenerC5058T3, A02(17, 7, 104)));
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4613Ls
    public void setFullscreen(boolean z) {
        this.A03 = z;
    }

    public void setOnlyPageDetails(C34031X c34031x) {
        if (c34031x != null) {
            this.A08.setPageDetails(c34031x);
        } else {
            this.A08.A01();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4613Ls
    public void setPageDetails(C34031X c34031x, String str, int i2, C34091d c34091d) {
        this.A07.setInitialUnskippableSeconds(i2);
        this.A08.setPageDetails(c34031x);
        C4611Lq c4611Lq = this.A00;
        if (c4611Lq != null) {
            c4611Lq.setAdDetails(c34031x, str, this.A05, this.A06);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4613Ls
    public void setPageDetailsVisible(boolean z) {
        this.A04.removeAllViews();
        if (z) {
            RelativeLayout relativeLayout = this.A04;
            C4818PB c4818pb = this.A08;
            if (A0A[4].charAt(4) != '3') {
                throw new RuntimeException();
            }
            String[] strArr = A0A;
            strArr[2] = "uYrc95dj4mq6YR3RipRhNZPjST";
            strArr[3] = "ufyXPPKrvmASdIniU0CJIS9";
            relativeLayout.addView(c4818pb);
        }
        C4635ME c4635me = this.A07;
        String[] strArr2 = A0A;
        if (strArr2[2].length() == strArr2[3].length()) {
            c4635me.setToolbarMessageEnabled(!z);
        } else {
            A0A[1] = "RoBBOPMqmB8G6B1FErbRchWOJuWn3pgq";
            c4635me.setToolbarMessageEnabled(!z);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4613Ls
    public void setProgress(float f2) {
        this.A07.setProgress(f2);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4613Ls
    public void setProgressClickListener(View.OnClickListener onClickListener) {
        this.A07.setProgressClickListener(onClickListener);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4613Ls
    public void setProgressImage(EnumC4598Ld enumC4598Ld) {
        this.A07.setProgressImage(enumC4598Ld);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4613Ls
    public void setProgressImmediate(float f2) {
        this.A07.setProgressImmediate(f2);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4613Ls
    public void setProgressSpinnerInvisible(boolean z) {
        this.A07.setProgressSpinnerInvisible(z);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4613Ls
    public void setToolbarActionMessage(String str) {
        this.A07.setToolbarMessage(str);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4613Ls
    public void setToolbarActionMode(int i2) {
        this.A07.setToolbarActionMode(i2);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4613Ls
    public void setToolbarListener(InterfaceC4612Lr interfaceC4612Lr) {
        this.A02 = interfaceC4612Lr;
    }
}
