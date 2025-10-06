package com.applovin.impl.mediation.debugger.p088ui.testmode;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.applovin.impl.adview.C1479a;
import com.applovin.impl.sdk.utils.C1798g;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.C1872R;

/* loaded from: classes.dex */
public class AdControlButton extends RelativeLayout implements View.OnClickListener {
    private final C1479a aqM;
    private final GradientDrawable atK;
    private final Button atL;
    private EnumC1630b atM;
    private InterfaceC1629a atN;
    private MaxAdFormat format;

    /* renamed from: com.applovin.impl.mediation.debugger.ui.testmode.AdControlButton$a */
    public interface InterfaceC1629a {
        void onClick(AdControlButton adControlButton);
    }

    /* renamed from: com.applovin.impl.mediation.debugger.ui.testmode.AdControlButton$b */
    public enum EnumC1630b {
        LOAD,
        LOADING,
        SHOW
    }

    public AdControlButton(Context context) {
        this(context, null, 0);
    }

    public AdControlButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AdControlButton(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.atK = gradientDrawable;
        Button button = new Button(getContext());
        this.atL = button;
        C1479a c1479a = new C1479a(getContext(), 20, R.attr.progressBarStyleSmall);
        this.aqM = c1479a;
        this.atM = EnumC1630b.LOAD;
        setBackgroundColor(0);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, new FrameLayout.LayoutParams(-1, -1, 17));
        button.setOnClickListener(this);
        frameLayout.addView(button, new FrameLayout.LayoutParams(-1, -1, 17));
        gradientDrawable.setCornerRadius(20.0f);
        button.setBackground(gradientDrawable);
        m8066xd();
        c1479a.setColor(-1);
        addView(c1479a, new FrameLayout.LayoutParams(-1, -1, 17));
        m8063a(EnumC1630b.LOAD);
    }

    public EnumC1630b getControlState() {
        return this.atM;
    }

    public void setControlState(EnumC1630b enumC1630b) {
        if (this.atM != enumC1630b) {
            m8063a(enumC1630b);
        }
        this.atM = enumC1630b;
    }

    public MaxAdFormat getFormat() {
        return this.format;
    }

    public void setFormat(MaxAdFormat maxAdFormat) {
        this.format = maxAdFormat;
    }

    /* renamed from: a */
    private void m8063a(EnumC1630b enumC1630b) {
        if (EnumC1630b.LOADING == enumC1630b) {
            setEnabled(false);
            this.aqM.m6766qN();
        } else {
            setEnabled(true);
            this.aqM.m6767qO();
        }
        this.atL.setText(m8064b(enumC1630b));
        this.atK.setColor(m8065c(enumC1630b));
    }

    /* renamed from: b */
    private String m8064b(EnumC1630b enumC1630b) {
        return EnumC1630b.LOAD == enumC1630b ? "Load" : EnumC1630b.LOADING == enumC1630b ? "" : "Show";
    }

    /* renamed from: c */
    private int m8065c(EnumC1630b enumC1630b) {
        if (EnumC1630b.LOAD == enumC1630b) {
            return C1798g.m9647a(C1872R.color.applovin_sdk_brand_color, getContext());
        }
        if (EnumC1630b.LOADING == enumC1630b) {
            return C1798g.m9647a(C1872R.color.applovin_sdk_brand_color, getContext());
        }
        return C1798g.m9647a(C1872R.color.applovin_sdk_adControlbutton_brightBlueColor, getContext());
    }

    public void setOnClickListener(InterfaceC1629a interfaceC1629a) {
        this.atN = interfaceC1629a;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC1629a interfaceC1629a = this.atN;
        if (interfaceC1629a != null) {
            interfaceC1629a.onClick(this);
        }
    }

    /* renamed from: xd */
    private void m8066xd() {
        this.atL.setTextColor(new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[0]}, new int[]{C1798g.m9647a(C1872R.color.applovin_sdk_highlightTextColor, getContext()), -1}));
    }
}
