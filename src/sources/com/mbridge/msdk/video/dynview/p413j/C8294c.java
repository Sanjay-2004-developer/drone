package com.mbridge.msdk.video.dynview.p413j;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7736k;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.foundation.tools.C7750y;
import com.mbridge.msdk.video.dynview.C8271c;
import com.mbridge.msdk.video.dynview.p409i.C8287a;
import com.mbridge.msdk.videocommon.p423d.C8520b;
import com.mbridge.msdk.videocommon.p423d.C8521c;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ViewOptionWrapper.java */
/* renamed from: com.mbridge.msdk.video.dynview.j.c */
/* loaded from: classes4.dex */
public final class C8294c {
    /* renamed from: a */
    private String m28279a(int i2) {
        return i2 != 3 ? i2 != 302 ? i2 != 802 ? i2 != 904 ? "mbridge_reward_layer_floor" : "mbridge_reward_layer_floor_904" : "mbridge_reward_layer_floor_802" : "mbridge_reward_layer_floor_302" : "mbridge_reward_layer_floor_bottom";
    }

    /* renamed from: a */
    public final C8271c m28281a(Context context, List<CampaignEx> list) {
        String str;
        int i2;
        int i3;
        if (list == null) {
            return null;
        }
        try {
            float m26299i = C7717af.m26299i(C7535b.m25216d().m25238g());
            float m26296h = C7717af.m26296h(C7535b.m25216d().m25238g());
            List<String> arrayList = new ArrayList<>();
            if (list.size() <= 0 || list.get(0) == null) {
                str = "";
                i2 = 1;
                i3 = 0;
            } else {
                CampaignEx campaignEx = list.get(0);
                i2 = (campaignEx == null || campaignEx.getRewardTemplateMode() == null) ? 1 : campaignEx.getRewardTemplateMode().m25410c();
                i3 = list.get(0).getMof_tplid();
                str = list.get(0).getMof_template_url();
            }
            if (i3 != 0 && !TextUtils.isEmpty(str)) {
                arrayList = C7750y.m26483b(C7736k.m26361a(0, i3 + "", str), "template_" + i3 + "_" + i2);
            }
            String str2 = "mbridge_same_choice_one_layout_portrait";
            if (i2 != 1) {
                if (i2 != 2) {
                    if (context.getResources().getConfiguration().orientation == 2) {
                        str2 = "mbridge_same_choice_one_layout_landscape";
                        i2 = 2;
                    } else {
                        i2 = 1;
                    }
                } else {
                    str2 = "mbridge_same_choice_one_layout_landscape";
                }
            }
            return new C8271c.a().mo28163a(context).mo28165a(str2).mo28162a(1).mo28161a(m26296h).mo28169b(m26299i).mo28166a(list).mo28170b(i2).mo28172b(arrayList).mo28168a();
        } catch (Exception e2) {
            C7712aa.m26198d("ViewOptionWrapper", e2.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public final C8271c m28282a(View view, CampaignEx campaignEx) {
        String str;
        String str2;
        String str3;
        boolean z;
        if (campaignEx == null) {
            return null;
        }
        try {
            List<String> arrayList = new ArrayList<>();
            int i2 = 102;
            if (campaignEx != null) {
                str = campaignEx.getCampaignUnitId();
                if (campaignEx.getRewardTemplateMode() != null) {
                    i2 = campaignEx.getRewardTemplateMode().m25409b();
                    str2 = campaignEx.getRewardTemplateMode().m25412e();
                } else {
                    str2 = "";
                }
                str3 = m28279a(i2);
                z = C8287a.m28229a(str2);
            } else {
                str = "";
                str2 = str;
                str3 = str2;
                z = false;
            }
            C8521c m28763a = C8520b.m28756a().m28763a(C7535b.m25216d().m25239h(), str, false);
            int m28802g = m28763a != null ? m28763a.m28802g() : 0;
            if (i2 != 0 && !TextUtils.isEmpty(str2)) {
                String m26361a = C7736k.m26361a(1, i2 + "", str2);
                StringBuilder sb = new StringBuilder("template_");
                sb.append(i2);
                arrayList = C7750y.m26483b(m26361a, sb.toString());
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(campaignEx);
            return new C8271c.a().mo28165a(str3).mo28162a(i2).mo28166a(arrayList2).mo28163a(view.getContext()).mo28164a(view).mo28173c(m28802g).mo28170b(C7748w.m26437h(view.getContext())).mo28174d(i2).mo28167a(z).mo28172b(arrayList).mo28175e(campaignEx.getDynamicTempCode()).mo28168a();
        } catch (Exception e2) {
            C7712aa.m26198d("ViewOptionWrapper", e2.getMessage());
            return null;
        }
    }

    /* renamed from: b */
    public final C8271c m28284b(View view, CampaignEx campaignEx) {
        String campaignUnitId;
        String m28279a;
        if (campaignEx == null) {
            return null;
        }
        if (campaignEx != null) {
            try {
                campaignUnitId = campaignEx.getCampaignUnitId();
                m28279a = m28279a(3);
            } catch (Exception e2) {
                C7712aa.m26198d("ViewOptionWrapper", e2.getMessage());
                return null;
            }
        } else {
            campaignUnitId = "";
            m28279a = "";
        }
        C8521c m28763a = C8520b.m28756a().m28763a(C7535b.m25216d().m25239h(), campaignUnitId, false);
        int m28802g = m28763a != null ? m28763a.m28802g() : 0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(campaignEx);
        return new C8271c.a().mo28165a(m28279a).mo28162a(3).mo28166a(arrayList).mo28163a(view.getContext()).mo28164a(view).mo28173c(m28802g).mo28170b(C7748w.m26437h(view.getContext())).mo28174d(3).mo28168a();
    }

    /* renamed from: a */
    public final C8271c m28280a(Context context, CampaignEx campaignEx, int i2, String str) {
        if (campaignEx == null) {
            return null;
        }
        try {
            int m26437h = C7748w.m26437h(context);
            String str2 = m26437h == 1 ? "mbridge_reward_end_card_layout_portrait" : "mbridge_reward_end_card_layout_landscape";
            List<String> arrayList = new ArrayList<>();
            if (!TextUtils.isEmpty(campaignEx.getendcard_url())) {
                arrayList = C7750y.m26483b(C7736k.m26361a(2, i2 + "", campaignEx.getendcard_url()), "template_" + str + m26437h);
            }
            return new C8271c.a().mo28165a(str2).mo28162a(4).mo28163a(context).mo28170b(C7748w.m26437h(context)).mo28172b(arrayList).mo28175e(campaignEx.getDynamicTempCode()).mo28174d(i2).mo28171b(str).mo28168a();
        } catch (Exception e2) {
            C7712aa.m26198d("ViewOptionWrapper", e2.getMessage());
            return null;
        }
    }

    /* renamed from: b */
    public final C8271c m28283b(Context context, List<CampaignEx> list) {
        if (list != null) {
            try {
                if (list.size() != 0) {
                    float m26299i = C7717af.m26299i(C7535b.m25216d().m25238g());
                    float m26296h = C7717af.m26296h(C7535b.m25216d().m25238g());
                    List<String> arrayList = new ArrayList<>();
                    int dynamicTempCode = list.get(0).getDynamicTempCode();
                    int mof_tplid = list.get(0).getMof_tplid();
                    String mof_template_url = list.get(0).getMof_template_url();
                    int m26437h = C7748w.m26437h(context);
                    if (mof_tplid != 0 && !TextUtils.isEmpty(mof_template_url)) {
                        arrayList = C7750y.m26483b(C7736k.m26361a(0, mof_tplid + "", mof_template_url), "template_" + mof_tplid + "_" + m26437h);
                    }
                    return new C8271c.a().mo28165a(m26437h == 1 ? "mbridge_order_layout_list_portrait" : "mbridge_order_layout_list_landscape").mo28162a(5).mo28163a(context).mo28161a(m26296h).mo28169b(m26299i).mo28166a(list).mo28170b(m26437h).mo28172b(arrayList).mo28175e(dynamicTempCode).mo28174d(dynamicTempCode).mo28168a();
                }
            } catch (Exception e2) {
                C7712aa.m26198d("ViewOptionWrapper", e2.getMessage());
            }
        }
        return null;
    }
}
