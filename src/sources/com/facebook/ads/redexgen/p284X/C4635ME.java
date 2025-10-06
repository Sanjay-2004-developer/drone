package com.facebook.ads.redexgen.p284X;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* renamed from: com.facebook.ads.redexgen.X.ME */
/* loaded from: assets/audience_network.dex */
public final class C4635ME extends LinearLayout {
    public static final int A07 = (int) (C4553Ku.A02 * 15.0f);
    public static final int A08 = (int) (C4553Ku.A02 * 10.0f);
    public static final int A09 = (int) (C4553Ku.A02 * 44.0f);
    public int A00;
    public boolean A01;
    public final ImageView A02;
    public final LinearLayout A03;
    public final TextView A04;
    public final C5371YA A05;
    public final C4717NY A06;

    public C4635ME(C5371YA c5371ya, int i2) {
        super(c5371ya);
        this.A01 = false;
        this.A05 = c5371ya;
        ImageView imageView = new ImageView(c5371ya);
        this.A02 = imageView;
        int i3 = A08;
        imageView.setPadding(i3, i3, i3, i3);
        C4717NY c4717ny = new C4717NY(c5371ya);
        this.A06 = c4717ny;
        c4717ny.setProgress(0.0f);
        c4717ny.setPadding(i3, i3, i3, i3);
        this.A04 = new TextView(c5371ya);
        setOrientation(0);
        this.A03 = new LinearLayout(c5371ya);
        this.A00 = i2;
        A00();
    }

    private void A00() {
        setToolbarActionMode(this.A00);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        setGravity(17);
        int i2 = A09;
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i2, i2);
        C4590LV.A0X(this.A04, true, 16);
        this.A04.setTextColor(-1);
        this.A04.setVisibility(8);
        this.A03.addView(this.A02, layoutParams2);
        this.A03.addView(this.A06, layoutParams2);
        addView(this.A03, layoutParams);
        LinearLayout.LayoutParams actionTextLayoutParams = new LinearLayout.LayoutParams(-2, -2);
        actionTextLayoutParams.gravity = 17;
        addView(this.A04, actionTextLayoutParams);
    }

    private void A01() {
        int i2;
        C4717NY c4717ny = this.A06;
        int i3 = this.A00;
        int i4 = 8;
        if (i3 == 2 || i3 == 6) {
            i2 = this.A01 ? 4 : 0;
        } else {
            i2 = 8;
        }
        c4717ny.setVisibility(i2);
        ImageView imageView = this.A02;
        int i5 = this.A00;
        if (i5 == 5) {
            i4 = 4;
        } else if (i5 != 2 && i5 != 6) {
            i4 = 0;
        }
        imageView.setVisibility(i4);
    }

    public final void A02(C33921M c33921m, boolean z, boolean z2) {
        int A04 = c33921m.A04(z);
        C4717NY c4717ny = this.A06;
        int accentColor = C34712d.A01(A04, 77);
        c4717ny.A02(accentColor, A04, 110);
        this.A02.setColorFilter(A04);
        if (z2) {
            TextView textView = this.A04;
            int accentColor2 = C34712d.A01(-1, 110);
            textView.setTextColor(accentColor2);
            return;
        }
        this.A04.setTextColor(A04);
    }

    public final boolean A03() {
        return !this.A04.getText().toString().isEmpty();
    }

    public final boolean A04() {
        int i2 = this.A00;
        return (i2 == 2 || i2 == 4) ? false : true;
    }

    public int getToolbarActionMode() {
        return this.A00;
    }

    public void setActionClickListener(View.OnClickListener onClickListener) {
        setOnClickListener(onClickListener);
    }

    public void setInitialUnskippableSeconds(int i2) {
        if (i2 > 0) {
            setToolbarActionMode(2);
        }
    }

    public void setProgress(float f2) {
        this.A06.setProgressWithAnimation(f2);
    }

    public void setProgressClickListener(View.OnClickListener onClickListener) {
        this.A06.setOnClickListener(onClickListener);
    }

    public void setProgressImage(EnumC4598Ld enumC4598Ld) {
        this.A06.setImage(enumC4598Ld);
    }

    public void setProgressImmediate(float f2) {
        this.A06.clearAnimation();
        this.A06.setProgress(f2);
    }

    public void setProgressSpinnerInvisible(boolean z) {
        this.A01 = z;
        A01();
    }

    public void setToolbarActionMode(int i2) {
        EnumC4598Ld enumC4598Ld;
        this.A05.A0E().ADA(i2);
        this.A00 = i2;
        A01();
        setVisibility(0);
        if (Build.VERSION.SDK_INT >= 16) {
            this.A02.setImageAlpha(255);
        }
        ImageView imageView = this.A02;
        int i3 = A08;
        imageView.setPadding(i3, i3, i3, i3);
        switch (i2) {
            case 0:
                enumC4598Ld = EnumC4598Ld.CROSS;
                break;
            case 1:
                enumC4598Ld = EnumC4598Ld.SKIP_ARROW;
                break;
            case 2:
            default:
                enumC4598Ld = EnumC4598Ld.CROSS;
                break;
            case 3:
                enumC4598Ld = EnumC4598Ld.MINIMIZE_ARROW;
                break;
            case 4:
                enumC4598Ld = EnumC4598Ld.CROSS;
                this.A02.setVisibility(8);
                setVisibility(8);
                break;
            case 5:
                enumC4598Ld = EnumC4598Ld.CROSS;
                break;
            case 6:
                enumC4598Ld = EnumC4598Ld.CROSS;
                break;
            case 7:
                enumC4598Ld = EnumC4598Ld.CROSS;
                if (Build.VERSION.SDK_INT >= 16) {
                    this.A02.setImageAlpha(110);
                }
                ImageView imageView2 = this.A02;
                int i4 = A07;
                imageView2.setPadding(i4, i4, i4, i4);
                break;
        }
        this.A02.setImageBitmap(C4599Le.A01(enumC4598Ld));
        if (i2 == 1) {
            C4590LV.A0G(1005, this.A02);
        } else {
            C4590LV.A0G(1002, this.A02);
        }
    }

    public void setToolbarMessage(String str) {
        this.A04.setText(str);
        this.A04.setVisibility(TextUtils.isEmpty(str) ? 8 : 0);
    }

    public void setToolbarMessageEnabled(boolean z) {
        this.A04.setVisibility(z ? 0 : 4);
    }
}
