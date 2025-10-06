package com.applovin.impl.mediation.debugger.p088ui.p093d;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;

/* renamed from: com.applovin.impl.mediation.debugger.ui.d.b */
/* loaded from: classes.dex */
public class C1620b {
    public TextView asq;
    public TextView asr;
    public ImageView ass;
    private C1621c ast;
    public ImageView imageView;

    /* renamed from: oX */
    private int f5601oX;

    /* renamed from: fx */
    public void m8006fx(int i2) {
        this.f5601oX = i2;
    }

    /* renamed from: il */
    public int m8007il() {
        return this.f5601oX;
    }

    /* renamed from: a */
    public void m8005a(C1621c c1621c) {
        this.ast = c1621c;
        this.asq.setText(c1621c.mo8014wU());
        this.asq.setTextColor(c1621c.getTextColor());
        if (this.asr != null) {
            if (!TextUtils.isEmpty(c1621c.mo7943wG())) {
                this.asr.setTypeface(null, 0);
                this.asr.setVisibility(0);
                this.asr.setText(c1621c.mo7943wG());
                this.asr.setTextColor(c1621c.mo7897vP());
                if (c1621c.mo7944wH()) {
                    this.asr.setTypeface(null, 1);
                }
            } else {
                this.asr.setVisibility(8);
            }
        }
        if (this.imageView != null) {
            if (c1621c.mo7942wB() > 0) {
                this.imageView.setImageResource(c1621c.mo7942wB());
                this.imageView.setColorFilter(c1621c.m8015wV());
                this.imageView.setVisibility(0);
            } else {
                this.imageView.setVisibility(8);
            }
        }
        if (this.ass != null) {
            if (c1621c.mo6749tO() > 0) {
                this.ass.setImageResource(c1621c.mo6749tO());
                this.ass.setColorFilter(c1621c.mo6750tP());
                this.ass.setVisibility(0);
                return;
            }
            this.ass.setVisibility(8);
        }
    }

    /* renamed from: wR */
    public C1621c m8008wR() {
        return this.ast;
    }
}
