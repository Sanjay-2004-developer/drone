package com.mbridge.msdk.video.dynview.ordercamp.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.c.f;
import com.mbridge.msdk.dycreator.baseview.MBFrameLayout;
import com.mbridge.msdk.dycreator.baseview.MBHeatLevelLayoutView;
import com.mbridge.msdk.dycreator.baseview.MBStarLevelLayoutView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBCusRoundImageView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBRotationView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeImageView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeTextView;
import com.mbridge.msdk.dycreator.wrapper.DyAdType;
import com.mbridge.msdk.dycreator.wrapper.DyOption;
import com.mbridge.msdk.dycreator.wrapper.DynamicViewCreator;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.c.c;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.k;
import com.mbridge.msdk.foundation.tools.t;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.foundation.tools.y;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.video.dynview.h.b;
import com.mbridge.msdk.video.dynview.widget.MBridgeLevelLayoutView;
import com.mbridge.msdk.videocommon.view.RoundImageView;
import java.io.File;
import java.util.List;
import java.util.Locale;

/* compiled from: OrderCampAdapter.java */
/* loaded from: classes4.dex */
public final class a extends BaseAdapter {

    /* renamed from: a, reason: collision with root package name */
    private boolean f16227a = false;

    /* renamed from: b, reason: collision with root package name */
    private C0302a f16228b;

    /* renamed from: c, reason: collision with root package name */
    private List<CampaignEx> f16229c;

    @Override // android.widget.Adapter
    public final long getItemId(int i2) {
        return i2;
    }

    public a(List<CampaignEx> list) {
        this.f16229c = list;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        List<CampaignEx> list = this.f16229c;
        if (list == null || list.size() <= 0) {
            return 0;
        }
        return this.f16229c.size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i2) {
        List<CampaignEx> list = this.f16229c;
        if (list != null) {
            return list.get(i2);
        }
        return null;
    }

