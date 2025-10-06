package com.applovin.exoplayer2.p066ui;

import android.graphics.Typeface;
import android.view.accessibility.CaptioningManager;
import androidx.core.view.ViewCompat;
import com.applovin.exoplayer2.p063l.C1392ai;

/* renamed from: com.applovin.exoplayer2.ui.c */
/* loaded from: classes.dex */
public final class C1458c {

    /* renamed from: VW */
    public static final C1458c f5320VW = new C1458c(-1, ViewCompat.MEASURED_STATE_MASK, 0, 0, -1, null);

    /* renamed from: Oi */
    public final int f5321Oi;

    /* renamed from: Qa */
    public final int f5322Qa;

    /* renamed from: Qc */
    public final int f5323Qc;

    /* renamed from: VX */
    public final int f5324VX;

    /* renamed from: VY */
    public final int f5325VY;

    /* renamed from: VZ */
    public final Typeface f5326VZ;

    /* renamed from: a */
    public static C1458c m6489a(CaptioningManager.CaptionStyle captionStyle) {
        if (C1392ai.acV >= 21) {
            return m6491c(captionStyle);
        }
        return m6490b(captionStyle);
    }

    public C1458c(int i2, int i3, int i4, int i5, int i6, Typeface typeface) {
        this.f5322Qa = i2;
        this.f5323Qc = i3;
        this.f5321Oi = i4;
        this.f5324VX = i5;
        this.f5325VY = i6;
        this.f5326VZ = typeface;
    }

    /* renamed from: b */
    private static C1458c m6490b(CaptioningManager.CaptionStyle captionStyle) {
        return new C1458c(captionStyle.foregroundColor, captionStyle.backgroundColor, 0, captionStyle.edgeType, captionStyle.edgeColor, captionStyle.getTypeface());
    }

    /* renamed from: c */
    private static C1458c m6491c(CaptioningManager.CaptionStyle captionStyle) {
        return new C1458c(captionStyle.hasForegroundColor() ? captionStyle.foregroundColor : f5320VW.f5322Qa, captionStyle.hasBackgroundColor() ? captionStyle.backgroundColor : f5320VW.f5323Qc, captionStyle.hasWindowColor() ? captionStyle.windowColor : f5320VW.f5321Oi, captionStyle.hasEdgeType() ? captionStyle.edgeType : f5320VW.f5324VX, captionStyle.hasEdgeColor() ? captionStyle.edgeColor : f5320VW.f5325VY, captionStyle.getTypeface());
    }
}
