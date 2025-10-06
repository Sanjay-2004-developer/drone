package com.mbridge.msdk.widget;

import android.view.View;
import java.util.Calendar;

/* compiled from: MBridgeNoDoubleClick.java */
/* renamed from: com.mbridge.msdk.widget.a */
/* loaded from: classes4.dex */
public abstract class AbstractViewOnClickListenerC8540a implements View.OnClickListener {

    /* renamed from: a */
    private long f24580a = 0;

    /* renamed from: a */
    protected abstract void mo26913a(View view);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        if (timeInMillis - this.f24580a > 2000) {
            this.f24580a = timeInMillis;
            mo26913a(view);
        }
    }
}