    @Override // android.widget.Adapter
    public final View getView(int i2, View view, ViewGroup viewGroup) {
        View view2;
        try {
            if (view == null) {
                view2 = a(i2);
            } else {
                this.f16228b = (C0302a) view.getTag();
                view2 = view;
            }
        } catch (Exception e2) {
            e = e2;
            view2 = view;
        }
        try {
            this.f16228b.f16233a = (RelativeLayout) view2.findViewById(d("mbridge_lv_item_rl"));
            this.f16228b.f16237e = (TextView) view2.findViewById(d("mbridge_lv_title_tv"));
            this.f16228b.f16239g = (TextView) view2.findViewById(d("mbridge_lv_tv_install"));
            this.f16228b.f16247o = (MBHeatLevelLayoutView) view2.findViewById(d("mbridge_lv_sv_heat_level"));
            this.f16228b.f16238f = (TextView) view2.findViewById(d("mbridge_lv_desc_tv"));
            this.f16228b.f16242j = (ImageView) view2.findViewById(d("mbridge_iv_flag"));
            this.f16228b.f16240h = (TextView) view2.findViewById(d("mbridge_order_viewed_tv"));
            double d2 = 5.0d;
            if (this.f16227a) {
                List<CampaignEx> list = this.f16229c;
                if (list != null && this.f16228b != null && list.size() != 0) {
                    if (this.f16228b.f16244l != null && (this.f16228b.f16244l instanceof MBCusRoundImageView)) {
                        this.f16228b.f16244l.setCustomBorder(30, 30, 30, 30, 10, -1728053248);
                        a(this.f16228b.f16244l, this.f16229c.get(i2).getImageUrl(), false);
                    }
                    if (this.f16228b.f16243k != null) {
                        a(this.f16228b.f16243k, this.f16229c.get(i2).getImageUrl(), false);
                    }
                    if (this.f16228b.f16245m != null && (this.f16228b.f16245m instanceof MBCusRoundImageView)) {
                        this.f16228b.f16245m.setBorder(50, 20, -1);
                        a(this.f16228b.f16245m, this.f16229c.get(i2).getIconUrl(), true);
                    }
                    double rating = this.f16229c.get(i2).getRating();
                    if (rating > 0.0d) {
                        d2 = rating;
                    }
                    if (this.f16228b.f16246n != null) {
                        this.f16228b.f16246n.setRating((int) d2);
                        this.f16228b.f16246n.setOrientation(0);
                    }
                    if (this.f16228b.f16247o != null) {
                        this.f16228b.f16247o.setHeatCount(this.f16229c.get(i2).getNumberRating());
                    }
                }
            } else {
                List<CampaignEx> list2 = this.f16229c;
                if (list2 != null && this.f16228b != null && list2.size() != 0) {
                    if (this.f16228b.f16235c != null) {
                        a(this.f16228b.f16235c, this.f16229c.get(i2).getImageUrl(), false);
                    }
                    if (this.f16228b.f16243k != null) {
                        a(this.f16228b.f16243k, this.f16229c.get(i2).getImageUrl(), false);
                    }
                    if (this.f16228b.f16236d != null) {
                        this.f16228b.f16236d.setBorderRadius(25);
                        a(this.f16228b.f16236d, this.f16229c.get(i2).getIconUrl(), true);
                    }
                    double rating2 = this.f16229c.get(i2).getRating();
                    if (rating2 > 0.0d) {
                        d2 = rating2;
                    }
                    if (this.f16228b.f16241i != null) {
                        this.f16228b.f16241i.setRatingAndUser(d2, this.f16229c.get(i2).getNumberRating());
                        this.f16228b.f16241i.setOrientation(0);
                    }
                    if (this.f16228b.f16234b != null) {
                        this.f16228b.f16234b.setWidthRatio(1.0f);
                        this.f16228b.f16234b.setHeightRatio(1.0f);
                        this.f16228b.f16234b.setAutoscroll(false);
                    }
                    if (this.f16228b.f16235c != null) {
                        this.f16228b.f16235c.setCustomBorder(30, 30, 30, 30, 10, -1728053248);
                    }
                }
            }
            C0302a c0302a = this.f16228b;
            if (c0302a != null) {
                if (c0302a.f16237e != null) {
                    this.f16228b.f16237e.setText(this.f16229c.get(i2).getAppName());
                }
                if (this.f16228b.f16238f != null) {
                    this.f16228b.f16238f.setText(this.f16229c.get(i2).getAppDesc());
                }
                if (this.f16228b.f16239g != null) {
                    String adCall = this.f16229c.get(i2).getAdCall();
                    if (this.f16228b.f16239g instanceof MBridgeTextView) {
                        ((MBridgeTextView) this.f16228b.f16239g).setObjectAnimator(new b().c(this.f16228b.f16239g));
                    }
                    this.f16228b.f16239g.setText(adCall);
                }
                if (this.f16228b.f16242j != null) {
                    try {
                        String language = Locale.getDefault().getLanguage();
                        Context g2 = com.mbridge.msdk.foundation.controller.b.d().g();
                        if (g2 != null) {
                            if (!TextUtils.isEmpty(language) && language.equals("zh")) {
                                this.f16228b.f16242j.setImageDrawable(g2.getResources().getDrawable(g2.getResources().getIdentifier("mbridge_reward_flag_cn", "drawable", com.mbridge.msdk.foundation.controller.b.d().b())));
                            } else {
                                this.f16228b.f16242j.setImageDrawable(g2.getResources().getDrawable(g2.getResources().getIdentifier("mbridge_reward_flag_en", "drawable", com.mbridge.msdk.foundation.controller.b.d().b())));
                            }
                        }
                    } catch (Exception e3) {
                        aa.d("OrderCampAdapter", e3.getMessage());
                    }
                    af.a(2, this.f16228b.f16242j, this.f16229c.get(i2), com.mbridge.msdk.foundation.controller.b.d().g(), false, null);
                }
                if (this.f16228b.f16240h != null) {
                    try {
                        this.f16228b.f16240h.setText(com.mbridge.msdk.foundation.controller.b.d().g().getResources().getString(com.mbridge.msdk.foundation.controller.b.d().g().getResources().getIdentifier("mbridge_reward_viewed_text_str", "string", com.mbridge.msdk.foundation.controller.b.d().b())));
                        this.f16228b.f16240h.setVisibility(0);
                    } catch (Exception e4) {
                        aa.d("OrderCampAdapter", e4.getMessage());
                    }
                }
            }
        } catch (Exception e5) {
            e = e5;
            aa.d("OrderCampAdapter", e.getMessage());
            return view2;
        }
        return view2;
    }

    private View a(int i2) {
        View view;
        String str;
        String str2;
        try {
            List<CampaignEx> list = this.f16229c;
            str = "";
            if (list == null || list.get(i2) == null) {
                str2 = "501";
            } else {
                str2 = this.f16229c.get(i2).getMof_tplid() + "";
                str = this.f16229c.get(i2).getCMPTEntryUrl();
            }
        } catch (Exception e2) {
            aa.d("OrderCampAdapter", e2.getMessage());
            view = null;
        }
        if (TextUtils.isEmpty(str)) {
            return a();
        }
        int h2 = w.h(com.mbridge.msdk.foundation.controller.b.d().g());
        String a2 = k.a(0, str2, str);
        if (TextUtils.isEmpty(a2)) {
            return a();
        }
        File file = new File(a2 + File.separator + "template_config.json");
        if (file.isFile() && file.exists()) {
            List<String> b2 = y.b(a2, "template_" + str2 + "_" + h2 + "_item");
            if (b2 == null) {
                return a();
            }
            int h3 = w.h(com.mbridge.msdk.foundation.controller.b.d().g());
            f.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
            view = DynamicViewCreator.getInstance().createDynamicView(new DyOption.Builder().campaignEx(this.f16229c.get(i2)).fileDirs(b2).dyAdType(DyAdType.REWARD).orientation(h3).adChoiceLink(af.c(this.f16229c.get(i2))).build());
            if (view != null) {
                this.f16227a = true;
                C0302a c0302a = new C0302a();
                this.f16228b = c0302a;
                c0302a.f16244l = (MBCusRoundImageView) view.findViewById(c("mbridge_lv_iv"));
                this.f16228b.f16243k = (ImageView) view.findViewById(c("mbridge_lv_iv_burl"));
                this.f16228b.f16245m = (MBCusRoundImageView) view.findViewById(c("mbridge_lv_icon_iv"));
                this.f16228b.f16246n = (MBStarLevelLayoutView) view.findViewById(c("mbridge_lv_sv_starlevel"));
                this.f16228b.f16248p = (MBFrameLayout) view.findViewById(c("mbridge_lv_ration"));
                view.setTag(this.f16228b);
            }
            return this.f16227a ? view : a();
        }
        return a();
    }

