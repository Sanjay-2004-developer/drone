package com.bytedance.sdk.openadsdk.component.view;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import com.bytedance.sdk.openadsdk.core.C2922h;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.utils.C3165ad;

/* compiled from: TTAppOpenAdUserInfoLayoutHelper.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.view.a */
/* loaded from: classes2.dex */
public class C2847a {

    /* renamed from: a */
    private static boolean f10728a;

    /* renamed from: b */
    private static Drawable f10729b;

    /* renamed from: c */
    private LinearLayout f10730c;

    /* renamed from: d */
    private TTRoundRectImageView f10731d;

    /* renamed from: e */
    private TextView f10732e;

    /* renamed from: a */
    public void m15413a(PAGAppOpenBaseLayout pAGAppOpenBaseLayout, AbstractC2944q abstractC2944q, float f2, float f3, boolean z) {
        if (pAGAppOpenBaseLayout != null) {
            this.f10730c = pAGAppOpenBaseLayout.getUserInfo();
            this.f10731d = pAGAppOpenBaseLayout.getAppIcon();
            this.f10732e = pAGAppOpenBaseLayout.getAppName();
            this.f10730c.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.view.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                }
            });
        }
        m15410a(abstractC2944q, f2, f3, z);
    }

    /* renamed from: a */
    public void m15412a() {
        String m15927e = C2922h.m15900b().m15927e();
        if (TextUtils.isEmpty(m15927e)) {
            this.f10732e.setVisibility(8);
        } else {
            this.f10732e.setText(m15927e);
        }
        m15414b();
        try {
            Drawable drawable = f10729b;
            if (drawable == null) {
                this.f10731d.setVisibility(8);
            } else {
                this.f10731d.setImageDrawable(drawable);
                if (this.f10732e.getVisibility() == 8) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f10731d.getLayoutParams();
                    marginLayoutParams.setMargins(0, 0, 0, 0);
                    this.f10731d.setLayoutParams(marginLayoutParams);
                }
            }
        } catch (Throwable unused) {
            this.f10731d.setVisibility(8);
        }
    }

    /* renamed from: b */
    public void m15414b() {
        if (f10728a) {
            return;
        }
        try {
            int m15929f = C2922h.m15900b().m15929f();
            if (m15929f != 0) {
                f10729b = ResourcesCompat.getDrawable(C2985o.m16723a().getResources(), m15929f, null);
            }
        } catch (Throwable unused) {
        }
        f10728a = true;
    }

    /* renamed from: c */
    public static Drawable m15411c() {
        return f10729b;
    }

    /* renamed from: a */
    private void m15410a(AbstractC2944q abstractC2944q, float f2, float f3, boolean z) {
        int m16137b;
        int m16140c;
        int mo16389l = abstractC2944q.mo16389l();
        if (mo16389l == 1 || mo16389l == 3) {
            if (z) {
                m16137b = abstractC2944q.mo16236K().m10545c();
                m16140c = abstractC2944q.mo16236K().m10542b();
            } else {
                m16137b = abstractC2944q.mo16242Q().get(0).m16137b();
                m16140c = abstractC2944q.mo16242Q().get(0).m16140c();
            }
            if (m16137b <= 0 || m16140c <= 0) {
                return;
            }
            float f4 = m16140c;
            float min = f3 - (f4 * Math.min(f2 / m16137b, f3 / f4));
            try {
                float m18372b = C3165ad.m18372b(C2985o.m16723a(), 60.0f);
                if (min < m18372b) {
                    min = m18372b;
                }
                this.f10730c.setLayoutParams(new LinearLayout.LayoutParams(-1, (int) min));
            } catch (Throwable unused) {
            }
        }
    }
}
