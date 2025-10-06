package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.C2172d;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2206h;
import com.bytedance.sdk.component.adexpress.dynamic.p170c.C2218j;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.adexpress.widget.AnimationText;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2535s;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.text.DecimalFormat;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes2.dex */
public class DynamicTextView extends DynamicBaseWidgetImp {
    public DynamicTextView(Context context, DynamicRootView dynamicRootView, C2206h c2206h) {
        super(context, dynamicRootView, c2206h);
        this.f7401h += 6;
        if (this.f7405l.m11890H()) {
            this.f7408o = new AnimationText(context, this.f7405l.m11918g(), this.f7405l.m11916e(), 1, this.f7405l.m11919h());
            ((AnimationText) this.f7408o).setMaxLines(1);
        } else {
            this.f7408o = new TextView(context);
            ((TextView) this.f7408o).setIncludeFontPadding(false);
        }
        this.f7408o.setTag(Integer.valueOf(getClickArea()));
        addView(this.f7408o, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.InterfaceC2247d
    /* renamed from: i */
    public boolean mo12074i() {
        int i2;
        double d2;
        super.mo12074i();
        if (TextUtils.isEmpty(getText())) {
            this.f7408o.setVisibility(4);
            return true;
        }
        if (this.f7405l.m11890H()) {
            m12091k();
            return true;
        }
        ((TextView) this.f7408o).setText(this.f7405l.m11917f());
        ((TextView) this.f7408o).setTextDirection(5);
        this.f7408o.setTextAlignment(this.f7405l.m11919h());
        ((TextView) this.f7408o).setTextColor(this.f7405l.m11918g());
        ((TextView) this.f7408o).setTextSize(this.f7405l.m11916e());
        if (!this.f7405l.m11933v()) {
            ((TextView) this.f7408o).setMaxLines(1);
            ((TextView) this.f7408o).setGravity(17);
            ((TextView) this.f7408o).setEllipsize(TextUtils.TruncateAt.END);
        } else {
            int m11934w = this.f7405l.m11934w();
            if (m11934w > 0) {
                ((TextView) this.f7408o).setLines(m11934w);
                ((TextView) this.f7408o).setEllipsize(TextUtils.TruncateAt.END);
            }
        }
        if (this.f7406m != null && this.f7406m.m11963j() != null) {
            if (C2172d.m11569b() && m12089a() && (TextUtils.equals(this.f7406m.m11963j().m11694b(), "text_star") || TextUtils.equals(this.f7406m.m11963j().m11694b(), "score-count") || TextUtils.equals(this.f7406m.m11963j().m11694b(), "score-count-type-1") || TextUtils.equals(this.f7406m.m11963j().m11694b(), "score-count-type-2"))) {
                setVisibility(8);
                return true;
            }
            if (TextUtils.equals(this.f7406m.m11963j().m11694b(), "score-count") || TextUtils.equals(this.f7406m.m11963j().m11694b(), "score-count-type-2")) {
                try {
                    try {
                        i2 = Integer.parseInt(getText());
                    } catch (NumberFormatException unused) {
                        i2 = -1;
                    }
                    if (i2 < 0) {
                        if (C2172d.m11569b()) {
                            setVisibility(8);
                            return true;
                        }
                        this.f7408o.setVisibility(0);
                    }
                    if (TextUtils.equals(this.f7406m.m11963j().m11694b(), "score-count-type-2")) {
                        ((TextView) this.f7408o).setText(String.format(new DecimalFormat("(###,###,###)").format(i2), Integer.valueOf(i2)));
                        ((TextView) this.f7408o).setGravity(17);
                        return true;
                    }
                    m12092a((TextView) this.f7408o, i2, getContext(), "tt_comment_num");
                } catch (Exception unused2) {
                }
            } else if (TextUtils.equals(this.f7406m.m11963j().m11694b(), "text_star")) {
                try {
                    d2 = Double.parseDouble(getText());
                } catch (Exception e2) {
                    C2528l.m13490e("DynamicStarView applyNativeStyle", e2.toString());
                    d2 = -1.0d;
                }
                if (d2 < 0.0d || d2 > 5.0d) {
                    if (C2172d.m11569b()) {
                        setVisibility(8);
                        return true;
                    }
                    this.f7408o.setVisibility(0);
                }
                ((TextView) this.f7408o).setIncludeFontPadding(false);
                ((TextView) this.f7408o).setText(String.format("%.1f", Double.valueOf(d2)));
            } else if (TextUtils.equals("privacy-detail", this.f7406m.m11963j().m11694b())) {
                ((TextView) this.f7408o).setText("Permission list | Privacy policy");
            } else if (TextUtils.equals(this.f7406m.m11963j().m11694b(), "development-name")) {
                ((TextView) this.f7408o).setText(C2535s.m13523a(C2172d.m11568a(), "tt_text_privacy_development") + getText());
            } else if (TextUtils.equals(this.f7406m.m11963j().m11694b(), "app-version")) {
                ((TextView) this.f7408o).setText(C2535s.m13523a(C2172d.m11568a(), "tt_text_privacy_app_version") + getText());
            } else {
                ((TextView) this.f7408o).setText(getText());
            }
            this.f7408o.setTextAlignment(this.f7405l.m11919h());
            ((TextView) this.f7408o).setGravity(this.f7405l.m11920i());
            if (C2172d.m11569b()) {
                m12090j();
            }
        }
        return true;
    }

    /* renamed from: a */
    private boolean m12089a() {
        return (this.f7407n == null || this.f7407n.getRenderRequest() == null || this.f7407n.getRenderRequest().m11462j() == 4) ? false : true;
    }

    /* renamed from: j */
    private void m12090j() {
        int m11558a;
        if (TextUtils.equals(this.f7406m.m11963j().m11694b(), "source") || TextUtils.equals(this.f7406m.m11963j().m11694b(), "title") || TextUtils.equals(this.f7406m.m11963j().m11694b(), "text_star")) {
            int[] m12045b = C2218j.m12045b(this.f7405l.m11917f(), this.f7405l.m11916e(), true);
            int m11558a2 = (int) C2170e.m11558a(getContext(), this.f7405l.m11913b());
            int m11558a3 = (int) C2170e.m11558a(getContext(), this.f7405l.m11914c());
            int m11558a4 = (int) C2170e.m11558a(getContext(), this.f7405l.m11915d());
            int m11558a5 = (int) C2170e.m11558a(getContext(), this.f7405l.m11909a());
            int min = Math.min(m11558a2, m11558a5);
            if (TextUtils.equals(this.f7406m.m11963j().m11694b(), "source") && (m11558a = ((this.f7401h - ((int) C2170e.m11558a(getContext(), this.f7405l.m11916e()))) - m11558a2) - m11558a5) > 1 && m11558a <= min * 2) {
                int i2 = m11558a / 2;
                this.f7408o.setPadding(m11558a3, m11558a2 - i2, m11558a4, m11558a5 - (m11558a - i2));
                return;
            }
            int i3 = (((m12045b[1] + m11558a2) + m11558a5) - this.f7401h) - 2;
            if (i3 <= 1) {
                return;
            }
            if (i3 <= min * 2) {
                int i4 = i3 / 2;
                this.f7408o.setPadding(m11558a3, m11558a2 - i4, m11558a4, m11558a5 - (i3 - i4));
            } else if (i3 > m11558a2 + m11558a5) {
                final int i5 = (i3 - m11558a2) - m11558a5;
                this.f7408o.setPadding(m11558a3, 0, m11558a4, 0);
                if (i5 <= ((int) C2170e.m11558a(getContext(), 1.0f)) + 1) {
                    ((TextView) this.f7408o).setTextSize(this.f7405l.m11916e() - 1.0f);
                } else if (i5 <= (((int) C2170e.m11558a(getContext(), 1.0f)) + 1) * 2) {
                    ((TextView) this.f7408o).setTextSize(this.f7405l.m11916e() - 2.0f);
                } else {
                    post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicTextView.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                ViewGroup.LayoutParams layoutParams = DynamicTextView.this.f7408o.getLayoutParams();
                                layoutParams.height = DynamicTextView.this.f7401h + i5;
                                DynamicTextView.this.f7408o.setLayoutParams(layoutParams);
                                DynamicTextView.this.f7408o.setTranslationY(-i5);
                                ViewGroup viewGroup = (ViewGroup) DynamicTextView.this.f7408o.getParent();
                                ViewGroup viewGroup2 = viewGroup;
                                viewGroup.setClipChildren(false);
                                ViewGroup viewGroup3 = (ViewGroup) DynamicTextView.this.f7408o.getParent().getParent();
                                ViewGroup viewGroup4 = viewGroup3;
                                viewGroup3.setClipChildren(false);
                            } catch (Throwable unused) {
                            }
                        }
                    });
                }
            } else if (m11558a2 > m11558a5) {
                this.f7408o.setPadding(m11558a3, m11558a2 - (i3 - min), m11558a4, m11558a5 - min);
            } else {
                this.f7408o.setPadding(m11558a3, m11558a2 - min, m11558a4, m11558a5 - (i3 - min));
            }
        }
        if (TextUtils.equals(this.f7406m.m11963j().m11694b(), "fillButton")) {
            this.f7408o.setTextAlignment(2);
            ((TextView) this.f7408o).setGravity(17);
        }
    }

    public String getText() {
        String m11917f = this.f7405l.m11917f();
        if (TextUtils.isEmpty(m11917f)) {
            if (!C2172d.m11569b() && TextUtils.equals(this.f7406m.m11963j().m11694b(), "text_star")) {
                m11917f = CampaignEx.CLICKMODE_ON;
            }
            if (!C2172d.m11569b() && TextUtils.equals(this.f7406m.m11963j().m11694b(), "score-count")) {
                m11917f = "6870";
            }
        }
        return (TextUtils.equals(this.f7406m.m11963j().m11694b(), "title") || TextUtils.equals(this.f7406m.m11963j().m11694b(), "subtitle")) ? m11917f.replace("\n", "") : m11917f;
    }

    /* renamed from: a */
    public void m12092a(TextView textView, int i2, Context context, String str) {
        textView.setText("(" + String.format(C2535s.m13523a(context, str), Integer.valueOf(i2)) + ")");
        if (i2 == -1) {
            textView.setVisibility(8);
        }
    }

    /* renamed from: k */
    private void m12091k() {
        if (this.f7408o instanceof AnimationText) {
            String text = getText();
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArray = new JSONArray(text);
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    arrayList.add(jSONArray.optString(i2));
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
                arrayList.add(text);
            }
            ((AnimationText) this.f7408o).setMaxLines(1);
            ((AnimationText) this.f7408o).setTextColor(this.f7405l.m11918g());
            ((AnimationText) this.f7408o).setTextSize(this.f7405l.m11916e());
            ((AnimationText) this.f7408o).setAnimationText(arrayList);
            ((AnimationText) this.f7408o).setAnimationType(this.f7405l.m11892J());
            ((AnimationText) this.f7408o).setAnimationDuration(this.f7405l.m11891I() * 1000);
            ((AnimationText) this.f7408o).m12150a();
        }
    }
}
