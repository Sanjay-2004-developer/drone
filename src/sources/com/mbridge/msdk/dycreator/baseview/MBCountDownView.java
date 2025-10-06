package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.util.AttributeSet;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.mbridge.msdk.dycreator.binding.response.SplashResData;
import com.mbridge.msdk.dycreator.bus.EventBus;
import com.mbridge.msdk.dycreator.listener.action.EAction;
import com.mbridge.msdk.p330f.p331a.C7523b;
import com.mbridge.msdk.p330f.p331a.InterfaceC7522a;

/* loaded from: classes3.dex */
public class MBCountDownView extends MBTextView {

    /* renamed from: a */
    private C7523b f19416a;

    /* renamed from: b */
    private MBCountDownView f19417b;

    public MBCountDownView(Context context) {
        super(context);
        this.f19417b = this;
    }

    public MBCountDownView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19417b = this;
    }

    public MBCountDownView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f19417b = this;
    }

    @Override // com.mbridge.msdk.dycreator.baseview.MBTextView, android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C7523b c7523b = this.f19416a;
        if (c7523b != null) {
            c7523b.m25057a();
        }
    }

    @Override // com.mbridge.msdk.dycreator.baseview.MBTextView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C7523b c7523b = this.f19416a;
        if (c7523b != null) {
            c7523b.m25059b();
        }
    }

    public void initView(final String str, final String str2, int i2) {
        this.f19416a = new C7523b().m25058b(i2 * 1000).m25055a(1000L).m25056a(new InterfaceC7522a() { // from class: com.mbridge.msdk.dycreator.baseview.MBCountDownView.1
            @Override // com.mbridge.msdk.p330f.p331a.InterfaceC7522a
            public void onTick(long j2) {
                if (str2.startsWith("zh")) {
                    MBCountDownView.this.f19417b.setText((j2 / 1000) + ApsMetricsDataMap.APSMETRICS_FIELD_SDK + str);
                    return;
                }
                MBCountDownView.this.f19417b.setText(MBCountDownView.this.f19417b + " " + (j2 / 1000) + ApsMetricsDataMap.APSMETRICS_FIELD_SDK);
            }

            @Override // com.mbridge.msdk.p330f.p331a.InterfaceC7522a
            public void onFinish() {
                MBCountDownView.this.f19416a.m25059b();
                SplashResData splashResData = new SplashResData();
                splashResData.seteAction(EAction.CLOSE);
                EventBus.getDefault().post(splashResData);
            }
        });
    }
}
