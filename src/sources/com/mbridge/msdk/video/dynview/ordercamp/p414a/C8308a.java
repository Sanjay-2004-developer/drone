package com.mbridge.msdk.video.dynview.ordercamp.p414a;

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
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.p341c.C7617b;
import com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7736k;
import com.mbridge.msdk.foundation.tools.C7745t;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.foundation.tools.C7750y;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.video.dynview.p408h.C8286b;
import com.mbridge.msdk.video.dynview.widget.MBridgeLevelLayoutView;
import com.mbridge.msdk.videocommon.view.RoundImageView;
import java.io.File;
import java.util.List;
import java.util.Locale;

/* compiled from: OrderCampAdapter.java */
/* renamed from: com.mbridge.msdk.video.dynview.ordercamp.a.a */
/* loaded from: classes4.dex */
public final class C8308a extends BaseAdapter {

    /* renamed from: a */
    private boolean f23556a = false;

    /* renamed from: b */
    private a f23557b;

    /* renamed from: c */
    private List<CampaignEx> f23558c;

    @Override // android.widget.Adapter
    public final long getItemId(int i2) {
        return i2;
    }

    public C8308a(List<CampaignEx> list) {
        this.f23558c = list;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        List<CampaignEx> list = this.f23558c;
        if (list == null || list.size() <= 0) {
            return 0;
        }
        return this.f23558c.size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i2) {
        List<CampaignEx> list = this.f23558c;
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
                view2 = m28298a(i2);
            } else {
                this.f23557b = (a) view.getTag();
                view2 = view;
            }
        } catch (Exception e2) {
            e = e2;
            view2 = view;
        }
        try {
            this.f23557b.f23562a = (RelativeLayout) view2.findViewById(m28302d("mbridge_lv_item_rl"));
            this.f23557b.f23566e = (TextView) view2.findViewById(m28302d("mbridge_lv_title_tv"));
            this.f23557b.f23568g = (TextView) view2.findViewById(m28302d("mbridge_lv_tv_install"));
            this.f23557b.f23576o = (MBHeatLevelLayoutView) view2.findViewById(m28302d("mbridge_lv_sv_heat_level"));
            this.f23557b.f23567f = (TextView) view2.findViewById(m28302d("mbridge_lv_desc_tv"));
            this.f23557b.f23571j = (ImageView) view2.findViewById(m28302d("mbridge_iv_flag"));
            this.f23557b.f23569h = (TextView) view2.findViewById(m28302d("mbridge_order_viewed_tv"));
            double d2 = 5.0d;
            if (this.f23556a) {
                List<CampaignEx> list = this.f23558c;
                if (list != null && this.f23557b != null && list.size() != 0) {
                    if (this.f23557b.f23573l != null && (this.f23557b.f23573l instanceof MBCusRoundImageView)) {
                        this.f23557b.f23573l.setCustomBorder(30, 30, 30, 30, 10, -1728053248);
                        m28299a(this.f23557b.f23573l, this.f23558c.get(i2).getImageUrl(), false);
                    }
                    if (this.f23557b.f23572k != null) {
                        m28299a(this.f23557b.f23572k, this.f23558c.get(i2).getImageUrl(), false);
                    }
                    if (this.f23557b.f23574m != null && (this.f23557b.f23574m instanceof MBCusRoundImageView)) {
                        this.f23557b.f23574m.setBorder(50, 20, -1);
                        m28299a(this.f23557b.f23574m, this.f23558c.get(i2).getIconUrl(), true);
                    }
                    double rating = this.f23558c.get(i2).getRating();
                    if (rating > 0.0d) {
                        d2 = rating;
                    }
                    if (this.f23557b.f23575n != null) {
                        this.f23557b.f23575n.setRating((int) d2);
                        this.f23557b.f23575n.setOrientation(0);
                    }
                    if (this.f23557b.f23576o != null) {
                        this.f23557b.f23576o.setHeatCount(this.f23558c.get(i2).getNumberRating());
                    }
                }
            } else {
                List<CampaignEx> list2 = this.f23558c;
                if (list2 != null && this.f23557b != null && list2.size() != 0) {
                    if (this.f23557b.f23564c != null) {
                        m28299a(this.f23557b.f23564c, this.f23558c.get(i2).getImageUrl(), false);
                    }
                    if (this.f23557b.f23572k != null) {
                        m28299a(this.f23557b.f23572k, this.f23558c.get(i2).getImageUrl(), false);
                    }
                    if (this.f23557b.f23565d != null) {
                        this.f23557b.f23565d.setBorderRadius(25);
                        m28299a(this.f23557b.f23565d, this.f23558c.get(i2).getIconUrl(), true);
                    }
                    double rating2 = this.f23558c.get(i2).getRating();
                    if (rating2 > 0.0d) {
                        d2 = rating2;
                    }
                    if (this.f23557b.f23570i != null) {
                        this.f23557b.f23570i.setRatingAndUser(d2, this.f23558c.get(i2).getNumberRating());
                        this.f23557b.f23570i.setOrientation(0);
                    }
                    if (this.f23557b.f23563b != null) {
                        this.f23557b.f23563b.setWidthRatio(1.0f);
                        this.f23557b.f23563b.setHeightRatio(1.0f);
                        this.f23557b.f23563b.setAutoscroll(false);
                    }
                    if (this.f23557b.f23564c != null) {
                        this.f23557b.f23564c.setCustomBorder(30, 30, 30, 30, 10, -1728053248);
                    }
                }
            }
            a aVar = this.f23557b;
            if (aVar != null) {
                if (aVar.f23566e != null) {
                    this.f23557b.f23566e.setText(this.f23558c.get(i2).getAppName());
                }
                if (this.f23557b.f23567f != null) {
                    this.f23557b.f23567f.setText(this.f23558c.get(i2).getAppDesc());
                }
                if (this.f23557b.f23568g != null) {
                    String adCall = this.f23558c.get(i2).getAdCall();
                    if (this.f23557b.f23568g instanceof MBridgeTextView) {
                        ((MBridgeTextView) this.f23557b.f23568g).setObjectAnimator(new C8286b().m28225c(this.f23557b.f23568g));
                    }
                    this.f23557b.f23568g.setText(adCall);
                }
                if (this.f23557b.f23571j != null) {
                    try {
                        String language = Locale.getDefault().getLanguage();
                        Context m25238g = C7535b.m25216d().m25238g();
                        if (m25238g != null) {
                            if (!TextUtils.isEmpty(language) && language.equals("zh")) {
                                this.f23557b.f23571j.setImageDrawable(m25238g.getResources().getDrawable(m25238g.getResources().getIdentifier("mbridge_reward_flag_cn", "drawable", C7535b.m25216d().m25227b())));
                            } else {
                                this.f23557b.f23571j.setImageDrawable(m25238g.getResources().getDrawable(m25238g.getResources().getIdentifier("mbridge_reward_flag_en", "drawable", C7535b.m25216d().m25227b())));
                            }
                        }
                    } catch (Exception e3) {
                        C7712aa.m26198d("OrderCampAdapter", e3.getMessage());
                    }
                    C7717af.m26256a(2, this.f23557b.f23571j, this.f23558c.get(i2), C7535b.m25216d().m25238g(), false, null);
                }
                if (this.f23557b.f23569h != null) {
                    try {
                        this.f23557b.f23569h.setText(C7535b.m25216d().m25238g().getResources().getString(C7535b.m25216d().m25238g().getResources().getIdentifier("mbridge_reward_viewed_text_str", "string", C7535b.m25216d().m25227b())));
                        this.f23557b.f23569h.setVisibility(0);
                    } catch (Exception e4) {
                        C7712aa.m26198d("OrderCampAdapter", e4.getMessage());
                    }
                }
            }
        } catch (Exception e5) {
            e = e5;
            C7712aa.m26198d("OrderCampAdapter", e.getMessage());
            return view2;
        }
        return view2;
    }

    /* renamed from: a */
    private View m28298a(int i2) {
        View view;
        String str;
        String str2;
        try {
            List<CampaignEx> list = this.f23558c;
            str = "";
            if (list == null || list.get(i2) == null) {
                str2 = "501";
            } else {
                str2 = this.f23558c.get(i2).getMof_tplid() + "";
                str = this.f23558c.get(i2).getCMPTEntryUrl();
            }
        } catch (Exception e2) {
            C7712aa.m26198d("OrderCampAdapter", e2.getMessage());
            view = null;
        }
        if (TextUtils.isEmpty(str)) {
            return m28297a();
        }
        int m26437h = C7748w.m26437h(C7535b.m25216d().m25238g());
        String m26361a = C7736k.m26361a(0, str2, str);
        if (TextUtils.isEmpty(m26361a)) {
            return m28297a();
        }
        File file = new File(m26361a + File.separator + "template_config.json");
        if (file.isFile() && file.exists()) {
            List<String> m26483b = C7750y.m26483b(m26361a, "template_" + str2 + "_" + m26437h + "_item");
            if (m26483b == null) {
                return m28297a();
            }
            int m26437h2 = C7748w.m26437h(C7535b.m25216d().m25238g());
            C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
            view = DynamicViewCreator.getInstance().createDynamicView(new DyOption.Builder().campaignEx(this.f23558c.get(i2)).fileDirs(m26483b).dyAdType(DyAdType.REWARD).orientation(m26437h2).adChoiceLink(C7717af.m26280c(this.f23558c.get(i2))).build());
            if (view != null) {
                this.f23556a = true;
                a aVar = new a();
                this.f23557b = aVar;
                aVar.f23573l = (MBCusRoundImageView) view.findViewById(m28301c("mbridge_lv_iv"));
                this.f23557b.f23572k = (ImageView) view.findViewById(m28301c("mbridge_lv_iv_burl"));
                this.f23557b.f23574m = (MBCusRoundImageView) view.findViewById(m28301c("mbridge_lv_icon_iv"));
                this.f23557b.f23575n = (MBStarLevelLayoutView) view.findViewById(m28301c("mbridge_lv_sv_starlevel"));
                this.f23557b.f23577p = (MBFrameLayout) view.findViewById(m28301c("mbridge_lv_ration"));
                view.setTag(this.f23557b);
            }
            return this.f23556a ? view : m28297a();
        }
        return m28297a();
    }

    /* renamed from: a */
    private View m28297a() {
        View inflate = LayoutInflater.from(C7535b.m25216d().m25238g()).inflate(m28296a("mbridge_order_layout_item"), (ViewGroup) null);
        a aVar = new a();
        this.f23557b = aVar;
        aVar.f23564c = (MBridgeImageView) inflate.findViewById(m28300b("mbridge_lv_iv"));
        this.f23557b.f23572k = (ImageView) inflate.findViewById(m28300b("mbridge_lv_iv_burl"));
        this.f23557b.f23565d = (RoundImageView) inflate.findViewById(m28300b("mbridge_lv_icon_iv"));
        this.f23557b.f23570i = (MBridgeLevelLayoutView) inflate.findViewById(m28300b("mbridge_lv_sv_starlevel"));
        this.f23557b.f23563b = (MBRotationView) inflate.findViewById(m28300b("mbridge_lv_ration"));
        inflate.setTag(this.f23557b);
        return inflate;
    }

    /* renamed from: a */
    private void m28299a(final ImageView imageView, String str, final boolean z) {
        if (imageView == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            C7617b.m25692a(imageView.getContext()).m25705a(str, new InterfaceC7618c() { // from class: com.mbridge.msdk.video.dynview.ordercamp.a.a.1
                @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
                public final void onSuccessLoad(Bitmap bitmap, String str2) {
                    try {
                        if (bitmap.isRecycled()) {
                            return;
                        }
                        imageView.setImageBitmap(bitmap);
                    } catch (Throwable th) {
                        C7712aa.m26198d("OrderCampAdapter", th.getMessage());
                    }
                }

                @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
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
    /* renamed from: com.mbridge.msdk.video.dynview.ordercamp.a.a$a */
    static class a {

        /* renamed from: a */
        RelativeLayout f23562a;

        /* renamed from: b */
        MBRotationView f23563b;

        /* renamed from: c */
        MBridgeImageView f23564c;

        /* renamed from: d */
        RoundImageView f23565d;

        /* renamed from: e */
        TextView f23566e;

        /* renamed from: f */
        TextView f23567f;

        /* renamed from: g */
        TextView f23568g;

        /* renamed from: h */
        TextView f23569h;

        /* renamed from: i */
        MBridgeLevelLayoutView f23570i;

        /* renamed from: j */
        ImageView f23571j;

        /* renamed from: k */
        ImageView f23572k;

        /* renamed from: l */
        MBCusRoundImageView f23573l;

        /* renamed from: m */
        MBCusRoundImageView f23574m;

        /* renamed from: n */
        MBStarLevelLayoutView f23575n;

        /* renamed from: o */
        MBHeatLevelLayoutView f23576o;

        /* renamed from: p */
        MBFrameLayout f23577p;

        a() {
        }
    }

    /* renamed from: a */
    private int m28296a(String str) {
        return C7745t.m26412a(C7535b.m25216d().m25238g().getApplicationContext(), str, TtmlNode.TAG_LAYOUT);
    }

    /* renamed from: b */
    private int m28300b(String str) {
        return C7745t.m26412a(C7535b.m25216d().m25238g().getApplicationContext(), str, "id");
    }

    /* renamed from: c */
    private int m28301c(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        return str.hashCode();
    }

    /* renamed from: d */
    private int m28302d(String str) {
        if (this.f23556a) {
            return m28301c(str);
        }
        return m28300b(str);
    }
}
