package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.C2172d;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2206h;
import com.bytedance.sdk.component.adexpress.dynamic.p170c.C2218j;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.utils.C2535s;

/* loaded from: classes2.dex */
public class DynamicLogoAd extends DynamicBaseWidgetImp {
    public DynamicLogoAd(Context context, DynamicRootView dynamicRootView, C2206h c2206h) {
        super(context, dynamicRootView, c2206h);
        this.f7408o = new TextView(context);
        this.f7408o.setTag(Integer.valueOf(getClickArea()));
        addView(this.f7408o, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.InterfaceC2247d
    /* renamed from: i */
    public boolean mo12074i() {
        super.mo12074i();
        this.f7408o.setTextAlignment(this.f7405l.m11919h());
        ((TextView) this.f7408o).setTextColor(this.f7405l.m11918g());
        ((TextView) this.f7408o).setTextSize(this.f7405l.m11916e());
        if (C2172d.m11569b()) {
            ((TextView) this.f7408o).setIncludeFontPadding(false);
            ((TextView) this.f7408o).setTextSize(Math.min(((C2170e.m11562b(C2172d.m11568a(), this.f7401h) - this.f7405l.m11913b()) - this.f7405l.m11909a()) - 0.5f, this.f7405l.m11916e()));
            ((TextView) this.f7408o).setText(C2535s.m13523a(getContext(), "tt_logo_en"));
            return true;
        }
        if (m12079a()) {
            if (C2218j.m12044b()) {
                ((TextView) this.f7408o).setText(C2218j.m12040a());
                return true;
            }
            ((TextView) this.f7408o).setText(C2218j.m12041a(this.f7405l.f7312b));
            return true;
        }
        ((TextView) this.f7408o).setText(C2535s.m13526b(getContext(), "tt_logo_cn"));
        return true;
    }

    /* renamed from: a */
    private boolean m12079a() {
        if (C2172d.m11569b()) {
            return false;
        }
        return (!TextUtils.isEmpty(this.f7405l.f7312b) && this.f7405l.f7312b.contains("adx:")) || C2218j.m12044b();
    }
}