    private View a() {
        View inflate = LayoutInflater.from(com.mbridge.msdk.foundation.controller.b.d().g()).inflate(a("mbridge_order_layout_item"), (ViewGroup) null);
        C0302a c0302a = new C0302a();
        this.f16228b = c0302a;
        c0302a.f16235c = (MBridgeImageView) inflate.findViewById(b("mbridge_lv_iv"));
        this.f16228b.f16243k = (ImageView) inflate.findViewById(b("mbridge_lv_iv_burl"));
        this.f16228b.f16236d = (RoundImageView) inflate.findViewById(b("mbridge_lv_icon_iv"));
        this.f16228b.f16241i = (MBridgeLevelLayoutView) inflate.findViewById(b("mbridge_lv_sv_starlevel"));
        this.f16228b.f16234b = (MBRotationView) inflate.findViewById(b("mbridge_lv_ration"));
        inflate.setTag(this.f16228b);
        return inflate;
    }

    private void a(final ImageView imageView, String str, final boolean z) {
        if (imageView == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            com.mbridge.msdk.foundation.same.c.b.a(imageView.getContext()).a(str, new c() { // from class: com.mbridge.msdk.video.dynview.ordercamp.a.a.1
                @Override // com.mbridge.msdk.foundation.same.c.c
                public final void onSuccessLoad(Bitmap bitmap, String str2) {
                    try {
                        if (bitmap.isRecycled()) {
                            return;
                        }
                        imageView.setImageBitmap(bitmap);
                    } catch (Throwable th) {
                        aa.d("OrderCampAdapter", th.getMessage());
                    }
                }

                @Override // com.mbridge.msdk.foundation.same.c.c
                public final void onFailedLoad(String str2, String str3) {
                    if (z) {
                        imageView.setVisibility(8);
                    }
                }
            });
        } else if (z) {
            imageView.setVisibility(8);
        }
    }

    /* compiled from: OrderCampAdapter.java */
    /* renamed from: com.mbridge.msdk.video.dynview.ordercamp.a.a$a, reason: collision with other inner class name */
    static class C0302a {

        /* renamed from: a, reason: collision with root package name */
        RelativeLayout f16233a;

        /* renamed from: b, reason: collision with root package name */
        MBRotationView f16234b;

        /* renamed from: c, reason: collision with root package name */
        MBridgeImageView f16235c;

        /* renamed from: d, reason: collision with root package name */
        RoundImageView f16236d;

        /* renamed from: e, reason: collision with root package name */
        TextView f16237e;

        /* renamed from: f, reason: collision with root package name */
        TextView f16238f;

        /* renamed from: g, reason: collision with root package name */
        TextView f16239g;

        /* renamed from: h, reason: collision with root package name */
        TextView f16240h;

        /* renamed from: i, reason: collision with root package name */
        MBridgeLevelLayoutView f16241i;

        /* renamed from: j, reason: collision with root package name */
        ImageView f16242j;

        /* renamed from: k, reason: collision with root package name */
        ImageView f16243k;

        /* renamed from: l, reason: collision with root package name */
        MBCusRoundImageView f16244l;

        /* renamed from: m, reason: collision with root package name */
        MBCusRoundImageView f16245m;

        /* renamed from: n, reason: collision with root package name */
        MBStarLevelLayoutView f16246n;

        /* renamed from: o, reason: collision with root package name */
        MBHeatLevelLayoutView f16247o;

        /* renamed from: p, reason: collision with root package name */
        MBFrameLayout f16248p;

        C0302a() {
        }
    }

    private int a(String str) {
        return t.a(com.mbridge.msdk.foundation.controller.b.d().g().getApplicationContext(), str, TtmlNode.TAG_LAYOUT);
    }

    private int b(String str) {
        return t.a(com.mbridge.msdk.foundation.controller.b.d().g().getApplicationContext(), str, "id");
    }

    private int c(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        return str.hashCode();
    }

    private int d(String str) {
        if (this.f16227a) {
            return c(str);
        }
        return b(str);
    }
}
