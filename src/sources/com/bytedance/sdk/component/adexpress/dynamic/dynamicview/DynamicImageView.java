package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.C2172d;
import com.bytedance.sdk.component.adexpress.dynamic.animation.view.AnimationImageView;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2206h;
import com.bytedance.sdk.component.adexpress.p160a.p161a.C2135a;
import com.bytedance.sdk.component.adexpress.p165c.C2166a;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.adexpress.widget.TTRoundRectImageView;
import com.bytedance.sdk.component.p179d.EnumC2414u;
import com.bytedance.sdk.component.p179d.InterfaceC2401h;
import com.bytedance.sdk.component.p179d.InterfaceC2403j;
import com.bytedance.sdk.component.p179d.InterfaceC2404k;
import com.bytedance.sdk.component.p179d.InterfaceC2408o;
import com.bytedance.sdk.component.utils.C2535s;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class DynamicImageView extends DynamicBaseWidgetImp {

    /* renamed from: a */
    private String f7430a;

    public DynamicImageView(Context context, DynamicRootView dynamicRootView, C2206h c2206h) {
        super(context, dynamicRootView, c2206h);
        if (this.f7405l.m11926o() > 0.0f) {
            this.f7408o = new TTRoundRectImageView(context);
            ((TTRoundRectImageView) this.f7408o).setXRound((int) C2170e.m11558a(context, this.f7405l.m11926o()));
            ((TTRoundRectImageView) this.f7408o).setYRound((int) C2170e.m11558a(context, this.f7405l.m11926o()));
        } else if (!m12069h() && "arrowButton".equals(c2206h.m11963j().m11694b())) {
            AnimationImageView animationImageView = new AnimationImageView(context);
            animationImageView.setBrickNativeValue(this.f7405l);
            this.f7408o = animationImageView;
        } else {
            this.f7408o = new ImageView(context);
        }
        this.f7430a = getImageKey();
        this.f7408o.setTag(Integer.valueOf(getClickArea()));
        if ("arrowButton".equals(c2206h.m11963j().m11694b())) {
            if (this.f7405l.m11913b() > 0 || this.f7405l.m11909a() > 0) {
                this.f7400g = Math.min(this.f7400g, this.f7401h);
                this.f7401h = Math.min(this.f7400g, this.f7401h);
                this.f7402i = (int) (this.f7402i + C2170e.m11558a(context, this.f7405l.m11913b() + (this.f7405l.m11909a() / 2) + 0.5f));
            } else {
                this.f7400g = Math.max(this.f7400g, this.f7401h);
                this.f7401h = Math.max(this.f7400g, this.f7401h);
            }
            this.f7405l.m11910a(this.f7400g / 2);
        }
        addView(this.f7408o, new FrameLayout.LayoutParams(this.f7400g, this.f7401h));
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.InterfaceC2247d
    /* renamed from: i */
    public boolean mo12074i() {
        super.mo12074i();
        if ("arrowButton".equals(this.f7406m.m11963j().m11694b())) {
            ((ImageView) this.f7408o).setImageResource(C2535s.m13529d(this.f7404k, "tt_white_righterbackicon_titlebar"));
            if (((ImageView) this.f7408o).getDrawable() != null) {
                ((ImageView) this.f7408o).getDrawable().setAutoMirrored(true);
            }
            this.f7408o.setPadding(0, 0, 0, 0);
            ((ImageView) this.f7408o).setScaleType(ImageView.ScaleType.FIT_XY);
            return true;
        }
        this.f7408o.setBackgroundColor(this.f7405l.m11936y());
        String m11697c = this.f7406m.m11963j().m11697c();
        if ("user".equals(m11697c)) {
            ((ImageView) this.f7408o).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            ((ImageView) this.f7408o).setColorFilter(this.f7405l.m11918g());
            ((ImageView) this.f7408o).setImageDrawable(C2535s.m13528c(getContext(), "tt_user"));
            ((ImageView) this.f7408o).setPadding(this.f7400g / 10, this.f7401h / 5, this.f7400g / 10, 0);
        } else if (m11697c != null && m11697c.startsWith("@")) {
            try {
                ((ImageView) this.f7408o).setImageResource(Integer.parseInt(m11697c.substring(1)));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        InterfaceC2403j mo12676a = C2135a.m11206a().m11214e().mo12590a(this.f7405l.m11922k()).mo12676a(this.f7430a);
        String m11466n = this.f7407n.getRenderRequest().m11466n();
        if (!TextUtils.isEmpty(m11466n)) {
            mo12676a.mo12679b(m11466n);
        }
        if (!C2172d.m11569b()) {
            mo12676a.mo12667a((ImageView) this.f7408o);
        }
        if (m12078a()) {
            ((ImageView) this.f7408o).setScaleType(ImageView.ScaleType.FIT_CENTER);
            C2135a.m11206a().m11214e().mo12590a(this.f7405l.m11922k()).mo12675a(EnumC2414u.BITMAP).mo12673a(new InterfaceC2401h() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicImageView.2
                @Override // com.bytedance.sdk.component.p179d.InterfaceC2401h
                /* renamed from: a */
                public Bitmap mo12077a(Bitmap bitmap) {
                    return C2166a.m11553a(DynamicImageView.this.f7404k, bitmap, 25);
                }
            }).mo12668a(new InterfaceC2408o<Bitmap>() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicImageView.1
                @Override // com.bytedance.sdk.component.p179d.InterfaceC2408o
                /* renamed from: a */
                public void mo12075a(int i2, String str, Throwable th) {
                }

                @Override // com.bytedance.sdk.component.p179d.InterfaceC2408o
                /* renamed from: a */
                public void mo12076a(InterfaceC2404k<Bitmap> interfaceC2404k) {
                    Bitmap mo12690b = interfaceC2404k.mo12690b();
                    if (mo12690b == null || interfaceC2404k.mo12691c() == null) {
                        return;
                    }
                    DynamicImageView.this.f7408o.setBackground(new BitmapDrawable(DynamicImageView.this.getResources(), mo12690b));
                }
            });
        } else {
            if (C2172d.m11569b()) {
                mo12676a.mo12667a((ImageView) this.f7408o);
            }
            ((ImageView) this.f7408o).setScaleType(ImageView.ScaleType.FIT_XY);
        }
        if ((this.f7408o instanceof ImageView) && "cover".equals(getImageObjectFit())) {
            ((ImageView) this.f7408o).setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        return true;
    }

    /* renamed from: a */
    private boolean m12078a() {
        String m11923l = this.f7405l.m11923l();
        if (this.f7405l.m11931t()) {
            return true;
        }
        if (TextUtils.isEmpty(m11923l)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(m11923l);
            return Math.abs((((float) this.f7400g) / (((float) this.f7401h) * 1.0f)) - (((float) jSONObject.optInt("width")) / (((float) jSONObject.optInt("height")) * 1.0f))) > 0.01f;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    private String getImageKey() {
        Map<String, String> m11463k = this.f7407n.getRenderRequest().m11463k();
        if (m11463k == null || m11463k.size() <= 0) {
            return null;
        }
        return m11463k.get(this.f7405l.m11922k());
    }
}
